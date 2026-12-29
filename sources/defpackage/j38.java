package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class j38 implements Runnable {
    public final Context a;
    public final int b;
    public final TL_stars.TL_starGiftUnique c;
    public final long d;
    public final TLRPC.TL_textWithEntities e;
    public final boolean f;
    public final ule h;
    public final ubf n;
    public final v41 r;
    public final Runnable s;
    public final Runnable w;
    public final um9 x;
    public final m1b y;

    public j38(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ule uleVar, ubf ubfVar, v41 v41Var, Runnable runnable, Runnable runnable2, um9 um9Var, m1b m1bVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = tL_textWithEntities;
        this.f = z;
        this.h = uleVar;
        this.n = ubfVar;
        this.r = v41Var;
        this.s = runnable;
        this.w = runnable2;
        this.x = um9Var;
        this.y = m1bVar;
    }

    @Override
    public final void run() {
        v38.d(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y);
    }
}
