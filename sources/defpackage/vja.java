package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class vja extends mn3 {
    public final wja n;

    public vja(wja wjaVar, Context context, int i, stb stbVar) {
        super(i, stbVar, context, true, true);
        this.n = wjaVar;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        ak5 ak5Var = (ak5) pd9Var.a;
        zja zjaVar = this.n.L;
        TLRPC.User user = null;
        if (zjaVar.Y1 || zjaVar.Z1) {
            int i2 = wtb.eh;
            int i3 = wtb.Wg;
            uub.X(ak5Var.b, i2, null);
            ak5Var.I = i3;
            ak5Var.w.b(wtb.B5, i3, wtb.C5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) iw6.d0(zjaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = ah7.s1(zjaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = ah7.s1(zjaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = ah7.s1(zjaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z2 = false;
        if (j == ak5Var.getDialogId()) {
            z = true;
        } else {
            z = false;
        }
        ak5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = mhc.k(user, true);
        } else if (chat != null) {
            str = chat.title;
        } else {
            str = "";
        }
        ak5Var.a(j, true, str);
        if (zjaVar.L1.h(j) >= 0) {
            z2 = true;
        }
        if (ak5Var.x) {
            ak5Var.w.a(z2, z);
        }
    }
}
