package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class mm9 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        e97 e97Var;
        y47 y47Var;
        nm9 nm9Var = (nm9) view;
        kl0 kl0Var = (kl0) rfcVar.H;
        nm9Var.a = kl0Var;
        nm9Var.T = (yo9) rfcVar.I;
        nm9Var.N = ag6.a0;
        nm9Var.c(kl0Var);
        nm9Var.G.b();
        TLRPC.Document h = nm9Var.h();
        if (nm9Var.V != h) {
            nm9Var.V = h;
            if (h == null) {
                e97Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(h.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i = nm9Var.n;
                long e = nic.h(i).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = h;
                tL_message.flags |= 768;
                kl0 kl0Var2 = nm9Var.a;
                if (kl0Var2 != null && (y47Var = kl0Var2.g) != null && !TextUtils.isEmpty(y47Var.e)) {
                    tL_message.attachPath = nm9Var.a.g.e;
                }
                e97Var = new e97(i, tL_message, false, true);
            }
            nm9Var.U = e97Var;
        }
        nm9Var.g(h);
        nm9Var.l();
        if (nm9Var.O) {
            nm9Var.n(false);
        }
        nm9Var.requestLayout();
        nm9Var.invalidate();
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        nm9 nm9Var = new nm9(i, hvbVar, context);
        nm9Var.setBackground(new kn9(lvb.v0(lvb.d6, hvbVar)));
        nm9Var.a0 = true;
        return nm9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
