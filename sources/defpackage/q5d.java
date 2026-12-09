package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
public final class q5d implements OnFailureListener {
    public final byte a;
    public final l61 b;

    public q5d(l61 l61Var, byte b) {
        this.a = b;
        this.b = l61Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        l61 l61Var = this.b;
        switch (b) {
            case 0:
                mf4.d("wear-auth: /answer send failed: " + exc.getMessage());
                l61Var.setLoading(false);
                return;
            default:
                mf4.d("wear-auth: /token send failed: " + exc.getMessage());
                l61Var.setLoading(false);
                return;
        }
    }
}
