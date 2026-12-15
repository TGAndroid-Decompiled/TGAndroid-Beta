package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class sna extends go3 {
    public final tna n;

    public sna(tna tnaVar, Context context, int i, cyb cybVar) {
        super(i, cybVar, context, true, true);
        this.n = tnaVar;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        rm5 rm5Var = (rm5) hh9Var.a;
        wna wnaVar = this.n.L;
        TLRPC.User user = null;
        if (wnaVar.Y1 || wnaVar.Z1) {
            int i2 = gyb.Wg;
            int i3 = gyb.Og;
            izb.X(rm5Var.b, i2, null);
            rm5Var.I = i3;
            rm5Var.w.b(gyb.v5, i3, gyb.w5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) sy6.d0(wnaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = oj7.s1(wnaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = oj7.s1(wnaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = oj7.s1(wnaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z2 = false;
        if (j == rm5Var.getDialogId()) {
            z = true;
        } else {
            z = false;
        }
        rm5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = wlc.k(user, true);
        } else if (chat != null) {
            str = chat.title;
        } else {
            str = "";
        }
        rm5Var.a(j, true, str);
        if (wnaVar.L1.h(j) >= 0) {
            z2 = true;
        }
        if (rm5Var.x) {
            rm5Var.w.a(z2, z);
        }
    }
}
