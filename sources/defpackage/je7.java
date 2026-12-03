package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class je7 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public je7(by5 by5Var, int i, long j, long j2, by5 by5Var2, bw1 bw1Var, rtb rtbVar) {
        this.e = by5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = by5Var2;
        this.h = bw1Var;
        this.n = rtbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.je7.run():void");
    }

    public je7(yg7 yg7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, zl6 zl6Var, int i, long j2) {
        this.e = yg7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = zl6Var;
        this.b = i;
        this.d = j2;
    }

    public je7(cda cdaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, s87 s87Var) {
        this.e = cdaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = s87Var;
    }

    public je7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public je7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
