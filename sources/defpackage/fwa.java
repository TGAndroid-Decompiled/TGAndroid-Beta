package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class fwa extends xr3 {
    public final gwa n;

    public fwa(gwa gwaVar, Context context, int i, z6c z6cVar) {
        super(i, z6cVar, context, true, true);
        this.n = gwaVar;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        ms5 ms5Var = (ms5) vo9Var.a;
        jwa jwaVar = this.n.O;
        TLRPC.User user = null;
        if (jwaVar.b2 || jwaVar.c2) {
            int i2 = d7c.Wg;
            int i3 = d7c.Og;
            f8c.X(ms5Var.b, i2, null);
            ms5Var.L = i3;
            ms5Var.w.b(d7c.v5, i3, d7c.w5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) i57.e0(jwaVar.a).m1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = cq7.w1(jwaVar.a).b2(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = cq7.w1(jwaVar.a).O0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = cq7.w1(jwaVar.a).O0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z2 = false;
        if (j == ms5Var.getDialogId()) {
            z = true;
        } else {
            z = false;
        }
        ms5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = lvc.k(user, true);
        } else if (chat != null) {
            str = chat.title;
        } else {
            str = "";
        }
        ms5Var.a(j, true, str);
        if (jwaVar.O1.h(j) >= 0) {
            z2 = true;
        }
        if (ms5Var.x) {
            ms5Var.w.a(z2, z);
        }
    }
}
