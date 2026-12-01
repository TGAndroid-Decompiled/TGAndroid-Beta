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
public final class ux7 implements vhc {
    public final byte a;
    public final long b;
    public final int c;
    public final KeyEvent.Callback d;

    public ux7(KeyEvent.Callback callback, long j, int i, byte b) {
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
                wx7 wx7Var = (wx7) callback;
                Long l = (Long) obj;
                if (!wx7Var.I) {
                    final Context context = wx7Var.getContext();
                    final int i2 = wx7Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = wx7Var.h1;
                    final long j = wx7Var.i1;
                    long longValue = l.longValue();
                    final atb atbVar = wx7Var.H0;
                    o51 o51Var = wx7Var.r1;
                    Objects.requireNonNull(o51Var);
                    final vl7 vl7Var = new vl7(o51Var, (byte) 7);
                    final p31 p31Var = new p31(wx7Var.c, wx7Var.H0);
                    final tx7 tx7Var = new tx7(wx7Var, (byte) 1);
                    final tx7 tx7Var2 = new tx7(wx7Var, (byte) 2);
                    HashMap hashMap = dx7.a;
                    TL_stars.sendStarGiftOnchainOffer sendstargiftonchainoffer = new TL_stars.sendStarGiftOnchainOffer();
                    sendstargiftonchainoffer.slug = tL_starGiftUnique.slug;
                    final long j2 = this.b;
                    sendstargiftonchainoffer.amount = j2;
                    sendstargiftonchainoffer.duration = i;
                    sendstargiftonchainoffer.random_id = longValue;
                    qx7.i(tL_starGiftUnique);
                    vl7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendstargiftonchainoffer, new hc((byte) 0), new ohc() {
                        @Override
                        public final void a(Object obj2, Object obj3) {
                            String str;
                            String a0;
                            uw7 uw7Var;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj2;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                            vl7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            atb atbVar2 = atbVar;
                            p31 p31Var2 = p31Var;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                p55 p = dx7.p(context2, atbVar2, p31Var2, i3, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    return;
                                }
                                String i4 = qx7.i(tL_starGiftUnique2);
                                uw7 uw7Var2 = new uw7(context2, i3, tL_starGiftUnique2, atbVar2);
                                long j3 = j;
                                if (j3 != 0) {
                                    str = bh3.r(i3, j3);
                                } else {
                                    str = null;
                                }
                                String M0 = ue6.M0(2131749559, null);
                                if (!TextUtils.isEmpty(str)) {
                                    a0 = ue6.a0(null, null, 2131749560, str, i4);
                                } else {
                                    a0 = ue6.a0(null, null, 2131749561, i4);
                                }
                                uw7Var2.b1(gl.T2(a0), M0);
                                int g = qx7.g(tL_starGiftUnique2);
                                long j4 = j2;
                                long p2 = qx7.p(g, j4);
                                long j5 = p.b;
                                long j6 = ((j5 + 99999) / 100000) * 100000;
                                long max = Math.max(0L, j6 - j4);
                                ?? r13 = 0;
                                String M02 = ue6.M0(2131749526, null);
                                SpannableStringBuilder j7 = qx7.j(j4 - p2);
                                lob lobVar = uw7Var2.U1;
                                lobVar.g(M02, j7, null, null);
                                if (p2 > 0) {
                                    r13 = 0;
                                    lobVar.g(ue6.M0(2131749528, null), TextUtils.concat(qx7.j(p2), " ", l51.b(qx7.h(g), null, atbVar2, null)), null, null);
                                }
                                if (j5 > j4) {
                                    lobVar.g(ue6.M0(2131749493, r13), qx7.j(max), r13, r13);
                                }
                                lobVar.g(ue6.M0(2131749527, r13), qx7.j(j6), r13, r13);
                                lobVar.g(ue6.M0(2131749485, r13), i4, r13, r13);
                                int i5 = tL_payments_starGiftOnchainOfferTx.expires_at;
                                if (i5 > 0) {
                                    uw7Var = uw7Var2;
                                    lobVar.g(ue6.M0(2131749529, r13), ue6.x(i5, true), r13, r13);
                                } else {
                                    uw7Var = uw7Var2;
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
                                uw7 uw7Var3 = uw7Var;
                                uw7Var3.a1(gl.T2(ue6.M0(2131749532, null)));
                                uw7Var3.l2 = 2131749567;
                                uw7Var3.Z0(p);
                                uw7Var3.o2 = new j95(tx7Var2, p, i5, (byte) 19);
                                uw7Var3.X0(new ja7(tx7Var, (byte) 19), new vl7(tL_starGiftUnique2, (byte) 6), new vw7(context2, i3, atbVar2, uw7Var3, (byte) 1));
                                uw7Var3.show();
                                return;
                            }
                            if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                String str2 = tL_starGiftUnique2.slug;
                                vi7 a02 = vi7.a0(i3);
                                a02.a.c(new dc7(a02, str2, (byte) 24));
                            }
                            qx7.u(context2, i3, atbVar2, p31Var2, tL_error, null);
                        }
                    });
                    return;
                }
                return;
            default:
                ((foa) callback).D0(i, this.b, (ArrayList) obj);
                return;
        }
    }
}
