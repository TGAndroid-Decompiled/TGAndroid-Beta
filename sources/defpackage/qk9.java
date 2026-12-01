package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class qk9 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        z77 z77Var;
        t37 t37Var;
        rk9 rk9Var = (rk9) view;
        xk0 xk0Var = (xk0) hdcVar.H;
        rk9Var.a = xk0Var;
        rk9Var.T = (dn9) hdcVar.I;
        rk9Var.N = ue6.a0;
        rk9Var.c(xk0Var);
        rk9Var.G.b();
        TLRPC.Document i = rk9Var.i();
        if (rk9Var.V != i) {
            rk9Var.V = i;
            if (i == null) {
                z77Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(i.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i2 = rk9Var.n;
                long e = dgc.h(i2).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = i;
                tL_message.flags |= 768;
                xk0 xk0Var2 = rk9Var.a;
                if (xk0Var2 != null && (t37Var = xk0Var2.g) != null && !TextUtils.isEmpty(t37Var.e)) {
                    tL_message.attachPath = rk9Var.a.g.e;
                }
                z77Var = new z77(i2, tL_message, false, true);
            }
            rk9Var.U = z77Var;
        }
        rk9Var.g(i);
        rk9Var.m();
        if (rk9Var.O) {
            rk9Var.n(false);
        }
        rk9Var.requestLayout();
        rk9Var.invalidate();
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        rk9 rk9Var = new rk9(i, atbVar, context);
        rk9Var.setBackground(new ol9(etb.v0(etb.d6, atbVar)));
        rk9Var.a0 = true;
        return rk9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
