package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
public final class v4d implements OnFailureListener {
    public final byte a;
    public final g61 b;

    public v4d(g61 g61Var, byte b) {
        this.a = b;
        this.b = g61Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        g61 g61Var = this.b;
        switch (b) {
            case 0:
                if4.d("wear-auth: /answer send failed: " + exc.getMessage());
                g61Var.setLoading(false);
                return;
            default:
                if4.d("wear-auth: /token send failed: " + exc.getMessage());
                g61Var.setLoading(false);
                return;
        }
    }
}
