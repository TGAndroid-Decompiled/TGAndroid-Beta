package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class g18 implements Runnable {
    public final Context a;
    public final int b;
    public final TL_stars.TL_starGiftUnique c;
    public final long d;
    public final TLRPC.TL_textWithEntities e;
    public final boolean f;
    public final rxb h;
    public final qmc n;
    public final m41 r;
    public final Runnable s;
    public final Runnable w;
    public final f49 x;
    public final i1b y;

    public g18(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, rxb rxbVar, qmc qmcVar, m41 m41Var, Runnable runnable, Runnable runnable2, f49 f49Var, i1b i1bVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = tL_textWithEntities;
        this.f = z;
        this.h = rxbVar;
        this.n = qmcVar;
        this.r = m41Var;
        this.s = runnable;
        this.w = runnable2;
        this.x = f49Var;
        this.y = i1bVar;
    }

    @Override
    public final void run() {
        s18.d(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y);
    }
}
