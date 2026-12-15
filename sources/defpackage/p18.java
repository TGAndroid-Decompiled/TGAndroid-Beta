package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class p18 implements cnc {
    public final Context a;
    public final int b;
    public final long c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final cyb f;
    public final cnc g;
    public final m41 h;
    public final Runnable i;
    public final Runnable j;
    public final j49 k;
    public final o1b l;

    public p18(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, cyb cybVar, cnc cncVar, m41 m41Var, Runnable runnable, Runnable runnable2, j49 j49Var, o1b o1bVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = cybVar;
        this.g = cncVar;
        this.h = m41Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = j49Var;
        this.l = o1bVar;
    }

    @Override
    public final void a(Object obj) {
        o1b o1bVar = this.l;
        y18.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, o1bVar);
    }
}
