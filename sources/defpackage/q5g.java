package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
public final class q5g implements OnFailureListener {
    public final byte a;
    public final k61 b;

    public q5g(k61 k61Var, byte b) {
        this.a = b;
        this.b = k61Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        k61 k61Var = this.b;
        switch (b) {
            case 0:
                qe4.d("wear-auth: /answer send failed: " + exc.getMessage());
                k61Var.setLoading(false);
                return;
            default:
                qe4.d("wear-auth: /token send failed: " + exc.getMessage());
                k61Var.setLoading(false);
                return;
        }
    }
}
