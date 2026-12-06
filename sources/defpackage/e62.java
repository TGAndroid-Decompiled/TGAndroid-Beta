package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class e62 extends nh6 {
    public final byte E = 0;
    public final ut7 F;

    public e62(lh6 lh6Var, Context context, nvb nvbVar, boolean z) {
        super(nvbVar, context, false, z);
        this.F = lh6Var;
    }

    @Override
    public final void f() {
        byte b = this.E;
        ut7 ut7Var = this.F;
        switch (b) {
            case 0:
                h62 h62Var = (h62) ut7Var;
                e62 e62Var = h62Var.i0;
                hta htaVar = h62Var.N;
                if (htaVar != null) {
                    htaVar.setShowSearchProgress(e62Var.w);
                }
                TextView textView = h62Var.M;
                if (textView != null) {
                    textView.setText(fg6.a0(null, null, 2131747844, e62Var.h));
                }
                super.f();
                return;
            default:
                lh6 lh6Var = (lh6) ut7Var;
                hta htaVar2 = lh6Var.r;
                if (htaVar2 != null) {
                    htaVar2.setShowSearchProgress(lh6Var.T.w);
                }
                TextView textView2 = lh6Var.n;
                if (textView2 != null) {
                    textView2.setText(fg6.a0(null, null, 2131747844, lh6Var.T.h));
                }
                super.f();
                return;
        }
    }

    public e62(h62 h62Var, Context context, nvb nvbVar, boolean z) {
        super(nvbVar, context, z, false);
        this.F = h62Var;
    }
}
