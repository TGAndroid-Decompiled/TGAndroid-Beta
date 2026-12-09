package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class r0b implements glc {
    public final h3b a;
    public final long b;
    public final u11 c;
    public final long d;
    public final TL_stars.TL_starGiftUnique e;
    public final TL_wallet.nftItem f;
    public final d25 g;
    public final boolean h;
    public final String i;

    public r0b(h3b h3bVar, long j, u11 u11Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, d25 d25Var, boolean z, String str) {
        this.a = h3bVar;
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
        glc glcVar;
        String message;
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        h3b h3bVar = this.a;
        int i = (c.D(h3bVar.a).A() > max ? 1 : (c.D(h3bVar.a).A() == max ? 0 : -1));
        u11 u11Var = this.c;
        xx1 xx1Var = null;
        if (i < 0) {
            u11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h3bVar.H0, h3bVar.getContext());
            String M0 = kh6.M0(2131742649, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.V(null, null, 2131742648, c.r(max, false));
            alertDialog$Builder.g(kh6.M0(2131742647, null), null);
            alertDialog$Builder.j(kh6.M0(2131742495, null), new j0b(h3bVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        if (j > 0) {
            user = xi7.s1(h3bVar.a).X1(Long.valueOf(j));
        } else {
            user = null;
        }
        final long e = njc.h(h3bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i2 = h3bVar.a;
        c D = c.D(i2);
        cg7 cg7Var = new cg7(h3bVar, u11Var, this.g, (byte) 12);
        int i3 = (j > e ? 1 : (j == e ? 0 : -1));
        final boolean z = this.h;
        final String str = this.i;
        if (i3 != 0) {
            if (z) {
                glcVar = null;
            } else {
                glcVar = new glc() {
                    @Override
                    public final void a(Object obj2) {
                        Object a0;
                        Boolean bool = (Boolean) obj2;
                        if (bool.booleanValue()) {
                            s5b.v(i2, false).M(e);
                        }
                        boolean booleanValue = bool.booleanValue();
                        String str2 = str;
                        if (booleanValue) {
                            a0 = bm.V2(kh6.a0(null, null, 2131749838, str2, gi3.s(j)));
                        } else {
                            a0 = kh6.a0(null, null, 2131749565, str2);
                        }
                        bm.f3(new n0b((Object) null, document, a0, (byte) 3));
                    }
                };
            }
        } else {
            glcVar = new glc() {
                @Override
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (!z) {
                            bm.f3(new n0b((Object) null, document2, kh6.a0(null, null, 2131749565, str), (byte) 3));
                            return;
                        }
                        return;
                    }
                    int i4 = i2;
                    s5b v = s5b.v(i4, false);
                    long j2 = e;
                    v.M(j2);
                    String str2 = tL_starGiftUnique.slug;
                    HashMap hashMap = b18.a;
                    if (!TextUtils.isEmpty(str2)) {
                        bm.g3(new xp1(i4, 0, str2, false), b18.c[0]);
                    }
                    bm.f3(new n0b(new l57((byte) 3, j2), document2, kh6.M0(2131750054, null), (byte) 3));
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
            la5 i4 = c.i(stargiftdepositpayload);
            if (glcVar != null) {
                xx1Var = new xx1(D, glcVar, (byte) 28);
            }
            D.r0(user, str3, 0L, null, null, this.f, null, cg7Var, xx1Var, i4, null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            if (e2.getMessage() == null) {
                message = "NULL_ERROR";
            } else {
                message = e2.getMessage();
            }
            cg7Var.a(message);
        }
    }
}
