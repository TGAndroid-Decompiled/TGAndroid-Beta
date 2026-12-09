package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class hg7 implements Runnable {
    public final byte a = 4;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public hg7(wz5 wz5Var, int i, long j, long j2, wz5 wz5Var2, kw1 kw1Var, iwb iwbVar) {
        this.e = wz5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = wz5Var2;
        this.h = kw1Var;
        this.n = iwbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg7.run():void");
    }

    public hg7(xi7 xi7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, wn6 wn6Var, int i, long j2) {
        this.e = xi7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = wn6Var;
        this.b = i;
        this.d = j2;
    }

    public hg7(qfa qfaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, pa7 pa7Var) {
        this.e = qfaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = pa7Var;
    }

    public hg7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public hg7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
