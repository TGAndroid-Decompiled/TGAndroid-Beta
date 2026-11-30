package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class fi9 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        y57 y57Var;
        t17 t17Var;
        gi9 gi9Var = (gi9) view;
        mk0 mk0Var = (mk0) tacVar.H;
        gi9Var.a = mk0Var;
        gi9Var.T = (sk9) tacVar.I;
        gi9Var.N = sc6.a0;
        gi9Var.c(mk0Var);
        gi9Var.G.b();
        TLRPC.Document h = gi9Var.h();
        if (gi9Var.V != h) {
            gi9Var.V = h;
            if (h == null) {
                y57Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(h.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i = gi9Var.n;
                long e = pdc.h(i).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = h;
                tL_message.flags |= 768;
                mk0 mk0Var2 = gi9Var.a;
                if (mk0Var2 != null && (t17Var = mk0Var2.g) != null && !TextUtils.isEmpty(t17Var.e)) {
                    tL_message.attachPath = gi9Var.a.g.e;
                }
                y57Var = new y57(i, tL_message, false, true);
            }
            gi9Var.U = y57Var;
        }
        gi9Var.g(h);
        gi9Var.m();
        if (gi9Var.O) {
            gi9Var.n(false);
        }
        gi9Var.requestLayout();
        gi9Var.invalidate();
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        gi9 gi9Var = new gi9(i, kqbVar, context);
        gi9Var.setBackground(new dj9(pqb.v0(pqb.d6, kqbVar)));
        gi9Var.a0 = true;
        return gi9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
