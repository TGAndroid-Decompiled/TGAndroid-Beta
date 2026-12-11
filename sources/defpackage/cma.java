package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class cma extends tn3 {
    public final dma n;

    public cma(dma dmaVar, Context context, int i, ewb ewbVar) {
        super(i, ewbVar, context, true, true);
        this.n = dmaVar;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        rl5 rl5Var = (rl5) zf9Var.a;
        gma gmaVar = this.n.L;
        TLRPC.User user = null;
        if (gmaVar.Y1 || gmaVar.Z1) {
            int i2 = jwb.ch;
            int i3 = jwb.Ug;
            hxb.X(rl5Var.b, i2, null);
            rl5Var.I = i3;
            rl5Var.w.b(jwb.B5, i3, jwb.C5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) rx6.d0(gmaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = li7.s1(gmaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = li7.s1(gmaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = li7.s1(gmaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z2 = false;
        if (j == rl5Var.getDialogId()) {
            z = true;
        } else {
            z = false;
        }
        rl5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = rjc.k(user, true);
        } else if (chat != null) {
            str = chat.title;
        } else {
            str = "";
        }
        rl5Var.a(j, true, str);
        if (gmaVar.L1.h(j) >= 0) {
            z2 = true;
        }
        if (rl5Var.x) {
            rl5Var.w.a(z2, z);
        }
    }
}
