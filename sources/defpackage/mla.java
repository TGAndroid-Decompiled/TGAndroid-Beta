package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class mla extends rn3 {
    public final nla n;

    public mla(nla nlaVar, Context context, int i, nvb nvbVar) {
        super(i, nvbVar, context, true, true);
        this.n = nlaVar;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        ok5 ok5Var = (ok5) ef9Var.a;
        qla qlaVar = this.n.L;
        TLRPC.User user = null;
        if (qlaVar.Y1 || qlaVar.Z1) {
            int i2 = svb.ch;
            int i3 = svb.Ug;
            qwb.X(ok5Var.b, i2, null);
            ok5Var.I = i3;
            ok5Var.w.b(svb.B5, i3, svb.C5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) yw6.d0(qlaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = qh7.s1(qlaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = qh7.s1(qlaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = qh7.s1(qlaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z2 = false;
        if (j == ok5Var.getDialogId()) {
            z = true;
        } else {
            z = false;
        }
        ok5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = ijc.k(user, true);
        } else if (chat != null) {
            str = chat.title;
        } else {
            str = "";
        }
        ok5Var.a(j, true, str);
        if (qlaVar.L1.h(j) >= 0) {
            z2 = true;
        }
        if (ok5Var.x) {
            ok5Var.w.a(z2, z);
        }
    }
}
