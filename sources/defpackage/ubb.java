package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class ubb implements kyc {
    public final meb a;
    public final long b;
    public final l31 c;
    public final long d;
    public final TL_stars.TL_starGiftUnique e;
    public final TL_wallet.nftItem f;
    public final g85 g;
    public final boolean h;
    public final String i;

    public ubb(meb mebVar, long j, l31 l31Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, g85 g85Var, boolean z, String str) {
        this.a = mebVar;
        this.b = j;
        this.c = l31Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = g85Var;
        this.h = z;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.User user;
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        meb mebVar = this.a;
        int i = (c.F(mebVar.a).C() > max ? 1 : (c.F(mebVar.a).C() == max ? 0 : -1));
        l31 l31Var = this.c;
        kyc kycVar = null;
        if (i < 0) {
            l31Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mebVar.K0, mebVar.getContext());
            String M0 = xo6.M0(2131742505, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.V(null, null, 2131742504, c.t(max, false));
            alertDialog$Builder.g(xo6.M0(2131742503, null), null);
            alertDialog$Builder.j(xo6.M0(2131742347, null), new lbb(mebVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        if (j > 0) {
            user = pq7.v1(mebVar.a).a2(Long.valueOf(j));
        } else {
            user = null;
        }
        final long e = hwc.h(mebVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i2 = mebVar.a;
        c F = c.F(i2);
        n18 n18Var = new n18(mebVar, l31Var, this.g, (byte) 12);
        int i3 = (j > e ? 1 : (j == e ? 0 : -1));
        final boolean z = this.h;
        final String str = this.i;
        if (i3 != 0) {
            if (!z) {
                kycVar = new kyc() {
                    @Override
                    public final void a(Object obj2) {
                        Object a0;
                        Boolean bool = (Boolean) obj2;
                        if (bool.booleanValue()) {
                            ygb.v(i2, false).M(e);
                        }
                        boolean booleanValue = bool.booleanValue();
                        String str2 = str;
                        if (booleanValue) {
                            a0 = cn.W2(xo6.a0(null, null, 2131749765, str2, km3.s(j)));
                        } else {
                            a0 = xo6.a0(null, null, 2131749481, str2);
                        }
                        cn.g3(new sta((Object) null, document, a0, (byte) 17));
                    }
                };
            }
        } else {
            kycVar = new kyc() {
                @Override
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (!z) {
                            cn.g3(new sta((Object) null, document2, xo6.a0(null, null, 2131749481, str), (byte) 17));
                            return;
                        }
                        return;
                    }
                    int i4 = i2;
                    ygb v = ygb.v(i4, false);
                    long j2 = e;
                    v.M(j2);
                    z98.z(i4, tL_starGiftUnique.slug, false, null);
                    cn.g3(new sta(new dd7((byte) 3, j2), document2, xo6.M0(2131749981, null), (byte) 17));
                }
            };
        }
        F.j(user, this.f, stargiftdepositpayload, n18Var, kycVar);
    }
}
