package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class h72 extends xo6 {
    public final byte H = 0;
    public final r18 I;

    public h72(vo6 vo6Var, Context context, f6c f6cVar, boolean z) {
        super(f6cVar, context, false, z);
        this.I = vo6Var;
    }

    @Override
    public final void f() {
        byte b = this.H;
        r18 r18Var = this.I;
        switch (b) {
            case 0:
                k72 k72Var = (k72) r18Var;
                h72 h72Var = k72Var.l0;
                g3b g3bVar = k72Var.Q;
                if (g3bVar != null) {
                    g3bVar.setShowSearchProgress(h72Var.w);
                }
                TextView textView = k72Var.P;
                if (textView != null) {
                    textView.setText(on6.a0(null, null, 2131747775, h72Var.h));
                }
                super.f();
                return;
            default:
                vo6 vo6Var = (vo6) r18Var;
                g3b g3bVar2 = vo6Var.r;
                if (g3bVar2 != null) {
                    g3bVar2.setShowSearchProgress(vo6Var.W.w);
                }
                TextView textView2 = vo6Var.n;
                if (textView2 != null) {
                    textView2.setText(on6.a0(null, null, 2131747775, vo6Var.W.h));
                }
                super.f();
                return;
        }
    }

    public h72(k72 k72Var, Context context, f6c f6cVar, boolean z) {
        super(f6cVar, context, z, false);
        this.I = k72Var;
    }
}
