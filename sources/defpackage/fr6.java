package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class fr6 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public fr6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fr6.a():void");
    }

    private final void b() {
        lk8 lk8Var = (lk8) this.b;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.c;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        lk8Var.b(false);
    }

    private final void c() {
        boolean z;
        wv9 wv9Var = (wv9) this.b;
        TLObject tLObject = (TLObject) this.d;
        ej6 ej6Var = wv9Var.p;
        int i = wv9Var.a;
        if (tLObject instanceof TLRPC.messages_Messages) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int size = messages_messages.messages.size();
            if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                size = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
            }
            ce7.s1(i).j4(messages_messages.users, false);
            ce7.s1(i).c4(messages_messages.chats, false);
            rg7.a0(i).n1(messages_messages.users, messages_messages.chats, true, true);
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            long j = this.c;
            if (size > 0) {
                if (!wv9Var.q(size, j, true)) {
                    if (!messages_messages.messages.isEmpty()) {
                        vv9 a = vv9.a(i, messages_messages.messages.get(0));
                        a.e = size;
                        a.i = true;
                        wv9Var.c.add(a);
                        wv9Var.k();
                    }
                } else {
                    wv9Var.k();
                }
            }
            ArrayList arrayList = (ArrayList) ej6Var.f(j);
            ej6Var.l(j);
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((gfc) arrayList.get(i2)).a(Boolean.valueOf(z));
                }
            }
        }
    }

    private final void d() {
        kxa kxaVar = (kxa) this.b;
        ((m01) this.d).c(false);
        kxaVar.w2((int) this.c, kxaVar.getContext(), true);
    }

    private final void e() {
        TL_stories.Boost boost = (TL_stories.Boost) this.d;
        nx0 nx0Var = ((nx0[]) this.b)[0];
        if (nx0Var != null) {
            nx0Var.dismiss();
        }
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        S.presentFragment(cv1.fa(boost.giveaway_msg_id, this.c));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fr6.run():void");
    }

    public fr6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
