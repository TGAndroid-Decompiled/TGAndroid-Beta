package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class r18 implements Runnable {
    public final Context a;
    public final int b;
    public final TL_stars.TL_starGiftUnique c;
    public final long d;
    public final TLRPC.TL_textWithEntities e;
    public final boolean f;
    public final wie h;
    public final d8f n;
    public final u41 r;
    public final Runnable s;
    public final Runnable w;
    public final qy8 x;
    public final sza y;

    public r18(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, wie wieVar, d8f d8fVar, u41 u41Var, Runnable runnable, Runnable runnable2, qy8 qy8Var, sza szaVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = tL_textWithEntities;
        this.f = z;
        this.h = wieVar;
        this.n = d8fVar;
        this.r = u41Var;
        this.s = runnable;
        this.w = runnable2;
        this.x = qy8Var;
        this.y = szaVar;
    }

    @Override
    public final void run() {
        d28.d(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y);
    }
}
