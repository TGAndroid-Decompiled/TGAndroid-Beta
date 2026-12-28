package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class bj1 extends rc8 {
    public final cj1 K;

    public bj1(cj1 cj1Var, Context context, int i, long j, wie wieVar) {
        super(i, j, wieVar, context);
        this.K = cj1Var;
    }

    @Override
    public final void b(int i, boolean z) {
        super.b(i, z);
        cj1 cj1Var = this.K;
        TextView textView = cj1Var.d;
        if (textView != null) {
            textView.setTextColor(cj1Var.b.h.getTextColor());
        }
    }
}
