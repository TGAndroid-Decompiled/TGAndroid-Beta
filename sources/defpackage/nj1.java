package defpackage;

import android.content.Context;
import android.view.View;
public final class nj1 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        oj1 oj1Var = (oj1) view;
        CharSequence charSequence = yrcVar.m;
        CharSequence charSequence2 = yrcVar.n;
        oj1Var.setText(charSequence);
        oj1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new oj1(context, z6cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
