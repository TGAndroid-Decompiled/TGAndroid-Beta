package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class t34 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    public static bec i(TLRPC.StickerSetCovered stickerSetCovered, k34 k34Var, boolean z) {
        bec L = bec.L(t34.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        L.d = (int) (j2 ^ (j2 >>> 32));
        L.C = j;
        L.H = stickerSetCovered;
        L.I = k34Var;
        L.e = z;
        return L;
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        sr4 sr4Var = (sr4) view;
        Object obj = becVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            sr4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((k34) becVar.I).e;
            sr4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            sr4Var.c.d(document, null, null, null, false, false);
        }
        sr4Var.a(becVar.e, false);
    }

    @Override
    public final boolean c(bec becVar, bec becVar2) {
        if (becVar.C == becVar2.C && becVar.e == becVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        sr4 sr4Var = new sr4(context, rtbVar);
        sr4Var.setLayoutParams(new ad9(ol.M(64.0f), -1));
        return sr4Var;
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        if (becVar.C == becVar2.C) {
            return true;
        }
        return false;
    }
}
