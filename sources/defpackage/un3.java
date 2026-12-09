package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public class un3 extends gf9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final iwb h;

    public un3(int i, iwb iwbVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = iwbVar;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override
    public final int b() {
        return dy6.d0(this.d).j1.size();
    }

    @Override
    public void t(ig9 ig9Var, int i) {
        TLRPC.Chat chat;
        String str;
        sl5 sl5Var = (sl5) ig9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) dy6.d0(i2).j1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = xi7.s1(i2).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = xi7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = xi7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        sl5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = bkc.k(user, true);
        } else if (chat != null) {
            if (chat.monoforum) {
                str = bs4.j(i2, chat, false);
            } else {
                str = chat.title;
            }
        } else {
            str = "";
        }
        sl5Var.a(j, true, str);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        sl5 sl5Var = new sl5(this.h, this.c, this.e);
        if (this.f && !sl5Var.y) {
            sl5Var.y = true;
            dv7.f(sl5Var.h).h(sl5Var, dv7.l3, new gm3(sl5Var, (byte) 17));
        }
        sl5Var.setLayoutParams(new uf9(bm.M(80.0f), bm.M(86.0f)));
        return new ig9(sl5Var);
    }
}
