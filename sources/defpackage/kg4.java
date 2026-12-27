package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class kg4 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        lg4 lg4Var = (lg4) view;
        lg4Var.a((TLRPC.StickerSetCovered) lceVar.H, z, lceVar.u, false);
        lg4Var.f.a(lceVar.u, false);
        lg4Var.setAddOnClickListener(lceVar.E);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new lg4(context, krdVar);
    }
}
