package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class k1b implements cnc {
    public final v4b a;
    public final d25 b;
    public final jk c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public k1b(v4b v4bVar, d25 d25Var, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = v4bVar;
        this.b = d25Var;
        this.c = jkVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        final v4b v4bVar = this.a;
        v4bVar.b2.setLoading(false);
        final d25 d25Var = this.b;
        if (d25Var != null) {
            d25Var.z0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        x3b x3bVar = new x3b(this.c, tL_payments_paymentFormStarGift);
        Context context = v4bVar.getContext();
        cyb cybVar = v4bVar.H0;
        int i = v4bVar.a;
        String o1 = v4bVar.o1();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        z3b z3bVar = new z3b(context, cybVar, tL_starGiftUnique, x3bVar, i, j, o1, false, new vmc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                x3b x3bVar2 = (x3b) obj2;
                u11 u11Var = (u11) obj3;
                u11Var.d();
                v4b v4bVar2 = v4b.this;
                g7b u = g7b.u(v4bVar2.a, x3bVar2.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = x3bVar2.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new ac8(v4bVar2, u11Var, tL_starGiftUnique2, j2, d25Var, (byte) 1));
            }
        });
        z3bVar.p = tL_textWithEntities;
        z3bVar.q = z;
        if (y18.g(v4bVar.a, tL_starGiftUnique, j)) {
            z3bVar.k = new du0(v4bVar, tL_starGiftUnique, j, tL_textWithEntities, z, d25Var, (byte) 7);
        }
        z3bVar.b();
    }
}
