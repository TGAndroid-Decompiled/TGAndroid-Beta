package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ix9 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        fi7 fi7Var;
        ae7 ae7Var;
        jx9 jx9Var = (jx9) view;
        nn0 nn0Var = (nn0) htcVar.H;
        jx9Var.a = nn0Var;
        jx9Var.W = (wz9) htcVar.I;
        jx9Var.Q = xo6.a0;
        jx9Var.c(nn0Var);
        jx9Var.J.b();
        TLRPC.Document j = jx9Var.j();
        if (jx9Var.b0 != j) {
            jx9Var.b0 = j;
            if (j == null) {
                fi7Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(j.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i = jx9Var.n;
                long e = hwc.h(i).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = j;
                tL_message.flags |= 768;
                nn0 nn0Var2 = jx9Var.a;
                if (nn0Var2 != null && (ae7Var = nn0Var2.g) != null && !TextUtils.isEmpty(ae7Var.e)) {
                    tL_message.attachPath = jx9Var.a.g.e;
                }
                fi7Var = new fi7(i, tL_message, false, true);
            }
            jx9Var.a0 = fi7Var;
        }
        jx9Var.h(j);
        jx9Var.l();
        if (jx9Var.R) {
            jx9Var.m(false);
        }
        jx9Var.requestLayout();
        jx9Var.invalidate();
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        jx9 jx9Var = new jx9(i, h8cVar, context);
        jx9Var.setBackground(new iy9(l8c.u0(l8c.X5, h8cVar)));
        jx9Var.d0 = true;
        return jx9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
