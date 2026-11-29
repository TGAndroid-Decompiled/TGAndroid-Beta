package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class kua implements rfc {
    public final sxa a;
    public final ay4 b;
    public final pk c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public kua(sxa sxaVar, ay4 ay4Var, pk pkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = sxaVar;
        this.b = ay4Var;
        this.c = pkVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        final sxa sxaVar = this.a;
        final ay4 ay4Var = this.b;
        pk pkVar = this.c;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        sxaVar.f2.setLoading(false);
        if (ay4Var != null) {
            ay4Var.G0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        xwa xwaVar = new xwa(sxaVar.getContext(), sxaVar.J0, tL_starGiftUnique, new vwa(pkVar, tL_payments_paymentFormStarGift), sxaVar.a, j, sxaVar.t1(), false, new kfc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                vwa vwaVar = (vwa) obj2;
                l11 l11Var = (l11) obj3;
                l11Var.d();
                sxa sxaVar2 = sxa.this;
                e0b u = e0b.u(sxaVar2.a, vwaVar.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = vwaVar.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new p58(sxaVar2, l11Var, tL_starGiftUnique2, j2, ay4Var, (byte) 1));
            }
        });
        xwaVar.p = tL_textWithEntities;
        xwaVar.q = z;
        int i = sxaVar.a;
        HashMap hashMap = nv7.a;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && !tL_starGiftUnique.resale_ton_only && !nv7.n(tL_starGiftUnique) && !tL_starGiftUnique.onchain_sale && !tL_starGiftUnique.fixed_sale && j >= 0) {
            gs gsVar = ye7.t1(i).m4;
            if (gsVar.x.f && gsVar.v0.f && tL_starGiftUnique.getResellAmount(pk.a).a() > 0) {
                xwaVar.k = new vt0(sxaVar, tL_starGiftUnique, j, tL_textWithEntities, z, ay4Var, (byte) 7);
            }
        }
        xwaVar.b();
    }
}
