package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class k18 implements Runnable {
    public final Context a;
    public final int b;
    public final TL_stars.TL_starGiftUnique c;
    public final long d;
    public final TLRPC.TL_textWithEntities e;
    public final boolean f;
    public final ayb h;
    public final zmc n;
    public final m41 r;
    public final Runnable s;
    public final Runnable w;
    public final j49 x;
    public final m1b y;

    public k18(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ayb aybVar, zmc zmcVar, m41 m41Var, Runnable runnable, Runnable runnable2, j49 j49Var, m1b m1bVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = tL_textWithEntities;
        this.f = z;
        this.h = aybVar;
        this.n = zmcVar;
        this.r = m41Var;
        this.s = runnable;
        this.w = runnable2;
        this.x = j49Var;
        this.y = m1bVar;
    }

    @Override
    public final void run() {
        w18.d(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y);
    }
}
