package defpackage;

import android.view.View;
public final class ur0 implements View.OnClickListener {
    public final byte a;
    public final es0 b;

    public ur0(es0 es0Var, byte b) {
        this.a = b;
        this.b = es0Var;
    }

    @Override
    public final void onClick(View view) {
        String str;
        byte b = this.a;
        es0 es0Var = this.b;
        switch (b) {
            case 0:
                zma zmaVar = es0Var.a0;
                zcb zcbVar = es0Var.a;
                if (zcbVar == null) {
                    str = "";
                } else {
                    str = zcbVar.E;
                }
                zmaVar.a(str);
                return;
            default:
                es0Var.a0.b(es0Var.a.E);
                return;
        }
    }
}
