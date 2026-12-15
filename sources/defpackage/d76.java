package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class d76 implements Runnable {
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

    public d76(sy6 sy6Var, b3c b3cVar, wo6 wo6Var, AtomicInteger atomicInteger, Runnable runnable, int i, c3c c3cVar, wo6 wo6Var2, wo6 wo6Var3, boolean z, long j) {
        this.e = sy6Var;
        this.f = b3cVar;
        this.h = wo6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = c3cVar;
        this.w = wo6Var2;
        this.x = wo6Var3;
        this.c = z;
        this.d = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d76.run():void");
    }

    public d76(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, TLRPC.Chat chat, om3 om3Var, TLRPC.User user, long j, String str3) {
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
