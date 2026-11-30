package defpackage;

import android.view.View;
public final class b55 implements View.OnClickListener {
    public final byte a;
    public final um7 b;

    public b55(um7 um7Var, byte b) {
        this.a = b;
        this.b = um7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        um7 um7Var = this.b;
        switch (b) {
            case 0:
                um7Var.dismiss();
                return;
            default:
                um7Var.dismiss();
                return;
        }
    }
}
