package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class rg7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public rg7(q06 q06Var, int i, long j, long j2, q06 q06Var2, gw1 gw1Var, rxb rxbVar) {
        this.e = q06Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = q06Var2;
        this.h = gw1Var;
        this.n = rxbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg7.run():void");
    }

    public rg7(ij7 ij7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, ro6 ro6Var, int i, long j2) {
        this.e = ij7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = ro6Var;
        this.b = i;
        this.d = j2;
    }

    public rg7(nga ngaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, xa7 xa7Var) {
        this.e = ngaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = xa7Var;
    }

    public rg7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public rg7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
