package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class pq9 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        fc7 fc7Var;
        a87 a87Var;
        qq9 qq9Var = (qq9) view;
        vl0 vl0Var = (vl0) ykcVar.H;
        qq9Var.a = vl0Var;
        qq9Var.T = (ct9) ykcVar.I;
        qq9Var.N = wi6.a0;
        qq9Var.c(vl0Var);
        qq9Var.G.b();
        TLRPC.Document i = qq9Var.i();
        if (qq9Var.V != i) {
            qq9Var.V = i;
            if (i == null) {
                fc7Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(i.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i2 = qq9Var.n;
                long e = znc.h(i2).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = i;
                tL_message.flags |= 768;
                vl0 vl0Var2 = qq9Var.a;
                if (vl0Var2 != null && (a87Var = vl0Var2.g) != null && !TextUtils.isEmpty(a87Var.e)) {
                    tL_message.attachPath = qq9Var.a.g.e;
                }
                fc7Var = new fc7(i2, tL_message, false, true);
            }
            qq9Var.U = fc7Var;
        }
        qq9Var.g(i);
        qq9Var.l();
        if (qq9Var.O) {
            qq9Var.n(false);
        }
        qq9Var.requestLayout();
        qq9Var.invalidate();
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        qq9 qq9Var = new qq9(i, k0cVar, context);
        qq9Var.setBackground(new pr9(p0c.u0(p0c.X5, k0cVar)));
        qq9Var.a0 = true;
        return qq9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
