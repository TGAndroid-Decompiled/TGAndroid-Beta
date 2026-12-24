package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class fxa extends zr3 {
    public final gxa n;

    public fxa(gxa gxaVar, Context context, int i, h8c h8cVar) {
        super(i, h8cVar, context, true, true);
        this.n = gxaVar;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        qs5 qs5Var = (qs5) vp9Var.a;
        jxa jxaVar = this.n.O;
        TLRPC.User user = null;
        if (jxaVar.b2 || jxaVar.c2) {
            int i2 = l8c.Wg;
            int i3 = l8c.Og;
            n9c.X(qs5Var.b, i2, null);
            qs5Var.L = i3;
            qs5Var.w.b(l8c.v5, i3, l8c.w5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) x57.e0(jxaVar.a).m1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = pq7.v1(jxaVar.a).a2(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = pq7.v1(jxaVar.a).N0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = pq7.v1(jxaVar.a).N0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z2 = false;
        if (j == qs5Var.getDialogId()) {
            z = true;
        } else {
            z = false;
        }
        qs5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = uwc.k(user, true);
        } else if (chat != null) {
            str = chat.title;
        } else {
            str = "";
        }
        qs5Var.a(j, true, str);
        if (jxaVar.O1.h(j) >= 0) {
            z2 = true;
        }
        if (qs5Var.x) {
            qs5Var.w.a(z2, z);
        }
    }
}
