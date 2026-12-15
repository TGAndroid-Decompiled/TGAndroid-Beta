package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public class go3 extends fg9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final cyb h;

    public go3(int i, cyb cybVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = cybVar;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return sy6.d0(this.d).j1.size();
    }

    @Override
    public void t(hh9 hh9Var, int i) {
        TLRPC.Chat chat;
        String str;
        rm5 rm5Var = (rm5) hh9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) sy6.d0(i2).j1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = oj7.s1(i2).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = oj7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = oj7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        rm5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = wlc.k(user, true);
        } else if (chat != null) {
            if (chat.monoforum) {
                str = ps4.i(i2, chat, false);
            } else {
                str = chat.title;
            }
        } else {
            str = "";
        }
        rm5Var.a(j, true, str);
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        rm5 rm5Var = new rm5(this.h, this.c, this.e);
        if (this.f && !rm5Var.y) {
            rm5Var.y = true;
            uv7.f(rm5Var.h).h(rm5Var, uv7.l3, new bi3(rm5Var, (byte) 19));
        }
        rm5Var.setLayoutParams(new tg9(bm.M(80.0f), bm.M(86.0f)));
        return new hh9(rm5Var);
    }
}
