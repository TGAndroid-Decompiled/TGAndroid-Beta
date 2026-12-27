package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class mk1 extends wk8 {
    public final nk1 K;

    public mk1(nk1 nk1Var, Context context, int i, long j, krd krdVar) {
        super(i, j, krdVar, context);
        this.K = nk1Var;
    }

    @Override
    public final void b(int i, boolean z) {
        super.b(i, z);
        nk1 nk1Var = this.K;
        TextView textView = nk1Var.d;
        if (textView != null) {
            textView.setTextColor(nk1Var.b.h.getTextColor());
        }
    }
}
