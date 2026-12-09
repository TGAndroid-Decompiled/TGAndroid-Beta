package defpackage;

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class t55 implements OnCompleteListener {
    public final byte a;
    public final vv2 b;

    public t55(vv2 vv2Var, byte b) {
        this.a = b;
        this.b = vv2Var;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        vv2 vv2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    vv2Var.accept((Location) task.getResult());
                    return;
                }
                return;
            default:
                try {
                    task.getResult(ap.class);
                    vv2Var.accept(0);
                    return;
                } catch (ap e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode != 6) {
                        if (statusCode == 8502) {
                            vv2Var.accept(2);
                            return;
                        }
                        return;
                    }
                    vv2Var.accept(1);
                    return;
                }
        }
    }
}
