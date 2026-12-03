package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class gxa implements pic {
    public final p0b a;
    public final pz4 b;
    public final wj c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public gxa(p0b p0bVar, pz4 pz4Var, wj wjVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = p0bVar;
        this.b = pz4Var;
        this.c = wjVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        final p0b p0bVar = this.a;
        final pz4 pz4Var = this.b;
        wj wjVar = this.c;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        p0bVar.b2.setLoading(false);
        if (pz4Var != null) {
            pz4Var.A0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        uza uzaVar = new uza(p0bVar.getContext(), p0bVar.H0, tL_starGiftUnique, new sza(wjVar, tL_payments_paymentFormStarGift), p0bVar.a, j, p0bVar.n1(), false, new iic() {
            @Override
            public final void a(Object obj2, Object obj3) {
                sza szaVar = (sza) obj2;
                j11 j11Var = (j11) obj3;
                j11Var.d();
                p0b p0bVar2 = p0b.this;
                b3b u = b3b.u(p0bVar2.a, szaVar.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = szaVar.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new g88(p0bVar2, j11Var, tL_starGiftUnique2, j2, pz4Var, (byte) 1));
            }
        });
        uzaVar.p = tL_textWithEntities;
        uzaVar.q = z;
        int i = p0bVar.a;
        HashMap hashMap = fy7.a;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && !tL_starGiftUnique.resale_ton_only && !fy7.n(tL_starGiftUnique) && !tL_starGiftUnique.onchain_sale && !tL_starGiftUnique.fixed_sale && j >= 0) {
            sr srVar = yg7.s1(i).l4;
            if (srVar.x.f && srVar.w0.f && tL_starGiftUnique.getResellAmount(wj.a).a() > 0) {
                uzaVar.k = new st0(p0bVar, tL_starGiftUnique, j, tL_textWithEntities, z, pz4Var, (byte) 7);
            }
        }
        uzaVar.b();
    }
}
