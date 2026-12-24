package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class m98 implements Runnable {
    public final Context a;
    public final int b;
    public final TL_stars.TL_starGiftUnique c;
    public final long d;
    public final TLRPC.TL_textWithEntities e;
    public final boolean f;
    public final h8c h;
    public final kyc n;
    public final d61 r;
    public final Runnable s;
    public final Runnable w;
    public final h99 x;
    public final cbb y;

    public m98(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, h8c h8cVar, kyc kycVar, d61 d61Var, Runnable runnable, Runnable runnable2, h99 h99Var, cbb cbbVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = tL_textWithEntities;
        this.f = z;
        this.h = h8cVar;
        this.n = kycVar;
        this.r = d61Var;
        this.s = runnable;
        this.w = runnable2;
        this.x = h99Var;
        this.y = cbbVar;
    }

    @Override
    public final void run() {
        z98.d(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y);
    }
}
