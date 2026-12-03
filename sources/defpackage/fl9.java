package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class fl9 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        s87 s87Var;
        m47 m47Var;
        gl9 gl9Var = (gl9) view;
        jl0 jl0Var = (jl0) becVar.H;
        gl9Var.a = jl0Var;
        gl9Var.T = (sn9) becVar.I;
        gl9Var.N = of6.a0;
        gl9Var.c(jl0Var);
        gl9Var.G.b();
        TLRPC.Document i = gl9Var.i();
        if (gl9Var.V != i) {
            gl9Var.V = i;
            if (i == null) {
                s87Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(i.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i2 = gl9Var.n;
                long e = xgc.h(i2).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = i;
                tL_message.flags |= 768;
                jl0 jl0Var2 = gl9Var.a;
                if (jl0Var2 != null && (m47Var = jl0Var2.g) != null && !TextUtils.isEmpty(m47Var.e)) {
                    tL_message.attachPath = gl9Var.a.g.e;
                }
                s87Var = new s87(i2, tL_message, false, true);
            }
            gl9Var.U = s87Var;
        }
        gl9Var.g(i);
        gl9Var.l();
        if (gl9Var.O) {
            gl9Var.n(false);
        }
        gl9Var.requestLayout();
        gl9Var.invalidate();
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        gl9 gl9Var = new gl9(i, rtbVar, context);
        gl9Var.setBackground(new dm9(wtb.v0(wtb.d6, rtbVar)));
        gl9Var.a0 = true;
        return gl9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
