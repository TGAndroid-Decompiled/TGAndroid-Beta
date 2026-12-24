package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
public final class jkd implements OnFailureListener {
    public final byte a;
    public final f81 b;

    public jkd(f81 f81Var, byte b) {
        this.a = b;
        this.b = f81Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        f81 f81Var = this.b;
        switch (b) {
            case 0:
                tk4.d("wear-auth: /answer send failed: " + exc.getMessage());
                f81Var.setLoading(false);
                return;
            default:
                tk4.d("wear-auth: /token send failed: " + exc.getMessage());
                f81Var.setLoading(false);
                return;
        }
    }
}
