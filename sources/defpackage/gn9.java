package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class gn9 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        nj7 nj7Var = (nj7) view;
        nj7Var.a((TLObject) htcVar.H, htcVar.A, true);
        nj7Var.setOnClickListener(htcVar.E);
    }

    @Override
    public final boolean c(htc htcVar, htc htcVar2) {
        if (htcVar.C == htcVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        nj7 nj7Var = new nj7(context);
        nj7Var.setBackground(l8c.L0(false));
        return nj7Var;
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        if (htcVar.C == htcVar2.C) {
            return true;
        }
        return false;
    }
}
