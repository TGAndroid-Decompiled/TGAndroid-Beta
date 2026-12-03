package defpackage;

import android.view.View;
public final class tr0 implements View.OnClickListener {
    public final byte a;
    public final ds0 b;

    public tr0(ds0 ds0Var, byte b) {
        this.a = b;
        this.b = ds0Var;
    }

    @Override
    public final void onClick(View view) {
        String str;
        byte b = this.a;
        ds0 ds0Var = this.b;
        switch (b) {
            case 0:
                pla plaVar = ds0Var.a0;
                jbb jbbVar = ds0Var.a;
                if (jbbVar == null) {
                    str = "";
                } else {
                    str = jbbVar.E;
                }
                plaVar.a(str);
                return;
            default:
                ds0Var.a0.b(ds0Var.a.E);
                return;
        }
    }
}
