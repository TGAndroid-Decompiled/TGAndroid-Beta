package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class sua implements gfc {
    public final kxa a;
    public final long b;
    public final m01 c;
    public final long d;
    public final TL_stars.TL_starGiftUnique e;
    public final TL_wallet.nftItem f;
    public final yx4 g;
    public final boolean h;
    public final String i;

    public sua(kxa kxaVar, long j, m01 m01Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, yx4 yx4Var, boolean z, String str) {
        this.a = kxaVar;
        this.b = j;
        this.c = m01Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = yx4Var;
        this.h = z;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.User user;
        gfc gfcVar;
        String message;
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        kxa kxaVar = this.a;
        int i = (c.C(kxaVar.a).z() > max ? 1 : (c.C(kxaVar.a).z() == max ? 0 : -1));
        m01 m01Var = this.c;
        ux1 ux1Var = null;
        if (i < 0) {
            m01Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kxaVar.J0, kxaVar.getContext());
            String M0 = sc6.M0(2131742708, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.V(null, null, 2131742707, c.r(max, false));
            alertDialog$Builder.g(sc6.M0(2131742706, null), null);
            alertDialog$Builder.j(sc6.M0(2131742613, null), new kua(kxaVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        if (j > 0) {
            user = ce7.s1(kxaVar.a).X1(Long.valueOf(j));
        } else {
            user = null;
        }
        final long e = pdc.h(kxaVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i2 = kxaVar.a;
        c C = c.C(i2);
        uu7 uu7Var = new uu7(kxaVar, m01Var, this.g, (byte) 9);
        int i3 = (j > e ? 1 : (j == e ? 0 : -1));
        final boolean z = this.h;
        final String str = this.i;
        if (i3 != 0) {
            if (z) {
                gfcVar = null;
            } else {
                gfcVar = new gfc() {
                    @Override
                    public final void a(Object obj2) {
                        Object a0;
                        Boolean bool = (Boolean) obj2;
                        if (bool.booleanValue()) {
                            wza.v(i2, false).M(e);
                        }
                        boolean booleanValue = bool.booleanValue();
                        String str2 = str;
                        if (booleanValue) {
                            a0 = gl.T2(sc6.a0(null, null, 2131749836, str2, fg3.s(j)));
                        } else {
                            a0 = sc6.a0(null, null, 2131749573, str2);
                        }
                        gl.d3(new dva((Object) null, document, a0, (byte) 1));
                    }
                };
            }
        } else {
            gfcVar = new gfc() {
                @Override
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (!z) {
                            gl.d3(new dva((Object) null, document2, sc6.a0(null, null, 2131749573, str), (byte) 1));
                            return;
                        }
                        return;
                    }
                    int i4 = i2;
                    wza v = wza.v(i4, false);
                    long j2 = e;
                    v.M(j2);
                    String str2 = tL_starGiftUnique.slug;
                    HashMap hashMap = ev7.a;
                    if (!TextUtils.isEmpty(str2)) {
                        gl.e3(new po1(i4, 0, str2, false), ev7.c[0]);
                    }
                    gl.d3(new dva(new x07((byte) 4, j2), document2, sc6.M0(2131750053, null), (byte) 1));
                }
            };
        }
        try {
            int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
            String str2 = stargiftdepositpayload.nft_address;
            if (indexOf >= 0) {
                str2 = c.f0(str2, true);
            }
            String str3 = str2;
            w55 i4 = c.i(stargiftdepositpayload);
            if (gfcVar != null) {
                ux1Var = new ux1(C, gfcVar, (byte) 27);
            }
            C.o0(user, str3, 0L, null, null, this.f, null, uu7Var, ux1Var, i4, null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            if (e2.getMessage() == null) {
                message = "NULL_ERROR";
            } else {
                message = e2.getMessage();
            }
            uu7Var.a(message);
        }
    }
}
