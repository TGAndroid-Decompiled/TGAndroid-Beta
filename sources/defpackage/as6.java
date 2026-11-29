package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class as6 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public as6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.as6.a():void");
    }

    private final void b() {
        vk8 vk8Var = (vk8) this.b;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.c;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        vk8Var.b(false);
    }

    private final void c() {
        boolean z;
        gw9 gw9Var = (gw9) this.b;
        TLObject tLObject = (TLObject) this.d;
        zj6 zj6Var = gw9Var.p;
        int i = gw9Var.a;
        if (tLObject instanceof TLRPC.messages_Messages) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int size = messages_messages.messages.size();
            if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                size = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
            }
            ye7.t1(i).k4(messages_messages.users, false);
            ye7.t1(i).d4(messages_messages.chats, false);
            nh7.a0(i).n1(messages_messages.users, messages_messages.chats, true, true);
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            long j = this.c;
            if (size > 0) {
                if (!gw9Var.q(size, j, true)) {
                    if (!messages_messages.messages.isEmpty()) {
                        fw9 a = fw9.a(i, messages_messages.messages.get(0));
                        a.e = size;
                        a.i = true;
                        gw9Var.c.add(a);
                        gw9Var.k();
                    }
                } else {
                    gw9Var.k();
                }
            }
            ArrayList arrayList = (ArrayList) zj6Var.f(j);
            zj6Var.l(j);
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((rfc) arrayList.get(i2)).a(Boolean.valueOf(z));
                }
            }
        }
    }

    private final void d() {
        sxa sxaVar = (sxa) this.b;
        ((l11) this.d).c(false);
        sxaVar.w2((int) this.c, sxaVar.getContext(), true);
    }

    private final void e() {
        TL_stories.Boost boost = (TL_stories.Boost) this.d;
        my0 my0Var = ((my0[]) this.b)[0];
        if (my0Var != null) {
            my0Var.dismiss();
        }
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        S.presentFragment(zv1.ga(boost.giveaway_msg_id, this.c));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.as6.run():void");
    }

    public as6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
