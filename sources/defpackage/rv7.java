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
public final class rv7 implements rfc {
    public final byte a;
    public final long b;
    public final int c;
    public final KeyEvent.Callback d;

    public rv7(KeyEvent.Callback callback, long j, int i, byte b) {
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
                tv7 tv7Var = (tv7) callback;
                Long l = (Long) obj;
                if (!tv7Var.J) {
                    final Context context = tv7Var.getContext();
                    final int i2 = tv7Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = tv7Var.l1;
                    final long j = tv7Var.m1;
                    long longValue = l.longValue();
                    final wqb wqbVar = tv7Var.J0;
                    c61 c61Var = tv7Var.v1;
                    Objects.requireNonNull(c61Var);
                    final nk7 nk7Var = new nk7(c61Var, (byte) 7);
                    final d41 d41Var = new d41(tv7Var.c, tv7Var.J0);
                    final qv7 qv7Var = new qv7(tv7Var, (byte) 1);
                    final qv7 qv7Var2 = new qv7(tv7Var, (byte) 2);
                    HashMap hashMap = av7.a;
                    TL_stars.sendStarGiftOnchainOffer sendstargiftonchainoffer = new TL_stars.sendStarGiftOnchainOffer();
                    sendstargiftonchainoffer.slug = tL_starGiftUnique.slug;
                    final long j2 = this.b;
                    sendstargiftonchainoffer.amount = j2;
                    sendstargiftonchainoffer.duration = i;
                    sendstargiftonchainoffer.random_id = longValue;
                    nv7.i(tL_starGiftUnique);
                    nk7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendstargiftonchainoffer, new lc((byte) 0), new kfc() {
                        @Override
                        public final void a(Object obj2, Object obj3) {
                            String str;
                            String a0;
                            ru7 ru7Var;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj2;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                            nk7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            wqb wqbVar2 = wqbVar;
                            d41 d41Var2 = d41Var;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                t45 p = av7.p(context2, wqbVar2, d41Var2, i3, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    return;
                                }
                                String i4 = nv7.i(tL_starGiftUnique2);
                                ru7 ru7Var2 = new ru7(context2, i3, tL_starGiftUnique2, wqbVar2);
                                long j3 = j;
                                if (j3 != 0) {
                                    str = fh3.r(i3, j3);
                                } else {
                                    str = null;
                                }
                                String M0 = nd6.M0(2131749535, null);
                                if (!TextUtils.isEmpty(str)) {
                                    a0 = nd6.a0(null, null, 2131749536, str, i4);
                                } else {
                                    a0 = nd6.a0(null, null, 2131749537, i4);
                                }
                                ru7Var2.h1(hm.S2(a0), M0);
                                int g = nv7.g(tL_starGiftUnique2);
                                long j4 = j2;
                                long p2 = nv7.p(g, j4);
                                long j5 = p.b;
                                long j6 = ((j5 + 99999) / 100000) * 100000;
                                long max = Math.max(0L, j6 - j4);
                                ?? r13 = 0;
                                String M02 = nd6.M0(2131749502, null);
                                SpannableStringBuilder j7 = nv7.j(j4 - p2);
                                hmb hmbVar = ru7Var2.Y1;
                                hmbVar.g(M02, j7, null, null);
                                if (p2 > 0) {
                                    r13 = 0;
                                    hmbVar.g(nd6.M0(2131749504, null), TextUtils.concat(nv7.j(p2), " ", z51.b(nv7.h(g), null, wqbVar2, null)), null, null);
                                }
                                if (j5 > j4) {
                                    hmbVar.g(nd6.M0(2131749469, r13), nv7.j(max), r13, r13);
                                }
                                hmbVar.g(nd6.M0(2131749503, r13), nv7.j(j6), r13, r13);
                                hmbVar.g(nd6.M0(2131749461, r13), i4, r13, r13);
                                int i5 = tL_payments_starGiftOnchainOfferTx.expires_at;
                                if (i5 > 0) {
                                    ru7Var = ru7Var2;
                                    hmbVar.g(nd6.M0(2131749505, r13), nd6.x(i5, true), r13, r13);
                                } else {
                                    ru7Var = ru7Var2;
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
                                ru7 ru7Var3 = ru7Var;
                                ru7Var3.g1(hm.S2(nd6.M0(2131749508, null)));
                                ru7Var3.p2 = 2131749543;
                                ru7Var3.f1(p);
                                ru7Var3.s2 = new d85(qv7Var2, p, i5, (byte) 18);
                                ru7Var3.d1(new c97(qv7Var, (byte) 16), new nk7(tL_starGiftUnique2, (byte) 6), new su7(context2, i3, wqbVar2, ru7Var3, (byte) 1));
                                ru7Var3.show();
                                return;
                            }
                            if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                String str2 = tL_starGiftUnique2.slug;
                                nh7 a02 = nh7.a0(i3);
                                a02.a.c(new sa7(a02, str2, (byte) 24));
                            }
                            nv7.u(context2, i3, wqbVar2, d41Var2, tL_error, null);
                        }
                    });
                    return;
                }
                return;
            default:
                ((zla) callback).D0(i, this.b, (ArrayList) obj);
                return;
        }
    }
}
