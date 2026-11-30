package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class mj9 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        a77 a77Var;
        v27 v27Var;
        nj9 nj9Var = (nj9) view;
        mk0 mk0Var = (mk0) accVar.H;
        nj9Var.a = mk0Var;
        nj9Var.T = (zl9) accVar.I;
        nj9Var.N = xd6.a0;
        nj9Var.c(mk0Var);
        nj9Var.G.b();
        TLRPC.Document i = nj9Var.i();
        if (nj9Var.V != i) {
            nj9Var.V = i;
            if (i == null) {
                a77Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(i.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i2 = nj9Var.n;
                long e = wec.h(i2).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = i;
                tL_message.flags |= 768;
                mk0 mk0Var2 = nj9Var.a;
                if (mk0Var2 != null && (v27Var = mk0Var2.g) != null && !TextUtils.isEmpty(v27Var.e)) {
                    tL_message.attachPath = nj9Var.a.g.e;
                }
                a77Var = new a77(i2, tL_message, false, true);
            }
            nj9Var.U = a77Var;
        }
        nj9Var.g(i);
        nj9Var.m();
        if (nj9Var.O) {
            nj9Var.n(false);
        }
        nj9Var.requestLayout();
        nj9Var.invalidate();
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        nj9 nj9Var = new nj9(i, trbVar, context);
        nj9Var.setBackground(new kk9(xrb.v0(xrb.d6, trbVar)));
        nj9Var.a0 = true;
        return nj9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
