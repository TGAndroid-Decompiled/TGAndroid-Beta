package defpackage;

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class p45 implements OnCompleteListener {
    public final byte a;
    public final pv2 b;

    public p45(pv2 pv2Var, byte b) {
        this.a = b;
        this.b = pv2Var;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        pv2 pv2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    pv2Var.accept((Location) task.getResult());
                    return;
                }
                return;
            default:
                try {
                    task.getResult(to.class);
                    pv2Var.accept(0);
                    return;
                } catch (to e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode != 6) {
                        if (statusCode == 8502) {
                            pv2Var.accept(2);
                            return;
                        }
                        return;
                    }
                    pv2Var.accept(1);
                    return;
                }
        }
    }
}
