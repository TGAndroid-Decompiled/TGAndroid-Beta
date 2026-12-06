package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class qu6 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public qu6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu6.a():void");
    }

    private final void b() {
        fp8 fp8Var = (fp8) this.b;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.c;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        fp8Var.b(false);
    }

    private final void c() {
        boolean z;
        p0a p0aVar = (p0a) this.b;
        TLObject tLObject = (TLObject) this.d;
        qm6 qm6Var = p0aVar.p;
        int i = p0aVar.a;
        if (tLObject instanceof TLRPC.messages_Messages) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int size = messages_messages.messages.size();
            if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                size = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
            }
            qh7.s1(i).k4(messages_messages.users, false);
            qh7.s1(i).d4(messages_messages.chats, false);
            gk7.a0(i).o1(messages_messages.users, messages_messages.chats, true, true);
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            long j = this.c;
            if (size > 0) {
                if (!p0aVar.q(size, j, true)) {
                    if (!messages_messages.messages.isEmpty()) {
                        o0a a = o0a.a(i, messages_messages.messages.get(0));
                        a.e = size;
                        a.i = true;
                        p0aVar.c.add(a);
                        p0aVar.k();
                    }
                } else {
                    p0aVar.k();
                }
            }
            ArrayList arrayList = (ArrayList) qm6Var.f(j);
            qm6Var.l(j);
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((mkc) arrayList.get(i2)).a(Boolean.valueOf(z));
                }
            }
        }
    }

    private final void d() {
        m2b m2bVar = (m2b) this.b;
        ((p11) this.d).c(false);
        m2bVar.q2((int) this.c, m2bVar.getContext(), true);
    }

    private final void e() {
        TL_stories.Boost boost = (TL_stories.Boost) this.d;
        qy0 qy0Var = ((qy0[]) this.b)[0];
        if (qy0Var != null) {
            qy0Var.dismiss();
        }
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        S.presentFragment(gw1.fa(boost.giveaway_msg_id, this.c));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu6.run():void");
    }

    public qu6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
