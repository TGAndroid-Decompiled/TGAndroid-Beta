package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class g18 implements Runnable {
    public final m1b E;
    public final Context a;
    public final int b;
    public final TL_stars.TL_starGiftUnique c;
    public final long d;
    public final ayb e;
    public final zmc f;
    public final m41 h;
    public final long n;
    public final TLRPC.TL_textWithEntities r;
    public final boolean s;
    public final Runnable w;
    public final Runnable x;
    public final j49 y;

    public g18(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, ayb aybVar, zmc zmcVar, m41 m41Var, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, Runnable runnable, Runnable runnable2, j49 j49Var, m1b m1bVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = aybVar;
        this.f = zmcVar;
        this.h = m41Var;
        this.n = j2;
        this.r = tL_textWithEntities;
        this.s = z;
        this.w = runnable;
        this.x = runnable2;
        this.y = j49Var;
        this.E = m1bVar;
    }

    @Override
    public final void run() {
        Context context = this.a;
        int i = this.b;
        long j = this.n;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.r;
        boolean z = this.s;
        ayb aybVar = this.e;
        zmc zmcVar = this.f;
        m41 m41Var = this.h;
        n18 n18Var = new n18(context, i, j, tL_textWithEntities, z, aybVar, zmcVar, m41Var, this.w, this.x, this.y, this.E);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        Boolean valueOf = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
        zmcVar.a(Boolean.TRUE);
        TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
        getuniquestargift.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i).sendRequest(getuniquestargift, new m75(zmcVar, i, context, aybVar, m41Var, valueOf, this.d, n18Var));
    }
}
