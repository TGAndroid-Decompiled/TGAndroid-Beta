package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class ebb implements qhe {
    public final geb a;
    public final long b;
    public final f31 c;
    public final long d;
    public final TL_stars.TL_starGiftUnique e;
    public final TL_wallet.nftItem f;
    public final b85 g;
    public final boolean h;
    public final String i;

    public ebb(geb gebVar, long j, f31 f31Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, b85 b85Var, boolean z, String str) {
        this.a = gebVar;
        this.b = j;
        this.c = f31Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = b85Var;
        this.h = z;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.User user;
        qoc qocVar = (qoc) obj;
        long max = Math.max(0L, this.b) + qocVar.amount;
        geb gebVar = this.a;
        int i = (c.F(gebVar.a).C() > max ? 1 : (c.F(gebVar.a).C() == max ? 0 : -1));
        f31 f31Var = this.c;
        qhe qheVar = null;
        if (i < 0) {
            f31Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gebVar.K0, gebVar.getContext());
            String M0 = qo6.M0(2131742508, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.V(null, null, 2131742507, c.t(max, false));
            alertDialog$Builder.g(qo6.M0(2131742506, null), null);
            alertDialog$Builder.j(qo6.M0(2131742350, null), new cbb(gebVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        if (j > 0) {
            user = kq7.w1(gebVar.a).b2(Long.valueOf(j));
        } else {
            user = null;
        }
        final long e = mfe.h(gebVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i2 = gebVar.a;
        c F = c.F(i2);
        mn7 mn7Var = new mn7(gebVar, f31Var, this.g, (byte) 13);
        int i3 = (j > e ? 1 : (j == e ? 0 : -1));
        final boolean z = this.h;
        final String str = this.i;
        if (i3 != 0) {
            if (!z) {
                qheVar = new qhe() {
                    @Override
                    public final void a(Object obj2) {
                        Object a0;
                        Boolean bool = (Boolean) obj2;
                        if (bool.booleanValue()) {
                            sgb.v(i2, false).M(e);
                        }
                        boolean booleanValue = bool.booleanValue();
                        String str2 = str;
                        if (booleanValue) {
                            a0 = an.X2(qo6.a0(null, null, 2131749764, str2, dm3.s(j)));
                        } else {
                            a0 = qo6.a0(null, null, 2131749484, str2);
                        }
                        an.h3(new kta((Object) null, document, a0, (byte) 17));
                    }
                };
            }
        } else {
            qheVar = new qhe() {
                @Override
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (!z) {
                            an.h3(new kta((Object) null, document2, qo6.a0(null, null, 2131749484, str), (byte) 17));
                            return;
                        }
                        return;
                    }
                    int i4 = i2;
                    sgb v = sgb.v(i4, false);
                    long j2 = e;
                    v.M(j2);
                    u98.z(i4, tL_starGiftUnique.slug, false, null);
                    an.h3(new kta(new vc7((byte) 3, j2), document2, qo6.M0(2131749980, null), (byte) 17));
                }
            };
        }
        F.j(user, this.f, qocVar, mn7Var, qheVar);
    }
}
