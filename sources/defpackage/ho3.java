package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public class ho3 extends ai9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final k0c h;

    public ho3(int i, k0c k0cVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = k0cVar;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override
    public final int b() {
        return uz6.e0(this.d).j1.size();
    }

    @Override
    public void t(cj9 cj9Var, int i) {
        TLRPC.Chat chat;
        String str;
        cn5 cn5Var = (cn5) cj9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) uz6.e0(i2).j1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = pk7.u1(i2).Z1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = pk7.u1(i2).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = pk7.u1(i2).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        cn5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = moc.k(user, true);
        } else if (chat != null) {
            if (chat.monoforum) {
                str = ps4.i(i2, chat, false);
            } else {
                str = chat.title;
            }
        } else {
            str = "";
        }
        cn5Var.a(j, true, str);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        cn5 cn5Var = new cn5(this.h, this.c, this.e);
        if (this.f && !cn5Var.y) {
            cn5Var.y = true;
            xw7.f(cn5Var.h).h(cn5Var, xw7.o3, new zh3(cn5Var, (byte) 19));
        }
        cn5Var.setLayoutParams(new oi9(bm.M(80.0f), bm.M(86.0f)));
        return new cj9(cn5Var);
    }
}
