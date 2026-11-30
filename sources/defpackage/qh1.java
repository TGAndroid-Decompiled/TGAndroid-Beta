package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class qh1 extends l78 {
    public final rh1 H;

    public qh1(rh1 rh1Var, Context context, int i, long j, trb trbVar) {
        super(i, j, trbVar, context);
        this.H = rh1Var;
    }

    @Override
    public final void b(int i, boolean z) {
        super.b(i, z);
        rh1 rh1Var = this.H;
        TextView textView = rh1Var.d;
        if (textView != null) {
            textView.setTextColor(rh1Var.b.h.getTextColor());
        }
    }
}
