package defpackage;

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class kc5 implements OnCompleteListener {
    public final byte a;
    public final oy2 b;

    public kc5(oy2 oy2Var, byte b) {
        this.a = b;
        this.b = oy2Var;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        oy2 oy2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    oy2Var.accept((Location) task.getResult());
                    return;
                }
                return;
            default:
                try {
                    task.getResult(cq.class);
                    oy2Var.accept(0);
                    return;
                } catch (cq e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode != 6) {
                        if (statusCode == 8502) {
                            oy2Var.accept(2);
                            return;
                        }
                        return;
                    }
                    oy2Var.accept(1);
                    return;
                }
        }
    }
}
