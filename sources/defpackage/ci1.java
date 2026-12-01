package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class ci1 extends l88 {
    public final di1 H;

    public ci1(di1 di1Var, Context context, int i, long j, vsb vsbVar) {
        super(i, j, vsbVar, context);
        this.H = di1Var;
    }

    @Override
    public final void b(int i, boolean z) {
        super.b(i, z);
        di1 di1Var = this.H;
        TextView textView = di1Var.d;
        if (textView != null) {
            textView.setTextColor(di1Var.b.h.getTextColor());
        }
    }
}
