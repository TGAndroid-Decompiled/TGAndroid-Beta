package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class cb4 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        db4 db4Var = (db4) view;
        db4Var.a((TLRPC.StickerSetCovered) becVar.H, z, becVar.u, false);
        db4Var.f.a(becVar.u, false);
        db4Var.setAddOnClickListener(becVar.E);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new db4(context, rtbVar);
    }
}
