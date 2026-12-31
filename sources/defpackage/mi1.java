package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class mi1 extends t98 {
    public final ni1 K;

    public mi1(ni1 ni1Var, Context context, int i, long j, wue wueVar) {
        super(i, j, wueVar, context);
        this.K = ni1Var;
    }

    @Override
    public final void b(int i, boolean z) {
        super.b(i, z);
        ni1 ni1Var = this.K;
        TextView textView = ni1Var.d;
        if (textView != null) {
            textView.setTextColor(ni1Var.b.h.getTextColor());
        }
    }
}
