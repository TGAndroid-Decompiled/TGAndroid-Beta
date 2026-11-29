package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class lc7 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public lc7(bw5 bw5Var, int i, long j, long j2, bw5 bw5Var2, zv1 zv1Var, wqb wqbVar) {
        this.e = bw5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = bw5Var2;
        this.h = zv1Var;
        this.n = wqbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc7.run():void");
    }

    public lc7(ye7 ye7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, zj6 zj6Var, int i, long j2) {
        this.e = ye7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = zj6Var;
        this.b = i;
        this.d = j2;
    }

    public lc7(jaa jaaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, s67 s67Var) {
        this.e = jaaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = s67Var;
    }

    public lc7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public lc7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
