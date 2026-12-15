package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class m18 implements Runnable {
    public final Context a;
    public final int b;
    public final TL_stars.TL_starGiftUnique c;
    public final long d;
    public final TLRPC.TL_textWithEntities e;
    public final boolean f;
    public final cyb h;
    public final cnc n;
    public final m41 r;
    public final Runnable s;
    public final Runnable w;
    public final j49 x;
    public final o1b y;

    public m18(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, cyb cybVar, cnc cncVar, m41 m41Var, Runnable runnable, Runnable runnable2, j49 j49Var, o1b o1bVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = tL_textWithEntities;
        this.f = z;
        this.h = cybVar;
        this.n = cncVar;
        this.r = m41Var;
        this.s = runnable;
        this.w = runnable2;
        this.x = j49Var;
        this.y = o1bVar;
    }

    @Override
    public final void run() {
        y18.d(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y);
    }
}
