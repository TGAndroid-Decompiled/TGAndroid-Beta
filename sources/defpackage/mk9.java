package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class mk9 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        z77 z77Var;
        t37 t37Var;
        nk9 nk9Var = (nk9) view;
        xk0 xk0Var = (xk0) cdcVar.H;
        nk9Var.a = xk0Var;
        nk9Var.T = (zm9) cdcVar.I;
        nk9Var.N = ue6.a0;
        nk9Var.c(xk0Var);
        nk9Var.G.b();
        TLRPC.Document i = nk9Var.i();
        if (nk9Var.V != i) {
            nk9Var.V = i;
            if (i == null) {
                z77Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(i.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i2 = nk9Var.n;
                long e = yfc.h(i2).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = i;
                tL_message.flags |= 768;
                xk0 xk0Var2 = nk9Var.a;
                if (xk0Var2 != null && (t37Var = xk0Var2.g) != null && !TextUtils.isEmpty(t37Var.e)) {
                    tL_message.attachPath = nk9Var.a.g.e;
                }
                z77Var = new z77(i2, tL_message, false, true);
            }
            nk9Var.U = z77Var;
        }
        nk9Var.g(i);
        nk9Var.m();
        if (nk9Var.O) {
            nk9Var.n(false);
        }
        nk9Var.requestLayout();
        nk9Var.invalidate();
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        nk9 nk9Var = new nk9(i, vsbVar, context);
        nk9Var.setBackground(new kl9(zsb.v0(zsb.d6, vsbVar)));
        nk9Var.a0 = true;
        return nk9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
