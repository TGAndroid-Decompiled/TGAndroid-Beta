package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class au6 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public au6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au6.a():void");
    }

    private final void b() {
        pn8 pn8Var = (pn8) this.b;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.c;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        pn8Var.b(false);
    }

    private final void c() {
        boolean z;
        xy9 xy9Var = (xy9) this.b;
        TLObject tLObject = (TLObject) this.d;
        bm6 bm6Var = xy9Var.p;
        int i = xy9Var.a;
        if (tLObject instanceof TLRPC.messages_Messages) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int size = messages_messages.messages.size();
            if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                size = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
            }
            ah7.s1(i).k4(messages_messages.users, false);
            ah7.s1(i).d4(messages_messages.chats, false);
            pj7.a0(i).o1(messages_messages.users, messages_messages.chats, true, true);
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            long j = this.c;
            if (size > 0) {
                if (!xy9Var.q(size, j, true)) {
                    if (!messages_messages.messages.isEmpty()) {
                        wy9 a = wy9.a(i, messages_messages.messages.get(0));
                        a.e = size;
                        a.i = true;
                        xy9Var.c.add(a);
                        xy9Var.k();
                    }
                } else {
                    xy9Var.k();
                }
            }
            ArrayList arrayList = (ArrayList) bm6Var.f(j);
            bm6Var.l(j);
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((qic) arrayList.get(i2)).a(Boolean.valueOf(z));
                }
            }
        }
    }

    private final void d() {
        q0b q0bVar = (q0b) this.b;
        ((k11) this.d).c(false);
        q0bVar.q2((int) this.c, q0bVar.getContext(), true);
    }

    private final void e() {
        TL_stories.Boost boost = (TL_stories.Boost) this.d;
        ly0 ly0Var = ((ly0[]) this.b)[0];
        if (ly0Var != null) {
            ly0Var.dismiss();
        }
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        S.presentFragment(cw1.fa(boost.giveaway_msg_id, this.c));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au6.run():void");
    }

    public au6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
