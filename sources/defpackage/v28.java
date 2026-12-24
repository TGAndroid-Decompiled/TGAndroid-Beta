package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_getUniqueStarGift;
public final class v28 implements Runnable {
    public final f3b E;
    public final Context a;
    public final int b;
    public final TL_stars.TL_starGiftUnique c;
    public final long d;
    public final k0c e;
    public final cqc f;
    public final j41 h;
    public final long n;
    public final TLRPC.TL_textWithEntities r;
    public final boolean s;
    public final Runnable w;
    public final Runnable x;
    public final j69 y;

    public v28(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, k0c k0cVar, cqc cqcVar, j41 j41Var, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, Runnable runnable, Runnable runnable2, j69 j69Var, f3b f3bVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = k0cVar;
        this.f = cqcVar;
        this.h = j41Var;
        this.n = j2;
        this.r = tL_textWithEntities;
        this.s = z;
        this.w = runnable;
        this.x = runnable2;
        this.y = j69Var;
        this.E = f3bVar;
    }

    @Override
    public final void run() {
        Context context = this.a;
        int i = this.b;
        long j = this.n;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.r;
        boolean z = this.s;
        k0c k0cVar = this.e;
        cqc cqcVar = this.f;
        j41 j41Var = this.h;
        d38 d38Var = new d38(context, i, j, tL_textWithEntities, z, k0cVar, cqcVar, j41Var, this.w, this.x, this.y, this.E);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        Boolean valueOf = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
        cqcVar.a(Boolean.TRUE);
        TLMethod_payments_getUniqueStarGift tLMethod_payments_getUniqueStarGift = new TLMethod_payments_getUniqueStarGift();
        tLMethod_payments_getUniqueStarGift.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getUniqueStarGift, new x75(cqcVar, i, context, k0cVar, j41Var, valueOf, this.d, d38Var));
    }
}
