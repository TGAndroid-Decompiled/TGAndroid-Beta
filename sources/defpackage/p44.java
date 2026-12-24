package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class p44 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    public static ykc i(TLRPC.StickerSetCovered stickerSetCovered, g44 g44Var, boolean z) {
        ykc M = ykc.M(p44.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        M.d = (int) (j2 ^ (j2 >>> 32));
        M.C = j;
        M.H = stickerSetCovered;
        M.I = g44Var;
        M.e = z;
        return M;
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ys4 ys4Var = (ys4) view;
        Object obj = ykcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            ys4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((g44) ykcVar.I).e;
            ys4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            ys4Var.c.d(document, null, null, null, false, false);
        }
        ys4Var.a(ykcVar.e, false);
    }

    @Override
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.C == ykcVar2.C && ykcVar.e == ykcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        ys4 ys4Var = new ys4(context, k0cVar);
        ys4Var.setLayoutParams(new oi9(bm.M(64.0f), -1));
        return ys4Var;
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.C == ykcVar2.C) {
            return true;
        }
        return false;
    }
}
