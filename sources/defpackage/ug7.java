package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class ug7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ug7(s06 s06Var, int i, long j, long j2, s06 s06Var2, gw1 gw1Var, yxb yxbVar) {
        this.e = s06Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = s06Var2;
        this.h = gw1Var;
        this.n = yxbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ug7.run():void");
    }

    public ug7(lj7 lj7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, to6 to6Var, int i, long j2) {
        this.e = lj7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = to6Var;
        this.b = i;
        this.d = j2;
    }

    public ug7(qga qgaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, ab7 ab7Var) {
        this.e = qgaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = ab7Var;
    }

    public ug7(shb shbVar, khb khbVar, lhb lhbVar, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = shbVar;
        this.f = khbVar;
        this.h = lhbVar;
        this.c = j;
        this.d = j2;
        this.n = atomicBoolean;
        this.b = i;
    }

    public ug7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public ug7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
