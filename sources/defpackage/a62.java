package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class a62 extends yg6 {
    public final byte E = 0;
    public final as7 F;

    public a62(wg6 wg6Var, Context context, stb stbVar, boolean z) {
        super(stbVar, context, false, z);
        this.F = wg6Var;
    }

    @Override
    public final void f() {
        byte b = this.E;
        as7 as7Var = this.F;
        switch (b) {
            case 0:
                d62 d62Var = (d62) as7Var;
                a62 a62Var = d62Var.i0;
                ira iraVar = d62Var.N;
                if (iraVar != null) {
                    iraVar.setShowSearchProgress(a62Var.w);
                }
                TextView textView = d62Var.M;
                if (textView != null) {
                    textView.setText(qf6.a0(null, null, 2131747883, a62Var.h));
                }
                super.f();
                return;
            default:
                wg6 wg6Var = (wg6) as7Var;
                ira iraVar2 = wg6Var.r;
                if (iraVar2 != null) {
                    iraVar2.setShowSearchProgress(wg6Var.T.w);
                }
                TextView textView2 = wg6Var.n;
                if (textView2 != null) {
                    textView2.setText(qf6.a0(null, null, 2131747883, wg6Var.T.h));
                }
                super.f();
                return;
        }
    }

    public a62(d62 d62Var, Context context, stb stbVar, boolean z) {
        super(stbVar, context, z, false);
        this.F = d62Var;
    }
}
