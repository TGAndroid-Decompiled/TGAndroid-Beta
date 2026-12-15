package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
public final class l7d implements OnFailureListener {
    public final byte a;
    public final o61 b;

    public l7d(o61 o61Var, byte b) {
        this.a = b;
        this.b = o61Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        o61 o61Var = this.b;
        switch (b) {
            case 0:
                cg4.d("wear-auth: /answer send failed: " + exc.getMessage());
                o61Var.setLoading(false);
                return;
            default:
                cg4.d("wear-auth: /token send failed: " + exc.getMessage());
                o61Var.setLoading(false);
                return;
        }
    }
}
