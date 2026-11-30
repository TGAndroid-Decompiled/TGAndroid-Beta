package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class jva implements ngc {
    public final sya a;
    public final zx4 b;
    public final pj c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public jva(sya syaVar, zx4 zx4Var, pj pjVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = syaVar;
        this.b = zx4Var;
        this.c = pjVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        final sya syaVar = this.a;
        final zx4 zx4Var = this.b;
        pj pjVar = this.c;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        syaVar.f2.setLoading(false);
        if (zx4Var != null) {
            zx4Var.G0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        xxa xxaVar = new xxa(syaVar.getContext(), syaVar.J0, tL_starGiftUnique, new vxa(pjVar, tL_payments_paymentFormStarGift), syaVar.a, j, syaVar.t1(), false, new ggc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                vxa vxaVar = (vxa) obj2;
                m01 m01Var = (m01) obj3;
                m01Var.d();
                sya syaVar2 = sya.this;
                e1b u = e1b.u(syaVar2.a, vxaVar.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = vxaVar.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new n68(syaVar2, m01Var, tL_starGiftUnique2, j2, zx4Var, (byte) 1));
            }
        });
        xxaVar.p = tL_textWithEntities;
        xxaVar.q = z;
        int i = syaVar.a;
        HashMap hashMap = lw7.a;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && !tL_starGiftUnique.resale_ton_only && !lw7.n(tL_starGiftUnique) && !tL_starGiftUnique.onchain_sale && !tL_starGiftUnique.fixed_sale && j >= 0) {
            gr grVar = ef7.s1(i).l4;
            if (grVar.x.f && grVar.v0.f && tL_starGiftUnique.getResellAmount(pj.a).a() > 0) {
                xxaVar.k = new us0(syaVar, tL_starGiftUnique, j, tL_textWithEntities, z, zx4Var, (byte) 7);
            }
        }
        xxaVar.b();
    }
}
