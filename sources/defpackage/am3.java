package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public class am3 extends qa9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final trb h;

    public am3(int i, trb trbVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = trbVar;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override
    public final int b() {
        return qu6.d0(this.d).j1.size();
    }

    @Override
    public void t(ub9 ub9Var, int i) {
        TLRPC.Chat chat;
        String str;
        hi5 hi5Var = (hi5) ub9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) qu6.d0(i2).j1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = ef7.s1(i2).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = ef7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = ef7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        hi5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = jfc.k(user, true);
        } else if (chat != null) {
            if (chat.monoforum) {
                str = up4.j(i2, chat, false);
            } else {
                str = chat.title;
            }
        } else {
            str = "";
        }
        hi5Var.a(j, true, str);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        hi5 hi5Var = new hi5(this.h, this.c, this.e);
        if (this.f && !hi5Var.y) {
            hi5Var.y = true;
            lq7.f(hi5Var.h).h(hi5Var, lq7.j3, new lk3(hi5Var, (byte) 17));
        }
        hi5Var.setLayoutParams(new gb9(hl.M(80.0f), hl.M(86.0f)));
        return new ub9(hi5Var);
    }
}
