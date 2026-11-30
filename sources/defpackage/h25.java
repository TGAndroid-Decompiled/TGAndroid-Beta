package defpackage;

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class h25 implements OnCompleteListener {
    public final byte a;
    public final yt2 b;

    public h25(yt2 yt2Var, byte b) {
        this.a = b;
        this.b = yt2Var;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        yt2 yt2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    yt2Var.accept((Location) task.getResult());
                    return;
                }
                return;
            default:
                try {
                    task.getResult(ao.class);
                    yt2Var.accept(0);
                    return;
                } catch (ao e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode != 6) {
                        if (statusCode == 8502) {
                            yt2Var.accept(2);
                            return;
                        }
                        return;
                    }
                    yt2Var.accept(1);
                    return;
                }
        }
    }
}
