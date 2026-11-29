package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class v24 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    public static ebc i(TLRPC.StickerSetCovered stickerSetCovered, m24 m24Var, boolean z) {
        ebc K = ebc.K(v24.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        K.d = (int) (j2 ^ (j2 >>> 32));
        K.C = j;
        K.H = stickerSetCovered;
        K.I = m24Var;
        K.e = z;
        return K;
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        dq4 dq4Var = (dq4) view;
        Object obj = ebcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            dq4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((m24) ebcVar.I).e;
            dq4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            dq4Var.c.d(document, null, null, null, false, false);
        }
        dq4Var.a(ebcVar.e, false);
    }

    @Override
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.C == ebcVar2.C && ebcVar.e == ebcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        dq4 dq4Var = new dq4(context, wqbVar);
        dq4Var.setLayoutParams(new ja9(hm.L(64.0f), -1));
        return dq4Var;
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.C == ebcVar2.C) {
            return true;
        }
        return false;
    }
}
