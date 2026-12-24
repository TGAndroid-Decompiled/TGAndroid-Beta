package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class t76 implements Runnable {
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

    public t76(uz6 uz6Var, r5c r5cVar, kp6 kp6Var, AtomicInteger atomicInteger, Runnable runnable, int i, s5c s5cVar, kp6 kp6Var2, kp6 kp6Var3, boolean z, long j) {
        this.e = uz6Var;
        this.f = r5cVar;
        this.h = kp6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = s5cVar;
        this.w = kp6Var2;
        this.x = kp6Var3;
        this.c = z;
        this.d = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t76.run():void");
    }

    public t76(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, TLRPC.Chat chat, om3 om3Var, TLRPC.User user, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = chat;
        this.w = om3Var;
        this.x = user;
        this.d = j;
        this.n = str3;
    }
}
