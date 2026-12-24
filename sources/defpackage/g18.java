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
import org.telegram.tlgen.TLMethod_payments_sendStarGiftOnchainOffer;
public final class g18 implements kyc {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public g18(Object obj, long j, int i, byte b) {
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
                ((i18) obj2).l0(i, j, (TLRPC.TL_error) obj);
                return;
            case 1:
                ea8 ea8Var = (ea8) obj2;
                Long l = (Long) obj;
                if (!ea8Var.L) {
                    final Context context = ea8Var.getContext();
                    final int i2 = ea8Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = ea8Var.k1;
                    final long j2 = ea8Var.l1;
                    long longValue = l.longValue();
                    final h8c h8cVar = ea8Var.K0;
                    f81 f81Var = ea8Var.u1;
                    Objects.requireNonNull(f81Var);
                    final sj7 sj7Var = new sj7(f81Var, (byte) 7);
                    final d61 d61Var = new d61(ea8Var.c, ea8Var.K0);
                    final ca8 ca8Var = new ca8(ea8Var, (byte) 1);
                    final ca8 ca8Var2 = new ca8(ea8Var, (byte) 2);
                    HashMap hashMap = g98.a;
                    TLMethod_payments_sendStarGiftOnchainOffer tLMethod_payments_sendStarGiftOnchainOffer = new TLMethod_payments_sendStarGiftOnchainOffer();
                    tLMethod_payments_sendStarGiftOnchainOffer.slug = tL_starGiftUnique.slug;
                    final long j3 = this.b;
                    tLMethod_payments_sendStarGiftOnchainOffer.amount = j3;
                    tLMethod_payments_sendStarGiftOnchainOffer.duration = i;
                    tLMethod_payments_sendStarGiftOnchainOffer.random_id = longValue;
                    z98.j(tL_starGiftUnique);
                    sj7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_payments_sendStarGiftOnchainOffer, new oc((byte) 0), new dyc() {
                        @Override
                        public final void a(Object obj3, Object obj4) {
                            String str;
                            String a0;
                            x88 x88Var;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj3;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                            sj7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            h8c h8cVar2 = h8cVar;
                            d61 d61Var2 = d61Var;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                we5 p = g98.p(context2, h8cVar2, d61Var2, i3, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    return;
                                }
                                String j4 = z98.j(tL_starGiftUnique2);
                                x88 x88Var2 = new x88(context2, i3, tL_starGiftUnique2, h8cVar2);
                                long j5 = j2;
                                if (j5 != 0) {
                                    str = km3.r(i3, j5);
                                } else {
                                    str = null;
                                }
                                String M0 = xo6.M0(2131749464, null);
                                if (!TextUtils.isEmpty(str)) {
                                    a0 = xo6.a0(null, null, 2131749465, str, j4);
                                } else {
                                    a0 = xo6.a0(null, null, 2131749466, j4);
                                }
                                x88Var2.c1(cn.W2(a0), M0);
                                int h = z98.h(tL_starGiftUnique2);
                                long j6 = j3;
                                long r = z98.r(h, j6);
                                long j7 = p.b;
                                long j8 = ((j7 + 99999) / 100000) * 100000;
                                long max = Math.max(0L, j8 - j6);
                                ?? r13 = 0;
                                String M02 = xo6.M0(2131749431, null);
                                SpannableStringBuilder l2 = z98.l(j6 - r);
                                r3c r3cVar = x88Var2.X1;
                                r3cVar.g(M02, l2, null, null);
                                if (r > 0) {
                                    r13 = 0;
                                    r3cVar.g(xo6.M0(2131749433, null), TextUtils.concat(z98.l(r), " ", c81.b(z98.i(h), null, h8cVar2, null)), null, null);
                                }
                                if (j7 > j6) {
                                    r3cVar.g(xo6.M0(2131749398, r13), z98.l(max), r13, r13);
                                }
                                r3cVar.g(xo6.M0(2131749432, r13), z98.l(j8), r13, r13);
                                r3cVar.g(xo6.M0(2131749390, r13), j4, r13, r13);
                                int i4 = tL_payments_starGiftOnchainOfferTx.expires_at;
                                if (i4 > 0) {
                                    x88Var = x88Var2;
                                    r3cVar.g(xo6.M0(2131749434, r13), xo6.x(i4, true), r13, r13);
                                } else {
                                    x88Var = x88Var2;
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
                                x88 x88Var3 = x88Var;
                                x88Var3.b1(cn.W2(xo6.M0(2131749437, null)));
                                x88Var3.o2 = 2131749472;
                                x88Var3.a1(p);
                                x88Var3.s2 = new xf5(ca8Var2, p, i4, (byte) 21);
                                x88Var3.Y0(new x28(ca8Var, (byte) 5), new sj7(tL_starGiftUnique2, (byte) 6), new y88(context2, i3, h8cVar2, x88Var3, (byte) 1));
                                x88Var3.show();
                                return;
                            }
                            if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                String str2 = tL_starGiftUnique2.slug;
                                et7 a02 = et7.a0(i3);
                                a02.a.b(new ar7(a02, str2, (byte) 12));
                            }
                            z98.w(context2, i3, h8cVar2, d61Var2, tL_error, null);
                        }
                    });
                    return;
                }
                return;
            default:
                ((a2b) obj2).J0(i, j, (ArrayList) obj);
                return;
        }
    }
}
