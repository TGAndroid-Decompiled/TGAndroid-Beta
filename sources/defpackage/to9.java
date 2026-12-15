package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class to9 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        db7 db7Var;
        x67 x67Var;
        uo9 uo9Var = (uo9) view;
        wl0 wl0Var = (wl0) kicVar.H;
        uo9Var.a = wl0Var;
        uo9Var.T = (hr9) kicVar.I;
        uo9Var.N = ki6.a0;
        uo9Var.c(wl0Var);
        uo9Var.G.b();
        TLRPC.Document h = uo9Var.h();
        if (uo9Var.V != h) {
            uo9Var.V = h;
            if (h == null) {
                db7Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(h.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i = uo9Var.n;
                long e = ilc.h(i).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = h;
                tL_message.flags |= 768;
                wl0 wl0Var2 = uo9Var.a;
                if (wl0Var2 != null && (x67Var = wl0Var2.g) != null && !TextUtils.isEmpty(x67Var.e)) {
                    tL_message.attachPath = uo9Var.a.g.e;
                }
                db7Var = new db7(i, tL_message, false, true);
            }
            uo9Var.U = db7Var;
        }
        uo9Var.g(h);
        uo9Var.l();
        if (uo9Var.O) {
            uo9Var.n(false);
        }
        uo9Var.requestLayout();
        uo9Var.invalidate();
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        uo9 uo9Var = new uo9(i, cybVar, context);
        uo9Var.setBackground(new tp9(gyb.u0(gyb.X5, cybVar)));
        uo9Var.a0 = true;
        return uo9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
