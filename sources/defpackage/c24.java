package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class c24 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    public static acc i(TLRPC.StickerSetCovered stickerSetCovered, t14 t14Var, boolean z) {
        acc K = acc.K(c24.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        K.d = (int) (j2 ^ (j2 >>> 32));
        K.C = j;
        K.H = stickerSetCovered;
        K.I = t14Var;
        K.e = z;
        return K;
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        dq4 dq4Var = (dq4) view;
        Object obj = accVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            dq4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((t14) accVar.I).e;
            dq4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            dq4Var.c.d(document, null, null, null, false, false);
        }
        dq4Var.a(accVar.e, false);
    }

    @Override
    public final boolean c(acc accVar, acc accVar2) {
        if (accVar.C == accVar2.C && accVar.e == accVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        dq4 dq4Var = new dq4(context, trbVar);
        dq4Var.setLayoutParams(new gb9(hl.M(64.0f), -1));
        return dq4Var;
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        if (accVar.C == accVar2.C) {
            return true;
        }
        return false;
    }
}
