package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class ge7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ge7(dy5 dy5Var, int i, long j, long j2, dy5 dy5Var2, cw1 cw1Var, stb stbVar) {
        this.e = dy5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = dy5Var2;
        this.h = cw1Var;
        this.n = stbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge7.run():void");
    }

    public ge7(ah7 ah7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, bm6 bm6Var, int i, long j2) {
        this.e = ah7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = bm6Var;
        this.b = i;
        this.d = j2;
    }

    public ge7(dda ddaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, u87 u87Var) {
        this.e = ddaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = u87Var;
    }

    public ge7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public ge7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
