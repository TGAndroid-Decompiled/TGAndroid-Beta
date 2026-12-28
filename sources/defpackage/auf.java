package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
public final class auf implements OnFailureListener {
    public final byte a;
    public final v61 b;

    public auf(v61 v61Var, byte b) {
        this.a = b;
        this.b = v61Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        v61 v61Var = this.b;
        switch (b) {
            case 0:
                tg4.d("wear-auth: /answer send failed: " + exc.getMessage());
                v61Var.setLoading(false);
                return;
            default:
                tg4.d("wear-auth: /token send failed: " + exc.getMessage());
                v61Var.setLoading(false);
                return;
        }
    }
}
