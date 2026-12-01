package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class rd7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public rd7(ix5 ix5Var, int i, long j, long j2, ix5 ix5Var2, ov1 ov1Var, ysb ysbVar) {
        this.e = ix5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = ix5Var2;
        this.h = ov1Var;
        this.n = ysbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd7.run():void");
    }

    public rd7(fg7 fg7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, gl6 gl6Var, int i, long j2) {
        this.e = fg7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = gl6Var;
        this.b = i;
        this.d = j2;
    }

    public rd7(nca ncaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, a87 a87Var) {
        this.e = ncaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = a87Var;
    }

    public rd7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public rd7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
