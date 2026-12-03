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
public final class ky7 implements qic {
    public final byte a;
    public final long b;
    public final int c;
    public final KeyEvent.Callback d;

    public ky7(KeyEvent.Callback callback, long j, int i, byte b) {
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
                my7 my7Var = (my7) callback;
                Long l = (Long) obj;
                if (!my7Var.I) {
                    final Context context = my7Var.getContext();
                    final int i2 = my7Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = my7Var.h1;
                    final long j = my7Var.i1;
                    long longValue = l.longValue();
                    final stb stbVar = my7Var.H0;
                    b61 b61Var = my7Var.r1;
                    Objects.requireNonNull(b61Var);
                    final lm7 lm7Var = new lm7(b61Var, (byte) 7);
                    final c41 c41Var = new c41(my7Var.c, my7Var.H0);
                    final jy7 jy7Var = new jy7(my7Var, (byte) 1);
                    final jy7 jy7Var2 = new jy7(my7Var, (byte) 2);
                    HashMap hashMap = tx7.a;
                    TL_stars.sendStarGiftOnchainOffer sendstargiftonchainoffer = new TL_stars.sendStarGiftOnchainOffer();
                    sendstargiftonchainoffer.slug = tL_starGiftUnique.slug;
                    final long j2 = this.b;
                    sendstargiftonchainoffer.amount = j2;
                    sendstargiftonchainoffer.duration = i;
                    sendstargiftonchainoffer.random_id = longValue;
                    gy7.j(tL_starGiftUnique);
                    lm7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendstargiftonchainoffer, new qc((byte) 0), new jic() {
                        @Override
                        public final void a(Object obj2, Object obj3) {
                            String str;
                            String a0;
                            kx7 kx7Var;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj2;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                            lm7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            stb stbVar2 = stbVar;
                            c41 c41Var2 = c41Var;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                l65 p = tx7.p(context2, stbVar2, c41Var2, i3, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    return;
                                }
                                String j3 = gy7.j(tL_starGiftUnique2);
                                kx7 kx7Var2 = new kx7(context2, i3, tL_starGiftUnique2, stbVar2);
                                long j4 = j;
                                if (j4 != 0) {
                                    str = vh3.r(i3, j4);
                                } else {
                                    str = null;
                                }
                                String M0 = qf6.M0(2131749559, null);
                                if (!TextUtils.isEmpty(str)) {
                                    a0 = qf6.a0(null, null, 2131749560, str, j3);
                                } else {
                                    a0 = qf6.a0(null, null, 2131749561, j3);
                                }
                                kx7Var2.b1(pl.U2(a0), M0);
                                int h = gy7.h(tL_starGiftUnique2);
                                long j5 = j2;
                                long q = gy7.q(h, j5);
                                long j6 = p.b;
                                long j7 = ((j6 + 99999) / 100000) * 100000;
                                long max = Math.max(0L, j7 - j5);
                                ?? r13 = 0;
                                String M02 = qf6.M0(2131749526, null);
                                SpannableStringBuilder k = gy7.k(j5 - q);
                                epb epbVar = kx7Var2.U1;
                                epbVar.g(M02, k, null, null);
                                if (q > 0) {
                                    r13 = 0;
                                    epbVar.g(qf6.M0(2131749528, null), TextUtils.concat(gy7.k(q), " ", y51.b(gy7.i(h), null, stbVar2, null)), null, null);
                                }
                                if (j6 > j5) {
                                    epbVar.g(qf6.M0(2131749493, r13), gy7.k(max), r13, r13);
                                }
                                epbVar.g(qf6.M0(2131749527, r13), gy7.k(j7), r13, r13);
                                epbVar.g(qf6.M0(2131749485, r13), j3, r13, r13);
                                int i4 = tL_payments_starGiftOnchainOfferTx.expires_at;
                                if (i4 > 0) {
                                    kx7Var = kx7Var2;
                                    epbVar.g(qf6.M0(2131749529, r13), qf6.x(i4, true), r13, r13);
                                } else {
                                    kx7Var = kx7Var2;
                                }
                                TL_wallet.walletOnchainGiftActionOfferCreate walletonchaingiftactionoffercreate = new TL_wallet.walletOnchainGiftActionOfferCreate();
                                walletonchaingiftactionoffercreate.offer_address = tL_payments_starGiftOnchainOfferTx.offer_address;
                                if (!TextUtils.isEmpty(tL_starGiftUnique2.owner_address)) {
                                    walletonchaingiftactionoffercreate.flags |= 1;
                                    walletonchaingiftactionoffercreate.counterparty_address = tL_starGiftUnique2.owner_address;
                                }
                                walletonchaingiftactionoffercreate.price = j5;
                                walletonchaingiftactionoffercreate.amount = j6;
                                walletonchaingiftactionoffercreate.service_fee = q;
                                if (i4 > 0) {
                                    walletonchaingiftactionoffercreate.flags |= 2;
                                    walletonchaingiftactionoffercreate.expires_at = i4;
                                }
                                p.h = walletonchaingiftactionoffercreate;
                                p.i = tL_starGiftUnique2;
                                kx7 kx7Var3 = kx7Var;
                                kx7Var3.a1(pl.U2(qf6.M0(2131749532, null)));
                                kx7Var3.l2 = 2131749567;
                                kx7Var3.Z0(p);
                                kx7Var3.o2 = new fa5(jy7Var2, p, i4, (byte) 19);
                                kx7Var3.X0(new pf7(jy7Var, (byte) 18), new lm7(tL_starGiftUnique2, (byte) 6), new lx7(context2, i3, stbVar2, kx7Var3, (byte) 1));
                                kx7Var3.show();
                                return;
                            }
                            if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                String str2 = tL_starGiftUnique2.slug;
                                pj7 a02 = pj7.a0(i3);
                                a02.a.b(new hd7(a02, str2, (byte) 25));
                            }
                            gy7.v(context2, i3, stbVar2, c41Var2, tL_error, null);
                        }
                    });
                    return;
                }
                return;
            default:
                ((uoa) callback).H0(i, this.b, (ArrayList) obj);
                return;
        }
    }
}
