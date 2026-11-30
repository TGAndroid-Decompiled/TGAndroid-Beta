package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class ks7 implements gfc {
    public final byte a = 1;
    public final Context b;
    public final int c;
    public final kqb d;
    public final Object e;
    public final TLObject f;
    public final Object g;
    public final Object h;

    public ks7(Context context, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx, x35 x35Var, kqb kqbVar, e31 e31Var) {
        this.b = context;
        this.c = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = tL_payments_starGiftOnchainOfferTx;
        this.g = x35Var;
        this.d = kqbVar;
        this.h = e31Var;
    }

    @Override
    public final void a(Object obj) {
        byte b;
        String a0;
        String M0;
        byte b2 = this.a;
        Object obj2 = this.h;
        Object obj3 = this.g;
        TLObject tLObject = this.f;
        Object obj4 = this.e;
        switch (b2) {
            case 0:
                String str = (String) obj;
                hd hdVar = new hd(3, null, this.b);
                hdVar.q(200L);
                TLRPC.TL_messages_checkUrlAuthMatchCode tL_messages_checkUrlAuthMatchCode = new TLRPC.TL_messages_checkUrlAuthMatchCode();
                ((String[]) obj4)[0] = str;
                tL_messages_checkUrlAuthMatchCode.match_code = str;
                tL_messages_checkUrlAuthMatchCode.url = ((TLRPC.TL_messages_requestUrlAuth) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(tL_messages_checkUrlAuthMatchCode, new hc((byte) 0), new nu0(hdVar, (u45) obj3, (String) obj2, this.d, (byte) 14));
                return;
            default:
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj4;
                TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) tLObject;
                final x35 x35Var = (x35) obj3;
                final e31 e31Var = (e31) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = tL_payments_starGiftOnchainOfferTx.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, tL_messageActionStarGiftOnchainOffer.amount - j);
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i > 0) {
                    b = 0;
                    a0 = sc6.a0(null, null, 2131749503, ev7.l(j), ev7.l(max));
                } else {
                    b = 0;
                    a0 = sc6.a0(null, null, 2131749501, ev7.l(max));
                }
                SpannableStringBuilder T2 = gl.T2(a0);
                if (i > 0) {
                    String l = ev7.l(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = l;
                    M0 = sc6.a0(null, null, 2131749502, objArr);
                } else {
                    M0 = sc6.M0(2131749505, null);
                }
                TL_wallet.walletOnchainGiftActionOfferCancel walletonchaingiftactionoffercancel = new TL_wallet.walletOnchainGiftActionOfferCancel();
                walletonchaingiftactionoffercancel.offer_address = tL_messageActionStarGiftOnchainOffer.offer_address;
                int i2 = walletonchaingiftactionoffercancel.flags;
                walletonchaingiftactionoffercancel.flags = i2 | 2;
                walletonchaingiftactionoffercancel.price = tL_messageActionStarGiftOnchainOffer.amount;
                walletonchaingiftactionoffercancel.refund_amount = max;
                long j2 = tL_payments_starGiftOnchainOfferTx.fine;
                if (j2 > 0) {
                    walletonchaingiftactionoffercancel.flags = i2 | 6;
                    walletonchaingiftactionoffercancel.fine = j2;
                }
                TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
                x35Var.h = walletonchaingiftactionoffercancel;
                x35Var.i = starGift;
                final long j3 = tL_messageActionStarGiftOnchainOffer.offer_id;
                final boolean[] zArr = new boolean[1];
                qu7.j(j3, Long.MAX_VALUE);
                final kqb kqbVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, kqbVar, context);
                ku7 ku7Var = new ku7(zArr, j3, b3);
                hd hdVar2 = alertDialog$Builder.a;
                hdVar2.setOnDismissListener(ku7Var);
                hdVar2.S = sc6.M0(2131749499, null);
                hdVar2.U = T2;
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                final int i3 = this.c;
                alertDialog$Builder.j(M0, new ed() {
                    @Override
                    public final void w(hd hdVar3, int i4) {
                        x35 x35Var2 = x35Var;
                        Context context2 = context;
                        int i5 = i3;
                        kqb kqbVar2 = kqbVar;
                        if (!hu7.Z0(context2, i5, kqbVar2, x35Var2.b + longValue, 2131749568)) {
                            return;
                        }
                        m01 g = hdVar3.g(i4, true, true);
                        g.d();
                        oe7 oe7Var = new oe7(new boolean[1], g, hdVar3, (byte) 20);
                        zArr[0] = true;
                        HashSet hashSet = qu7.b;
                        long j4 = j3;
                        hashSet.add(Long.valueOf(j4));
                        qu7.j(j4, 300000L);
                        c.C(i5).p0(x35Var2, new fg1(j4, oe7Var, context2, i5, kqbVar2, e31Var), new g7c(oe7Var, j4, tL_messageActionStarGiftOnchainOffer, (byte) 5), new jt(j4, oe7Var, (byte) 22));
                    }
                });
                alertDialog$Builder.o();
                return;
        }
    }

    public ks7(Context context, String[] strArr, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, int i, u45 u45Var, String str, kqb kqbVar) {
        this.b = context;
        this.e = strArr;
        this.f = tL_messages_requestUrlAuth;
        this.c = i;
        this.g = u45Var;
        this.h = str;
        this.d = kqbVar;
    }
}
