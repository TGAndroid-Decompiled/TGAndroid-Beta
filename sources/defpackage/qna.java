package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class qna extends go3 {
    public final rna n;

    public qna(rna rnaVar, Context context, int i, ayb aybVar) {
        super(i, aybVar, context, true, true);
        this.n = rnaVar;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        pm5 pm5Var = (pm5) fh9Var.a;
        una unaVar = this.n.L;
        TLRPC.User user = null;
        if (unaVar.Y1 || unaVar.Z1) {
            int i2 = eyb.Wg;
            int i3 = eyb.Og;
            gzb.X(pm5Var.b, i2, null);
            pm5Var.I = i3;
            pm5Var.w.b(eyb.v5, i3, eyb.w5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) qy6.d0(unaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = mj7.s1(unaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = mj7.s1(unaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = mj7.s1(unaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z2 = false;
        if (j == pm5Var.getDialogId()) {
            z = true;
        } else {
            z = false;
        }
        pm5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = tlc.k(user, true);
        } else if (chat != null) {
            str = chat.title;
        } else {
            str = "";
        }
        pm5Var.a(j, true, str);
        if (unaVar.L1.h(j) >= 0) {
            z2 = true;
        }
        if (pm5Var.x) {
            pm5Var.w.a(z2, z);
        }
    }
}
