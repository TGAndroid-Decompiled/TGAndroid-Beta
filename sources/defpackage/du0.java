package defpackage;

import android.content.Context;
import android.view.View;
public final class du0 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        eu0 eu0Var = (eu0) view;
        qoc qocVar = (qoc) yrcVar.H;
        eu0Var.a.setText(qocVar.b);
        eu0Var.b.setText(qocVar.c);
        if (eu0Var.c != z) {
            eu0Var.invalidate();
        }
        eu0Var.c = z;
        eu0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new eu0(context);
    }
}
