package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class n18 implements zmc {
    public final Context a;
    public final int b;
    public final long c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final ayb f;
    public final zmc g;
    public final m41 h;
    public final Runnable i;
    public final Runnable j;
    public final j49 k;
    public final m1b l;

    public n18(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ayb aybVar, zmc zmcVar, m41 m41Var, Runnable runnable, Runnable runnable2, j49 j49Var, m1b m1bVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = aybVar;
        this.g = zmcVar;
        this.h = m41Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = j49Var;
        this.l = m1bVar;
    }

    @Override
    public final void a(Object obj) {
        m1b m1bVar = this.l;
        w18.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, m1bVar);
    }
}
