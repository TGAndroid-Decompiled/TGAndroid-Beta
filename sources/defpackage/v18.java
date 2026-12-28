package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class v18 implements d8f {
    public final Context a;
    public final int b;
    public final long c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final wie f;
    public final d8f g;
    public final u41 h;
    public final Runnable i;
    public final Runnable j;
    public final qy8 k;
    public final sza l;

    public v18(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, wie wieVar, d8f d8fVar, u41 u41Var, Runnable runnable, Runnable runnable2, qy8 qy8Var, sza szaVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = wieVar;
        this.g = d8fVar;
        this.h = u41Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = qy8Var;
        this.l = szaVar;
    }

    @Override
    public final void a(Object obj) {
        sza szaVar = this.l;
        d28.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, szaVar);
    }
}
