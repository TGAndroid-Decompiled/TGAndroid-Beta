package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class r52 extends ve6 {
    public final byte E = 0;
    public final kp7 F;

    public r52(te6 te6Var, Context context, wqb wqbVar, boolean z) {
        super(wqbVar, context, false, z);
        this.F = te6Var;
    }

    @Override
    public final void f() {
        byte b = this.E;
        kp7 kp7Var = this.F;
        switch (b) {
            case 0:
                t52 t52Var = (t52) kp7Var;
                r52 r52Var = t52Var.O;
                r7 r7Var = t52Var.x;
                if (r7Var != null) {
                    r7Var.setShowSearchProgress(r52Var.w);
                }
                TextView textView = t52Var.w;
                if (textView != null) {
                    textView.setText(nd6.a0(null, null, 2131747864, r52Var.h));
                }
                super.f();
                return;
            default:
                te6 te6Var = (te6) kp7Var;
                moa moaVar = te6Var.r;
                if (moaVar != null) {
                    moaVar.setShowSearchProgress(te6Var.T.w);
                }
                TextView textView2 = te6Var.n;
                if (textView2 != null) {
                    textView2.setText(nd6.a0(null, null, 2131747864, te6Var.T.h));
                }
                super.f();
                return;
        }
    }

    public r52(t52 t52Var, Context context, wqb wqbVar, boolean z) {
        super(wqbVar, context, z, false);
        this.F = t52Var;
    }
}
