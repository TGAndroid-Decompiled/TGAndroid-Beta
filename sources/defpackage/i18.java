package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class i18 implements Runnable {
    public final o1b E;
    public final Context a;
    public final int b;
    public final TL_stars.TL_starGiftUnique c;
    public final long d;
    public final cyb e;
    public final cnc f;
    public final m41 h;
    public final long n;
    public final TLRPC.TL_textWithEntities r;
    public final boolean s;
    public final Runnable w;
    public final Runnable x;
    public final j49 y;

    public i18(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, cyb cybVar, cnc cncVar, m41 m41Var, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, Runnable runnable, Runnable runnable2, j49 j49Var, o1b o1bVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = cybVar;
        this.f = cncVar;
        this.h = m41Var;
        this.n = j2;
        this.r = tL_textWithEntities;
        this.s = z;
        this.w = runnable;
        this.x = runnable2;
        this.y = j49Var;
        this.E = o1bVar;
    }

    @Override
    public final void run() {
        Context context = this.a;
        int i = this.b;
        long j = this.n;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.r;
        boolean z = this.s;
        cyb cybVar = this.e;
        cnc cncVar = this.f;
        m41 m41Var = this.h;
        p18 p18Var = new p18(context, i, j, tL_textWithEntities, z, cybVar, cncVar, m41Var, this.w, this.x, this.y, this.E);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        Boolean valueOf = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
        cncVar.a(Boolean.TRUE);
        TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
        getuniquestargift.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i).sendRequest(getuniquestargift, new o75(cncVar, i, context, cybVar, m41Var, valueOf, this.d, p18Var));
    }
}
