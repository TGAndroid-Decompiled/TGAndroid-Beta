package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class pva extends vq3 {
    public final qva n;

    public pva(qva qvaVar, Context context, int i, f6c f6cVar) {
        super(i, f6cVar, context, true, true);
        this.n = qvaVar;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        jr5 jr5Var = (jr5) co9Var.a;
        tva tvaVar = this.n.O;
        TLRPC.User user = null;
        if (tvaVar.b2 || tvaVar.c2) {
            int i2 = j6c.Wg;
            int i3 = j6c.Og;
            m7c.X(jr5Var.b, i2, null);
            jr5Var.L = i3;
            jr5Var.w.b(j6c.v5, i3, j6c.w5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) l47.d0(tvaVar.a).m1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = ep7.s1(tvaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = ep7.s1(tvaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = ep7.s1(tvaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z2 = false;
        if (j == jr5Var.getDialogId()) {
            z = true;
        } else {
            z = false;
        }
        jr5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = muc.k(user, true);
        } else if (chat != null) {
            str = chat.title;
        } else {
            str = "";
        }
        jr5Var.a(j, true, str);
        if (tvaVar.O1.h(j) >= 0) {
            z2 = true;
        }
        if (jr5Var.x) {
            jr5Var.w.a(z2, z);
        }
    }
}
