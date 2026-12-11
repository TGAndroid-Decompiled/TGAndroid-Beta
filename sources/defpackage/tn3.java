package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public class tn3 extends xe9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final ewb h;

    public tn3(int i, ewb ewbVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = ewbVar;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override
    public final int b() {
        return rx6.d0(this.d).j1.size();
    }

    @Override
    public void t(zf9 zf9Var, int i) {
        TLRPC.Chat chat;
        String str;
        rl5 rl5Var = (rl5) zf9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) rx6.d0(i2).j1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = li7.s1(i2).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = li7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = li7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        rl5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = rjc.k(user, true);
        } else if (chat != null) {
            if (chat.monoforum) {
                str = zr4.j(i2, chat, false);
            } else {
                str = chat.title;
            }
        } else {
            str = "";
        }
        rl5Var.a(j, true, str);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        rl5 rl5Var = new rl5(this.h, this.c, this.e);
        if (this.f && !rl5Var.y) {
            rl5Var.y = true;
            ru7.f(rl5Var.h).h(rl5Var, ru7.l3, new fm3(rl5Var, (byte) 17));
        }
        rl5Var.setLayoutParams(new lf9(am.M(80.0f), am.M(86.0f)));
        return new zf9(rl5Var);
    }
}
