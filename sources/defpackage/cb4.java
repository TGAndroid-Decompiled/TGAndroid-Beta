package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class cb4 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        db4 db4Var = (db4) view;
        db4Var.a((TLRPC.StickerSetCovered) rfcVar.H, z, rfcVar.u, false);
        db4Var.f.a(rfcVar.u, false);
        db4Var.setAddOnClickListener(rfcVar.E);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new db4(context, hvbVar);
    }
}
