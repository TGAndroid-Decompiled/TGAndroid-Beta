package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class q98 implements kyc {
    public final Context a;
    public final int b;
    public final long c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final h8c f;
    public final kyc g;
    public final d61 h;
    public final Runnable i;
    public final Runnable j;
    public final h99 k;
    public final cbb l;

    public q98(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, h8c h8cVar, kyc kycVar, d61 d61Var, Runnable runnable, Runnable runnable2, h99 h99Var, cbb cbbVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = h8cVar;
        this.g = kycVar;
        this.h = d61Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = h99Var;
        this.l = cbbVar;
    }

    @Override
    public final void a(Object obj) {
        cbb cbbVar = this.l;
        z98.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, cbbVar);
    }
}
