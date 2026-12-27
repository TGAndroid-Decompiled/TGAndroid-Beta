package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class l84 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    public static lce i(TLRPC.StickerSetCovered stickerSetCovered, c84 c84Var, boolean z) {
        lce M = lce.M(l84.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        M.d = (int) (j2 ^ (j2 >>> 32));
        M.C = j;
        M.H = stickerSetCovered;
        M.I = c84Var;
        M.e = z;
        return M;
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        sx4 sx4Var = (sx4) view;
        Object obj = lceVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            sx4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((c84) lceVar.I).e;
            sx4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            sx4Var.c.d(document, null, null, null, false, false);
        }
        sx4Var.a(lceVar.e, false);
    }

    @Override
    public final boolean c(lce lceVar, lce lceVar2) {
        if (lceVar.C == lceVar2.C && lceVar.e == lceVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        sx4 sx4Var = new sx4(context, krdVar);
        sx4Var.setLayoutParams(new bp9(an.M(64.0f), -1));
        return sx4Var;
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        if (lceVar.C == lceVar2.C) {
            return true;
        }
        return false;
    }
}
