package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class iw9 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        qh7 qh7Var;
        ld7 ld7Var;
        jw9 jw9Var = (jw9) view;
        mn0 mn0Var = (mn0) yrcVar.H;
        jw9Var.a = mn0Var;
        jw9Var.W = (vy9) yrcVar.I;
        jw9Var.Q = uo6.a0;
        jw9Var.c(mn0Var);
        jw9Var.J.b();
        TLRPC.Document j = jw9Var.j();
        if (jw9Var.b0 != j) {
            jw9Var.b0 = j;
            if (j == null) {
                qh7Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(j.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i = jw9Var.n;
                long e = yuc.h(i).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = j;
                tL_message.flags |= 768;
                mn0 mn0Var2 = jw9Var.a;
                if (mn0Var2 != null && (ld7Var = mn0Var2.g) != null && !TextUtils.isEmpty(ld7Var.e)) {
                    tL_message.attachPath = jw9Var.a.g.e;
                }
                qh7Var = new qh7(i, tL_message, false, true);
            }
            jw9Var.a0 = qh7Var;
        }
        jw9Var.h(j);
        jw9Var.l();
        if (jw9Var.R) {
            jw9Var.m(false);
        }
        jw9Var.requestLayout();
        jw9Var.invalidate();
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        jw9 jw9Var = new jw9(i, z6cVar, context);
        jw9Var.setBackground(new hx9(d7c.u0(d7c.X5, z6cVar)));
        jw9Var.d0 = true;
        return jw9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
