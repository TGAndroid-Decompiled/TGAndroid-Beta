package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class nwa implements shc {
    public final wza a;
    public final wy4 b;
    public final oj c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public nwa(wza wzaVar, wy4 wy4Var, oj ojVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = wzaVar;
        this.b = wy4Var;
        this.c = ojVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        final wza wzaVar = this.a;
        final wy4 wy4Var = this.b;
        oj ojVar = this.c;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        wzaVar.b2.setLoading(false);
        if (wy4Var != null) {
            wy4Var.A0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        bza bzaVar = new bza(wzaVar.getContext(), wzaVar.H0, tL_starGiftUnique, new zya(ojVar, tL_payments_paymentFormStarGift), wzaVar.a, j, wzaVar.n1(), false, new lhc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                zya zyaVar = (zya) obj2;
                x01 x01Var = (x01) obj3;
                x01Var.d();
                wza wzaVar2 = wza.this;
                i2b u = i2b.u(wzaVar2.a, zyaVar.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = zyaVar.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new q78(wzaVar2, x01Var, tL_starGiftUnique2, j2, wy4Var, (byte) 1));
            }
        });
        bzaVar.p = tL_textWithEntities;
        bzaVar.q = z;
        int i = wzaVar.a;
        HashMap hashMap = px7.a;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && !tL_starGiftUnique.resale_ton_only && !px7.n(tL_starGiftUnique) && !tL_starGiftUnique.onchain_sale && !tL_starGiftUnique.fixed_sale && j >= 0) {
            fr frVar = fg7.s1(i).l4;
            if (frVar.x.f && frVar.v0.f && tL_starGiftUnique.getResellAmount(oj.a).a() > 0) {
                bzaVar.k = new gt0(wzaVar, tL_starGiftUnique, j, tL_textWithEntities, z, wy4Var, (byte) 7);
            }
        }
        bzaVar.b();
    }
}
