package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class qc7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public qc7(jw5 jw5Var, int i, long j, long j2, jw5 jw5Var2, cv1 cv1Var, trb trbVar) {
        this.e = jw5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = jw5Var2;
        this.h = cv1Var;
        this.n = trbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc7.run():void");
    }

    public qc7(ef7 ef7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, ik6 ik6Var, int i, long j2) {
        this.e = ef7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = ik6Var;
        this.b = i;
        this.d = j2;
    }

    public qc7(kba kbaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, a77 a77Var) {
        this.e = kbaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = a77Var;
    }

    public qc7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public qc7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
