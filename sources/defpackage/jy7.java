package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class jy7 implements pic {
    public final byte a;
    public final long b;
    public final int c;
    public final KeyEvent.Callback d;

    public jy7(KeyEvent.Callback callback, long j, int i, byte b) {
        this.a = b;
        this.d = callback;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                ly7 ly7Var = (ly7) callback;
                Long l = (Long) obj;
                if (!ly7Var.I) {
                    final Context context = ly7Var.getContext();
                    final int i2 = ly7Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = ly7Var.h1;
                    final long j = ly7Var.i1;
                    long longValue = l.longValue();
                    final rtb rtbVar = ly7Var.H0;
                    a61 a61Var = ly7Var.r1;
                    Objects.requireNonNull(a61Var);
                    final km7 km7Var = new km7(a61Var, (byte) 7);
                    final b41 b41Var = new b41(ly7Var.c, ly7Var.H0);
                    final iy7 iy7Var = new iy7(ly7Var, (byte) 1);
                    final iy7 iy7Var2 = new iy7(ly7Var, (byte) 2);
                    HashMap hashMap = sx7.a;
                    TL_stars.sendStarGiftOnchainOffer sendstargiftonchainoffer = new TL_stars.sendStarGiftOnchainOffer();
                    sendstargiftonchainoffer.slug = tL_starGiftUnique.slug;
                    final long j2 = this.b;
                    sendstargiftonchainoffer.amount = j2;
                    sendstargiftonchainoffer.duration = i;
                    sendstargiftonchainoffer.random_id = longValue;
                    fy7.i(tL_starGiftUnique);
                    km7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendstargiftonchainoffer, new pc((byte) 0), new iic() {
                        @Override
                        public final void a(Object obj2, Object obj3) {
                            String str;
                            String a0;
                            jx7 jx7Var;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj2;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                            km7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            rtb rtbVar2 = rtbVar;
                            b41 b41Var2 = b41Var;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                j65 p = sx7.p(context2, rtbVar2, b41Var2, i3, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    return;
                                }
                                String i4 = fy7.i(tL_starGiftUnique2);
                                jx7 jx7Var2 = new jx7(context2, i3, tL_starGiftUnique2, rtbVar2);
                                long j3 = j;
                                if (j3 != 0) {
                                    str = uh3.r(i3, j3);
                                } else {
                                    str = null;
                                }
                                String M0 = of6.M0(2131749559, null);
                                if (!TextUtils.isEmpty(str)) {
                                    a0 = of6.a0(null, null, 2131749560, str, i4);
                                } else {
                                    a0 = of6.a0(null, null, 2131749561, i4);
                                }
                                jx7Var2.b1(ol.T2(a0), M0);
                                int g = fy7.g(tL_starGiftUnique2);
                                long j4 = j2;
                                long p2 = fy7.p(g, j4);
                                long j5 = p.b;
                                long j6 = ((j5 + 99999) / 100000) * 100000;
                                long max = Math.max(0L, j6 - j4);
                                ?? r13 = 0;
                                String M02 = of6.M0(2131749526, null);
                                SpannableStringBuilder j7 = fy7.j(j4 - p2);
                                dpb dpbVar = jx7Var2.U1;
                                dpbVar.g(M02, j7, null, null);
                                if (p2 > 0) {
                                    r13 = 0;
                                    dpbVar.g(of6.M0(2131749528, null), TextUtils.concat(fy7.j(p2), " ", x51.b(fy7.h(g), null, rtbVar2, null)), null, null);
                                }
                                if (j5 > j4) {
                                    dpbVar.g(of6.M0(2131749493, r13), fy7.j(max), r13, r13);
                                }
                                dpbVar.g(of6.M0(2131749527, r13), fy7.j(j6), r13, r13);
                                dpbVar.g(of6.M0(2131749485, r13), i4, r13, r13);
                                int i5 = tL_payments_starGiftOnchainOfferTx.expires_at;
                                if (i5 > 0) {
                                    jx7Var = jx7Var2;
                                    dpbVar.g(of6.M0(2131749529, r13), of6.x(i5, true), r13, r13);
                                } else {
                                    jx7Var = jx7Var2;
                                }
                                TL_wallet.walletOnchainGiftActionOfferCreate walletonchaingiftactionoffercreate = new TL_wallet.walletOnchainGiftActionOfferCreate();
                                walletonchaingiftactionoffercreate.offer_address = tL_payments_starGiftOnchainOfferTx.offer_address;
                                if (!TextUtils.isEmpty(tL_starGiftUnique2.owner_address)) {
                                    walletonchaingiftactionoffercreate.flags |= 1;
                                    walletonchaingiftactionoffercreate.counterparty_address = tL_starGiftUnique2.owner_address;
                                }
                                walletonchaingiftactionoffercreate.price = j4;
                                walletonchaingiftactionoffercreate.amount = j5;
                                walletonchaingiftactionoffercreate.service_fee = p2;
                                if (i5 > 0) {
                                    walletonchaingiftactionoffercreate.flags |= 2;
                                    walletonchaingiftactionoffercreate.expires_at = i5;
                                }
                                p.h = walletonchaingiftactionoffercreate;
                                p.i = tL_starGiftUnique2;
                                jx7 jx7Var3 = jx7Var;
                                jx7Var3.a1(ol.T2(of6.M0(2131749532, null)));
                                jx7Var3.l2 = 2131749567;
                                jx7Var3.Z0(p);
                                jx7Var3.o2 = new da5(iy7Var2, p, i5, (byte) 19);
                                jx7Var3.X0(new nf7(iy7Var, (byte) 18), new km7(tL_starGiftUnique2, (byte) 6), new kx7(context2, i3, rtbVar2, jx7Var3, (byte) 1));
                                jx7Var3.show();
                                return;
                            }
                            if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                String str2 = tL_starGiftUnique2.slug;
                                oj7 a02 = oj7.a0(i3);
                                a02.a.c(new vc7(a02, str2, (byte) 24));
                            }
                            fy7.u(context2, i3, rtbVar2, b41Var2, tL_error, null);
                        }
                    });
                    return;
                }
                return;
            default:
                ((toa) callback).D0(i, this.b, (ArrayList) obj);
                return;
        }
    }
}
