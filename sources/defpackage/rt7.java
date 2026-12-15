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
public final class rt7 implements zmc {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public rt7(Object obj, long j, int i, byte b) {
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
                ((tt7) obj2).f0(i, j, (TLRPC.TL_error) obj);
                return;
            case 1:
                b28 b28Var = (b28) obj2;
                Long l = (Long) obj;
                if (!b28Var.I) {
                    final Context context = b28Var.getContext();
                    final int i2 = b28Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = b28Var.h1;
                    final long j2 = b28Var.i1;
                    long longValue = l.longValue();
                    final ayb aybVar = b28Var.H0;
                    o61 o61Var = b28Var.r1;
                    Objects.requireNonNull(o61Var);
                    final mb7 mb7Var = new mb7(o61Var, (byte) 8);
                    final m41 m41Var = new m41(b28Var.c, b28Var.H0);
                    final z18 z18Var = new z18(b28Var, (byte) 1);
                    final z18 z18Var2 = new z18(b28Var, (byte) 2);
                    HashMap hashMap = e18.a;
                    TL_stars.sendStarGiftOnchainOffer sendstargiftonchainoffer = new TL_stars.sendStarGiftOnchainOffer();
                    sendstargiftonchainoffer.slug = tL_starGiftUnique.slug;
                    final long j3 = this.b;
                    sendstargiftonchainoffer.amount = j3;
                    sendstargiftonchainoffer.duration = i;
                    sendstargiftonchainoffer.random_id = longValue;
                    w18.j(tL_starGiftUnique);
                    mb7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendstargiftonchainoffer, new tc((byte) 0), new smc() {
                        @Override
                        public final void a(Object obj3, Object obj4) {
                            String str;
                            String a0;
                            ?? r9;
                            ayb aybVar2;
                            long j4;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj3;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                            mb7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            ayb aybVar3 = aybVar;
                            m41 m41Var2 = m41Var;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                x85 p = e18.p(context2, aybVar3, m41Var2, i3, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    return;
                                }
                                String j5 = w18.j(tL_starGiftUnique2);
                                v08 v08Var = new v08(context2, i3, tL_starGiftUnique2, aybVar3);
                                long j6 = j2;
                                if (j6 != 0) {
                                    str = si3.r(i3, j6);
                                } else {
                                    str = null;
                                }
                                String M0 = ii6.M0(2131749534, null);
                                if (!TextUtils.isEmpty(str)) {
                                    a0 = ii6.a0(null, null, 2131749535, str, j5);
                                } else {
                                    a0 = ii6.a0(null, null, 2131749536, j5);
                                }
                                v08Var.b1(bm.V2(a0), M0);
                                int h = w18.h(tL_starGiftUnique2);
                                long j7 = j3;
                                long r = w18.r(h, j7);
                                long j8 = p.b;
                                long j9 = ((j8 + 99999) / 100000) * 100000;
                                long max = Math.max(0L, j9 - j7);
                                String M02 = ii6.M0(2131749501, null);
                                SpannableStringBuilder l2 = w18.l(j7 - r);
                                mtb mtbVar = v08Var.U1;
                                mtbVar.g(M02, l2, null, null);
                                if (r > 0) {
                                    aybVar2 = aybVar3;
                                    r9 = 0;
                                    mtbVar.g(ii6.M0(2131749503, null), TextUtils.concat(w18.l(r), " ", l61.b(w18.i(h), null, aybVar2, null)), null, null);
                                } else {
                                    r9 = 0;
                                    aybVar2 = aybVar3;
                                }
                                if (j8 > j7) {
                                    mtbVar.g(ii6.M0(2131749468, r9), w18.l(max), r9, r9);
                                }
                                mtbVar.g(ii6.M0(2131749502, r9), w18.l(j9), r9, r9);
                                mtbVar.g(ii6.M0(2131749460, r9), j5, r9, r9);
                                int i4 = tL_payments_starGiftOnchainOfferTx.expires_at;
                                if (i4 > 0) {
                                    j4 = r;
                                    mtbVar.g(ii6.M0(2131749504, r9), ii6.x(i4, true), r9, r9);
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
                                v08Var.a1(bm.V2(ii6.M0(2131749507, null)));
                                v08Var.l2 = 2131749542;
                                v08Var.Z0(p);
                                v08Var.o2 = new wc5(z18Var2, p, i4, (byte) 22);
                                v08Var.X0(new da7(z18Var, (byte) 27), new mb7(tL_starGiftUnique2, (byte) 7), new w08(context2, i3, aybVar2, v08Var, (byte) 1));
                                v08Var.show();
                                return;
                            }
                            if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                String str2 = tL_starGiftUnique2.slug;
                                am7 a02 = am7.a0(i3);
                                a02.a.b(new gl7(a02, str2, (byte) 1));
                            }
                            w18.w(context2, i3, aybVar3, m41Var2, tL_error, null);
                        }
                    });
                    return;
                }
                return;
            default:
                ((rsa) obj2).H0(i, j, (ArrayList) obj);
                return;
        }
    }
}
