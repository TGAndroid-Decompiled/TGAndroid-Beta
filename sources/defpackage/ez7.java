package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class ez7 implements d8f {
    public final byte a = 1;
    public final Context b;
    public final int c;
    public final wie d;
    public final Object e;
    public final TLObject f;
    public final Object g;
    public final Object h;

    public ez7(Context context, int i, dec decVar, sfd sfdVar, ma5 ma5Var, wie wieVar, u41 u41Var) {
        this.b = context;
        this.c = i;
        this.e = decVar;
        this.f = sfdVar;
        this.g = ma5Var;
        this.d = wieVar;
        this.h = u41Var;
    }

    @Override
    public final void a(Object obj) {
        byte b;
        String a0;
        String M0;
        byte b2 = this.a;
        Object obj2 = this.h;
        Object obj3 = this.g;
        TLObject tLObject = this.f;
        Object obj4 = this.e;
        switch (b2) {
            case 0:
                String str = (String) obj;
                ze zeVar = new ze(3, null, this.b);
                zeVar.r(200L);
                ?? tLMethod = new TLMethod();
                ((String[]) obj4)[0] = str;
                tLMethod.match_code = str;
                tLMethod.url = ((h2e) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(tLMethod, new lc((byte) 0), new ew0(zeVar, (qb5) obj3, (String) obj2, this.d, (byte) 14));
                return;
            default:
                final dec decVar = (dec) obj4;
                sfd sfdVar = (sfd) tLObject;
                final ma5 ma5Var = (ma5) obj3;
                final u41 u41Var = (u41) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = sfdVar.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, decVar.amount - j);
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i > 0) {
                    b = 0;
                    a0 = ki6.a0(null, null, 2131749411, d28.n(j), d28.n(max));
                } else {
                    b = 0;
                    a0 = ki6.a0(null, null, 2131749409, d28.n(max));
                }
                SpannableStringBuilder X2 = nm.X2(a0);
                if (i > 0) {
                    String n = d28.n(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = n;
                    M0 = ki6.a0(null, null, 2131749410, objArr);
                } else {
                    M0 = ki6.M0(2131749413, null);
                }
                TL_wallet.walletOnchainGiftActionOfferCancel walletonchaingiftactionoffercancel = new TL_wallet.walletOnchainGiftActionOfferCancel();
                walletonchaingiftactionoffercancel.offer_address = decVar.offer_address;
                int i2 = walletonchaingiftactionoffercancel.flags;
                walletonchaingiftactionoffercancel.flags = i2 | 2;
                walletonchaingiftactionoffercancel.price = decVar.amount;
                walletonchaingiftactionoffercancel.refund_amount = max;
                long j2 = sfdVar.fine;
                if (j2 > 0) {
                    walletonchaingiftactionoffercancel.flags = i2 | 6;
                    walletonchaingiftactionoffercancel.fine = j2;
                }
                TL_stars.StarGift starGift = decVar.gift;
                ma5Var.h = walletonchaingiftactionoffercancel;
                ma5Var.i = starGift;
                final long j3 = decVar.offer_id;
                final boolean[] zArr = new boolean[1];
                l18.j(j3, Long.MAX_VALUE);
                final wie wieVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, wieVar, context);
                g18 g18Var = new g18(zArr, j3, b3);
                ze zeVar2 = alertDialog$Builder.a;
                zeVar2.setOnDismissListener(g18Var);
                zeVar2.V = ki6.M0(2131749407, null);
                zeVar2.X = X2;
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                final int i3 = this.c;
                alertDialog$Builder.j(M0, new re() {
                    @Override
                    public final void u(ze zeVar3, int i4) {
                        ma5 ma5Var2 = ma5Var;
                        Context context2 = context;
                        int i5 = i3;
                        wie wieVar2 = wieVar;
                        if (!c18.U0(context2, i5, wieVar2, ma5Var2.b + longValue, 2131749476)) {
                            return;
                        }
                        d21 h = zeVar3.h(i4, true, true);
                        h.d();
                        jg7 jg7Var = new jg7(new boolean[1], h, zeVar3, (byte) 28);
                        zArr[0] = true;
                        HashSet hashSet = l18.b;
                        long j4 = j3;
                        hashSet.add(Long.valueOf(j4));
                        l18.j(j4, 300000L);
                        c.F(i5).w0(ma5Var2, new nh1(j4, jg7Var, context2, i5, wieVar2, u41Var), new wze(jg7Var, j4, decVar, (byte) 5), new tu(j4, jg7Var, (byte) 22));
                    }
                });
                alertDialog$Builder.o();
                return;
        }
    }

    public ez7(Context context, String[] strArr, h2e h2eVar, int i, qb5 qb5Var, String str, wie wieVar) {
        this.b = context;
        this.e = strArr;
        this.f = h2eVar;
        this.c = i;
        this.g = qb5Var;
        this.h = str;
        this.d = wieVar;
    }
}
