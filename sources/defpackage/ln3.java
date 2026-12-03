package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public class ln3 extends kc9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final rtb h;

    public ln3(int i, rtb rtbVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = rtbVar;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override
    public final int b() {
        return gw6.d0(this.d).j1.size();
    }

    @Override
    public void t(od9 od9Var, int i) {
        TLRPC.Chat chat;
        String str;
        yj5 yj5Var = (yj5) od9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) gw6.d0(i2).j1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = yg7.s1(i2).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = yg7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = yg7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        yj5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = lhc.k(user, true);
        } else if (chat != null) {
            if (chat.monoforum) {
                str = jr4.j(i2, chat, false);
            } else {
                str = chat.title;
            }
        } else {
            str = "";
        }
        yj5Var.a(j, true, str);
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        yj5 yj5Var = new yj5(this.h, this.c, this.e);
        if (this.f && !yj5Var.y) {
            yj5Var.y = true;
            ds7.f(yj5Var.h).h(yj5Var, ds7.j3, new wl3(yj5Var, (byte) 17));
        }
        yj5Var.setLayoutParams(new ad9(ol.M(80.0f), ol.M(86.0f)));
        return new od9(yj5Var);
    }
}
