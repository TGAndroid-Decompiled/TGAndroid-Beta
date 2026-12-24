package defpackage;

import android.content.Context;
import android.view.View;
public final class pm6 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ((qm6) view).set((vm6) htcVar.H);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        qm6 qm6Var = new qm6(i, context, false);
        qm6Var.setLayoutParams(new hp9(-2, -2));
        return qm6Var;
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        if (htcVar.H == htcVar2.H) {
            return true;
        }
        return false;
    }
}
