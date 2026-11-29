package defpackage;

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class i25 implements OnCompleteListener {
    public final byte a;
    public final uu2 b;

    public i25(uu2 uu2Var, byte b) {
        this.a = b;
        this.b = uu2Var;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        uu2 uu2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    uu2Var.accept((Location) task.getResult());
                    return;
                }
                return;
            default:
                try {
                    task.getResult(bp.class);
                    uu2Var.accept(0);
                    return;
                } catch (bp e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode != 6) {
                        if (statusCode == 8502) {
                            uu2Var.accept(2);
                            return;
                        }
                        return;
                    }
                    uu2Var.accept(1);
                    return;
                }
        }
    }
}
