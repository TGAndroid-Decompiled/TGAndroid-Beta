package defpackage;

import android.view.View;
public final class b75 implements View.OnClickListener {
    public final byte a;
    public final vo7 b;

    public b75(vo7 vo7Var, byte b) {
        this.a = b;
        this.b = vo7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        vo7 vo7Var = this.b;
        switch (b) {
            case 0:
                vo7Var.dismiss();
                return;
            default:
                vo7Var.dismiss();
                return;
        }
    }
}
