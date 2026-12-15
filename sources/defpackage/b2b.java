package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class b2b implements cnc {
    public final v4b a;
    public final long b;
    public final u11 c;
    public final long d;
    public final TL_stars.TL_starGiftUnique e;
    public final TL_wallet.nftItem f;
    public final w25 g;
    public final boolean h;
    public final String i;

    public b2b(v4b v4bVar, long j, u11 u11Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, w25 w25Var, boolean z, String str) {
        this.a = v4bVar;
        this.b = j;
        this.c = u11Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = w25Var;
        this.h = z;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.User user;
        cnc cncVar;
        String message;
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        v4b v4bVar = this.a;
        int i = (c.D(v4bVar.a).A() > max ? 1 : (c.D(v4bVar.a).A() == max ? 0 : -1));
        u11 u11Var = this.c;
        ux1 ux1Var = null;
        if (i < 0) {
            u11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, v4bVar.H0, v4bVar.getContext());
            String M0 = ki6.M0(2131742618, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ki6.V(null, null, 2131742617, c.r(max, false));
            alertDialog$Builder.g(ki6.M0(2131742616, null), null);
            alertDialog$Builder.j(ki6.M0(2131742461, null), new t1b(v4bVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        if (j > 0) {
            user = oj7.s1(v4bVar.a).X1(Long.valueOf(j));
        } else {
            user = null;
        }
        final long e = ilc.h(v4bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i2 = v4bVar.a;
        c D = c.D(i2);
        au7 au7Var = new au7(v4bVar, u11Var, this.g, (byte) 11);
        int i3 = (j > e ? 1 : (j == e ? 0 : -1));
        final boolean z = this.h;
        final String str = this.i;
        if (i3 != 0) {
            if (z) {
                cncVar = null;
            } else {
                cncVar = new cnc() {
                    @Override
                    public final void a(Object obj2) {
                        Object a0;
                        Boolean bool = (Boolean) obj2;
                        if (bool.booleanValue()) {
                            g7b.v(i2, false).M(e);
                        }
                        boolean booleanValue = bool.booleanValue();
                        String str2 = str;
                        if (booleanValue) {
                            a0 = bm.V2(ki6.a0(null, null, 2131749835, str2, si3.s(j)));
                        } else {
                            a0 = ki6.a0(null, null, 2131749551, str2);
                        }
                        bm.f3(new mza((Object) null, document, a0, (byte) 6));
                    }
                };
            }
        } else {
            cncVar = new cnc() {
                @Override
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (!z) {
                            bm.f3(new mza((Object) null, document2, ki6.a0(null, null, 2131749551, str), (byte) 6));
                            return;
                        }
                        return;
                    }
                    int i4 = i2;
                    g7b v = g7b.v(i4, false);
                    long j2 = e;
                    v.M(j2);
                    String str2 = tL_starGiftUnique.slug;
                    HashMap hashMap = y18.a;
                    if (!TextUtils.isEmpty(str2)) {
                        bm.g3(new up1(i4, 0, str2, false), y18.c[0]);
                    }
                    bm.f3(new mza(new a67((byte) 3, j2), document2, ki6.M0(2131750051, null), (byte) 6));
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
            hb5 i4 = c.i(stargiftdepositpayload);
            if (cncVar != null) {
                ux1Var = new ux1(D, cncVar, (byte) 28);
            }
            D.s0(user, str3, 0L, null, null, this.f, null, au7Var, ux1Var, i4, null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            if (e2.getMessage() == null) {
                message = "NULL_ERROR";
            } else {
                message = e2.getMessage();
            }
            au7Var.a(message);
        }
    }
}
