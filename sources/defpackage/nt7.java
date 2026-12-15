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
public final class nt7 implements qmc {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public nt7(Object obj, long j, int i, byte b) {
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
                ((pt7) obj2).f0(i, j, (TLRPC.TL_error) obj);
                return;
            case 1:
                x18 x18Var = (x18) obj2;
                Long l = (Long) obj;
                if (!x18Var.I) {
                    final Context context = x18Var.getContext();
                    final int i2 = x18Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = x18Var.h1;
                    final long j2 = x18Var.i1;
                    long longValue = l.longValue();
                    final rxb rxbVar = x18Var.H0;
                    o61 o61Var = x18Var.r1;
                    Objects.requireNonNull(o61Var);
                    final lc7 lc7Var = new lc7(o61Var, (byte) 7);
                    final m41 m41Var = new m41(x18Var.c, x18Var.H0);
                    final v18 v18Var = new v18(x18Var, (byte) 1);
                    final v18 v18Var2 = new v18(x18Var, (byte) 2);
                    HashMap hashMap = a18.a;
                    TL_stars.sendStarGiftOnchainOffer sendstargiftonchainoffer = new TL_stars.sendStarGiftOnchainOffer();
                    sendstargiftonchainoffer.slug = tL_starGiftUnique.slug;
                    final long j3 = this.b;
                    sendstargiftonchainoffer.amount = j3;
                    sendstargiftonchainoffer.duration = i;
                    sendstargiftonchainoffer.random_id = longValue;
                    s18.j(tL_starGiftUnique);
                    lc7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendstargiftonchainoffer, new tc((byte) 0), new jmc() {
                        @Override
                        public final void a(Object obj3, Object obj4) {
                            String str;
                            String a0;
                            r08 r08Var;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj3;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                            lc7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            rxb rxbVar2 = rxbVar;
                            m41 m41Var2 = m41Var;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                u85 p = a18.p(context2, rxbVar2, m41Var2, i3, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    return;
                                }
                                String j4 = s18.j(tL_starGiftUnique2);
                                r08 r08Var2 = new r08(context2, i3, tL_starGiftUnique2, rxbVar2);
                                long j5 = j2;
                                if (j5 != 0) {
                                    str = ri3.r(i3, j5);
                                } else {
                                    str = null;
                                }
                                String M0 = fi6.M0(2131749534, null);
                                if (!TextUtils.isEmpty(str)) {
                                    a0 = fi6.a0(null, null, 2131749535, str, j4);
                                } else {
                                    a0 = fi6.a0(null, null, 2131749536, j4);
                                }
                                r08Var2.b1(bm.V2(a0), M0);
                                int h = s18.h(tL_starGiftUnique2);
                                long j6 = j3;
                                long r = s18.r(h, j6);
                                long j7 = p.b;
                                long j8 = ((j7 + 99999) / 100000) * 100000;
                                long max = Math.max(0L, j8 - j6);
                                ?? r13 = 0;
                                String M02 = fi6.M0(2131749501, null);
                                SpannableStringBuilder l2 = s18.l(j6 - r);
                                ctb ctbVar = r08Var2.U1;
                                ctbVar.g(M02, l2, null, null);
                                if (r > 0) {
                                    r13 = 0;
                                    ctbVar.g(fi6.M0(2131749503, null), TextUtils.concat(s18.l(r), " ", l61.b(s18.i(h), null, rxbVar2, null)), null, null);
                                }
                                if (j7 > j6) {
                                    ctbVar.g(fi6.M0(2131749468, r13), s18.l(max), r13, r13);
                                }
                                ctbVar.g(fi6.M0(2131749502, r13), s18.l(j8), r13, r13);
                                ctbVar.g(fi6.M0(2131749460, r13), j4, r13, r13);
                                int i4 = tL_payments_starGiftOnchainOfferTx.expires_at;
                                if (i4 > 0) {
                                    r08Var = r08Var2;
                                    ctbVar.g(fi6.M0(2131749504, r13), fi6.x(i4, true), r13, r13);
                                } else {
                                    r08Var = r08Var2;
                                }
                                TL_wallet.walletOnchainGiftActionOfferCreate walletonchaingiftactionoffercreate = new TL_wallet.walletOnchainGiftActionOfferCreate();
                                walletonchaingiftactionoffercreate.offer_address = tL_payments_starGiftOnchainOfferTx.offer_address;
                                if (!TextUtils.isEmpty(tL_starGiftUnique2.owner_address)) {
                                    walletonchaingiftactionoffercreate.flags |= 1;
                                    walletonchaingiftactionoffercreate.counterparty_address = tL_starGiftUnique2.owner_address;
                                }
                                walletonchaingiftactionoffercreate.price = j6;
                                walletonchaingiftactionoffercreate.amount = j7;
                                walletonchaingiftactionoffercreate.service_fee = r;
                                if (i4 > 0) {
                                    walletonchaingiftactionoffercreate.flags |= 2;
                                    walletonchaingiftactionoffercreate.expires_at = i4;
                                }
                                p.h = walletonchaingiftactionoffercreate;
                                p.i = tL_starGiftUnique2;
                                r08 r08Var3 = r08Var;
                                r08Var3.a1(bm.V2(fi6.M0(2131749507, null)));
                                r08Var3.l2 = 2131749542;
                                r08Var3.Z0(p);
                                r08Var3.o2 = new tc5(v18Var2, p, i4, (byte) 21);
                                r08Var3.X0(new z97(v18Var, (byte) 27), new lc7(tL_starGiftUnique2, (byte) 6), new s08(context2, i3, rxbVar2, r08Var3, (byte) 1));
                                r08Var3.show();
                                return;
                            }
                            if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                String str2 = tL_starGiftUnique2.slug;
                                wl7 a02 = wl7.a0(i3);
                                a02.a.b(new xe7(a02, str2, (byte) 29));
                            }
                            s18.w(context2, i3, rxbVar2, m41Var2, tL_error, null);
                        }
                    });
                    return;
                }
                return;
            default:
                ((nsa) obj2).H0(i, j, (ArrayList) obj);
                return;
        }
    }
}
