package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class qi1 extends f98 {
    public final ri1 H;

    public qi1(ri1 ri1Var, Context context, int i, long j, stb stbVar) {
        super(i, j, stbVar, context);
        this.H = ri1Var;
    }

    @Override
    public final void b(int i, boolean z) {
        super.b(i, z);
        ri1 ri1Var = this.H;
        TextView textView = ri1Var.d;
        if (textView != null) {
            textView.setTextColor(ri1Var.b.h.getTextColor());
        }
    }
}
