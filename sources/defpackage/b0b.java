package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class b0b implements glc {
    public final h3b a;
    public final j15 b;
    public final jk c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public b0b(h3b h3bVar, j15 j15Var, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = h3bVar;
        this.b = j15Var;
        this.c = jkVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        final h3b h3bVar = this.a;
        h3bVar.b2.setLoading(false);
        final j15 j15Var = this.b;
        if (j15Var != null) {
            j15Var.A0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        k2b k2bVar = new k2b(this.c, tL_payments_paymentFormStarGift);
        Context context = h3bVar.getContext();
        iwb iwbVar = h3bVar.H0;
        int i = h3bVar.a;
        String n1 = h3bVar.n1();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        m2b m2bVar = new m2b(context, iwbVar, tL_starGiftUnique, k2bVar, i, j, n1, false, new zkc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                k2b k2bVar2 = (k2b) obj2;
                u11 u11Var = (u11) obj3;
                u11Var.d();
                h3b h3bVar2 = h3b.this;
                s5b u = s5b.u(h3bVar2.a, k2bVar2.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = k2bVar2.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new bb8(h3bVar2, u11Var, tL_starGiftUnique2, j2, j15Var, (byte) 1));
            }
        });
        m2bVar.p = tL_textWithEntities;
        m2bVar.q = z;
        if (b18.g(h3bVar.a, tL_starGiftUnique, j)) {
            m2bVar.k = new du0(h3bVar, tL_starGiftUnique, j, tL_textWithEntities, z, j15Var, (byte) 7);
        }
        m2bVar.b();
    }
}
