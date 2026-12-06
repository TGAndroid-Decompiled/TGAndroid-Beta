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
public final class vr7 implements mkc {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public vr7(Object obj, long j, int i, byte b) {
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
                ((yr7) obj2).e0(i, j, (TLRPC.TL_error) obj);
                return;
            case 1:
                b08 b08Var = (b08) obj2;
                Long l = (Long) obj;
                if (!b08Var.I) {
                    final Context context = b08Var.getContext();
                    final int i2 = b08Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = b08Var.h1;
                    final long j2 = b08Var.i1;
                    long longValue = l.longValue();
                    final nvb nvbVar = b08Var.H0;
                    g61 g61Var = b08Var.r1;
                    Objects.requireNonNull(g61Var);
                    final cn7 cn7Var = new cn7(g61Var, (byte) 6);
                    final h41 h41Var = new h41(b08Var.c, b08Var.H0);
                    final zz7 zz7Var = new zz7(b08Var, (byte) 1);
                    final zz7 zz7Var2 = new zz7(b08Var, (byte) 2);
                    HashMap hashMap = jz7.a;
                    TL_stars.sendStarGiftOnchainOffer sendstargiftonchainoffer = new TL_stars.sendStarGiftOnchainOffer();
                    sendstargiftonchainoffer.slug = tL_starGiftUnique.slug;
                    final long j3 = this.b;
                    sendstargiftonchainoffer.amount = j3;
                    sendstargiftonchainoffer.duration = i;
                    sendstargiftonchainoffer.random_id = longValue;
                    wz7.j(tL_starGiftUnique);
                    cn7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendstargiftonchainoffer, new sc((byte) 0), new fkc() {
                        @Override
                        public final void a(Object obj3, Object obj4) {
                            String str;
                            String a0;
                            az7 az7Var;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj3;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                            cn7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            nvb nvbVar2 = nvbVar;
                            h41 h41Var2 = h41Var;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                z65 p = jz7.p(context2, nvbVar2, h41Var2, i3, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    return;
                                }
                                String j4 = wz7.j(tL_starGiftUnique2);
                                az7 az7Var2 = new az7(context2, i3, tL_starGiftUnique2, nvbVar2);
                                long j5 = j2;
                                if (j5 != 0) {
                                    str = ai3.r(i3, j5);
                                } else {
                                    str = null;
                                }
                                String M0 = fg6.M0(2131749560, null);
                                if (!TextUtils.isEmpty(str)) {
                                    a0 = fg6.a0(null, null, 2131749561, str, j4);
                                } else {
                                    a0 = fg6.a0(null, null, 2131749562, j4);
                                }
                                az7Var2.b1(ul.U2(a0), M0);
                                int h = wz7.h(tL_starGiftUnique2);
                                long j6 = j3;
                                long q = wz7.q(h, j6);
                                long j7 = p.b;
                                long j8 = ((j7 + 99999) / 100000) * 100000;
                                long max = Math.max(0L, j8 - j6);
                                ?? r13 = 0;
                                String M02 = fg6.M0(2131749527, null);
                                SpannableStringBuilder k = wz7.k(j6 - q);
                                zqb zqbVar = az7Var2.U1;
                                zqbVar.g(M02, k, null, null);
                                if (q > 0) {
                                    r13 = 0;
                                    zqbVar.g(fg6.M0(2131749529, null), TextUtils.concat(wz7.k(q), " ", d61.b(wz7.i(h), null, nvbVar2, null)), null, null);
                                }
                                if (j7 > j6) {
                                    zqbVar.g(fg6.M0(2131749494, r13), wz7.k(max), r13, r13);
                                }
                                zqbVar.g(fg6.M0(2131749528, r13), wz7.k(j8), r13, r13);
                                zqbVar.g(fg6.M0(2131749486, r13), j4, r13, r13);
                                int i4 = tL_payments_starGiftOnchainOfferTx.expires_at;
                                if (i4 > 0) {
                                    az7Var = az7Var2;
                                    zqbVar.g(fg6.M0(2131749530, r13), fg6.x(i4, true), r13, r13);
                                } else {
                                    az7Var = az7Var2;
                                }
                                TL_wallet.walletOnchainGiftActionOfferCreate walletonchaingiftactionoffercreate = new TL_wallet.walletOnchainGiftActionOfferCreate();
                                walletonchaingiftactionoffercreate.offer_address = tL_payments_starGiftOnchainOfferTx.offer_address;
                                if (!TextUtils.isEmpty(tL_starGiftUnique2.owner_address)) {
                                    walletonchaingiftactionoffercreate.flags |= 1;
                                    walletonchaingiftactionoffercreate.counterparty_address = tL_starGiftUnique2.owner_address;
                                }
                                walletonchaingiftactionoffercreate.price = j6;
                                walletonchaingiftactionoffercreate.amount = j7;
                                walletonchaingiftactionoffercreate.service_fee = q;
                                if (i4 > 0) {
                                    walletonchaingiftactionoffercreate.flags |= 2;
                                    walletonchaingiftactionoffercreate.expires_at = i4;
                                }
                                p.h = walletonchaingiftactionoffercreate;
                                p.i = tL_starGiftUnique2;
                                az7 az7Var3 = az7Var;
                                az7Var3.a1(ul.U2(fg6.M0(2131749533, null)));
                                az7Var3.l2 = 2131749568;
                                az7Var3.Z0(p);
                                az7Var3.o2 = new ta5(zz7Var2, p, i4, (byte) 19);
                                az7Var3.X0(new ub7(zz7Var, (byte) 23), new cn7(tL_starGiftUnique2, (byte) 5), new bz7(context2, i3, nvbVar2, az7Var3, (byte) 1));
                                az7Var3.show();
                                return;
                            }
                            if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                String str2 = tL_starGiftUnique2.slug;
                                gk7 a02 = gk7.a0(i3);
                                a02.a.b(new od7(a02, str2, (byte) 28));
                            }
                            wz7.v(context2, i3, nvbVar2, h41Var2, tL_error, null);
                        }
                    });
                    return;
                }
                return;
            default:
                ((oqa) obj2).H0(i, j, (ArrayList) obj);
                return;
        }
    }
}
