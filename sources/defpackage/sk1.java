package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class sk1 extends bl8 {
    public final tk1 K;

    public sk1(tk1 tk1Var, Context context, int i, long j, h8c h8cVar) {
        super(i, j, h8cVar, context);
        this.K = tk1Var;
    }

    @Override
    public final void b(int i, boolean z) {
        super.b(i, z);
        tk1 tk1Var = this.K;
        TextView textView = tk1Var.d;
        if (textView != null) {
            textView.setTextColor(tk1Var.b.h.getTextColor());
        }
    }
}
