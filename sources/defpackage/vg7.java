package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class vg7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public vg7(t06 t06Var, int i, long j, long j2, t06 t06Var2, gw1 gw1Var, ayb aybVar) {
        this.e = t06Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = t06Var2;
        this.h = gw1Var;
        this.n = aybVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg7.run():void");
    }

    public vg7(mj7 mj7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, uo6 uo6Var, int i, long j2) {
        this.e = mj7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = uo6Var;
        this.b = i;
        this.d = j2;
    }

    public vg7(rga rgaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, bb7 bb7Var) {
        this.e = rgaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = bb7Var;
    }

    public vg7(vhb vhbVar, nhb nhbVar, ohb ohbVar, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = vhbVar;
        this.f = nhbVar;
        this.h = ohbVar;
        this.c = j;
        this.d = j2;
        this.n = atomicBoolean;
        this.b = i;
    }

    public vg7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public vg7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
