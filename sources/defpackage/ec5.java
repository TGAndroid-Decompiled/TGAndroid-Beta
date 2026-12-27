package defpackage;

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class ec5 implements OnCompleteListener {
    public final byte a;
    public final gy2 b;

    public ec5(gy2 gy2Var, byte b) {
        this.a = b;
        this.b = gy2Var;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        gy2 gy2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    gy2Var.accept((Location) task.getResult());
                    return;
                }
                return;
            default:
                try {
                    task.getResult(aq.class);
                    gy2Var.accept(0);
                    return;
                } catch (aq e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode != 6) {
                        if (statusCode == 8502) {
                            gy2Var.accept(2);
                            return;
                        }
                        return;
                    }
                    gy2Var.accept(1);
                    return;
                }
        }
    }
}
