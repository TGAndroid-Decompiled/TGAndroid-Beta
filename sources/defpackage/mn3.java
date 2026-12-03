package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public class mn3 extends lc9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final stb h;

    public mn3(int i, stb stbVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = stbVar;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override
    public final int b() {
        return iw6.d0(this.d).j1.size();
    }

    @Override
    public void t(pd9 pd9Var, int i) {
        TLRPC.Chat chat;
        String str;
        ak5 ak5Var = (ak5) pd9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) iw6.d0(i2).j1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = ah7.s1(i2).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = ah7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = ah7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        ak5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = mhc.k(user, true);
        } else if (chat != null) {
            if (chat.monoforum) {
                str = lr4.j(i2, chat, false);
            } else {
                str = chat.title;
            }
        } else {
            str = "";
        }
        ak5Var.a(j, true, str);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        ak5 ak5Var = new ak5(this.h, this.c, this.e);
        if (this.f && !ak5Var.y) {
            ak5Var.y = true;
            es7.f(ak5Var.h).h(ak5Var, es7.j3, new xl3(ak5Var, (byte) 17));
        }
        ak5Var.setLayoutParams(new bd9(pl.M(80.0f), pl.M(86.0f)));
        return new pd9(ak5Var);
    }
}
