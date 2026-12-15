package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class mna extends go3 {
    public final nna n;

    public mna(nna nnaVar, Context context, int i, rxb rxbVar) {
        super(i, rxbVar, context, true, true);
        this.n = nnaVar;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        mm5 mm5Var = (mm5) bh9Var.a;
        qna qnaVar = this.n.L;
        TLRPC.User user = null;
        if (qnaVar.Y1 || qnaVar.Z1) {
            int i2 = vxb.Wg;
            int i3 = vxb.Og;
            xyb.X(mm5Var.b, i2, null);
            mm5Var.I = i3;
            mm5Var.w.b(vxb.v5, i3, vxb.w5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) my6.d0(qnaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = ij7.s1(qnaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = ij7.s1(qnaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = ij7.s1(qnaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z2 = false;
        if (j == mm5Var.getDialogId()) {
            z = true;
        } else {
            z = false;
        }
        mm5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = klc.k(user, true);
        } else if (chat != null) {
            str = chat.title;
        } else {
            str = "";
        }
        mm5Var.a(j, true, str);
        if (qnaVar.L1.h(j) >= 0) {
            z2 = true;
        }
        if (mm5Var.x) {
            mm5Var.w.a(z2, z);
        }
    }
}
