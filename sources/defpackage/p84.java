package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class p84 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    public static yrc i(TLRPC.StickerSetCovered stickerSetCovered, g84 g84Var, boolean z) {
        yrc M = yrc.M(p84.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        M.d = (int) (j2 ^ (j2 >>> 32));
        M.C = j;
        M.H = stickerSetCovered;
        M.I = g84Var;
        M.e = z;
        return M;
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        wx4 wx4Var = (wx4) view;
        Object obj = yrcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            wx4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((g84) yrcVar.I).e;
            wx4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            wx4Var.c.d(document, null, null, null, false, false);
        }
        wx4Var.a(yrcVar.e, false);
    }

    @Override
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.C == yrcVar2.C && yrcVar.e == yrcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        wx4 wx4Var = new wx4(context, z6cVar);
        wx4Var.setLayoutParams(new ho9(cn.M(64.0f), -1));
        return wx4Var;
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.C == yrcVar2.C) {
            return true;
        }
        return false;
    }
}
