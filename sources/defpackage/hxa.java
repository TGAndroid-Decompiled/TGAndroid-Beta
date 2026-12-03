package defpackage;

import android.content.Context;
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
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        final q0b q0bVar = this.a;
        q0bVar.b2.setLoading(false);
        final rz4 rz4Var = this.b;
        if (rz4Var != null) {
            rz4Var.A0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        tza tzaVar = new tza(this.c, tL_payments_paymentFormStarGift);
        Context context = q0bVar.getContext();
        stb stbVar = q0bVar.H0;
        int i = q0bVar.a;
        String n1 = q0bVar.n1();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        vza vzaVar = new vza(context, stbVar, tL_starGiftUnique, tzaVar, i, j, n1, false, new jic() {
            @Override
            public final void a(Object obj2, Object obj3) {
                tza tzaVar2 = (tza) obj2;
                k11 k11Var = (k11) obj3;
                k11Var.d();
                q0b q0bVar2 = q0b.this;
                c3b u = c3b.u(q0bVar2.a, tzaVar2.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = tzaVar2.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new h88(q0bVar2, k11Var, tL_starGiftUnique2, j2, rz4Var, (byte) 1));
            }
        });
        vzaVar.p = tL_textWithEntities;
        vzaVar.q = z;
        if (gy7.g(q0bVar.a, tL_starGiftUnique, j)) {
            vzaVar.k = new tt0(q0bVar, tL_starGiftUnique, j, tL_textWithEntities, z, rz4Var, (byte) 7);
        }
        vzaVar.b();
    }
}
