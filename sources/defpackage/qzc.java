package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
public final class qzc implements OnFailureListener {
    public final byte a;
    public final c61 b;

    public qzc(c61 c61Var, byte b) {
        this.a = b;
        this.b = c61Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        c61 c61Var = this.b;
        switch (b) {
            case 0:
                fd4.d("wear-auth: /answer send failed: " + exc.getMessage());
                c61Var.setLoading(false);
                return;
            default:
                fd4.d("wear-auth: /token send failed: " + exc.getMessage());
                c61Var.setLoading(false);
                return;
        }
    }
}
