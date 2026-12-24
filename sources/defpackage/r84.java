package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class r84 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    public static htc i(TLRPC.StickerSetCovered stickerSetCovered, i84 i84Var, boolean z) {
        htc M = htc.M(r84.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        M.d = (int) (j2 ^ (j2 >>> 32));
        M.C = j;
        M.H = stickerSetCovered;
        M.I = i84Var;
        M.e = z;
        return M;
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        yx4 yx4Var = (yx4) view;
        Object obj = htcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            yx4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((i84) htcVar.I).e;
            yx4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            yx4Var.c.d(document, null, null, null, false, false);
        }
        yx4Var.a(htcVar.e, false);
    }

    @Override
    public final boolean c(htc htcVar, htc htcVar2) {
        if (htcVar.C == htcVar2.C && htcVar.e == htcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        yx4 yx4Var = new yx4(context, h8cVar);
        yx4Var.setLayoutParams(new hp9(cn.M(64.0f), -1));
        return yx4Var;
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        if (htcVar.C == htcVar2.C) {
            return true;
        }
        return false;
    }
}
