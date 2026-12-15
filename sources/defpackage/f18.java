package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class f18 implements Runnable {
    public final l1b E;
    public final Context a;
    public final int b;
    public final TL_stars.TL_starGiftUnique c;
    public final long d;
    public final yxb e;
    public final xmc f;
    public final m41 h;
    public final long n;
    public final TLRPC.TL_textWithEntities r;
    public final boolean s;
    public final Runnable w;
    public final Runnable x;
    public final i49 y;

    public f18(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, yxb yxbVar, xmc xmcVar, m41 m41Var, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, Runnable runnable, Runnable runnable2, i49 i49Var, l1b l1bVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = yxbVar;
        this.f = xmcVar;
        this.h = m41Var;
        this.n = j2;
        this.r = tL_textWithEntities;
        this.s = z;
        this.w = runnable;
        this.x = runnable2;
        this.y = i49Var;
        this.E = l1bVar;
    }

    @Override
    public final void run() {
        Context context = this.a;
        int i = this.b;
        long j = this.n;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.r;
        boolean z = this.s;
        yxb yxbVar = this.e;
        xmc xmcVar = this.f;
        m41 m41Var = this.h;
        m18 m18Var = new m18(context, i, j, tL_textWithEntities, z, yxbVar, xmcVar, m41Var, this.w, this.x, this.y, this.E);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        Boolean valueOf = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
        xmcVar.a(Boolean.TRUE);
        TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
        getuniquestargift.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i).sendRequest(getuniquestargift, new l75(xmcVar, i, context, yxbVar, m41Var, valueOf, this.d, m18Var));
    }
}
