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
public final class tt7 implements cnc {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public tt7(Object obj, long j, int i, byte b) {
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
                ((vt7) obj2).f0(i, j, (TLRPC.TL_error) obj);
                return;
            case 1:
                d28 d28Var = (d28) obj2;
                Long l = (Long) obj;
                if (!d28Var.I) {
                    final Context context = d28Var.getContext();
                    final int i2 = d28Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = d28Var.h1;
                    final long j2 = d28Var.i1;
                    long longValue = l.longValue();
                    final cyb cybVar = d28Var.H0;
                    o61 o61Var = d28Var.r1;
                    Objects.requireNonNull(o61Var);
                    final ob7 ob7Var = new ob7(o61Var, (byte) 8);
                    final m41 m41Var = new m41(d28Var.c, d28Var.H0);
                    final b28 b28Var = new b28(d28Var, (byte) 1);
                    final b28 b28Var2 = new b28(d28Var, (byte) 2);
                    HashMap hashMap = g18.a;
                    TL_stars.sendStarGiftOnchainOffer sendstargiftonchainoffer = new TL_stars.sendStarGiftOnchainOffer();
                    sendstargiftonchainoffer.slug = tL_starGiftUnique.slug;
                    final long j3 = this.b;
                    sendstargiftonchainoffer.amount = j3;
                    sendstargiftonchainoffer.duration = i;
                    sendstargiftonchainoffer.random_id = longValue;
                    y18.j(tL_starGiftUnique);
                    ob7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendstargiftonchainoffer, new tc((byte) 0), new vmc() {
                        @Override
                        public final void a(Object obj3, Object obj4) {
                            String str;
                            String a0;
                            ?? r9;
                            cyb cybVar2;
                            long j4;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj3;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                            ob7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            cyb cybVar3 = cybVar;
                            m41 m41Var2 = m41Var;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                z85 p = g18.p(context2, cybVar3, m41Var2, i3, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    return;
                                }
                                String j5 = y18.j(tL_starGiftUnique2);
                                x08 x08Var = new x08(context2, i3, tL_starGiftUnique2, cybVar3);
                                long j6 = j2;
                                if (j6 != 0) {
                                    str = si3.r(i3, j6);
                                } else {
                                    str = null;
                                }
                                String M0 = ki6.M0(2131749534, null);
                                if (!TextUtils.isEmpty(str)) {
                                    a0 = ki6.a0(null, null, 2131749535, str, j5);
                                } else {
                                    a0 = ki6.a0(null, null, 2131749536, j5);
                                }
                                x08Var.b1(bm.V2(a0), M0);
                                int h = y18.h(tL_starGiftUnique2);
                                long j7 = j3;
                                long r = y18.r(h, j7);
                                long j8 = p.b;
                                long j9 = ((j8 + 99999) / 100000) * 100000;
                                long max = Math.max(0L, j9 - j7);
                                String M02 = ki6.M0(2131749501, null);
                                SpannableStringBuilder l2 = y18.l(j7 - r);
                                ptb ptbVar = x08Var.U1;
                                ptbVar.g(M02, l2, null, null);
                                if (r > 0) {
                                    cybVar2 = cybVar3;
                                    r9 = 0;
                                    ptbVar.g(ki6.M0(2131749503, null), TextUtils.concat(y18.l(r), " ", l61.b(y18.i(h), null, cybVar2, null)), null, null);
                                } else {
                                    r9 = 0;
                                    cybVar2 = cybVar3;
                                }
                                if (j8 > j7) {
                                    ptbVar.g(ki6.M0(2131749468, r9), y18.l(max), r9, r9);
                                }
                                ptbVar.g(ki6.M0(2131749502, r9), y18.l(j9), r9, r9);
                                ptbVar.g(ki6.M0(2131749460, r9), j5, r9, r9);
                                int i4 = tL_payments_starGiftOnchainOfferTx.expires_at;
                                if (i4 > 0) {
                                    j4 = r;
                                    ptbVar.g(ki6.M0(2131749504, r9), ki6.x(i4, true), r9, r9);
                                } else {
                                    j4 = r;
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
                                x08Var.a1(bm.V2(ki6.M0(2131749507, null)));
                                x08Var.l2 = 2131749542;
                                x08Var.Z0(p);
                                x08Var.o2 = new yc5(b28Var2, p, i4, (byte) 22);
                                x08Var.X0(new da7(b28Var, (byte) 28), new ob7(tL_starGiftUnique2, (byte) 7), new y08(context2, i3, cybVar2, x08Var, (byte) 1));
                                x08Var.show();
                                return;
                            }
                            if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                String str2 = tL_starGiftUnique2.slug;
                                cm7 a02 = cm7.a0(i3);
                                a02.a.b(new il7(a02, str2, (byte) 1));
                            }
                            y18.w(context2, i3, cybVar3, m41Var2, tL_error, null);
                        }
                    });
                    return;
                }
                return;
            default:
                ((tsa) obj2).H0(i, j, (ArrayList) obj);
                return;
        }
    }
}
