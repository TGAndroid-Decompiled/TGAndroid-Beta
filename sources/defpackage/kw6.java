package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class kw6 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public kw6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw6.a():void");
    }

    private final void b() {
        gr8 gr8Var = (gr8) this.b;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.c;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        gr8Var.b(false);
    }

    private final void c() {
        boolean z;
        n2a n2aVar = (n2a) this.b;
        TLObject tLObject = (TLObject) this.d;
        wo6 wo6Var = n2aVar.p;
        int i = n2aVar.a;
        if (tLObject instanceof TLRPC.messages_Messages) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int size = messages_messages.messages.size();
            if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                size = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
            }
            oj7.s1(i).k4(messages_messages.users, false);
            oj7.s1(i).d4(messages_messages.chats, false);
            cm7.a0(i).q1(messages_messages.users, messages_messages.chats, true, true);
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            long j = this.c;
            if (size > 0) {
                if (!n2aVar.q(size, j, true)) {
                    if (!messages_messages.messages.isEmpty()) {
                        m2a a = m2a.a(i, messages_messages.messages.get(0));
                        a.e = size;
                        a.i = true;
                        n2aVar.c.add(a);
                        n2aVar.k();
                    }
                } else {
                    n2aVar.k();
                }
            }
            ArrayList arrayList = (ArrayList) wo6Var.f(j);
            wo6Var.l(j);
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((cnc) arrayList.get(i2)).a(Boolean.valueOf(z));
                }
            }
        }
    }

    private final void d() {
        v4b v4bVar = (v4b) this.b;
        Runnable runnable = (Runnable) this.d;
        v4bVar.s2((int) this.c, v4bVar.getContext(), true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw6.run():void");
    }

    public kw6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
