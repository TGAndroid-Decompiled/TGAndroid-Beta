package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class tza implements xkc {
    public final d3b a;
    public final j15 b;
    public final ik c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public tza(d3b d3bVar, j15 j15Var, ik ikVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = d3bVar;
        this.b = j15Var;
        this.c = ikVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        final d3b d3bVar = this.a;
        d3bVar.b2.setLoading(false);
        final j15 j15Var = this.b;
        if (j15Var != null) {
            j15Var.A0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        f2b f2bVar = new f2b(this.c, tL_payments_paymentFormStarGift);
        Context context = d3bVar.getContext();
        ewb ewbVar = d3bVar.H0;
        int i = d3bVar.a;
        String o1 = d3bVar.o1();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        h2b h2bVar = new h2b(context, ewbVar, tL_starGiftUnique, f2bVar, i, j, o1, false, new qkc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                f2b f2bVar2 = (f2b) obj2;
                u11 u11Var = (u11) obj3;
                u11Var.d();
                d3b d3bVar2 = d3b.this;
                o5b u = o5b.u(d3bVar2.a, f2bVar2.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = f2bVar2.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new sa8(d3bVar2, u11Var, tL_starGiftUnique2, j2, j15Var, (byte) 1));
            }
        });
        h2bVar.p = tL_textWithEntities;
        h2bVar.q = z;
        if (q08.g(d3bVar.a, tL_starGiftUnique, j)) {
            h2bVar.k = new du0(d3bVar, tL_starGiftUnique, j, tL_textWithEntities, z, j15Var, (byte) 7);
        }
        h2bVar.b();
    }
}
