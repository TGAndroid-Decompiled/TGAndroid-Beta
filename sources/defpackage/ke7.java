package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class ke7 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ke7(cy5 cy5Var, int i, long j, long j2, cy5 cy5Var2, bw1 bw1Var, stb stbVar) {
        this.e = cy5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = cy5Var2;
        this.h = bw1Var;
        this.n = stbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ke7.run():void");
    }

    public ke7(zg7 zg7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, am6 am6Var, int i, long j2) {
        this.e = zg7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = am6Var;
        this.b = i;
        this.d = j2;
    }

    public ke7(dda ddaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, t87 t87Var) {
        this.e = ddaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = t87Var;
    }

    public ke7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public ke7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
