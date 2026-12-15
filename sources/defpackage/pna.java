package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class pna extends go3 {
    public final qna n;

    public pna(qna qnaVar, Context context, int i, yxb yxbVar) {
        super(i, yxbVar, context, true, true);
        this.n = qnaVar;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        om5 om5Var = (om5) eh9Var.a;
        tna tnaVar = this.n.L;
        TLRPC.User user = null;
        if (tnaVar.Y1 || tnaVar.Z1) {
            int i2 = cyb.Wg;
            int i3 = cyb.Og;
            ezb.X(om5Var.b, i2, null);
            om5Var.I = i3;
            om5Var.w.b(cyb.v5, i3, cyb.w5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) py6.d0(tnaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = lj7.s1(tnaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = lj7.s1(tnaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = lj7.s1(tnaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z2 = false;
        if (j == om5Var.getDialogId()) {
            z = true;
        } else {
            z = false;
        }
        om5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = rlc.k(user, true);
        } else if (chat != null) {
            str = chat.title;
        } else {
            str = "";
        }
        om5Var.a(j, true, str);
        if (tnaVar.L1.h(j) >= 0) {
            z2 = true;
        }
        if (om5Var.x) {
            om5Var.w.a(z2, z);
        }
    }
}
