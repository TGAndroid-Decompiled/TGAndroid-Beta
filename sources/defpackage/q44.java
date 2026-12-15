package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class q44 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    public static gic i(TLRPC.StickerSetCovered stickerSetCovered, h44 h44Var, boolean z) {
        gic M = gic.M(q44.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        M.d = (int) (j2 ^ (j2 >>> 32));
        M.C = j;
        M.H = stickerSetCovered;
        M.I = h44Var;
        M.e = z;
        return M;
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        xs4 xs4Var = (xs4) view;
        Object obj = gicVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            xs4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((h44) gicVar.I).e;
            xs4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            xs4Var.c.d(document, null, null, null, false, false);
        }
        xs4Var.a(gicVar.e, false);
    }

    @Override
    public final boolean c(gic gicVar, gic gicVar2) {
        if (gicVar.C == gicVar2.C && gicVar.e == gicVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        xs4 xs4Var = new xs4(context, yxbVar);
        xs4Var.setLayoutParams(new qg9(bm.M(64.0f), -1));
        return xs4Var;
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        if (gicVar.C == gicVar2.C) {
            return true;
        }
        return false;
    }
}
