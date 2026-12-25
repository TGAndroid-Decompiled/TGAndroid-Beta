package defpackage;

import android.content.Context;
import android.view.View;
public final class pcd extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((qcd) view).a(yrcVar.k, yrcVar.m, yrcVar.n);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new qcd(context, z6cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final boolean g() {
        return true;
    }
}
