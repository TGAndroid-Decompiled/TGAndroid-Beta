package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class eza implements mkc {
    public final m2b a;
    public final f05 b;
    public final dk c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public eza(m2b m2bVar, f05 f05Var, dk dkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = m2bVar;
        this.b = f05Var;
        this.c = dkVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        final m2b m2bVar = this.a;
        m2bVar.b2.setLoading(false);
        final f05 f05Var = this.b;
        if (f05Var != null) {
            f05Var.A0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        p1b p1bVar = new p1b(this.c, tL_payments_paymentFormStarGift);
        Context context = m2bVar.getContext();
        nvb nvbVar = m2bVar.H0;
        int i = m2bVar.a;
        String n1 = m2bVar.n1();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        r1b r1bVar = new r1b(context, nvbVar, tL_starGiftUnique, p1bVar, i, j, n1, false, new fkc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                p1b p1bVar2 = (p1b) obj2;
                p11 p11Var = (p11) obj3;
                p11Var.d();
                m2b m2bVar2 = m2b.this;
                x4b u = x4b.u(m2bVar2.a, p1bVar2.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = p1bVar2.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new w98(m2bVar2, p11Var, tL_starGiftUnique2, j2, f05Var, (byte) 1));
            }
        });
        r1bVar.p = tL_textWithEntities;
        r1bVar.q = z;
        if (wz7.g(m2bVar.a, tL_starGiftUnique, j)) {
            r1bVar.k = new yt0(m2bVar, tL_starGiftUnique, j, tL_textWithEntities, z, f05Var, (byte) 7);
        }
        r1bVar.b();
    }
}
