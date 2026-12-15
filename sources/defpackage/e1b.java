package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class e1b implements qmc {
    public final p4b a;
    public final y15 b;
    public final jk c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public e1b(p4b p4bVar, y15 y15Var, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = p4bVar;
        this.b = y15Var;
        this.c = jkVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        final p4b p4bVar = this.a;
        p4bVar.b2.setLoading(false);
        final y15 y15Var = this.b;
        if (y15Var != null) {
            y15Var.z0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        r3b r3bVar = new r3b(this.c, tL_payments_paymentFormStarGift);
        Context context = p4bVar.getContext();
        rxb rxbVar = p4bVar.H0;
        int i = p4bVar.a;
        String o1 = p4bVar.o1();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        t3b t3bVar = new t3b(context, rxbVar, tL_starGiftUnique, r3bVar, i, j, o1, false, new jmc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                r3b r3bVar2 = (r3b) obj2;
                u11 u11Var = (u11) obj3;
                u11Var.d();
                p4b p4bVar2 = p4b.this;
                a7b u = a7b.u(p4bVar2.a, r3bVar2.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = r3bVar2.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new ub8(p4bVar2, u11Var, tL_starGiftUnique2, j2, y15Var, (byte) 1));
            }
        });
        t3bVar.p = tL_textWithEntities;
        t3bVar.q = z;
        if (s18.g(p4bVar.a, tL_starGiftUnique, j)) {
            t3bVar.k = new du0(p4bVar, tL_starGiftUnique, j, tL_textWithEntities, z, y15Var, (byte) 7);
        }
        t3bVar.b();
    }
}
