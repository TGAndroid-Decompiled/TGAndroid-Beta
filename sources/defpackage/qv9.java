package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class qv9 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ug7 ug7Var;
        nc7 nc7Var;
        rv9 rv9Var = (rv9) view;
        mm0 mm0Var = (mm0) zqcVar.H;
        rv9Var.a = mm0Var;
        rv9Var.W = (fy9) zqcVar.I;
        rv9Var.Q = on6.a0;
        rv9Var.c(mm0Var);
        rv9Var.J.b();
        TLRPC.Document h = rv9Var.h();
        if (rv9Var.b0 != h) {
            rv9Var.b0 = h;
            if (h == null) {
                ug7Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(h.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i = rv9Var.n;
                long e = ztc.h(i).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = h;
                tL_message.flags |= 768;
                mm0 mm0Var2 = rv9Var.a;
                if (mm0Var2 != null && (nc7Var = mm0Var2.g) != null && !TextUtils.isEmpty(nc7Var.e)) {
                    tL_message.attachPath = rv9Var.a.g.e;
                }
                ug7Var = new ug7(i, tL_message, false, true);
            }
            rv9Var.a0 = ug7Var;
        }
        rv9Var.g(h);
        rv9Var.l();
        if (rv9Var.R) {
            rv9Var.m(false);
        }
        rv9Var.requestLayout();
        rv9Var.invalidate();
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        rv9 rv9Var = new rv9(i, f6cVar, context);
        rv9Var.setBackground(new qw9(j6c.u0(j6c.X5, f6cVar)));
        rv9Var.d0 = true;
        return rv9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
