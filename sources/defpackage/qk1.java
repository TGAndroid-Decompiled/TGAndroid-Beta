package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class qk1 extends ak8 {
    public final rk1 K;

    public qk1(rk1 rk1Var, Context context, int i, long j, z6c z6cVar) {
        super(i, j, z6cVar, context);
        this.K = rk1Var;
    }

    @Override
    public final void b(int i, boolean z) {
        super.b(i, z);
        rk1 rk1Var = this.K;
        TextView textView = rk1Var.d;
        if (textView != null) {
            textView.setTextColor(rk1Var.b.h.getTextColor());
        }
    }
}
