package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public class vq3 extends an9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final f6c h;

    public vq3(int i, f6c f6cVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = f6cVar;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override
    public final int b() {
        return l47.d0(this.d).m1.size();
    }

    @Override
    public void t(co9 co9Var, int i) {
        TLRPC.Chat chat;
        String str;
        jr5 jr5Var = (jr5) co9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) l47.d0(i2).m1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = ep7.s1(i2).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = ep7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = ep7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        jr5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = muc.k(user, true);
        } else if (chat != null) {
            if (chat.monoforum) {
                str = lw4.i(i2, chat, false);
            } else {
                str = chat.title;
            }
        } else {
            str = "";
        }
        jr5Var.a(j, true, str);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        jr5 jr5Var = new jr5(this.h, this.c, this.e);
        if (this.f && !jr5Var.y) {
            jr5Var.y = true;
            v18.f(jr5Var.h).h(jr5Var, v18.l3, new gp3(jr5Var, (byte) 18));
        }
        jr5Var.setLayoutParams(new on9(cm.M(80.0f), cm.M(86.0f)));
        return new co9(jr5Var);
    }
}
