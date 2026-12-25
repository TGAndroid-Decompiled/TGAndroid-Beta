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
public final class s08 implements cxc {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public s08(Object obj, long j, int i, byte b) {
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
                ((u08) obj2).l0(i, j, (TLRPC.TL_error) obj);
                return;
            case 1:
                g98 g98Var = (g98) obj2;
                Long l = (Long) obj;
                if (!g98Var.L) {
                    final Context context = g98Var.getContext();
                    final int i2 = g98Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = g98Var.k1;
                    final long j2 = g98Var.l1;
                    long longValue = l.longValue();
                    final z6c z6cVar = g98Var.K0;
                    d81 d81Var = g98Var.u1;
                    Objects.requireNonNull(d81Var);
                    final bi7 bi7Var = new bi7(d81Var, (byte) 8);
                    final b61 b61Var = new b61(g98Var.c, g98Var.K0);
                    final e98 e98Var = new e98(g98Var, (byte) 1);
                    final e98 e98Var2 = new e98(g98Var, (byte) 2);
                    HashMap hashMap = j88.a;
                    TLMethod_payments_sendStarGiftOnchainOffer tLMethod_payments_sendStarGiftOnchainOffer = new TLMethod_payments_sendStarGiftOnchainOffer();
                    tLMethod_payments_sendStarGiftOnchainOffer.slug = tL_starGiftUnique.slug;
                    final long j3 = this.b;
                    tLMethod_payments_sendStarGiftOnchainOffer.amount = j3;
                    tLMethod_payments_sendStarGiftOnchainOffer.duration = i;
                    tLMethod_payments_sendStarGiftOnchainOffer.random_id = longValue;
                    b98.j(tL_starGiftUnique);
                    bi7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_payments_sendStarGiftOnchainOffer, new oc((byte) 0), new vwc() {
                        @Override
                        public final void a(Object obj3, Object obj4) {
                            String str;
                            String a0;
                            a88 a88Var;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj3;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                            bi7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            z6c z6cVar2 = z6cVar;
                            b61 b61Var2 = b61Var;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                se5 p = j88.p(context2, z6cVar2, b61Var2, i3, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    return;
                                }
                                String j4 = b98.j(tL_starGiftUnique2);
                                a88 a88Var2 = new a88(context2, i3, tL_starGiftUnique2, z6cVar2);
                                long j5 = j2;
                                if (j5 != 0) {
                                    str = im3.r(i3, j5);
                                } else {
                                    str = null;
                                }
                                String M0 = uo6.M0(2131749467, null);
                                if (!TextUtils.isEmpty(str)) {
                                    a0 = uo6.a0(null, null, 2131749468, str, j4);
                                } else {
                                    a0 = uo6.a0(null, null, 2131749469, j4);
                                }
                                a88Var2.c1(cn.W2(a0), M0);
                                int h = b98.h(tL_starGiftUnique2);
                                long j6 = j3;
                                long r = b98.r(h, j6);
                                long j7 = p.b;
                                long j8 = ((j7 + 99999) / 100000) * 100000;
                                long max = Math.max(0L, j8 - j6);
                                ?? r13 = 0;
                                String M02 = uo6.M0(2131749434, null);
                                SpannableStringBuilder l2 = b98.l(j6 - r);
                                l2c l2cVar = a88Var2.X1;
                                l2cVar.g(M02, l2, null, null);
                                if (r > 0) {
                                    r13 = 0;
                                    l2cVar.g(uo6.M0(2131749436, null), TextUtils.concat(b98.l(r), " ", a81.b(b98.i(h), null, z6cVar2, null)), null, null);
                                }
                                if (j7 > j6) {
                                    l2cVar.g(uo6.M0(2131749401, r13), b98.l(max), r13, r13);
                                }
                                l2cVar.g(uo6.M0(2131749435, r13), b98.l(j8), r13, r13);
                                l2cVar.g(uo6.M0(2131749393, r13), j4, r13, r13);
                                int i4 = tL_payments_starGiftOnchainOfferTx.expires_at;
                                if (i4 > 0) {
                                    a88Var = a88Var2;
                                    l2cVar.g(uo6.M0(2131749437, r13), uo6.x(i4, true), r13, r13);
                                } else {
                                    a88Var = a88Var2;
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
                                a88 a88Var3 = a88Var;
                                a88Var3.b1(cn.W2(uo6.M0(2131749440, null)));
                                a88Var3.o2 = 2131749475;
                                a88Var3.a1(p);
                                a88Var3.s2 = new tf5(e98Var2, p, i4, (byte) 21);
                                a88Var3.Y0(new p18(e98Var, (byte) 7), new bi7(tL_starGiftUnique2, (byte) 7), new b88(context2, i3, z6cVar2, a88Var3, (byte) 1));
                                a88Var3.show();
                                return;
                            }
                            if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                String str2 = tL_starGiftUnique2.slug;
                                qs7 a02 = qs7.a0(i3);
                                a02.a.b(new wq7(a02, str2, (byte) 11));
                            }
                            b98.w(context2, i3, z6cVar2, b61Var2, tL_error, null);
                        }
                    });
                    return;
                }
                return;
            default:
                ((a1b) obj2).J0(i, j, (ArrayList) obj);
                return;
        }
    }
}
