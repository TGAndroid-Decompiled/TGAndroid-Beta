package defpackage;

import android.view.View;
public final class b75 implements View.OnClickListener {
    public final byte a;
    public final wo7 b;

    public b75(wo7 wo7Var, byte b) {
        this.a = b;
        this.b = wo7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        wo7 wo7Var = this.b;
        switch (b) {
            case 0:
                wo7Var.dismiss();
                return;
            default:
                wo7Var.dismiss();
                return;
        }
    }
}
