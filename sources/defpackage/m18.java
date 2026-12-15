package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class m18 implements xmc {
    public final Context a;
    public final int b;
    public final long c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final yxb f;
    public final xmc g;
    public final m41 h;
    public final Runnable i;
    public final Runnable j;
    public final i49 k;
    public final l1b l;

    public m18(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, yxb yxbVar, xmc xmcVar, m41 m41Var, Runnable runnable, Runnable runnable2, i49 i49Var, l1b l1bVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = yxbVar;
        this.g = xmcVar;
        this.h = m41Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = i49Var;
        this.l = l1bVar;
    }

    @Override
    public final void a(Object obj) {
        l1b l1bVar = this.l;
        v18.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, l1bVar);
    }
}
