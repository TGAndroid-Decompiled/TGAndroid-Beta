package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class oi1 extends n68 {
    public final pi1 H;

    public oi1(pi1 pi1Var, Context context, int i, long j, wqb wqbVar) {
        super(i, j, wqbVar, context);
        this.H = pi1Var;
    }

    @Override
    public final void b(int i, boolean z) {
        super.b(i, z);
        pi1 pi1Var = this.H;
        TextView textView = pi1Var.d;
        if (textView != null) {
            textView.setTextColor(pi1Var.b.h.getTextColor());
        }
    }
}
