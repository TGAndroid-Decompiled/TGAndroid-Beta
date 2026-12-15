package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class f62 extends sj6 {
    public final byte E = 0;
    public final qv7 F;

    public f62(qj6 qj6Var, Context context, cyb cybVar, boolean z) {
        super(cybVar, context, false, z);
        this.F = qj6Var;
    }

    @Override
    public final void f() {
        byte b = this.E;
        qv7 qv7Var = this.F;
        switch (b) {
            case 0:
                i62 i62Var = (i62) qv7Var;
                f62 f62Var = i62Var.i0;
                lva lvaVar = i62Var.N;
                if (lvaVar != null) {
                    lvaVar.setShowSearchProgress(f62Var.w);
                }
                TextView textView = i62Var.M;
                if (textView != null) {
                    textView.setText(ki6.a0(null, null, 2131747811, f62Var.h));
                }
                super.f();
                return;
            default:
                qj6 qj6Var = (qj6) qv7Var;
                lva lvaVar2 = qj6Var.r;
                if (lvaVar2 != null) {
                    lvaVar2.setShowSearchProgress(qj6Var.T.w);
                }
                TextView textView2 = qj6Var.n;
                if (textView2 != null) {
                    textView2.setText(ki6.a0(null, null, 2131747811, qj6Var.T.h));
                }
                super.f();
                return;
        }
    }

    public f62(i62 i62Var, Context context, cyb cybVar, boolean z) {
        super(cybVar, context, z, false);
        this.F = i62Var;
    }
}
