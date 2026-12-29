package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class cj1 extends ke8 {
    public final dj1 K;

    public cj1(dj1 dj1Var, Context context, int i, long j, ule uleVar) {
        super(i, j, uleVar, context);
        this.K = dj1Var;
    }

    @Override
    public final void b(int i, boolean z) {
        super.b(i, z);
        dj1 dj1Var = this.K;
        TextView textView = dj1Var.d;
        if (textView != null) {
            textView.setTextColor(dj1Var.b.h.getTextColor());
        }
    }
}
