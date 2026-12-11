package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class a44 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    public static ggc i(TLRPC.StickerSetCovered stickerSetCovered, r34 r34Var, boolean z) {
        ggc L = ggc.L(a44.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        L.d = (int) (j2 ^ (j2 >>> 32));
        L.C = j;
        L.H = stickerSetCovered;
        L.I = r34Var;
        L.e = z;
        return L;
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        is4 is4Var = (is4) view;
        Object obj = ggcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            is4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((r34) ggcVar.I).e;
            is4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            is4Var.c.d(document, null, null, null, false, false);
        }
        is4Var.a(ggcVar.e, false);
    }

    @Override
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.C == ggcVar2.C && ggcVar.e == ggcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        is4 is4Var = new is4(context, ewbVar);
        is4Var.setLayoutParams(new lf9(am.M(64.0f), -1));
        return is4Var;
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.C == ggcVar2.C) {
            return true;
        }
        return false;
    }
}
