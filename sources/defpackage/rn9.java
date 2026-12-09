package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class rn9 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        pa7 pa7Var;
        i67 i67Var;
        sn9 sn9Var = (sn9) view;
        vl0 vl0Var = (vl0) sgcVar.H;
        sn9Var.a = vl0Var;
        sn9Var.T = (eq9) sgcVar.I;
        sn9Var.N = kh6.a0;
        sn9Var.c(vl0Var);
        sn9Var.G.b();
        TLRPC.Document i = sn9Var.i();
        if (sn9Var.V != i) {
            sn9Var.V = i;
            if (i == null) {
                pa7Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(i.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i2 = sn9Var.n;
                long e = njc.h(i2).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = i;
                tL_message.flags |= 768;
                vl0 vl0Var2 = sn9Var.a;
                if (vl0Var2 != null && (i67Var = vl0Var2.g) != null && !TextUtils.isEmpty(i67Var.e)) {
                    tL_message.attachPath = sn9Var.a.g.e;
                }
                pa7Var = new pa7(i2, tL_message, false, true);
            }
            sn9Var.U = pa7Var;
        }
        sn9Var.g(i);
        sn9Var.l();
        if (sn9Var.O) {
            sn9Var.n(false);
        }
        sn9Var.requestLayout();
        sn9Var.invalidate();
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        sn9 sn9Var = new sn9(i, iwbVar, context);
        sn9Var.setBackground(new po9(nwb.w0(nwb.d6, iwbVar)));
        sn9Var.a0 = true;
        return sn9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
