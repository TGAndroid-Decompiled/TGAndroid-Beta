package defpackage;

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class cb5 implements OnCompleteListener {
    public final byte a;
    public final lx2 b;

    public cb5(lx2 lx2Var, byte b) {
        this.a = b;
        this.b = lx2Var;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        lx2 lx2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    lx2Var.accept((Location) task.getResult());
                    return;
                }
                return;
            default:
                try {
                    task.getResult(cp.class);
                    lx2Var.accept(0);
                    return;
                } catch (cp e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode != 6) {
                        if (statusCode == 8502) {
                            lx2Var.accept(2);
                            return;
                        }
                        return;
                    }
                    lx2Var.accept(1);
                    return;
                }
        }
    }
}
