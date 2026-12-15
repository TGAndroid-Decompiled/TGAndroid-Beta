package defpackage;

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class l65 implements OnCompleteListener {
    public final byte a;
    public final fw2 b;

    public l65(fw2 fw2Var, byte b) {
        this.a = b;
        this.b = fw2Var;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        fw2 fw2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    fw2Var.accept((Location) task.getResult());
                    return;
                }
                return;
            default:
                try {
                    task.getResult(bp.class);
                    fw2Var.accept(0);
                    return;
                } catch (bp e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode != 6) {
                        if (statusCode == 8502) {
                            fw2Var.accept(2);
                            return;
                        }
                        return;
                    }
                    fw2Var.accept(1);
                    return;
                }
        }
    }
}
