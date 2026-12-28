package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class n18 implements Runnable {
    public final sza H;
    public final Context a;
    public final int b;
    public final TL_stars.TL_starGiftUnique c;
    public final long d;
    public final wie e;
    public final d8f f;
    public final u41 h;
    public final long n;
    public final TLRPC.TL_textWithEntities r;
    public final boolean s;
    public final Runnable w;
    public final Runnable x;
    public final qy8 y;

    public n18(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, wie wieVar, d8f d8fVar, u41 u41Var, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, Runnable runnable, Runnable runnable2, qy8 qy8Var, sza szaVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = wieVar;
        this.f = d8fVar;
        this.h = u41Var;
        this.n = j2;
        this.r = tL_textWithEntities;
        this.s = z;
        this.w = runnable;
        this.x = runnable2;
        this.y = qy8Var;
        this.H = szaVar;
    }

    @Override
    public final void run() {
        Context context = this.a;
        int i = this.b;
        long j = this.n;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.r;
        boolean z = this.s;
        wie wieVar = this.e;
        d8f d8fVar = this.f;
        u41 u41Var = this.h;
        v18 v18Var = new v18(context, i, j, tL_textWithEntities, z, wieVar, d8fVar, u41Var, this.w, this.x, this.y, this.H);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        Boolean valueOf = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
        d8fVar.a(Boolean.TRUE);
        ?? tLMethod = new TLMethod();
        tLMethod.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new d95(d8fVar, i, context, wieVar, u41Var, valueOf, this.d, v18Var));
    }
}
