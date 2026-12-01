package defpackage;

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class f35 implements OnCompleteListener {
    public final byte a;
    public final su2 b;

    public f35(su2 su2Var, byte b) {
        this.a = b;
        this.b = su2Var;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        su2 su2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    su2Var.accept((Location) task.getResult());
                    return;
                }
                return;
            default:
                try {
                    task.getResult(zn.class);
                    su2Var.accept(0);
                    return;
                } catch (zn e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode != 6) {
                        if (statusCode == 8502) {
                            su2Var.accept(2);
                            return;
                        }
                        return;
                    }
                    su2Var.accept(1);
                    return;
                }
        }
    }
}
