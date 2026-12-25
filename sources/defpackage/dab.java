package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class dab implements cxc {
    public final ndb a;
    public final j75 b;
    public final kl c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public dab(ndb ndbVar, j75 j75Var, kl klVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = ndbVar;
        this.b = j75Var;
        this.c = klVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        final ndb ndbVar = this.a;
        ndbVar.e2.setLoading(false);
        final j75 j75Var = this.b;
        if (j75Var != null) {
            j75Var.A0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        qcb qcbVar = new qcb(this.c, tL_payments_paymentFormStarGift);
        Context context = ndbVar.getContext();
        z6c z6cVar = ndbVar.K0;
        int i = ndbVar.a;
        String r1 = ndbVar.r1();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        scb scbVar = new scb(context, z6cVar, tL_starGiftUnique, qcbVar, i, j, r1, false, new vwc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                qcb qcbVar2 = (qcb) obj2;
                j31 j31Var = (j31) obj3;
                j31Var.d();
                ndb ndbVar2 = ndb.this;
                zfb u = zfb.u(ndbVar2.a, qcbVar2.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = qcbVar2.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new cj8(ndbVar2, j31Var, tL_starGiftUnique2, j2, j75Var, (byte) 1));
            }
        });
        scbVar.p = tL_textWithEntities;
        scbVar.q = z;
        if (b98.g(ndbVar.a, tL_starGiftUnique, j)) {
            scbVar.k = new qv0(ndbVar, tL_starGiftUnique, j, tL_textWithEntities, z, j75Var, (byte) 7);
        }
        scbVar.b();
    }
}
