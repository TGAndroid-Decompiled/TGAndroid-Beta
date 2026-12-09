package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class i62 extends si6 {
    public final byte E = 0;
    public final zu7 F;

    public i62(qi6 qi6Var, Context context, iwb iwbVar, boolean z) {
        super(iwbVar, context, false, z);
        this.F = qi6Var;
    }

    @Override
    public final void f() {
        byte b = this.E;
        zu7 zu7Var = this.F;
        switch (b) {
            case 0:
                l62 l62Var = (l62) zu7Var;
                i62 i62Var = l62Var.i0;
                eua euaVar = l62Var.N;
                if (euaVar != null) {
                    euaVar.setShowSearchProgress(i62Var.w);
                }
                TextView textView = l62Var.M;
                if (textView != null) {
                    textView.setText(kh6.a0(null, null, 2131747835, i62Var.h));
                }
                super.f();
                return;
            default:
                qi6 qi6Var = (qi6) zu7Var;
                eua euaVar2 = qi6Var.r;
                if (euaVar2 != null) {
                    euaVar2.setShowSearchProgress(qi6Var.T.w);
                }
                TextView textView2 = qi6Var.n;
                if (textView2 != null) {
                    textView2.setText(kh6.a0(null, null, 2131747835, qi6Var.T.h));
                }
                super.f();
                return;
        }
    }

    public i62(l62 l62Var, Context context, iwb iwbVar, boolean z) {
        super(iwbVar, context, z, false);
        this.F = l62Var;
    }
}
