package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class t88 implements cxc {
    public final Context a;
    public final int b;
    public final long c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final z6c f;
    public final cxc g;
    public final b61 h;
    public final Runnable i;
    public final Runnable j;
    public final s69 k;
    public final cab l;

    public t88(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, z6c z6cVar, cxc cxcVar, b61 b61Var, Runnable runnable, Runnable runnable2, s69 s69Var, cab cabVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = z6cVar;
        this.g = cxcVar;
        this.h = b61Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = s69Var;
        this.l = cabVar;
    }

    @Override
    public final void a(Object obj) {
        cab cabVar = this.l;
        b98.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, cabVar);
    }
}
