package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class vi1 extends ua8 {
    public final wi1 H;

    public vi1(wi1 wi1Var, Context context, int i, long j, nvb nvbVar) {
        super(i, j, nvbVar, context);
        this.H = wi1Var;
    }

    @Override
    public final void b(int i, boolean z) {
        super.b(i, z);
        wi1 wi1Var = this.H;
        TextView textView = wi1Var.d;
        if (textView != null) {
            textView.setTextColor(wi1Var.b.h.getTextColor());
        }
    }
}
