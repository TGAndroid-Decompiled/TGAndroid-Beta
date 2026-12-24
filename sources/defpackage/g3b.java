package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class g3b implements cqc {
    public final o6b a;
    public final k25 b;
    public final jk c;
    public final TL_stars.TL_starGiftUnique d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public g3b(o6b o6bVar, k25 k25Var, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = o6bVar;
        this.b = k25Var;
        this.c = jkVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        final o6b o6bVar = this.a;
        o6bVar.b2.setLoading(false);
        final k25 k25Var = this.b;
        if (k25Var != null) {
            k25Var.A0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        r5b r5bVar = new r5b(this.c, tL_payments_paymentFormStarGift);
        Context context = o6bVar.getContext();
        k0c k0cVar = o6bVar.H0;
        int i = o6bVar.a;
        String r1 = o6bVar.r1();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        t5b t5bVar = new t5b(context, k0cVar, tL_starGiftUnique, r5bVar, i, j, r1, false, new vpc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                r5b r5bVar2 = (r5b) obj2;
                r11 r11Var = (r11) obj3;
                r11Var.d();
                o6b o6bVar2 = o6b.this;
                a9b u = a9b.u(o6bVar2.a, r5bVar2.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = r5bVar2.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new pd8(o6bVar2, r11Var, tL_starGiftUnique2, j2, k25Var, (byte) 1));
            }
        });
        t5bVar.p = tL_textWithEntities;
        t5bVar.q = z;
        if (l38.g(o6bVar.a, tL_starGiftUnique, j)) {
            t5bVar.k = new zt0(o6bVar, tL_starGiftUnique, j, tL_textWithEntities, z, k25Var, (byte) 7);
        }
        t5bVar.b();
    }
}
