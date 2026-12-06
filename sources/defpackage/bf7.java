package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class bf7 implements Runnable {
    public final byte a = 4;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public bf7(sy5 sy5Var, int i, long j, long j2, sy5 sy5Var2, gw1 gw1Var, nvb nvbVar) {
        this.e = sy5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = sy5Var2;
        this.h = gw1Var;
        this.n = nvbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf7.run():void");
    }

    public bf7(qh7 qh7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, qm6 qm6Var, int i, long j2) {
        this.e = qh7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = qm6Var;
        this.b = i;
        this.d = j2;
    }

    public bf7(vea veaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, k97 k97Var) {
        this.e = veaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = k97Var;
    }

    public bf7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public bf7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
