package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class gm9 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        zi7 zi7Var = (zi7) view;
        zi7Var.a((TLObject) yrcVar.H, yrcVar.A, true);
        zi7Var.setOnClickListener(yrcVar.E);
    }

    @Override
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.C == yrcVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        zi7 zi7Var = new zi7(context);
        zi7Var.setBackground(d7c.L0(false));
        return zi7Var;
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.C == yrcVar2.C) {
            return true;
        }
        return false;
    }
}
