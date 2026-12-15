package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class no9 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        xa7 xa7Var;
        r67 r67Var;
        oo9 oo9Var = (oo9) view;
        wl0 wl0Var = (wl0) zhcVar.H;
        oo9Var.a = wl0Var;
        oo9Var.T = (br9) zhcVar.I;
        oo9Var.N = fi6.a0;
        oo9Var.c(wl0Var);
        oo9Var.G.b();
        TLRPC.Document h = oo9Var.h();
        if (oo9Var.V != h) {
            oo9Var.V = h;
            if (h == null) {
                xa7Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(h.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i = oo9Var.n;
                long e = wkc.h(i).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = h;
                tL_message.flags |= 768;
                wl0 wl0Var2 = oo9Var.a;
                if (wl0Var2 != null && (r67Var = wl0Var2.g) != null && !TextUtils.isEmpty(r67Var.e)) {
                    tL_message.attachPath = oo9Var.a.g.e;
                }
                xa7Var = new xa7(i, tL_message, false, true);
            }
            oo9Var.U = xa7Var;
        }
        oo9Var.g(h);
        oo9Var.l();
        if (oo9Var.O) {
            oo9Var.n(false);
        }
        oo9Var.requestLayout();
        oo9Var.invalidate();
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        oo9 oo9Var = new oo9(i, rxbVar, context);
        oo9Var.setBackground(new mp9(vxb.u0(vxb.X5, rxbVar)));
        oo9Var.a0 = true;
        return oo9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
