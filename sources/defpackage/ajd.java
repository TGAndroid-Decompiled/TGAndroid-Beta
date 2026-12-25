package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
public final class ajd implements OnFailureListener {
    public final byte a;
    public final d81 b;

    public ajd(d81 d81Var, byte b) {
        this.a = b;
        this.b = d81Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        d81 d81Var = this.b;
        switch (b) {
            case 0:
                rk4.d("wear-auth: /answer send failed: " + exc.getMessage());
                d81Var.setLoading(false);
                return;
            default:
                rk4.d("wear-auth: /token send failed: " + exc.getMessage());
                d81Var.setLoading(false);
                return;
        }
    }
}
