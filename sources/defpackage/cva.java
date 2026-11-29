package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class cva implements rfc {
    public final sxa a;
    public final long b;
    public final l11 c;
    public final long d;
    public final TL_stars.TL_starGiftUnique e;
    public final TL_wallet.nftItem f;
    public final uy4 g;
    public final boolean h;
    public final String i;

    public cva(sxa sxaVar, long j, l11 l11Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, uy4 uy4Var, boolean z, String str) {
        this.a = sxaVar;
        this.b = j;
        this.c = l11Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = uy4Var;
        this.h = z;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.User user;
        rfc rfcVar;
        String message;
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        sxa sxaVar = this.a;
        int i = (c.C(sxaVar.a).z() > max ? 1 : (c.C(sxaVar.a).z() == max ? 0 : -1));
        l11 l11Var = this.c;
        ox1 ox1Var = null;
        if (i < 0) {
            l11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sxaVar.J0, sxaVar.getContext());
            String M0 = nd6.M0(2131742684, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.V(null, null, 2131742683, c.r(max, false));
            alertDialog$Builder.g(nd6.M0(2131742682, null), null);
            alertDialog$Builder.j(nd6.M0(2131742589, null), new tua(sxaVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        if (j > 0) {
            user = ye7.t1(sxaVar.a).Y1(Long.valueOf(j));
        } else {
            user = null;
        }
        final long e = aec.h(sxaVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i2 = sxaVar.a;
        c C = c.C(i2);
        e88 e88Var = new e88(sxaVar, l11Var, this.g, (byte) 8);
        int i3 = (j > e ? 1 : (j == e ? 0 : -1));
        final boolean z = this.h;
        final String str = this.i;
        if (i3 != 0) {
            if (z) {
                rfcVar = null;
            } else {
                rfcVar = new rfc() {
                    @Override
                    public final void a(Object obj2) {
                        CharSequence a0;
                        Boolean bool = (Boolean) obj2;
                        if (bool.booleanValue()) {
                            e0b.v(i2, false).M(e);
                        }
                        boolean booleanValue = bool.booleanValue();
                        String str2 = str;
                        if (booleanValue) {
                            a0 = hm.S2(nd6.a0(null, null, 2131749812, str2, fh3.s(j)));
                        } else {
                            a0 = nd6.a0(null, null, 2131749549, str2);
                        }
                        hm.c3(new cu9(null, document, a0));
                    }
                };
            }
        } else {
            rfcVar = new rfc() {
                @Override
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (!z) {
                            hm.c3(new cu9(null, document2, nd6.a0(null, null, 2131749549, str)));
                            return;
                        }
                        return;
                    }
                    int i4 = i2;
                    e0b v = e0b.v(i4, false);
                    long j2 = e;
                    v.M(j2);
                    String str2 = tL_starGiftUnique.slug;
                    HashMap hashMap = nv7.a;
                    if (!TextUtils.isEmpty(str2)) {
                        hm.d3(new np1(i4, 0, str2, false), nv7.c[0]);
                    }
                    hm.c3(new cu9(new q17((byte) 4, j2), document2, nd6.M0(2131750029, null)));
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
            r65 i4 = c.i(stargiftdepositpayload);
            if (rfcVar != null) {
                ox1Var = new ox1(C, rfcVar, (byte) 28);
            }
            C.o0(user, str3, 0L, null, null, this.f, null, e88Var, ox1Var, i4, null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            if (e2.getMessage() == null) {
                message = "NULL_ERROR";
            } else {
                message = e2.getMessage();
            }
            e88Var.a(message);
        }
    }
}
