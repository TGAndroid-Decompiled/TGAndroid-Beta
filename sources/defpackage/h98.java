package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class h98 implements Runnable {
    public final Context a;
    public final int b;
    public final TL_stars.TL_starGiftUnique c;
    public final long d;
    public final TLRPC.TL_textWithEntities e;
    public final boolean f;
    public final krd h;
    public final qhe n;
    public final x51 r;
    public final Runnable s;
    public final Runnable w;
    public final d99 x;
    public final uab y;

    public h98(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, krd krdVar, qhe qheVar, x51 x51Var, Runnable runnable, Runnable runnable2, d99 d99Var, uab uabVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = tL_textWithEntities;
        this.f = z;
        this.h = krdVar;
        this.n = qheVar;
        this.r = x51Var;
        this.s = runnable;
        this.w = runnable2;
        this.x = d99Var;
        this.y = uabVar;
    }

    @Override
    public final void run() {
        u98.d(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y);
    }
}
