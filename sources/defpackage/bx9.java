package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class bx9 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        vh7 vh7Var;
        sd7 sd7Var;
        cx9 cx9Var = (cx9) view;
        jn0 jn0Var = (jn0) lceVar.H;
        cx9Var.a = jn0Var;
        cx9Var.W = (pz9) lceVar.I;
        cx9Var.Q = qo6.a0;
        cx9Var.c(jn0Var);
        cx9Var.J.b();
        TLRPC.Document j = cx9Var.j();
        if (cx9Var.b0 != j) {
            cx9Var.b0 = j;
            if (j == null) {
                vh7Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(j.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i = cx9Var.n;
                long e = mfe.h(i).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = j;
                tL_message.flags |= 768;
                jn0 jn0Var2 = cx9Var.a;
                if (jn0Var2 != null && (sd7Var = jn0Var2.g) != null && !TextUtils.isEmpty(sd7Var.e)) {
                    tL_message.attachPath = cx9Var.a.g.e;
                }
                vh7Var = new vh7(i, tL_message, false, true);
            }
            cx9Var.a0 = vh7Var;
        }
        cx9Var.h(j);
        cx9Var.l();
        if (cx9Var.R) {
            cx9Var.m(false);
        }
        cx9Var.requestLayout();
        cx9Var.invalidate();
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        cx9 cx9Var = new cx9(i, krdVar, context);
        cx9Var.setBackground(new by9(ord.u0(ord.X5, krdVar)));
        cx9Var.d0 = true;
        return cx9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
