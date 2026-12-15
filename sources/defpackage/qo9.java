package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class qo9 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ab7 ab7Var;
        u67 u67Var;
        ro9 ro9Var = (ro9) view;
        wl0 wl0Var = (wl0) gicVar.H;
        ro9Var.a = wl0Var;
        ro9Var.T = (er9) gicVar.I;
        ro9Var.N = hi6.a0;
        ro9Var.c(wl0Var);
        ro9Var.G.b();
        TLRPC.Document h = ro9Var.h();
        if (ro9Var.V != h) {
            ro9Var.V = h;
            if (h == null) {
                ab7Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(h.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i = ro9Var.n;
                long e = dlc.h(i).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = h;
                tL_message.flags |= 768;
                wl0 wl0Var2 = ro9Var.a;
                if (wl0Var2 != null && (u67Var = wl0Var2.g) != null && !TextUtils.isEmpty(u67Var.e)) {
                    tL_message.attachPath = ro9Var.a.g.e;
                }
                ab7Var = new ab7(i, tL_message, false, true);
            }
            ro9Var.U = ab7Var;
        }
        ro9Var.g(h);
        ro9Var.l();
        if (ro9Var.O) {
            ro9Var.n(false);
        }
        ro9Var.requestLayout();
        ro9Var.invalidate();
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        ro9 ro9Var = new ro9(i, yxbVar, context);
        ro9Var.setBackground(new qp9(cyb.u0(cyb.X5, yxbVar)));
        ro9Var.a0 = true;
        return ro9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
