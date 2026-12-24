package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class dbb implements kyc {
    public final meb a;
    public final m75 b;
    public final kl c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public dbb(meb mebVar, m75 m75Var, kl klVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = mebVar;
        this.b = m75Var;
        this.c = klVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        final meb mebVar = this.a;
        mebVar.e2.setLoading(false);
        final m75 m75Var = this.b;
        if (m75Var != null) {
            m75Var.A0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        pdb pdbVar = new pdb(this.c, tL_payments_paymentFormStarGift);
        Context context = mebVar.getContext();
        h8c h8cVar = mebVar.K0;
        int i = mebVar.a;
        String r1 = mebVar.r1();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        rdb rdbVar = new rdb(context, h8cVar, tL_starGiftUnique, pdbVar, i, j, r1, false, new dyc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                pdb pdbVar2 = (pdb) obj2;
                l31 l31Var = (l31) obj3;
                l31Var.d();
                meb mebVar2 = meb.this;
                ygb u = ygb.u(mebVar2.a, pdbVar2.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = pdbVar2.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new ek8(mebVar2, l31Var, tL_starGiftUnique2, j2, m75Var, (byte) 1));
            }
        });
        rdbVar.p = tL_textWithEntities;
        rdbVar.q = z;
        if (z98.g(mebVar.a, tL_starGiftUnique, j)) {
            rdbVar.k = new rv0(mebVar, tL_starGiftUnique, j, tL_textWithEntities, z, m75Var, (byte) 7);
        }
        rdbVar.b();
    }
}
