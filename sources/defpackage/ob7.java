package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class ob7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ob7(gv5 gv5Var, int i, long j, long j2, gv5 gv5Var2, cv1 cv1Var, kqb kqbVar) {
        this.e = gv5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = gv5Var2;
        this.h = cv1Var;
        this.n = kqbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob7.run():void");
    }

    public ob7(ce7 ce7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, ej6 ej6Var, int i, long j2) {
        this.e = ce7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = ej6Var;
        this.b = i;
        this.d = j2;
    }

    public ob7(eaa eaaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, y57 y57Var) {
        this.e = eaaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = y57Var;
    }

    public ob7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public ob7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
