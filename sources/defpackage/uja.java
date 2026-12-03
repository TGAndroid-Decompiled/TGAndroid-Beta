package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class uja extends ln3 {
    public final vja n;

    public uja(vja vjaVar, Context context, int i, rtb rtbVar) {
        super(i, rtbVar, context, true, true);
        this.n = vjaVar;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        yj5 yj5Var = (yj5) od9Var.a;
        yja yjaVar = this.n.L;
        TLRPC.User user = null;
        if (yjaVar.Y1 || yjaVar.Z1) {
            int i2 = wtb.eh;
            int i3 = wtb.Wg;
            uub.X(yj5Var.b, i2, null);
            yj5Var.I = i3;
            yj5Var.w.b(wtb.B5, i3, wtb.C5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) gw6.d0(yjaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = yg7.s1(yjaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = yg7.s1(yjaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = yg7.s1(yjaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z2 = false;
        if (j == yj5Var.getDialogId()) {
            z = true;
        } else {
            z = false;
        }
        yj5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = lhc.k(user, true);
        } else if (chat != null) {
            str = chat.title;
        } else {
            str = "";
        }
        yj5Var.a(j, true, str);
        if (yjaVar.L1.h(j) >= 0) {
            z2 = true;
        }
        if (yj5Var.x) {
            yj5Var.w.a(z2, z);
        }
    }
}
