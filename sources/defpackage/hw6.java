package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class hw6 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public hw6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw6.a():void");
    }

    private final void b() {
        dr8 dr8Var = (dr8) this.b;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.c;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        dr8Var.b(false);
    }

    private final void c() {
        boolean z;
        k2a k2aVar = (k2a) this.b;
        TLObject tLObject = (TLObject) this.d;
        to6 to6Var = k2aVar.p;
        int i = k2aVar.a;
        if (tLObject instanceof TLRPC.messages_Messages) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int size = messages_messages.messages.size();
            if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                size = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
            }
            lj7.s1(i).k4(messages_messages.users, false);
            lj7.s1(i).d4(messages_messages.chats, false);
            zl7.a0(i).q1(messages_messages.users, messages_messages.chats, true, true);
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            long j = this.c;
            if (size > 0) {
                if (!k2aVar.q(size, j, true)) {
                    if (!messages_messages.messages.isEmpty()) {
                        j2a a = j2a.a(i, messages_messages.messages.get(0));
                        a.e = size;
                        a.i = true;
                        k2aVar.c.add(a);
                        k2aVar.k();
                    }
                } else {
                    k2aVar.k();
                }
            }
            ArrayList arrayList = (ArrayList) to6Var.f(j);
            to6Var.l(j);
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((xmc) arrayList.get(i2)).a(Boolean.valueOf(z));
                }
            }
        }
    }

    private final void d() {
        s4b s4bVar = (s4b) this.b;
        Runnable runnable = (Runnable) this.d;
        s4bVar.s2((int) this.c, s4bVar.getContext(), true);
        if (runnable != null) {
            runnable.run();
        }
    }

    private final void e() {
        TL_stories.Boost boost = (TL_stories.Boost) this.d;
        vy0 vy0Var = ((vy0[]) this.b)[0];
        if (vy0Var != null) {
            vy0Var.dismiss();
        }
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        S.presentFragment(gw1.ca(boost.giveaway_msg_id, this.c));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw6.run():void");
    }

    public hw6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
