package defpackage;

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class t55 implements OnCompleteListener {
    public final byte a;
    public final tv2 b;

    public t55(tv2 tv2Var, byte b) {
        this.a = b;
        this.b = tv2Var;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        tv2 tv2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    tv2Var.accept((Location) task.getResult());
                    return;
                }
                return;
            default:
                try {
                    task.getResult(ap.class);
                    tv2Var.accept(0);
                    return;
                } catch (ap e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode != 6) {
                        if (statusCode == 8502) {
                            tv2Var.accept(2);
                            return;
                        }
                        return;
                    }
                    tv2Var.accept(1);
                    return;
                }
        }
    }
}
