package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class se7 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public se7(ny5 ny5Var, int i, long j, long j2, ny5 ny5Var2, bw1 bw1Var, hvb hvbVar) {
        this.e = ny5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = ny5Var2;
        this.h = bw1Var;
        this.n = hvbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.se7.run():void");
    }

    public se7(kh7 kh7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, lm6 lm6Var, int i, long j2) {
        this.e = kh7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = lm6Var;
        this.b = i;
        this.d = j2;
    }

    public se7(kea keaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, e97 e97Var) {
        this.e = keaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = e97Var;
    }

    public se7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public se7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
