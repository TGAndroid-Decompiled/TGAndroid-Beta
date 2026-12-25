package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class rd6 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Serializable n;
    public final Object r;
    public final Object s;
    public final Object w;
    public final Object x;

    public rd6(i57 i57Var, fcc fccVar, jv6 jv6Var, AtomicInteger atomicInteger, Runnable runnable, int i, gcc gccVar, jv6 jv6Var2, jv6 jv6Var3, boolean z, long j) {
        this.e = i57Var;
        this.f = fccVar;
        this.h = jv6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = gccVar;
        this.w = jv6Var2;
        this.x = jv6Var3;
        this.c = z;
        this.d = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd6.run():void");
    }

    public rd6(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, TLRPC.Chat chat, eq3 eq3Var, TLRPC.User user, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = chat;
        this.w = eq3Var;
        this.x = user;
        this.d = j;
        this.n = str3;
    }
}
