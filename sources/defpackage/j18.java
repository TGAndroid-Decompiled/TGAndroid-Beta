package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class j18 implements qmc {
    public final Context a;
    public final int b;
    public final long c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final rxb f;
    public final qmc g;
    public final m41 h;
    public final Runnable i;
    public final Runnable j;
    public final f49 k;
    public final i1b l;

    public j18(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, rxb rxbVar, qmc qmcVar, m41 m41Var, Runnable runnable, Runnable runnable2, f49 f49Var, i1b i1bVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = rxbVar;
        this.g = qmcVar;
        this.h = m41Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = f49Var;
        this.l = i1bVar;
    }

    @Override
    public final void a(Object obj) {
        i1b i1bVar = this.l;
        s18.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, i1bVar);
    }
}
