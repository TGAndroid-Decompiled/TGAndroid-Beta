package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class nza implements fkc {
    public final d2b a;
    public final long b;
    public final k11 c;
    public final long d;
    public final TL_stars.TL_starGiftUnique e;
    public final TL_wallet.nftItem f;
    public final t05 g;
    public final boolean h;
    public final String i;

    public nza(d2b d2bVar, long j, k11 k11Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, t05 t05Var, boolean z, String str) {
        this.a = d2bVar;
        this.b = j;
        this.c = k11Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = t05Var;
        this.h = z;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.User user;
        fkc fkcVar;
        String message;
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        d2b d2bVar = this.a;
        int i = (c.D(d2bVar.a).A() > max ? 1 : (c.D(d2bVar.a).A() == max ? 0 : -1));
        k11 k11Var = this.c;
        ty1 ty1Var = null;
        if (i < 0) {
            k11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d2bVar.H0, d2bVar.getContext());
            String M0 = ag6.M0(2131742657, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.V(null, null, 2131742656, c.r(max, false));
            alertDialog$Builder.g(ag6.M0(2131742655, null), null);
            alertDialog$Builder.j(ag6.M0(2131742503, null), new eza(d2bVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        if (j > 0) {
            user = kh7.s1(d2bVar.a).X1(Long.valueOf(j));
        } else {
            user = null;
        }
        final long e = nic.h(d2bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i2 = d2bVar.a;
        c D = c.D(i2);
        xr7 xr7Var = new xr7(d2bVar, k11Var, this.g, (byte) 10);
        int i3 = (j > e ? 1 : (j == e ? 0 : -1));
        final boolean z = this.h;
        final String str = this.i;
        if (i3 != 0) {
            if (z) {
                fkcVar = null;
            } else {
                fkcVar = new fkc() {
                    @Override
                    public final void a(Object obj2) {
                        Object a0;
                        Boolean bool = (Boolean) obj2;
                        if (bool.booleanValue()) {
                            o4b.v(i2, false).M(e);
                        }
                        boolean booleanValue = bool.booleanValue();
                        String str2 = str;
                        if (booleanValue) {
                            a0 = pl.U2(ag6.a0(null, null, 2131749836, str2, uh3.s(j)));
                        } else {
                            a0 = ag6.a0(null, null, 2131749573, str2);
                        }
                        pl.e3(new mza((Object) null, document, a0, (byte) 3));
                    }
                };
            }
        } else {
            fkcVar = new fkc() {
                @Override
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (!z) {
                            pl.e3(new mza((Object) null, document2, ag6.a0(null, null, 2131749573, str), (byte) 3));
                            return;
                        }
                        return;
                    }
                    int i4 = i2;
                    o4b v = o4b.v(i4, false);
                    long j2 = e;
                    v.M(j2);
                    String str2 = tL_starGiftUnique.slug;
                    HashMap hashMap = pz7.a;
                    if (!TextUtils.isEmpty(str2)) {
                        pl.f3(new np1(i4, 0, str2, false), pz7.c[0]);
                    }
                    pl.e3(new mza(new b47((byte) 4, j2), document2, ag6.M0(2131750053, null), (byte) 3));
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
            a95 i4 = c.i(stargiftdepositpayload);
            if (fkcVar != null) {
                ty1Var = new ty1(D, fkcVar, (byte) 27);
            }
            D.r0(user, str3, 0L, null, null, this.f, null, xr7Var, ty1Var, i4, null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            if (e2.getMessage() == null) {
                message = "NULL_ERROR";
            } else {
                message = e2.getMessage();
            }
            xr7Var.a(message);
        }
    }
}
