package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class awa implements ngc {
    public final sya a;
    public final long b;
    public final m01 c;
    public final long d;
    public final TL_stars.TL_starGiftUnique e;
    public final TL_wallet.nftItem f;
    public final ty4 g;
    public final boolean h;
    public final String i;

    public awa(sya syaVar, long j, m01 m01Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, ty4 ty4Var, boolean z, String str) {
        this.a = syaVar;
        this.b = j;
        this.c = m01Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = ty4Var;
        this.h = z;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.User user;
        ngc ngcVar;
        String message;
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        sya syaVar = this.a;
        int i = (c.D(syaVar.a).A() > max ? 1 : (c.D(syaVar.a).A() == max ? 0 : -1));
        m01 m01Var = this.c;
        ux1 ux1Var = null;
        if (i < 0) {
            m01Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, syaVar.J0, syaVar.getContext());
            String M0 = xd6.M0(2131742708, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.V(null, null, 2131742707, c.r(max, false));
            alertDialog$Builder.g(xd6.M0(2131742706, null), null);
            alertDialog$Builder.j(xd6.M0(2131742554, null), new sva(syaVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        if (j > 0) {
            user = ef7.s1(syaVar.a).X1(Long.valueOf(j));
        } else {
            user = null;
        }
        final long e = wec.h(syaVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i2 = syaVar.a;
        c D = c.D(i2);
        jp7 jp7Var = new jp7(syaVar, m01Var, this.g, (byte) 10);
        int i3 = (j > e ? 1 : (j == e ? 0 : -1));
        final boolean z = this.h;
        final String str = this.i;
        if (i3 != 0) {
            if (z) {
                ngcVar = null;
            } else {
                ngcVar = new ngc() {
                    @Override
                    public final void a(Object obj2) {
                        Object a0;
                        Boolean bool = (Boolean) obj2;
                        if (bool.booleanValue()) {
                            e1b.v(i2, false).M(e);
                        }
                        boolean booleanValue = bool.booleanValue();
                        String str2 = str;
                        if (booleanValue) {
                            a0 = hl.T2(xd6.a0(null, null, 2131749836, str2, ig3.s(j)));
                        } else {
                            a0 = xd6.a0(null, null, 2131749573, str2);
                        }
                        hl.d3(new lwa((Object) null, document, a0, (byte) 1));
                    }
                };
            }
        } else {
            ngcVar = new ngc() {
                @Override
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (!z) {
                            hl.d3(new lwa((Object) null, document2, xd6.a0(null, null, 2131749573, str), (byte) 1));
                            return;
                        }
                        return;
                    }
                    int i4 = i2;
                    e1b v = e1b.v(i4, false);
                    long j2 = e;
                    v.M(j2);
                    String str2 = tL_starGiftUnique.slug;
                    HashMap hashMap = lw7.a;
                    if (!TextUtils.isEmpty(str2)) {
                        hl.e3(new po1(i4, 0, str2, false), lw7.c[0]);
                    }
                    hl.d3(new lwa(new y17((byte) 4, j2), document2, xd6.M0(2131750053, null), (byte) 1));
                }
            };
        }
        try {
            int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
            String str2 = stargiftdepositpayload.nft_address;
            if (indexOf >= 0) {
                str2 = c.i0(str2, true);
            }
            String str3 = str2;
            z65 i4 = c.i(stargiftdepositpayload);
            if (ngcVar != null) {
                ux1Var = new ux1(D, ngcVar, (byte) 27);
            }
            D.r0(user, str3, 0L, null, null, this.f, null, jp7Var, ux1Var, i4, null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            if (e2.getMessage() == null) {
                message = "NULL_ERROR";
            } else {
                message = e2.getMessage();
            }
            jp7Var.a(message);
        }
    }
}
