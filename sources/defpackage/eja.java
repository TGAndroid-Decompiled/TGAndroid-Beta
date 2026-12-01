package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class eja extends tm3 {
    public final fja n;

    public eja(fja fjaVar, Context context, int i, ysb ysbVar) {
        super(i, ysbVar, context, true, true);
        this.n = fjaVar;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        fj5 fj5Var = (fj5) yc9Var.a;
        ija ijaVar = this.n.L;
        TLRPC.User user = null;
        if (ijaVar.Y1 || ijaVar.Z1) {
            int i2 = ctb.eh;
            int i3 = ctb.Wg;
            aub.X(fj5Var.b, i2, null);
            fj5Var.I = i3;
            fj5Var.w.b(ctb.B5, i3, ctb.C5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) ov6.d0(ijaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = fg7.s1(ijaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = fg7.s1(ijaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = fg7.s1(ijaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z2 = false;
        if (j == fj5Var.getDialogId()) {
            z = true;
        } else {
            z = false;
        }
        fj5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = ogc.k(user, true);
        } else if (chat != null) {
            str = chat.title;
        } else {
            str = "";
        }
        fj5Var.a(j, true, str);
        if (ijaVar.L1.h(j) >= 0) {
            z2 = true;
        }
        if (fj5Var.x) {
            fj5Var.w.a(z2, z);
        }
    }
}
