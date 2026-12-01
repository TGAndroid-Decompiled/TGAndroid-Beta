package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public class sm3 extends pb9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final vsb h;

    public sm3(int i, vsb vsbVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = vsbVar;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return true;
    }

    @Override
    public final int b() {
        return nv6.d0(this.d).j1.size();
    }

    @Override
    public void t(vc9 vc9Var, int i) {
        TLRPC.Chat chat;
        String str;
        ej5 ej5Var = (ej5) vc9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) nv6.d0(i2).j1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = fg7.s1(i2).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = fg7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = fg7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        ej5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = lgc.k(user, true);
        } else if (chat != null) {
            if (chat.monoforum) {
                str = qq4.j(i2, chat, false);
            } else {
                str = chat.title;
            }
        } else {
            str = "";
        }
        ej5Var.a(j, true, str);
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        ej5 ej5Var = new ej5(this.h, this.c, this.e);
        if (this.f && !ej5Var.y) {
            ej5Var.y = true;
            kr7.f(ej5Var.h).h(ej5Var, kr7.j3, new dl3(ej5Var, (byte) 17));
        }
        ej5Var.setLayoutParams(new hc9(gl.M(80.0f), gl.M(86.0f)));
        return new vc9(ej5Var);
    }
}
