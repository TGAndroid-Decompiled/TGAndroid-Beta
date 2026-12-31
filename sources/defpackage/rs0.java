package defpackage;

import android.content.Context;
import android.view.View;
public final class rs0 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ss0 ss0Var = (ss0) view;
        xbf xbfVar = (xbf) affVar.H;
        ss0Var.a.setText(xbfVar.b);
        ss0Var.b.setText(xbfVar.c);
        if (ss0Var.c != z) {
            ss0Var.invalidate();
        }
        ss0Var.c = z;
        ss0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new ss0(context);
    }
}
