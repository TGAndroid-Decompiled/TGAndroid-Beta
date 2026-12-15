package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class r44 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    public static iic i(TLRPC.StickerSetCovered stickerSetCovered, i44 i44Var, boolean z) {
        iic M = iic.M(r44.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        M.d = (int) (j2 ^ (j2 >>> 32));
        M.C = j;
        M.H = stickerSetCovered;
        M.I = i44Var;
        M.e = z;
        return M;
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ys4 ys4Var = (ys4) view;
        Object obj = iicVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            ys4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((i44) iicVar.I).e;
            ys4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            ys4Var.c.d(document, null, null, null, false, false);
        }
        ys4Var.a(iicVar.e, false);
    }

    @Override
    public final boolean c(iic iicVar, iic iicVar2) {
        if (iicVar.C == iicVar2.C && iicVar.e == iicVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        ys4 ys4Var = new ys4(context, aybVar);
        ys4Var.setLayoutParams(new rg9(bm.M(64.0f), -1));
        return ys4Var;
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        if (iicVar.C == iicVar2.C) {
            return true;
        }
        return false;
    }
}
