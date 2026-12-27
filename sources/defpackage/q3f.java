package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
public final class q3f implements OnFailureListener {
    public final byte a;
    public final z71 b;

    public q3f(z71 z71Var, byte b) {
        this.a = b;
        this.b = z71Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        z71 z71Var = this.b;
        switch (b) {
            case 0:
                mk4.d("wear-auth: /answer send failed: " + exc.getMessage());
                z71Var.setLoading(false);
                return;
            default:
                mk4.d("wear-auth: /token send failed: " + exc.getMessage());
                z71Var.setLoading(false);
                return;
        }
    }
}
