package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class kx6 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public kx6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kx6.a():void");
    }

    private final void b() {
        boolean z;
        h4a h4aVar = (h4a) this.b;
        TLObject tLObject = (TLObject) this.d;
        kp6 kp6Var = h4aVar.p;
        int i = h4aVar.a;
        if (tLObject instanceof TLRPC.messages_Messages) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int size = messages_messages.messages.size();
            if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                size = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
            }
            pk7.u1(i).m4(messages_messages.users, false);
            pk7.u1(i).f4(messages_messages.chats, false);
            en7.a0(i).q1(messages_messages.users, messages_messages.chats, true, true);
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            long j = this.c;
            if (size > 0) {
                if (!h4aVar.q(size, j, true)) {
                    if (!messages_messages.messages.isEmpty()) {
                        g4a a = g4a.a(i, messages_messages.messages.get(0));
                        a.e = size;
                        a.i = true;
                        h4aVar.c.add(a);
                        h4aVar.k();
                    }
                } else {
                    h4aVar.k();
                }
            }
            ArrayList arrayList = (ArrayList) kp6Var.f(j);
            kp6Var.l(j);
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((cqc) arrayList.get(i2)).a(Boolean.valueOf(z));
                }
            }
        }
    }

    private final void c() {
        ((kua) this.b).h1.presentFragment(zv1.ea(((fc7) this.d).i1(), this.c));
    }

    private final void d() {
        o6b o6bVar = (o6b) this.b;
        ((r11) this.d).c(false);
        o6bVar.z2((int) this.c, o6bVar.getContext(), true);
    }

    private final void e() {
        o6b o6bVar = (o6b) this.b;
        Runnable runnable = (Runnable) this.d;
        o6bVar.z2((int) this.c, o6bVar.getContext(), true);
        if (runnable != null) {
            runnable.run();
        }
    }

    private final void f() {
        TL_stories.Boost boost = (TL_stories.Boost) this.d;
        ry0 ry0Var = ((ry0[]) this.b)[0];
        if (ry0Var != null) {
            ry0Var.dismiss();
        }
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        T.presentFragment(zv1.ea(boost.giveaway_msg_id, this.c));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kx6.run():void");
    }

    public kx6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
