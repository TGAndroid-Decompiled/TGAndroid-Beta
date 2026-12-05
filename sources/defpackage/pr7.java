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
public final class pr7 implements fkc {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public pr7(Object obj, long j, int i, byte b) {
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
                ((sr7) obj2).e0(i, j, (TLRPC.TL_error) obj);
                return;
            case 1:
                uz7 uz7Var = (uz7) obj2;
                Long l = (Long) obj;
                if (!uz7Var.I) {
                    final Context context = uz7Var.getContext();
                    final int i2 = uz7Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = uz7Var.h1;
                    final long j2 = uz7Var.i1;
                    long longValue = l.longValue();
                    final hvb hvbVar = uz7Var.H0;
                    b61 b61Var = uz7Var.r1;
                    Objects.requireNonNull(b61Var);
                    final wm7 wm7Var = new wm7(b61Var, (byte) 6);
                    final c41 c41Var = new c41(uz7Var.c, uz7Var.H0);
                    final sz7 sz7Var = new sz7(uz7Var, (byte) 1);
                    final sz7 sz7Var2 = new sz7(uz7Var, (byte) 2);
                    HashMap hashMap = cz7.a;
                    TL_stars.sendStarGiftOnchainOffer sendstargiftonchainoffer = new TL_stars.sendStarGiftOnchainOffer();
                    sendstargiftonchainoffer.slug = tL_starGiftUnique.slug;
                    final long j3 = this.b;
                    sendstargiftonchainoffer.amount = j3;
                    sendstargiftonchainoffer.duration = i;
                    sendstargiftonchainoffer.random_id = longValue;
                    pz7.j(tL_starGiftUnique);
                    wm7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendstargiftonchainoffer, new qc((byte) 0), new yjc() {
                        @Override
                        public final void a(Object obj3, Object obj4) {
                            String str;
                            String a0;
                            ty7 ty7Var;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj3;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                            wm7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            hvb hvbVar2 = hvbVar;
                            c41 c41Var2 = c41Var;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                t65 p = cz7.p(context2, hvbVar2, c41Var2, i3, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    return;
                                }
                                String j4 = pz7.j(tL_starGiftUnique2);
                                ty7 ty7Var2 = new ty7(context2, i3, tL_starGiftUnique2, hvbVar2);
                                long j5 = j2;
                                if (j5 != 0) {
                                    str = uh3.r(i3, j5);
                                } else {
                                    str = null;
                                }
                                String M0 = ag6.M0(2131749559, null);
                                if (!TextUtils.isEmpty(str)) {
                                    a0 = ag6.a0(null, null, 2131749560, str, j4);
                                } else {
                                    a0 = ag6.a0(null, null, 2131749561, j4);
                                }
                                ty7Var2.b1(pl.U2(a0), M0);
                                int h = pz7.h(tL_starGiftUnique2);
                                long j6 = j3;
                                long q = pz7.q(h, j6);
                                long j7 = p.b;
                                long j8 = ((j7 + 99999) / 100000) * 100000;
                                long max = Math.max(0L, j8 - j6);
                                ?? r13 = 0;
                                String M02 = ag6.M0(2131749526, null);
                                SpannableStringBuilder k = pz7.k(j6 - q);
                                rqb rqbVar = ty7Var2.U1;
                                rqbVar.g(M02, k, null, null);
                                if (q > 0) {
                                    r13 = 0;
                                    rqbVar.g(ag6.M0(2131749528, null), TextUtils.concat(pz7.k(q), " ", y51.b(pz7.i(h), null, hvbVar2, null)), null, null);
                                }
                                if (j7 > j6) {
                                    rqbVar.g(ag6.M0(2131749493, r13), pz7.k(max), r13, r13);
                                }
                                rqbVar.g(ag6.M0(2131749527, r13), pz7.k(j8), r13, r13);
                                rqbVar.g(ag6.M0(2131749485, r13), j4, r13, r13);
                                int i4 = tL_payments_starGiftOnchainOfferTx.expires_at;
                                if (i4 > 0) {
                                    ty7Var = ty7Var2;
                                    rqbVar.g(ag6.M0(2131749529, r13), ag6.x(i4, true), r13, r13);
                                } else {
                                    ty7Var = ty7Var2;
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
                                ty7 ty7Var3 = ty7Var;
                                ty7Var3.a1(pl.U2(ag6.M0(2131749532, null)));
                                ty7Var3.l2 = 2131749567;
                                ty7Var3.Z0(p);
                                ty7Var3.o2 = new na5(sz7Var2, p, i4, (byte) 19);
                                ty7Var3.X0(new ob7(sz7Var, (byte) 22), new wm7(tL_starGiftUnique2, (byte) 5), new uy7(context2, i3, hvbVar2, ty7Var3, (byte) 1));
                                ty7Var3.show();
                                return;
                            }
                            if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                String str2 = tL_starGiftUnique2.slug;
                                ak7 a02 = ak7.a0(i3);
                                a02.a.b(new fd7(a02, str2, (byte) 28));
                            }
                            pz7.v(context2, i3, hvbVar2, c41Var2, tL_error, null);
                        }
                    });
                    return;
                }
                return;
            default:
                ((bqa) obj2).H0(i, j, (ArrayList) obj);
                return;
        }
    }
}
