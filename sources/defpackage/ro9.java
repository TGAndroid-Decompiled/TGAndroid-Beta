package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ro9 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        bb7 bb7Var;
        v67 v67Var;
        so9 so9Var = (so9) view;
        wl0 wl0Var = (wl0) iicVar.H;
        so9Var.a = wl0Var;
        so9Var.T = (fr9) iicVar.I;
        so9Var.N = ii6.a0;
        so9Var.c(wl0Var);
        so9Var.G.b();
        TLRPC.Document h = so9Var.h();
        if (so9Var.V != h) {
            so9Var.V = h;
            if (h == null) {
                bb7Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(h.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i = so9Var.n;
                long e = glc.h(i).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = h;
                tL_message.flags |= 768;
                wl0 wl0Var2 = so9Var.a;
                if (wl0Var2 != null && (v67Var = wl0Var2.g) != null && !TextUtils.isEmpty(v67Var.e)) {
                    tL_message.attachPath = so9Var.a.g.e;
                }
                bb7Var = new bb7(i, tL_message, false, true);
            }
            so9Var.U = bb7Var;
        }
        so9Var.g(h);
        so9Var.l();
        if (so9Var.O) {
            so9Var.n(false);
        }
        so9Var.requestLayout();
        so9Var.invalidate();
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        so9 so9Var = new so9(i, aybVar, context);
        so9Var.setBackground(new rp9(eyb.u0(eyb.X5, aybVar)));
        so9Var.a0 = true;
        return so9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
