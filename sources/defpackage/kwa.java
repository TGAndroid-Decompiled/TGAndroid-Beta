package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class kwa implements phc {
    public final tza a;
    public final vy4 b;
    public final oj c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public kwa(tza tzaVar, vy4 vy4Var, oj ojVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = tzaVar;
        this.b = vy4Var;
        this.c = ojVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        final tza tzaVar = this.a;
        final vy4 vy4Var = this.b;
        oj ojVar = this.c;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        tzaVar.b2.setLoading(false);
        if (vy4Var != null) {
            vy4Var.A0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        yya yyaVar = new yya(tzaVar.getContext(), tzaVar.H0, tL_starGiftUnique, new wya(ojVar, tL_payments_paymentFormStarGift), tzaVar.a, j, tzaVar.n1(), false, new ihc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                wya wyaVar = (wya) obj2;
                x01 x01Var = (x01) obj3;
                x01Var.d();
                tza tzaVar2 = tza.this;
                f2b u = f2b.u(tzaVar2.a, wyaVar.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = wyaVar.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new n78(tzaVar2, x01Var, tL_starGiftUnique2, j2, vy4Var, (byte) 1));
            }
        });
        yyaVar.p = tL_textWithEntities;
        yyaVar.q = z;
        int i = tzaVar.a;
        HashMap hashMap = mx7.a;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && !tL_starGiftUnique.resale_ton_only && !mx7.n(tL_starGiftUnique) && !tL_starGiftUnique.onchain_sale && !tL_starGiftUnique.fixed_sale && j >= 0) {
            fr frVar = fg7.s1(i).l4;
            if (frVar.x.f && frVar.v0.f && tL_starGiftUnique.getResellAmount(oj.a).a() > 0) {
                yyaVar.k = new gt0(tzaVar, tL_starGiftUnique, j, tL_textWithEntities, z, vy4Var, (byte) 7);
            }
        }
        yyaVar.b();
    }
}
