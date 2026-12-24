package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class d38 implements cqc {
    public final Context a;
    public final int b;
    public final long c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final k0c f;
    public final cqc g;
    public final j41 h;
    public final Runnable i;
    public final Runnable j;
    public final j69 k;
    public final f3b l;

    public d38(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, k0c k0cVar, cqc cqcVar, j41 j41Var, Runnable runnable, Runnable runnable2, j69 j69Var, f3b f3bVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = k0cVar;
        this.g = cqcVar;
        this.h = j41Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = j69Var;
        this.l = f3bVar;
    }

    @Override
    public final void a(Object obj) {
        f3b f3bVar = this.l;
        l38.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, f3bVar);
    }
}
