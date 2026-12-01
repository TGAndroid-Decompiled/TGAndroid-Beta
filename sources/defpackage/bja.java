package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class bja extends sm3 {
    public final cja n;

    public bja(cja cjaVar, Context context, int i, vsb vsbVar) {
        super(i, vsbVar, context, true, true);
        this.n = cjaVar;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        ej5 ej5Var = (ej5) vc9Var.a;
        fja fjaVar = this.n.L;
        TLRPC.User user = null;
        if (fjaVar.Y1 || fjaVar.Z1) {
            int i2 = zsb.eh;
            int i3 = zsb.Wg;
            xtb.X(ej5Var.b, i2, null);
            ej5Var.I = i3;
            ej5Var.w.b(zsb.B5, i3, zsb.C5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) nv6.d0(fjaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = fg7.s1(fjaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = fg7.s1(fjaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = fg7.s1(fjaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z2 = false;
        if (j == ej5Var.getDialogId()) {
            z = true;
        } else {
            z = false;
        }
        ej5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = lgc.k(user, true);
        } else if (chat != null) {
            str = chat.title;
        } else {
            str = "";
        }
        ej5Var.a(j, true, str);
        if (fjaVar.L1.h(j) >= 0) {
            z2 = true;
        }
        if (ej5Var.x) {
            ej5Var.w.a(z2, z);
        }
    }
}
