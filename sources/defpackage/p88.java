package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class p88 implements Runnable {
    public final Context a;
    public final int b;
    public final TL_stars.TL_starGiftUnique c;
    public final long d;
    public final TLRPC.TL_textWithEntities e;
    public final boolean f;
    public final z6c h;
    public final cxc n;
    public final b61 r;
    public final Runnable s;
    public final Runnable w;
    public final s69 x;
    public final cab y;

    public p88(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, z6c z6cVar, cxc cxcVar, b61 b61Var, Runnable runnable, Runnable runnable2, s69 s69Var, cab cabVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = tL_textWithEntities;
        this.f = z;
        this.h = z6cVar;
        this.n = cxcVar;
        this.r = b61Var;
        this.s = runnable;
        this.w = runnable2;
        this.x = s69Var;
        this.y = cabVar;
    }

    @Override
    public final void run() {
        b98.d(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y);
    }
}
