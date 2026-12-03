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
                rla rlaVar = es0Var.a0;
                kbb kbbVar = es0Var.a;
                if (kbbVar == null) {
                    str = "";
                } else {
                    str = kbbVar.E;
                }
                rlaVar.a(str);
                return;
            default:
                es0Var.a0.b(es0Var.a.E);
                return;
        }
    }
}
