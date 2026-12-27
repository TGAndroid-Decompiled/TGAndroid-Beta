package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public class tr3 extends no9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final krd h;

    public tr3(int i, krd krdVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = krdVar;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override
    public final int b() {
        return q57.e0(this.d).m1.size();
    }

    @Override
    public void t(pp9 pp9Var, int i) {
        TLRPC.Chat chat;
        String str;
        hs5 hs5Var = (hs5) pp9Var.a;
        int i2 = this.d;
        t9c t9cVar = (t9c) q57.e0(i2).m1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = t9cVar.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = kq7.w1(i2).b2(Long.valueOf(t9cVar.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = kq7.w1(i2).O0(Long.valueOf(t9cVar.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = kq7.w1(i2).O0(Long.valueOf(t9cVar.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        hs5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = zfe.k(user, true);
        } else if (chat != null) {
            if (chat.monoforum) {
                str = jx4.i(i2, chat, false);
            } else {
                str = chat.title;
            }
        } else {
            str = "";
        }
        hs5Var.a(j, true, str);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        hs5 hs5Var = new hs5(this.h, this.c, this.e);
        if (this.f && !hs5Var.y) {
            hs5Var.y = true;
            e38.f(hs5Var.h).h(hs5Var, e38.o3, new eq3(hs5Var, (byte) 18));
        }
        hs5Var.setLayoutParams(new bp9(an.M(80.0f), an.M(86.0f)));
        return new pp9(hs5Var);
    }
}
