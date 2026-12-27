package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class l98 implements qhe {
    public final Context a;
    public final int b;
    public final long c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final krd f;
    public final qhe g;
    public final x51 h;
    public final Runnable i;
    public final Runnable j;
    public final d99 k;
    public final uab l;

    public l98(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, krd krdVar, qhe qheVar, x51 x51Var, Runnable runnable, Runnable runnable2, d99 d99Var, uab uabVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = krdVar;
        this.g = qheVar;
        this.h = x51Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = d99Var;
        this.l = uabVar;
    }

    @Override
    public final void a(Object obj) {
        uab uabVar = this.l;
        u98.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, uabVar);
    }
}
