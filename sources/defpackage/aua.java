package defpackage;

import android.content.Context;
import android.view.View;
public final class aua extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        Object obj = yrcVar.H;
        if (obj instanceof q89) {
            q89 q89Var = (q89) obj;
            ((cua) view).b(yrcVar.m, q89Var.d, q89Var.e, z);
        } else if (obj instanceof pp7) {
            ((cua) view).a(yrcVar.m, ((pp7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new cua(context);
    }
}
