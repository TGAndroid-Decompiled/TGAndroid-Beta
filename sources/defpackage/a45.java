package defpackage;

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class a45 implements OnCompleteListener {
    public final byte a;
    public final lv2 b;

    public a45(lv2 lv2Var, byte b) {
        this.a = b;
        this.b = lv2Var;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        lv2 lv2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    lv2Var.accept((Location) task.getResult());
                    return;
                }
                return;
            default:
                try {
                    task.getResult(no.class);
                    lv2Var.accept(0);
                    return;
                } catch (no e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode != 6) {
                        if (statusCode == 8502) {
                            lv2Var.accept(2);
                            return;
                        }
                        return;
                    }
                    lv2Var.accept(1);
                    return;
                }
        }
    }
}
