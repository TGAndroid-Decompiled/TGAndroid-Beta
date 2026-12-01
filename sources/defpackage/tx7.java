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
public final class tx7 implements shc {
    public final byte a;
    public final long b;
    public final int c;
    public final KeyEvent.Callback d;

    public tx7(KeyEvent.Callback callback, long j, int i, byte b) {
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
                vx7 vx7Var = (vx7) callback;
                Long l = (Long) obj;
                if (!vx7Var.I) {
                    final Context context = vx7Var.getContext();
                    final int i2 = vx7Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = vx7Var.h1;
                    final long j = vx7Var.i1;
                    long longValue = l.longValue();
                    final ysb ysbVar = vx7Var.H0;
                    o51 o51Var = vx7Var.r1;
                    Objects.requireNonNull(o51Var);
                    final vl7 vl7Var = new vl7(o51Var, (byte) 7);
                    final p31 p31Var = new p31(vx7Var.c, vx7Var.H0);
                    final sx7 sx7Var = new sx7(vx7Var, (byte) 1);
                    final sx7 sx7Var2 = new sx7(vx7Var, (byte) 2);
                    HashMap hashMap = cx7.a;
                    TL_stars.sendStarGiftOnchainOffer sendstargiftonchainoffer = new TL_stars.sendStarGiftOnchainOffer();
                    sendstargiftonchainoffer.slug = tL_starGiftUnique.slug;
                    final long j2 = this.b;
                    sendstargiftonchainoffer.amount = j2;
                    sendstargiftonchainoffer.duration = i;
                    sendstargiftonchainoffer.random_id = longValue;
                    px7.i(tL_starGiftUnique);
                    vl7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendstargiftonchainoffer, new hc((byte) 0), new lhc() {
                        @Override
                        public final void a(Object obj2, Object obj3) {
                            String str;
                            String a0;
                            tw7 tw7Var;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj2;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                            vl7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            ysb ysbVar2 = ysbVar;
                            p31 p31Var2 = p31Var;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                q55 p = cx7.p(context2, ysbVar2, p31Var2, i3, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    return;
                                }
                                String i4 = px7.i(tL_starGiftUnique2);
                                tw7 tw7Var2 = new tw7(context2, i3, tL_starGiftUnique2, ysbVar2);
                                long j3 = j;
                                if (j3 != 0) {
                                    str = bh3.r(i3, j3);
                                } else {
                                    str = null;
                                }
                                String M0 = ve6.M0(2131749559, null);
                                if (!TextUtils.isEmpty(str)) {
                                    a0 = ve6.a0(null, null, 2131749560, str, i4);
                                } else {
                                    a0 = ve6.a0(null, null, 2131749561, i4);
                                }
                                tw7Var2.b1(gl.T2(a0), M0);
                                int g = px7.g(tL_starGiftUnique2);
                                long j4 = j2;
                                long p2 = px7.p(g, j4);
                                long j5 = p.b;
                                long j6 = ((j5 + 99999) / 100000) * 100000;
                                long max = Math.max(0L, j6 - j4);
                                ?? r13 = 0;
                                String M02 = ve6.M0(2131749526, null);
                                SpannableStringBuilder j7 = px7.j(j4 - p2);
                                kob kobVar = tw7Var2.U1;
                                kobVar.g(M02, j7, null, null);
                                if (p2 > 0) {
                                    r13 = 0;
                                    kobVar.g(ve6.M0(2131749528, null), TextUtils.concat(px7.j(p2), " ", l51.b(px7.h(g), null, ysbVar2, null)), null, null);
                                }
                                if (j5 > j4) {
                                    kobVar.g(ve6.M0(2131749493, r13), px7.j(max), r13, r13);
                                }
                                kobVar.g(ve6.M0(2131749527, r13), px7.j(j6), r13, r13);
                                kobVar.g(ve6.M0(2131749485, r13), i4, r13, r13);
                                int i5 = tL_payments_starGiftOnchainOfferTx.expires_at;
                                if (i5 > 0) {
                                    tw7Var = tw7Var2;
                                    kobVar.g(ve6.M0(2131749529, r13), ve6.x(i5, true), r13, r13);
                                } else {
                                    tw7Var = tw7Var2;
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
                                tw7 tw7Var3 = tw7Var;
                                tw7Var3.a1(gl.T2(ve6.M0(2131749532, null)));
                                tw7Var3.l2 = 2131749567;
                                tw7Var3.Z0(p);
                                tw7Var3.o2 = new k95(sx7Var2, p, i5, (byte) 18);
                                tw7Var3.X0(new gg7(sx7Var, (byte) 16), new vl7(tL_starGiftUnique2, (byte) 6), new uw7(context2, i3, ysbVar2, tw7Var3, (byte) 1));
                                tw7Var3.show();
                                return;
                            }
                            if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                String str2 = tL_starGiftUnique2.slug;
                                vi7 a02 = vi7.a0(i3);
                                a02.a.c(new dc7(a02, str2, (byte) 23));
                            }
                            px7.u(context2, i3, ysbVar2, p31Var2, tL_error, null);
                        }
                    });
                    return;
                }
                return;
            default:
                ((eoa) callback).D0(i, this.b, (ArrayList) obj);
                return;
        }
    }
}
