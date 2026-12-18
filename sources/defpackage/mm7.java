package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class mm7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public mm7(y56 y56Var, int i, long j, long j2, y56 y56Var2, zw1 zw1Var, f6c f6cVar) {
        this.e = y56Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = y56Var2;
        this.h = zw1Var;
        this.n = f6cVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm7.run():void");
    }

    public mm7(ep7 ep7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, cu6 cu6Var, int i, long j2) {
        this.e = ep7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = cu6Var;
        this.b = i;
        this.d = j2;
    }

    public mm7(noa noaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, ug7 ug7Var) {
        this.e = noaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = ug7Var;
    }

    public mm7(ppb ppbVar, hpb hpbVar, ipb ipbVar, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = ppbVar;
        this.f = hpbVar;
        this.h = ipbVar;
        this.c = j;
        this.d = j2;
        this.n = atomicBoolean;
        this.b = i;
    }

    public mm7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public mm7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
