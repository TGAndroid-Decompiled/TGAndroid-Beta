package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class pi1 extends e98 {
    public final qi1 H;

    public pi1(qi1 qi1Var, Context context, int i, long j, rtb rtbVar) {
        super(i, j, rtbVar, context);
        this.H = qi1Var;
    }

    @Override
    public final void b(int i, boolean z) {
        super.b(i, z);
        qi1 qi1Var = this.H;
        TextView textView = qi1Var.d;
        if (textView != null) {
            textView.setTextColor(qi1Var.b.h.getTextColor());
        }
    }
}
