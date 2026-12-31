package defpackage;

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class i55 implements OnCompleteListener {
    public final byte a;
    public final au2 b;

    public i55(au2 au2Var, byte b) {
        this.a = b;
        this.b = au2Var;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        au2 au2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    au2Var.accept((Location) task.getResult());
                    return;
                }
                return;
            default:
                try {
                    task.getResult(pp.class);
                    au2Var.accept(0);
                    return;
                } catch (pp e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode != 6) {
                        if (statusCode == 8502) {
                            au2Var.accept(2);
                            return;
                        }
                        return;
                    }
                    au2Var.accept(1);
                    return;
                }
        }
    }
}
