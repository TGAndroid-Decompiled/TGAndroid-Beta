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

    public rd7(hx5 hx5Var, int i, long j, long j2, hx5 hx5Var2, ov1 ov1Var, atb atbVar) {
        this.e = hx5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = hx5Var2;
        this.h = ov1Var;
        this.n = atbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd7.run():void");
    }

    public rd7(fg7 fg7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, fl6 fl6Var, int i, long j2) {
        this.e = fg7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = fl6Var;
        this.b = i;
        this.d = j2;
    }

    public rd7(oca ocaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, z77 z77Var) {
        this.e = ocaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = z77Var;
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
