package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class dt7 implements glc {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public dt7(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        int i = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((ft7) obj2).e0(i, j, (TLRPC.TL_error) obj);
                return;
            case 1:
                g18 g18Var = (g18) obj2;
                Long l = (Long) obj;
                if (!g18Var.I) {
                    final Context context = g18Var.getContext();
                    final int i2 = g18Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = g18Var.h1;
                    final long j2 = g18Var.i1;
                    long longValue = l.longValue();
                    final iwb iwbVar = g18Var.H0;
                    l61 l61Var = g18Var.r1;
                    Objects.requireNonNull(l61Var);
                    final io7 io7Var = new io7(l61Var, (byte) 6);
                    final m41 m41Var = new m41(g18Var.c, g18Var.H0);
                    final e18 e18Var = new e18(g18Var, (byte) 1);
                    final e18 e18Var2 = new e18(g18Var, (byte) 2);
                    HashMap hashMap = o08.a;
                    TL_stars.sendStarGiftOnchainOffer sendstargiftonchainoffer = new TL_stars.sendStarGiftOnchainOffer();
                    sendstargiftonchainoffer.slug = tL_starGiftUnique.slug;
                    final long j3 = this.b;
                    sendstargiftonchainoffer.amount = j3;
                    sendstargiftonchainoffer.duration = i;
                    sendstargiftonchainoffer.random_id = longValue;
                    b18.j(tL_starGiftUnique);
                    io7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendstargiftonchainoffer, new tc((byte) 0), new zkc() {
                        @Override
                        public final void a(Object obj3, Object obj4) {
                            String str;
                            String a0;
                            ?? r9;
                            iwb iwbVar2;
                            long j4;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj3;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                            io7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            iwb iwbVar3 = iwbVar;
                            m41 m41Var2 = m41Var;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                f85 p = o08.p(context2, iwbVar3, m41Var2, i3, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    return;
                                }
                                String j5 = b18.j(tL_starGiftUnique2);
                                f08 f08Var = new f08(context2, i3, tL_starGiftUnique2, iwbVar3);
                                long j6 = j2;
                                if (j6 != 0) {
                                    str = gi3.r(i3, j6);
                                } else {
                                    str = null;
                                }
                                String M0 = kh6.M0(2131749551, null);
                                if (!TextUtils.isEmpty(str)) {
                                    a0 = kh6.a0(null, null, 2131749552, str, j5);
                                } else {
                                    a0 = kh6.a0(null, null, 2131749553, j5);
                                }
                                f08Var.b1(bm.V2(a0), M0);
                                int h = b18.h(tL_starGiftUnique2);
                                long j7 = j3;
                                long q = b18.q(h, j7);
                                long j8 = p.b;
                                long j9 = ((j8 + 99999) / 100000) * 100000;
                                long max = Math.max(0L, j9 - j7);
                                String M02 = kh6.M0(2131749518, null);
                                SpannableStringBuilder k = b18.k(j7 - q);
                                urb urbVar = f08Var.U1;
                                urbVar.g(M02, k, null, null);
                                if (q > 0) {
                                    iwbVar2 = iwbVar3;
                                    r9 = 0;
                                    urbVar.g(kh6.M0(2131749520, null), TextUtils.concat(b18.k(q), " ", i61.b(b18.i(h), null, iwbVar2, null)), null, null);
                                } else {
                                    r9 = 0;
                                    iwbVar2 = iwbVar3;
                                }
                                if (j8 > j7) {
                                    urbVar.g(kh6.M0(2131749485, r9), b18.k(max), r9, r9);
                                }
                                urbVar.g(kh6.M0(2131749519, r9), b18.k(j9), r9, r9);
                                urbVar.g(kh6.M0(2131749477, r9), j5, r9, r9);
                                int i4 = tL_payments_starGiftOnchainOfferTx.expires_at;
                                if (i4 > 0) {
                                    j4 = q;
                                    urbVar.g(kh6.M0(2131749521, r9), kh6.x(i4, true), r9, r9);
                                } else {
                                    j4 = q;
                                }
                                TL_wallet.walletOnchainGiftActionOfferCreate walletonchaingiftactionoffercreate = new TL_wallet.walletOnchainGiftActionOfferCreate();
                                walletonchaingiftactionoffercreate.offer_address = tL_payments_starGiftOnchainOfferTx.offer_address;
                                if (!TextUtils.isEmpty(tL_starGiftUnique2.owner_address)) {
                                    walletonchaingiftactionoffercreate.flags |= 1;
                                    walletonchaingiftactionoffercreate.counterparty_address = tL_starGiftUnique2.owner_address;
                                }
                                walletonchaingiftactionoffercreate.price = j7;
                                walletonchaingiftactionoffercreate.amount = j8;
                                walletonchaingiftactionoffercreate.service_fee = j4;
                                if (i4 > 0) {
                                    walletonchaingiftactionoffercreate.flags |= 2;
                                    walletonchaingiftactionoffercreate.expires_at = i4;
                                }
                                p.h = walletonchaingiftactionoffercreate;
                                p.i = tL_starGiftUnique2;
                                f08Var.a1(bm.V2(kh6.M0(2131749524, null)));
                                f08Var.l2 = 2131749559;
                                f08Var.Z0(p);
                                f08Var.o2 = new yb5(e18Var2, p, i4, (byte) 21);
                                f08Var.X0(new o97(e18Var, (byte) 27), new io7(tL_starGiftUnique2, (byte) 5), new g08(context2, i3, iwbVar2, f08Var, (byte) 1));
                                f08Var.show();
                                return;
                            }
                            if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                String str2 = tL_starGiftUnique2.slug;
                                ml7 a02 = ml7.a0(i3);
                                a02.a.b(new sk7(a02, str2, (byte) 1));
                            }
                            b18.v(context2, i3, iwbVar3, m41Var2, tL_error, null);
                        }
                    });
                    return;
                }
                return;
            default:
                ((kra) obj2).H0(i, j, (ArrayList) obj);
                return;
        }
    }
}
