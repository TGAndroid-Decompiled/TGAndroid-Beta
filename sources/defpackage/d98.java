package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class d98 implements Runnable {
    public final uab H;
    public final Context a;
    public final int b;
    public final TL_stars.TL_starGiftUnique c;
    public final long d;
    public final krd e;
    public final qhe f;
    public final x51 h;
    public final long n;
    public final TLRPC.TL_textWithEntities r;
    public final boolean s;
    public final Runnable w;
    public final Runnable x;
    public final d99 y;

    public d98(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, krd krdVar, qhe qheVar, x51 x51Var, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, Runnable runnable, Runnable runnable2, d99 d99Var, uab uabVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = krdVar;
        this.f = qheVar;
        this.h = x51Var;
        this.n = j2;
        this.r = tL_textWithEntities;
        this.s = z;
        this.w = runnable;
        this.x = runnable2;
        this.y = d99Var;
        this.H = uabVar;
    }

    @Override
    public final void run() {
        Context context = this.a;
        int i = this.b;
        long j = this.n;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.r;
        boolean z = this.s;
        krd krdVar = this.e;
        qhe qheVar = this.f;
        x51 x51Var = this.h;
        l98 l98Var = new l98(context, i, j, tL_textWithEntities, z, krdVar, qheVar, x51Var, this.w, this.x, this.y, this.H);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        Boolean valueOf = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
        qheVar.a(Boolean.TRUE);
        ?? tLMethod = new TLMethod();
        tLMethod.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new gd5(qheVar, i, context, krdVar, x51Var, valueOf, this.d, l98Var));
    }
}
