package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class d0b implements d8f {
    public final c3b a;
    public final long b;
    public final d21 c;
    public final long d;
    public final TL_stars.TL_starGiftUnique e;
    public final TL_wallet.nftItem f;
    public final z35 g;
    public final boolean h;
    public final String i;

    public d0b(c3b c3bVar, long j, d21 d21Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, z35 z35Var, boolean z, String str) {
        this.a = c3bVar;
        this.b = j;
        this.c = d21Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = z35Var;
        this.h = z;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        qzc qzcVar;
        rfd rfdVar = (rfd) obj;
        long max = Math.max(0L, this.b) + rfdVar.amount;
        c3b c3bVar = this.a;
        int i = (c.F(c3bVar.a).C() > max ? 1 : (c.F(c3bVar.a).C() == max ? 0 : -1));
        d21 d21Var = this.c;
        d8f d8fVar = null;
        if (i < 0) {
            d21Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, c3bVar.K0, c3bVar.getContext());
            String M0 = ki6.M0(2131742508, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.V(null, null, 2131742507, c.t(max, false));
            alertDialog$Builder.g(ki6.M0(2131742506, null), null);
            alertDialog$Builder.j(ki6.M0(2131742350, null), new b0b(c3bVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        if (j > 0) {
            qzcVar = gj7.w1(c3bVar.a).b2(Long.valueOf(j));
        } else {
            qzcVar = null;
        }
        final long e = b6f.h(c3bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i2 = c3bVar.a;
        c F = c.F(i2);
        bg7 bg7Var = new bg7(c3bVar, d21Var, this.g, (byte) 13);
        int i3 = (j > e ? 1 : (j == e ? 0 : -1));
        final boolean z = this.h;
        final String str = this.i;
        if (i3 != 0) {
            if (!z) {
                d8fVar = new d8f() {
                    @Override
                    public final void a(Object obj2) {
                        Object a0;
                        Boolean bool = (Boolean) obj2;
                        if (bool.booleanValue()) {
                            o5b.v(i2, false).M(e);
                        }
                        boolean booleanValue = bool.booleanValue();
                        String str2 = str;
                        if (booleanValue) {
                            a0 = nm.X2(ki6.a0(null, null, 2131749764, str2, fj3.s(j)));
                        } else {
                            a0 = ki6.a0(null, null, 2131749484, str2);
                        }
                        nm.h3(new xna((Object) null, document, a0, (byte) 16));
                    }
                };
            }
        } else {
            d8fVar = new d8f() {
                @Override
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (!z) {
                            nm.h3(new xna((Object) null, document2, ki6.a0(null, null, 2131749484, str), (byte) 16));
                            return;
                        }
                        return;
                    }
                    int i4 = i2;
                    o5b v = o5b.v(i4, false);
                    long j2 = e;
                    v.M(j2);
                    d28.z(i4, tL_starGiftUnique.slug, false, null);
                    nm.h3(new xna(new y57((byte) 3, j2), document2, ki6.M0(2131749980, null), (byte) 16));
                }
            };
        }
        F.j(qzcVar, this.f, rfdVar, bg7Var, d8fVar);
    }
}
