package defpackage;

import android.content.Context;
import android.view.View;
public final class uwa extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    public static yrc i(c17 c17Var, dxc dxcVar) {
        yrc M = yrc.M(uwa.class);
        M.H = c17Var;
        M.I = dxcVar;
        return M;
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        vwa vwaVar = (vwa) view;
        Object obj = yrcVar.H;
        if (obj instanceof qh7) {
            vwaVar.f((qh7) obj, z);
        } else if (obj instanceof c17) {
            c17 c17Var = (c17) obj;
            vwaVar.setTag(c17Var);
            vwaVar.f(c17Var.e, z);
        }
        Object obj2 = yrcVar.I;
        if (obj2 instanceof dxc) {
            vwaVar.setNeedPlayMessageListener((dxc) obj2);
        }
        vwaVar.e(yrcVar.e, false);
    }

    @Override
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.d == yrcVar2.d && yrcVar.H == yrcVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        vwa vwaVar = new vwa(0, z6cVar, context);
        vwaVar.setCheckForButtonPress(true);
        return vwaVar;
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.d == yrcVar2.d && yrcVar.H == yrcVar2.H) {
            return true;
        }
        return false;
    }
}
