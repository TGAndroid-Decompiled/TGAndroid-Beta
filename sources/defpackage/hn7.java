package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class hn7 implements Runnable {
    public final byte a = 3;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public hn7(y66 y66Var, int i, long j, long j2, y66 y66Var2, rx1 rx1Var, krd krdVar) {
        this.e = y66Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = y66Var2;
        this.h = rx1Var;
        this.n = krdVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hn7.run():void");
    }

    public hn7(kq7 kq7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, fv6 fv6Var, int i, long j2) {
        this.e = kq7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = fv6Var;
        this.b = i;
        this.d = j2;
    }

    public hn7(wpa wpaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, vh7 vh7Var) {
        this.e = wpaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = vh7Var;
    }

    public hn7(jrb jrbVar, crb crbVar, wx2 wx2Var, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = jrbVar;
        this.f = crbVar;
        this.h = wx2Var;
        this.c = j;
        this.d = j2;
        this.n = atomicBoolean;
        this.b = i;
    }

    public hn7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public hn7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
