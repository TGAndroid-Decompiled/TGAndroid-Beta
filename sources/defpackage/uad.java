package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
public final class uad implements OnFailureListener {
    public final byte a;
    public final l61 b;

    public uad(l61 l61Var, byte b) {
        this.a = b;
        this.b = l61Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        l61 l61Var = this.b;
        switch (b) {
            case 0:
                zf4.d("wear-auth: /answer send failed: " + exc.getMessage());
                l61Var.setLoading(false);
                return;
            default:
                zf4.d("wear-auth: /token send failed: " + exc.getMessage());
                l61Var.setLoading(false);
                return;
        }
    }
}
