package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class uj1 extends oj8 {
    public final vj1 K;

    public uj1(vj1 vj1Var, Context context, int i, long j, f6c f6cVar) {
        super(i, j, f6cVar, context);
        this.K = vj1Var;
    }

    @Override
    public final void b(int i, boolean z) {
        super.b(i, z);
        vj1 vj1Var = this.K;
        TextView textView = vj1Var.d;
        if (textView != null) {
            textView.setTextColor(vj1Var.b.h.getTextColor());
        }
    }
}
