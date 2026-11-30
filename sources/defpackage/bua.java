package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class bua implements gfc {
    public final kxa a;
    public final ex4 b;
    public final oj c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public bua(kxa kxaVar, ex4 ex4Var, oj ojVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = kxaVar;
        this.b = ex4Var;
        this.c = ojVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        final kxa kxaVar = this.a;
        final ex4 ex4Var = this.b;
        oj ojVar = this.c;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        kxaVar.f2.setLoading(false);
        if (ex4Var != null) {
            ex4Var.G0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        pwa pwaVar = new pwa(kxaVar.getContext(), kxaVar.J0, tL_starGiftUnique, new nwa(ojVar, tL_payments_paymentFormStarGift), kxaVar.a, j, kxaVar.t1(), false, new zec() {
            @Override
            public final void a(Object obj2, Object obj3) {
                nwa nwaVar = (nwa) obj2;
                m01 m01Var = (m01) obj3;
                m01Var.d();
                kxa kxaVar2 = kxa.this;
                wza u = wza.u(kxaVar2.a, nwaVar.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = nwaVar.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new f58(kxaVar2, m01Var, tL_starGiftUnique2, j2, ex4Var, (byte) 1));
            }
        });
        pwaVar.p = tL_textWithEntities;
        pwaVar.q = z;
        int i = kxaVar.a;
        HashMap hashMap = ev7.a;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && !tL_starGiftUnique.resale_ton_only && !ev7.n(tL_starGiftUnique) && !tL_starGiftUnique.onchain_sale && !tL_starGiftUnique.fixed_sale && j >= 0) {
            gr grVar = ce7.s1(i).l4;
            if (grVar.x.f && grVar.v0.f && tL_starGiftUnique.getResellAmount(oj.a).a() > 0) {
                pwaVar.k = new us0(kxaVar, tL_starGiftUnique, j, tL_textWithEntities, z, ex4Var, (byte) 7);
            }
        }
        pwaVar.b();
    }
}
