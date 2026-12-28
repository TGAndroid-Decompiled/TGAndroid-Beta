package defpackage;

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class c85 implements OnCompleteListener {
    public final byte a;
    public final ov2 b;

    public c85(ov2 ov2Var, byte b) {
        this.a = b;
        this.b = ov2Var;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        ov2 ov2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    ov2Var.accept((Location) task.getResult());
                    return;
                }
                return;
            default:
                try {
                    task.getResult(np.class);
                    ov2Var.accept(0);
                    return;
                } catch (np e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode != 6) {
                        if (statusCode == 8502) {
                            ov2Var.accept(2);
                            return;
                        }
                        return;
                    }
                    ov2Var.accept(1);
                    return;
                }
        }
    }
}
