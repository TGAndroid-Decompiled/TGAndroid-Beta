package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class o66 implements Runnable {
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

    public o66(dy6 dy6Var, d1c d1cVar, wn6 wn6Var, AtomicInteger atomicInteger, Runnable runnable, int i, e1c e1cVar, wn6 wn6Var2, wn6 wn6Var3, boolean z, long j) {
        this.e = dy6Var;
        this.f = d1cVar;
        this.h = wn6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = e1cVar;
        this.w = wn6Var2;
        this.x = wn6Var3;
        this.c = z;
        this.d = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o66.run():void");
    }

    public o66(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, iwb iwbVar, g0b g0bVar, m41 m41Var, h0b h0bVar, i0b i0bVar) {
        this.e = context;
        this.b = i;
        this.f = tL_starGiftUnique;
        this.d = j;
        this.h = tL_textWithEntities;
        this.c = z;
        this.n = iwbVar;
        this.r = g0bVar;
        this.s = m41Var;
        this.w = h0bVar;
        this.x = i0bVar;
    }

    public o66(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, TLRPC.Chat chat, bm3 bm3Var, TLRPC.User user, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = chat;
        this.w = bm3Var;
        this.x = user;
        this.d = j;
        this.n = str3;
    }
}
