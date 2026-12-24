package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_getUniqueStarGift;
public final class i98 implements Runnable {
    public final cbb H;
    public final Context a;
    public final int b;
    public final TL_stars.TL_starGiftUnique c;
    public final long d;
    public final h8c e;
    public final kyc f;
    public final d61 h;
    public final long n;
    public final TLRPC.TL_textWithEntities r;
    public final boolean s;
    public final Runnable w;
    public final Runnable x;
    public final h99 y;

    public i98(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, h8c h8cVar, kyc kycVar, d61 d61Var, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, Runnable runnable, Runnable runnable2, h99 h99Var, cbb cbbVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = h8cVar;
        this.f = kycVar;
        this.h = d61Var;
        this.n = j2;
        this.r = tL_textWithEntities;
        this.s = z;
        this.w = runnable;
        this.x = runnable2;
        this.y = h99Var;
        this.H = cbbVar;
    }

    @Override
    public final void run() {
        Context context = this.a;
        int i = this.b;
        long j = this.n;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.r;
        boolean z = this.s;
        h8c h8cVar = this.e;
        kyc kycVar = this.f;
        d61 d61Var = this.h;
        q98 q98Var = new q98(context, i, j, tL_textWithEntities, z, h8cVar, kycVar, d61Var, this.w, this.x, this.y, this.H);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        Boolean valueOf = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
        kycVar.a(Boolean.TRUE);
        TLMethod_payments_getUniqueStarGift tLMethod_payments_getUniqueStarGift = new TLMethod_payments_getUniqueStarGift();
        tLMethod_payments_getUniqueStarGift.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getUniqueStarGift, new md5(kycVar, i, context, h8cVar, d61Var, valueOf, this.d, q98Var));
    }
}
