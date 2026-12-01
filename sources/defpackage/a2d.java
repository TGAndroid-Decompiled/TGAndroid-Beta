package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
public final class a2d implements OnFailureListener {
    public final byte a;
    public final o51 b;

    public a2d(o51 o51Var, byte b) {
        this.a = b;
        this.b = o51Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        o51 o51Var = this.b;
        switch (b) {
            case 0:
                zd4.d("wear-auth: /answer send failed: " + exc.getMessage());
                o51Var.setLoading(false);
                return;
            default:
                zd4.d("wear-auth: /token send failed: " + exc.getMessage());
                o51Var.setLoading(false);
                return;
        }
    }
}
