package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class t34 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    public static cec i(TLRPC.StickerSetCovered stickerSetCovered, k34 k34Var, boolean z) {
        cec L = cec.L(t34.class);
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
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        tr4 tr4Var = (tr4) view;
        Object obj = cecVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            tr4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((k34) cecVar.I).e;
            tr4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            tr4Var.c.d(document, null, null, null, false, false);
        }
        tr4Var.a(cecVar.e, false);
    }

    @Override
    public final boolean c(cec cecVar, cec cecVar2) {
        if (cecVar.C == cecVar2.C && cecVar.e == cecVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        tr4 tr4Var = new tr4(context, stbVar);
        tr4Var.setLayoutParams(new bd9(ol.M(64.0f), -1));
        return tr4Var;
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.C == cecVar2.C) {
            return true;
        }
        return false;
    }
}
