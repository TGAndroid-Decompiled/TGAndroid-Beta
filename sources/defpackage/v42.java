package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class v42 extends ae6 {
    public final byte E = 0;
    public final ap7 F;

    public v42(yd6 yd6Var, Context context, kqb kqbVar, boolean z) {
        super(kqbVar, context, false, z);
        this.F = yd6Var;
    }

    @Override
    public final void f() {
        byte b = this.E;
        ap7 ap7Var = this.F;
        switch (b) {
            case 0:
                x42 x42Var = (x42) ap7Var;
                v42 v42Var = x42Var.O;
                r7 r7Var = x42Var.x;
                if (r7Var != null) {
                    r7Var.setShowSearchProgress(v42Var.w);
                }
                TextView textView = x42Var.w;
                if (textView != null) {
                    textView.setText(sc6.a0(null, null, 2131747888, v42Var.h));
                }
                super.f();
                return;
            default:
                yd6 yd6Var = (yd6) ap7Var;
                doa doaVar = yd6Var.r;
                if (doaVar != null) {
                    doaVar.setShowSearchProgress(yd6Var.T.w);
                }
                TextView textView2 = yd6Var.n;
                if (textView2 != null) {
                    textView2.setText(sc6.a0(null, null, 2131747888, yd6Var.T.h));
                }
                super.f();
                return;
        }
    }

    public v42(x42 x42Var, Context context, kqb kqbVar, boolean z) {
        super(kqbVar, context, z, false);
        this.F = x42Var;
    }
}
