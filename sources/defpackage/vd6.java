package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class vd6 implements Runnable {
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

    public vd6(x57 x57Var, pdc pdcVar, mv6 mv6Var, AtomicInteger atomicInteger, Runnable runnable, int i, qdc qdcVar, mv6 mv6Var2, mv6 mv6Var3, boolean z, long j) {
        this.e = x57Var;
        this.f = pdcVar;
        this.h = mv6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = qdcVar;
        this.w = mv6Var2;
        this.x = mv6Var3;
        this.c = z;
        this.d = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd6.run():void");
    }

    public vd6(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, TLRPC.Chat chat, gq3 gq3Var, TLRPC.User user, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = chat;
        this.w = gq3Var;
        this.x = user;
        this.d = j;
        this.n = str3;
    }
}
