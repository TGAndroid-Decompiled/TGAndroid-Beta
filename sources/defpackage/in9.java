package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class in9 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ca7 ca7Var;
        w57 w57Var;
        jn9 jn9Var = (jn9) view;
        wl0 wl0Var = (wl0) ggcVar.H;
        jn9Var.a = wl0Var;
        jn9Var.T = (xp9) ggcVar.I;
        jn9Var.N = jh6.a0;
        jn9Var.c(wl0Var);
        jn9Var.G.b();
        TLRPC.Document i = jn9Var.i();
        if (jn9Var.V != i) {
            jn9Var.V = i;
            if (i == null) {
                ca7Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(i.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i2 = jn9Var.n;
                long e = djc.h(i2).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = i;
                tL_message.flags |= 768;
                wl0 wl0Var2 = jn9Var.a;
                if (wl0Var2 != null && (w57Var = wl0Var2.g) != null && !TextUtils.isEmpty(w57Var.e)) {
                    tL_message.attachPath = jn9Var.a.g.e;
                }
                ca7Var = new ca7(i2, tL_message, false, true);
            }
            jn9Var.U = ca7Var;
        }
        jn9Var.g(i);
        jn9Var.l();
        if (jn9Var.O) {
            jn9Var.n(false);
        }
        jn9Var.requestLayout();
        jn9Var.invalidate();
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        jn9 jn9Var = new jn9(i, ewbVar, context);
        jn9Var.setBackground(new ho9(jwb.w0(jwb.d6, ewbVar)));
        jn9Var.a0 = true;
        return jn9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
