package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class i1b implements zmc {
    public final t4b a;
    public final b25 b;
    public final jk c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public i1b(t4b t4bVar, b25 b25Var, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = t4bVar;
        this.b = b25Var;
        this.c = jkVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        final t4b t4bVar = this.a;
        t4bVar.b2.setLoading(false);
        final b25 b25Var = this.b;
        if (b25Var != null) {
            b25Var.z0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        v3b v3bVar = new v3b(this.c, tL_payments_paymentFormStarGift);
        Context context = t4bVar.getContext();
        ayb aybVar = t4bVar.H0;
        int i = t4bVar.a;
        String o1 = t4bVar.o1();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        x3b x3bVar = new x3b(context, aybVar, tL_starGiftUnique, v3bVar, i, j, o1, false, new smc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                v3b v3bVar2 = (v3b) obj2;
                u11 u11Var = (u11) obj3;
                u11Var.d();
                t4b t4bVar2 = t4b.this;
                e7b u = e7b.u(t4bVar2.a, v3bVar2.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = v3bVar2.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new yb8(t4bVar2, u11Var, tL_starGiftUnique2, j2, b25Var, (byte) 1));
            }
        });
        x3bVar.p = tL_textWithEntities;
        x3bVar.q = z;
        if (w18.g(t4bVar.a, tL_starGiftUnique, j)) {
            x3bVar.k = new du0(t4bVar, tL_starGiftUnique, j, tL_textWithEntities, z, b25Var, (byte) 7);
        }
        x3bVar.b();
    }
}
