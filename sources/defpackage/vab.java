package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class vab implements qhe {
    public final geb a;
    public final g75 b;
    public final il c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public vab(geb gebVar, g75 g75Var, il ilVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = gebVar;
        this.b = g75Var;
        this.c = ilVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        final geb gebVar = this.a;
        gebVar.e2.setLoading(false);
        final g75 g75Var = this.b;
        if (g75Var != null) {
            g75Var.A0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        jdb jdbVar = new jdb(this.c, tL_payments_paymentFormStarGift);
        Context context = gebVar.getContext();
        krd krdVar = gebVar.K0;
        int i = gebVar.a;
        String r1 = gebVar.r1();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        ldb ldbVar = new ldb(context, krdVar, tL_starGiftUnique, jdbVar, i, j, r1, false, new jhe() {
            @Override
            public final void a(Object obj2, Object obj3) {
                jdb jdbVar2 = (jdb) obj2;
                f31 f31Var = (f31) obj3;
                f31Var.d();
                geb gebVar2 = geb.this;
                sgb u = sgb.u(gebVar2.a, jdbVar2.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = jdbVar2.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new zj8(gebVar2, f31Var, tL_starGiftUnique2, j2, g75Var, (byte) 1));
            }
        });
        ldbVar.p = tL_textWithEntities;
        ldbVar.q = z;
        if (u98.g(gebVar.a, tL_starGiftUnique, j)) {
            ldbVar.k = new mv0(gebVar, tL_starGiftUnique, j, tL_textWithEntities, z, g75Var, (byte) 7);
        }
        ldbVar.b();
    }
}
