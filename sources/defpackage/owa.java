package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class owa implements vhc {
    public final xza a;
    public final vy4 b;
    public final oj c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public owa(xza xzaVar, vy4 vy4Var, oj ojVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = xzaVar;
        this.b = vy4Var;
        this.c = ojVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        final xza xzaVar = this.a;
        final vy4 vy4Var = this.b;
        oj ojVar = this.c;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        xzaVar.b2.setLoading(false);
        if (vy4Var != null) {
            vy4Var.A0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        cza czaVar = new cza(xzaVar.getContext(), xzaVar.H0, tL_starGiftUnique, new aza(ojVar, tL_payments_paymentFormStarGift), xzaVar.a, j, xzaVar.n1(), false, new ohc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                aza azaVar = (aza) obj2;
                x01 x01Var = (x01) obj3;
                x01Var.d();
                xza xzaVar2 = xza.this;
                j2b u = j2b.u(xzaVar2.a, azaVar.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = azaVar.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new r78(xzaVar2, x01Var, tL_starGiftUnique2, j2, vy4Var, (byte) 1));
            }
        });
        czaVar.p = tL_textWithEntities;
        czaVar.q = z;
        int i = xzaVar.a;
        HashMap hashMap = qx7.a;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && !tL_starGiftUnique.resale_ton_only && !qx7.n(tL_starGiftUnique) && !tL_starGiftUnique.onchain_sale && !tL_starGiftUnique.fixed_sale && j >= 0) {
            fr frVar = fg7.s1(i).l4;
            if (frVar.x.f && frVar.v0.f && tL_starGiftUnique.getResellAmount(oj.a).a() > 0) {
                czaVar.k = new gt0(xzaVar, tL_starGiftUnique, j, tL_textWithEntities, z, vy4Var, (byte) 7);
            }
        }
        czaVar.b();
    }
}
