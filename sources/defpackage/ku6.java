package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class ku6 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public ku6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku6.a():void");
    }

    private final void b() {
        xo8 xo8Var = (xo8) this.b;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.c;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        xo8Var.b(false);
    }

    private final void c() {
        boolean z;
        e0a e0aVar = (e0a) this.b;
        TLObject tLObject = (TLObject) this.d;
        lm6 lm6Var = e0aVar.p;
        int i = e0aVar.a;
        if (tLObject instanceof TLRPC.messages_Messages) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int size = messages_messages.messages.size();
            if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                size = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
            }
            kh7.s1(i).k4(messages_messages.users, false);
            kh7.s1(i).d4(messages_messages.chats, false);
            ak7.a0(i).o1(messages_messages.users, messages_messages.chats, true, true);
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            long j = this.c;
            if (size > 0) {
                if (!e0aVar.q(size, j, true)) {
                    if (!messages_messages.messages.isEmpty()) {
                        d0a a = d0a.a(i, messages_messages.messages.get(0));
                        a.e = size;
                        a.i = true;
                        e0aVar.c.add(a);
                        e0aVar.k();
                    }
                } else {
                    e0aVar.k();
                }
            }
            ArrayList arrayList = (ArrayList) lm6Var.f(j);
            lm6Var.l(j);
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((fkc) arrayList.get(i2)).a(Boolean.valueOf(z));
                }
            }
        }
    }

    private final void d() {
        d2b d2bVar = (d2b) this.b;
        ((k11) this.d).c(false);
        d2bVar.q2((int) this.c, d2bVar.getContext(), true);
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
        S.presentFragment(bw1.fa(boost.giveaway_msg_id, this.c));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku6.run():void");
    }

    public ku6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
