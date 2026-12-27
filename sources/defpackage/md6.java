package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class md6 implements Runnable {
    public final byte a = 0;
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

    public md6(q57 q57Var, twd twdVar, fv6 fv6Var, AtomicInteger atomicInteger, Runnable runnable, int i, uwd uwdVar, fv6 fv6Var2, fv6 fv6Var3, boolean z, long j) {
        this.e = q57Var;
        this.f = twdVar;
        this.h = fv6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = uwdVar;
        this.w = fv6Var2;
        this.x = fv6Var3;
        this.c = z;
        this.d = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.md6.run():void");
    }

    public md6(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, TLRPC.Chat chat, zp3 zp3Var, TLRPC.User user, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = chat;
        this.w = zp3Var;
        this.x = user;
        this.d = j;
        this.n = str3;
    }
}
