package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class pk9 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        a87 a87Var;
        u37 u37Var;
        qk9 qk9Var = (qk9) view;
        xk0 xk0Var = (xk0) fdcVar.H;
        qk9Var.a = xk0Var;
        qk9Var.T = (cn9) fdcVar.I;
        qk9Var.N = ve6.a0;
        qk9Var.c(xk0Var);
        qk9Var.G.b();
        TLRPC.Document i = qk9Var.i();
        if (qk9Var.V != i) {
            qk9Var.V = i;
            if (i == null) {
                a87Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(i.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i2 = qk9Var.n;
                long e = bgc.h(i2).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = i;
                tL_message.flags |= 768;
                xk0 xk0Var2 = qk9Var.a;
                if (xk0Var2 != null && (u37Var = xk0Var2.g) != null && !TextUtils.isEmpty(u37Var.e)) {
                    tL_message.attachPath = qk9Var.a.g.e;
                }
                a87Var = new a87(i2, tL_message, false, true);
            }
            qk9Var.U = a87Var;
        }
        qk9Var.g(i);
        qk9Var.m();
        if (qk9Var.O) {
            qk9Var.n(false);
        }
        qk9Var.requestLayout();
        qk9Var.invalidate();
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        qk9 qk9Var = new qk9(i, ysbVar, context);
        qk9Var.setBackground(new nl9(ctb.v0(ctb.d6, ysbVar)));
        qk9Var.a0 = true;
        return qk9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
