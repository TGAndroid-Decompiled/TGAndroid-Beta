package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class mg9 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        od7 od7Var = (od7) view;
        od7Var.a((TLObject) ykcVar.H, ykcVar.A, true);
        od7Var.setOnClickListener(ykcVar.E);
    }

    @Override
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.C == ykcVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        od7 od7Var = new od7(context);
        od7Var.setBackground(p0c.L0(false));
        return od7Var;
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.C == ykcVar2.C) {
            return true;
        }
        return false;
    }
}
