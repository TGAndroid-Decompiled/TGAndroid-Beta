package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class jc6 implements Runnable {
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

    public jc6(l47 l47Var, kbc kbcVar, cu6 cu6Var, AtomicInteger atomicInteger, Runnable runnable, int i, lbc lbcVar, cu6 cu6Var2, cu6 cu6Var3, boolean z, long j) {
        this.e = l47Var;
        this.f = kbcVar;
        this.h = cu6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = lbcVar;
        this.w = cu6Var2;
        this.x = cu6Var3;
        this.c = z;
        this.d = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc6.run():void");
    }

    public jc6(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, TLRPC.Chat chat, bp3 bp3Var, TLRPC.User user, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = chat;
        this.w = bp3Var;
        this.x = user;
        this.d = j;
        this.n = str3;
    }
}
