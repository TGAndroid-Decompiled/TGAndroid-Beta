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
public final class iv7 implements gfc {
    public final byte a;
    public final long b;
    public final int c;
    public final KeyEvent.Callback d;

    public iv7(KeyEvent.Callback callback, long j, int i, byte b) {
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
                kv7 kv7Var = (kv7) callback;
                Long l = (Long) obj;
                if (!kv7Var.J) {
                    final Context context = kv7Var.getContext();
                    final int i2 = kv7Var.a;
                    final TL_stars.TL_starGiftUnique tL_starGiftUnique = kv7Var.l1;
                    final long j = kv7Var.m1;
                    long longValue = l.longValue();
                    final kqb kqbVar = kv7Var.J0;
                    d51 d51Var = kv7Var.v1;
                    Objects.requireNonNull(d51Var);
                    final sj7 sj7Var = new sj7(d51Var, (byte) 7);
                    final e31 e31Var = new e31(kv7Var.c, kv7Var.J0);
                    final hv7 hv7Var = new hv7(kv7Var, (byte) 1);
                    final hv7 hv7Var2 = new hv7(kv7Var, (byte) 2);
                    HashMap hashMap = qu7.a;
                    TL_stars.sendStarGiftOnchainOffer sendstargiftonchainoffer = new TL_stars.sendStarGiftOnchainOffer();
                    sendstargiftonchainoffer.slug = tL_starGiftUnique.slug;
                    final long j2 = this.b;
                    sendstargiftonchainoffer.amount = j2;
                    sendstargiftonchainoffer.duration = i;
                    sendstargiftonchainoffer.random_id = longValue;
                    ev7.i(tL_starGiftUnique);
                    sj7Var.a(Boolean.TRUE);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendstargiftonchainoffer, new hc((byte) 0), new zec() {
                        @Override
                        public final void a(Object obj2, Object obj3) {
                            String str;
                            String a0;
                            hu7 hu7Var;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj2;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                            sj7.this.a(Boolean.FALSE);
                            int i3 = i2;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            Context context2 = context;
                            kqb kqbVar2 = kqbVar;
                            e31 e31Var2 = e31Var;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                x35 p = qu7.p(context2, kqbVar2, e31Var2, i3, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    return;
                                }
                                String i4 = ev7.i(tL_starGiftUnique2);
                                hu7 hu7Var2 = new hu7(context2, i3, tL_starGiftUnique2, kqbVar2);
                                long j3 = j;
                                if (j3 != 0) {
                                    str = fg3.r(i3, j3);
                                } else {
                                    str = null;
                                }
                                String M0 = sc6.M0(2131749559, null);
                                if (!TextUtils.isEmpty(str)) {
                                    a0 = sc6.a0(null, null, 2131749560, str, i4);
                                } else {
                                    a0 = sc6.a0(null, null, 2131749561, i4);
                                }
                                hu7Var2.h1(gl.T2(a0), M0);
                                int g = ev7.g(tL_starGiftUnique2);
                                long j4 = j2;
                                long p2 = ev7.p(g, j4);
                                long j5 = p.b;
                                long j6 = ((j5 + 99999) / 100000) * 100000;
                                long max = Math.max(0L, j6 - j4);
                                ?? r13 = 0;
                                String M02 = sc6.M0(2131749526, null);
                                SpannableStringBuilder j7 = ev7.j(j4 - p2);
                                xlb xlbVar = hu7Var2.Y1;
                                xlbVar.g(M02, j7, null, null);
                                if (p2 > 0) {
                                    r13 = 0;
                                    xlbVar.g(sc6.M0(2131749528, null), TextUtils.concat(ev7.j(p2), " ", a51.b(ev7.h(g), null, kqbVar2, null)), null, null);
                                }
                                if (j5 > j4) {
                                    xlbVar.g(sc6.M0(2131749493, r13), ev7.j(max), r13, r13);
                                }
                                xlbVar.g(sc6.M0(2131749527, r13), ev7.j(j6), r13, r13);
                                xlbVar.g(sc6.M0(2131749485, r13), i4, r13, r13);
                                int i5 = tL_payments_starGiftOnchainOfferTx.expires_at;
                                if (i5 > 0) {
                                    hu7Var = hu7Var2;
                                    xlbVar.g(sc6.M0(2131749529, r13), sc6.x(i5, true), r13, r13);
                                } else {
                                    hu7Var = hu7Var2;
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
                                hu7 hu7Var3 = hu7Var;
                                hu7Var3.g1(gl.T2(sc6.M0(2131749532, null)));
                                hu7Var3.p2 = 2131749567;
                                hu7Var3.f1(p);
                                hu7Var3.s2 = new i75(hv7Var2, p, i5, (byte) 18);
                                hu7Var3.d1(new vi7(hv7Var, (byte) 14), new sj7(tL_starGiftUnique2, (byte) 6), new iu7(context2, i3, kqbVar2, hu7Var3, (byte) 1));
                                hu7Var3.show();
                                return;
                            }
                            if (tL_error != null && "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT".equals(tL_error.text)) {
                                String str2 = tL_starGiftUnique2.slug;
                                rg7 a02 = rg7.a0(i3);
                                a02.a.c(new aa7(a02, str2, (byte) 23));
                            }
                            ev7.u(context2, i3, kqbVar2, e31Var2, tL_error, null);
                        }
                    });
                    return;
                }
                return;
            default:
                ((sla) callback).D0(i, this.b, (ArrayList) obj);
                return;
        }
    }
}
