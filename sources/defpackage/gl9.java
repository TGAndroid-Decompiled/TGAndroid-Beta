package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class gl9 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        u87 u87Var;
        o47 o47Var;
        hl9 hl9Var = (hl9) view;
        kl0 kl0Var = (kl0) cecVar.H;
        hl9Var.a = kl0Var;
        hl9Var.T = (sn9) cecVar.I;
        hl9Var.N = qf6.a0;
        hl9Var.c(kl0Var);
        hl9Var.G.b();
        TLRPC.Document i = hl9Var.i();
        if (hl9Var.V != i) {
            hl9Var.V = i;
            if (i == null) {
                u87Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(i.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i2 = hl9Var.n;
                long e = ygc.h(i2).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = i;
                tL_message.flags |= 768;
                kl0 kl0Var2 = hl9Var.a;
                if (kl0Var2 != null && (o47Var = kl0Var2.g) != null && !TextUtils.isEmpty(o47Var.e)) {
                    tL_message.attachPath = hl9Var.a.g.e;
                }
                u87Var = new u87(i2, tL_message, false, true);
            }
            hl9Var.U = u87Var;
        }
        hl9Var.g(i);
        hl9Var.l();
        if (hl9Var.O) {
            hl9Var.n(false);
        }
        hl9Var.requestLayout();
        hl9Var.invalidate();
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        hl9 hl9Var = new hl9(i, stbVar, context);
        hl9Var.setBackground(new em9(wtb.v0(wtb.d6, stbVar)));
        hl9Var.a0 = true;
        return hl9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
