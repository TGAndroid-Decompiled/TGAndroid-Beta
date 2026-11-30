package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class v42 extends ff6 {
    public final byte E = 1;
    public final hq7 F;

    public v42(df6 df6Var, Context context, trb trbVar, boolean z) {
        super(trbVar, context, false, z);
        this.F = df6Var;
    }

    @Override
    public final void f() {
        byte b = this.E;
        hq7 hq7Var = this.F;
        switch (b) {
            case 0:
                x42 x42Var = (x42) hq7Var;
                v42 v42Var = x42Var.O;
                r7 r7Var = x42Var.x;
                if (r7Var != null) {
                    r7Var.setShowSearchProgress(v42Var.w);
                }
                TextView textView = x42Var.w;
                if (textView != null) {
                    textView.setText(xd6.a0(null, null, 2131747888, v42Var.h));
                }
                super.f();
                return;
            default:
                df6 df6Var = (df6) hq7Var;
                kpa kpaVar = df6Var.r;
                if (kpaVar != null) {
                    kpaVar.setShowSearchProgress(df6Var.T.w);
                }
                TextView textView2 = df6Var.n;
                if (textView2 != null) {
                    textView2.setText(xd6.a0(null, null, 2131747888, df6Var.T.h));
                }
                super.f();
                return;
        }
    }

    public v42(x42 x42Var, Context context, trb trbVar, boolean z) {
        super(trbVar, context, z, false);
        this.F = x42Var;
    }
}
