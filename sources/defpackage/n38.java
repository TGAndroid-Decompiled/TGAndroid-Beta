package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class n38 implements ubf {
    public final Context a;
    public final int b;
    public final long c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final ule f;
    public final ubf g;
    public final v41 h;
    public final Runnable i;
    public final Runnable j;
    public final um9 k;
    public final m1b l;

    public n38(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ule uleVar, ubf ubfVar, v41 v41Var, Runnable runnable, Runnable runnable2, um9 um9Var, m1b m1bVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = uleVar;
        this.g = ubfVar;
        this.h = v41Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = um9Var;
        this.l = m1bVar;
    }

    @Override
    public final void a(Object obj) {
        m1b m1bVar = this.l;
        v38.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, m1bVar);
    }
}
