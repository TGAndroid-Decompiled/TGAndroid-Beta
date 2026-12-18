package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
public final class vhd implements OnFailureListener {
    public final byte a;
    public final f71 b;

    public vhd(f71 f71Var, byte b) {
        this.a = b;
        this.b = f71Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        f71 f71Var = this.b;
        switch (b) {
            case 0:
                pj4.d("wear-auth: /answer send failed: " + exc.getMessage());
                f71Var.setLoading(false);
                return;
            default:
                pj4.d("wear-auth: /token send failed: " + exc.getMessage());
                f71Var.setLoading(false);
                return;
        }
    }
}
