package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class vab implements cxc {
    public final ndb a;
    public final long b;
    public final j31 c;
    public final long d;
    public final TL_stars.TL_starGiftUnique e;
    public final TL_wallet.nftItem f;
    public final e85 g;
    public final boolean h;
    public final String i;

    public vab(ndb ndbVar, long j, j31 j31Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, e85 e85Var, boolean z, String str) {
        this.a = ndbVar;
        this.b = j;
        this.c = j31Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = e85Var;
        this.h = z;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.User user;
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        ndb ndbVar = this.a;
        int i = (c.F(ndbVar.a).C() > max ? 1 : (c.F(ndbVar.a).C() == max ? 0 : -1));
        j31 j31Var = this.c;
        cxc cxcVar = null;
        if (i < 0) {
            j31Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ndbVar.K0, ndbVar.getContext());
            String M0 = uo6.M0(2131742508, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.V(null, null, 2131742507, c.t(max, false));
            alertDialog$Builder.g(uo6.M0(2131742506, null), null);
            alertDialog$Builder.j(uo6.M0(2131742350, null), new mab(ndbVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        if (j > 0) {
            user = cq7.w1(ndbVar.a).b2(Long.valueOf(j));
        } else {
            user = null;
        }
        final long e = yuc.h(ndbVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i2 = ndbVar.a;
        c F = c.F(i2);
        z08 z08Var = new z08(ndbVar, j31Var, this.g, (byte) 12);
        int i3 = (j > e ? 1 : (j == e ? 0 : -1));
        final boolean z = this.h;
        final String str = this.i;
        if (i3 != 0) {
            if (!z) {
                cxcVar = new cxc() {
                    @Override
                    public final void a(Object obj2) {
                        Object a0;
                        Boolean bool = (Boolean) obj2;
                        if (bool.booleanValue()) {
                            zfb.v(i2, false).M(e);
                        }
                        boolean booleanValue = bool.booleanValue();
                        String str2 = str;
                        if (booleanValue) {
                            a0 = cn.W2(uo6.a0(null, null, 2131749764, str2, im3.s(j)));
                        } else {
                            a0 = uo6.a0(null, null, 2131749484, str2);
                        }
                        cn.g3(new pxa((Object) null, document, a0, (byte) 16));
                    }
                };
            }
        } else {
            cxcVar = new cxc() {
                @Override
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (!z) {
                            cn.g3(new pxa((Object) null, (Object) document2, (Object) uo6.a0(null, null, 2131749484, str), (byte) 16));
                            return;
                        }
                        return;
                    }
                    int i4 = i2;
                    zfb v = zfb.v(i4, false);
                    long j2 = e;
                    v.M(j2);
                    b98.z(i4, tL_starGiftUnique.slug, false, null);
                    cn.g3(new pxa((Object) new oc7((byte) 3, j2), (Object) document2, (Object) uo6.M0(2131749980, null), (byte) 16));
                }
            };
        }
        F.j(user, this.f, stargiftdepositpayload, z08Var, cxcVar);
    }
}
