package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class exa implements shc {
    public final wza a;
    public final long b;
    public final x01 c;
    public final long d;
    public final TL_stars.TL_starGiftUnique e;
    public final TL_wallet.nftItem f;
    public final qz4 g;
    public final boolean h;
    public final String i;

    public exa(wza wzaVar, long j, x01 x01Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, qz4 qz4Var, boolean z, String str) {
        this.a = wzaVar;
        this.b = j;
        this.c = x01Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = qz4Var;
        this.h = z;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.User user;
        shc shcVar;
        String message;
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        wza wzaVar = this.a;
        int i = (c.D(wzaVar.a).A() > max ? 1 : (c.D(wzaVar.a).A() == max ? 0 : -1));
        x01 x01Var = this.c;
        gy1 gy1Var = null;
        if (i < 0) {
            x01Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wzaVar.H0, wzaVar.getContext());
            String M0 = ve6.M0(2131742708, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ve6.V(null, null, 2131742707, c.r(max, false));
            alertDialog$Builder.g(ve6.M0(2131742706, null), null);
            alertDialog$Builder.j(ve6.M0(2131742554, null), new wwa(wzaVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        if (j > 0) {
            user = fg7.s1(wzaVar.a).X1(Long.valueOf(j));
        } else {
            user = null;
        }
        final long e = bgc.h(wzaVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i2 = wzaVar.a;
        c D = c.D(i2);
        lq7 lq7Var = new lq7(wzaVar, x01Var, this.g, (byte) 10);
        int i3 = (j > e ? 1 : (j == e ? 0 : -1));
        final boolean z = this.h;
        final String str = this.i;
        if (i3 != 0) {
            if (z) {
                shcVar = null;
            } else {
                shcVar = new shc() {
                    @Override
                    public final void a(Object obj2) {
                        Object a0;
                        Boolean bool = (Boolean) obj2;
                        if (bool.booleanValue()) {
                            i2b.v(i2, false).M(e);
                        }
                        boolean booleanValue = bool.booleanValue();
                        String str2 = str;
                        if (booleanValue) {
                            a0 = gl.T2(ve6.a0(null, null, 2131749836, str2, bh3.s(j)));
                        } else {
                            a0 = ve6.a0(null, null, 2131749573, str2);
                        }
                        gl.d3(new pxa((Object) null, document, a0, (byte) 0));
                    }
                };
            }
        } else {
            shcVar = new shc() {
                @Override
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (!z) {
                            gl.d3(new pxa((Object) null, document2, ve6.a0(null, null, 2131749573, str), (byte) 0));
                            return;
                        }
                        return;
                    }
                    int i4 = i2;
                    i2b v = i2b.v(i4, false);
                    long j2 = e;
                    v.M(j2);
                    String str2 = tL_starGiftUnique.slug;
                    HashMap hashMap = px7.a;
                    if (!TextUtils.isEmpty(str2)) {
                        gl.e3(new bp1(i4, 0, str2, false), px7.c[0]);
                    }
                    gl.d3(new pxa(new x27((byte) 4, j2), document2, ve6.M0(2131750053, null), (byte) 0));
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
            x75 i4 = c.i(stargiftdepositpayload);
            if (shcVar != null) {
                gy1Var = new gy1(D, shcVar, (byte) 27);
            }
            D.r0(user, str3, 0L, null, null, this.f, null, lq7Var, gy1Var, i4, null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            if (e2.getMessage() == null) {
                message = "NULL_ERROR";
            } else {
                message = e2.getMessage();
            }
            lq7Var.a(message);
        }
    }
}
