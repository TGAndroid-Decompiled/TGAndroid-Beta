package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class e82 extends gq6 {
    public final byte H = 1;
    public final f38 I;

    public e82(eq6 eq6Var, Context context, h8c h8cVar, boolean z) {
        super(h8cVar, context, false, z);
        this.I = eq6Var;
    }

    @Override
    public final void f() {
        byte b = this.H;
        f38 f38Var = this.I;
        switch (b) {
            case 0:
                h82 h82Var = (h82) f38Var;
                e82 e82Var = h82Var.l0;
                c5b c5bVar = h82Var.Q;
                if (c5bVar != null) {
                    c5bVar.setShowSearchProgress(e82Var.w);
                }
                TextView textView = h82Var.P;
                if (textView != null) {
                    textView.setText(xo6.a0(null, null, 2131747731, e82Var.h));
                }
                super.f();
                return;
            default:
                eq6 eq6Var = (eq6) f38Var;
                c5b c5bVar2 = eq6Var.r;
                if (c5bVar2 != null) {
                    c5bVar2.setShowSearchProgress(eq6Var.W.w);
                }
                TextView textView2 = eq6Var.n;
                if (textView2 != null) {
                    textView2.setText(xo6.a0(null, null, 2131747731, eq6Var.W.h));
                }
                super.f();
                return;
        }
    }

    public e82(h82 h82Var, Context context, h8c h8cVar, boolean z) {
        super(h8cVar, context, z, false);
        this.I = h82Var;
    }
}
