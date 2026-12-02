package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class m52 extends cg6 {
    public final byte E = 1;
    public final kr7 F;

    public m52(ag6 ag6Var, Context context, atb atbVar, boolean z) {
        super(atbVar, context, false, z);
        this.F = ag6Var;
    }

    @Override
    public final void f() {
        byte b = this.E;
        kr7 kr7Var = this.F;
        switch (b) {
            case 0:
                p52 p52Var = (p52) kr7Var;
                m52 m52Var = p52Var.i0;
                sqa sqaVar = p52Var.N;
                if (sqaVar != null) {
                    sqaVar.setShowSearchProgress(m52Var.w);
                }
                TextView textView = p52Var.M;
                if (textView != null) {
                    textView.setText(ue6.a0(null, null, 2131747883, m52Var.h));
                }
                super.f();
                return;
            default:
                ag6 ag6Var = (ag6) kr7Var;
                sqa sqaVar2 = ag6Var.r;
                if (sqaVar2 != null) {
                    sqaVar2.setShowSearchProgress(ag6Var.T.w);
                }
                TextView textView2 = ag6Var.n;
                if (textView2 != null) {
                    textView2.setText(ue6.a0(null, null, 2131747883, ag6Var.T.h));
                }
                super.f();
                return;
        }
    }

    public m52(p52 p52Var, Context context, atb atbVar, boolean z) {
        super(atbVar, context, z, false);
        this.F = p52Var;
    }
}
