package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public class go3 extends cg9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final yxb h;

    public go3(int i, yxb yxbVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = yxbVar;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return py6.d0(this.d).j1.size();
    }

    @Override
    public void t(eh9 eh9Var, int i) {
        TLRPC.Chat chat;
        String str;
        om5 om5Var = (om5) eh9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) py6.d0(i2).j1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = lj7.s1(i2).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = lj7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = lj7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        om5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = rlc.k(user, true);
        } else if (chat != null) {
            if (chat.monoforum) {
                str = os4.i(i2, chat, false);
            } else {
                str = chat.title;
            }
        } else {
            str = "";
        }
        om5Var.a(j, true, str);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        om5 om5Var = new om5(this.h, this.c, this.e);
        if (this.f && !om5Var.y) {
            om5Var.y = true;
            rv7.f(om5Var.h).h(om5Var, rv7.l3, new bi3(om5Var, (byte) 19));
        }
        om5Var.setLayoutParams(new qg9(bm.M(80.0f), bm.M(86.0f)));
        return new eh9(om5Var);
    }
}
