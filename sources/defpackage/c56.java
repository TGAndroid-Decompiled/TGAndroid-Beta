package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class c56 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;
    public final Object w;
    public final Object x;

    public c56(sw6 sw6Var, c0c c0cVar, lm6 lm6Var, AtomicInteger atomicInteger, Runnable runnable, int i, d0c d0cVar, lm6 lm6Var2, lm6 lm6Var3, boolean z, long j) {
        this.e = sw6Var;
        this.f = c0cVar;
        this.h = lm6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = d0cVar;
        this.w = lm6Var2;
        this.x = lm6Var3;
        this.c = z;
        this.d = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c56.run():void");
    }

    public c56(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, hvb hvbVar, bza bzaVar, c41 c41Var, cza czaVar, dza dzaVar) {
        this.e = context;
        this.b = i;
        this.f = tL_starGiftUnique;
        this.d = j;
        this.h = tL_textWithEntities;
        this.c = z;
        this.n = hvbVar;
        this.r = bzaVar;
        this.s = c41Var;
        this.w = czaVar;
        this.x = dzaVar;
    }

    public c56(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, TLRPC.Chat chat, rl3 rl3Var, TLRPC.User user, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = chat;
        this.w = rl3Var;
        this.x = user;
        this.d = j;
        this.n = str3;
    }
}
