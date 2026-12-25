package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class c82 extends dq6 {
    public final byte H = 1;
    public final r28 I;

    public c82(bq6 bq6Var, Context context, z6c z6cVar, boolean z) {
        super(z6cVar, context, false, z);
        this.I = bq6Var;
    }

    @Override
    public final void f() {
        byte b = this.H;
        r28 r28Var = this.I;
        switch (b) {
            case 0:
                f82 f82Var = (f82) r28Var;
                c82 c82Var = f82Var.l0;
                c4b c4bVar = f82Var.Q;
                if (c4bVar != null) {
                    c4bVar.setShowSearchProgress(c82Var.w);
                }
                TextView textView = f82Var.P;
                if (textView != null) {
                    textView.setText(uo6.a0(null, null, 2131747734, c82Var.h));
                }
                super.f();
                return;
            default:
                bq6 bq6Var = (bq6) r28Var;
                c4b c4bVar2 = bq6Var.r;
                if (c4bVar2 != null) {
                    c4bVar2.setShowSearchProgress(bq6Var.W.w);
                }
                TextView textView2 = bq6Var.n;
                if (textView2 != null) {
                    textView2.setText(uo6.a0(null, null, 2131747734, bq6Var.W.h));
                }
                super.f();
                return;
        }
    }

    public c82(f82 f82Var, Context context, z6c z6cVar, boolean z) {
        super(z6cVar, context, z, false);
        this.I = f82Var;
    }
}
