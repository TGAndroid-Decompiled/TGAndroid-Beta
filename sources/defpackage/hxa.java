package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class hxa implements qic {
    public final q0b a;
    public final rz4 b;
    public final xj c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public hxa(q0b q0bVar, rz4 rz4Var, xj xjVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = q0bVar;
        this.b = rz4Var;
        this.c = xjVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        final q0b q0bVar = this.a;
        final rz4 rz4Var = this.b;
        xj xjVar = this.c;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        q0bVar.b2.setLoading(false);
        if (rz4Var != null) {
            rz4Var.A0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        vza vzaVar = new vza(q0bVar.getContext(), q0bVar.H0, tL_starGiftUnique, new tza(xjVar, tL_payments_paymentFormStarGift), q0bVar.a, j, q0bVar.n1(), false, new jic() {
            @Override
            public final void a(Object obj2, Object obj3) {
                tza tzaVar = (tza) obj2;
                k11 k11Var = (k11) obj3;
                k11Var.d();
                q0b q0bVar2 = q0b.this;
                c3b u = c3b.u(q0bVar2.a, tzaVar.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = tzaVar.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new h88(q0bVar2, k11Var, tL_starGiftUnique2, j2, rz4Var, (byte) 1));
            }
        });
        vzaVar.p = tL_textWithEntities;
        vzaVar.q = z;
        int i = q0bVar.a;
        HashMap hashMap = gy7.a;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && !tL_starGiftUnique.resale_ton_only && !gy7.n(tL_starGiftUnique) && !tL_starGiftUnique.onchain_sale && !tL_starGiftUnique.fixed_sale && j >= 0) {
            tr trVar = ah7.s1(i).n4;
            if (trVar.x.f && trVar.w0.f && tL_starGiftUnique.getResellAmount(xj.a).a() > 0) {
                vzaVar.k = new tt0(q0bVar, tL_starGiftUnique, j, tL_textWithEntities, z, rz4Var, (byte) 7);
            }
        }
        vzaVar.b();
    }
}
