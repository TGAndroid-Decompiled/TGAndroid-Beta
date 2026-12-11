package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class m0b implements xkc {
    public final d3b a;
    public final long b;
    public final u11 c;
    public final long d;
    public final TL_stars.TL_starGiftUnique e;
    public final TL_wallet.nftItem f;
    public final d25 g;
    public final boolean h;
    public final String i;

    public m0b(d3b d3bVar, long j, u11 u11Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, d25 d25Var, boolean z, String str) {
        this.a = d3bVar;
        this.b = j;
        this.c = u11Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = d25Var;
        this.h = z;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.User user;
        xkc xkcVar;
        String message;
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        d3b d3bVar = this.a;
        int i = (c.D(d3bVar.a).A() > max ? 1 : (c.D(d3bVar.a).A() == max ? 0 : -1));
        u11 u11Var = this.c;
        tx1 tx1Var = null;
        if (i < 0) {
            u11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d3bVar.H0, d3bVar.getContext());
            String M0 = jh6.M0(2131742635, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.V(null, null, 2131742634, c.r(max, false));
            alertDialog$Builder.g(jh6.M0(2131742633, null), null);
            alertDialog$Builder.j(jh6.M0(2131742481, null), new c0b(d3bVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        if (j > 0) {
            user = li7.s1(d3bVar.a).X1(Long.valueOf(j));
        } else {
            user = null;
        }
        final long e = djc.h(d3bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i2 = d3bVar.a;
        c D = c.D(i2);
        xs7 xs7Var = new xs7(d3bVar, u11Var, this.g, (byte) 11);
        int i3 = (j > e ? 1 : (j == e ? 0 : -1));
        final boolean z = this.h;
        final String str = this.i;
        if (i3 != 0) {
            if (z) {
                xkcVar = null;
            } else {
                xkcVar = new xkc() {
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
                            a0 = am.V2(jh6.a0(null, null, 2131749839, str2, fi3.s(j)));
                        } else {
                            a0 = jh6.a0(null, null, 2131749560, str2);
                        }
                        am.f3(new j0b((Object) null, document, a0, (byte) 4));
                    }
                };
            }
        } else {
            xkcVar = new xkc() {
                @Override
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (!z) {
                            am.f3(new j0b((Object) null, document2, jh6.a0(null, null, 2131749560, str), (byte) 4));
                            return;
                        }
                        return;
                    }
                    int i4 = i2;
                    o5b v = o5b.v(i4, false);
                    long j2 = e;
                    v.M(j2);
                    String str2 = tL_starGiftUnique.slug;
                    HashMap hashMap = q08.a;
                    if (!TextUtils.isEmpty(str2)) {
                        am.g3(new vp1(i4, 0, str2, false), q08.c[0]);
                    }
                    am.f3(new j0b(new z47((byte) 3, j2), document2, jh6.M0(2131750055, null), (byte) 4));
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
            ka5 i4 = c.i(stargiftdepositpayload);
            if (xkcVar != null) {
                tx1Var = new tx1(D, xkcVar, (byte) 28);
            }
            D.r0(user, str3, 0L, null, null, this.f, null, xs7Var, tx1Var, i4, null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            if (e2.getMessage() == null) {
                message = "NULL_ERROR";
            } else {
                message = e2.getMessage();
            }
            xs7Var.a(message);
        }
    }
}
