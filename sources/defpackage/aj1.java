package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class aj1 extends wc8 {
    public final bj1 H;

    public aj1(bj1 bj1Var, Context context, int i, long j, ayb aybVar) {
        super(i, j, aybVar, context);
        this.H = bj1Var;
    }

    @Override
    public final void b(int i, boolean z) {
        super.b(i, z);
        bj1 bj1Var = this.H;
        TextView textView = bj1Var.d;
        if (textView != null) {
            textView.setTextColor(bj1Var.b.h.getTextColor());
        }
    }
}
