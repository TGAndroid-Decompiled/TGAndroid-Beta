package defpackage;

import android.content.Context;
import android.view.View;
public final class fq2 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        gq2 gq2Var = new gq2(context, z6cVar, (byte) 0);
        gq2Var.setIsSingleCell(true);
        gq2Var.setViewType(35);
        return gq2Var;
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.d == yrcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
