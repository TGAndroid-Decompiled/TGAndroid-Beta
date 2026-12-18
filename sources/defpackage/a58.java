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
public final class a58 implements yvc {
    public final byte a = 1;
    public final Context b;
    public final int c;
    public final f6c d;
    public final Object e;
    public final TLObject f;
    public final Object g;
    public final Object h;

    public a58(Context context, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx, nd5 nd5Var, f6c f6cVar, d51 d51Var) {
        this.b = context;
        this.c = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = tL_payments_starGiftOnchainOfferTx;
        this.g = nd5Var;
        this.d = f6cVar;
        this.h = d51Var;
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
                ee eeVar = new ee(3, null, this.b);
                eeVar.r(200L);
                TLRPC.TL_messages_checkUrlAuthMatchCode tL_messages_checkUrlAuthMatchCode = new TLRPC.TL_messages_checkUrlAuthMatchCode();
                ((String[]) obj4)[0] = str;
                tL_messages_checkUrlAuthMatchCode.match_code = str;
                tL_messages_checkUrlAuthMatchCode.url = ((TLRPC.TL_messages_requestUrlAuth) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(tL_messages_checkUrlAuthMatchCode, new tc((byte) 0), new kw0(eeVar, (se5) obj3, (String) obj2, this.d, (byte) 14));
                return;
            default:
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj4;
                TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) tLObject;
                final nd5 nd5Var = (nd5) obj3;
                final d51 d51Var = (d51) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = tL_payments_starGiftOnchainOfferTx.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, tL_messageActionStarGiftOnchainOffer.amount - j);
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i > 0) {
                    b = 0;
                    a0 = on6.a0(null, null, 2131749454, j88.n(j), j88.n(max));
                } else {
                    b = 0;
                    a0 = on6.a0(null, null, 2131749452, j88.n(max));
                }
                SpannableStringBuilder V2 = cm.V2(a0);
                if (i > 0) {
                    String n = j88.n(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = n;
                    M0 = on6.a0(null, null, 2131749453, objArr);
                } else {
                    M0 = on6.M0(2131749456, null);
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
                nd5Var.h = walletonchaingiftactionoffercancel;
                nd5Var.i = starGift;
                final long j3 = tL_messageActionStarGiftOnchainOffer.offer_id;
                final boolean[] zArr = new boolean[1];
                r78.j(j3, Long.MAX_VALUE);
                final f6c f6cVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, f6cVar, context);
                l78 l78Var = new l78(zArr, j3, b3);
                ee eeVar2 = alertDialog$Builder.a;
                eeVar2.setOnDismissListener(l78Var);
                eeVar2.V = on6.M0(2131749450, null);
                eeVar2.X = V2;
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                final int i3 = this.c;
                alertDialog$Builder.j(M0, new wd() {
                    @Override
                    public final void p(ee eeVar3, int i4) {
                        nd5 nd5Var2 = nd5Var;
                        Context context2 = context;
                        int i5 = i3;
                        f6c f6cVar2 = f6cVar;
                        if (!i78.T0(context2, i5, f6cVar2, nd5Var2.b + longValue, 2131749519)) {
                            return;
                        }
                        k21 h = eeVar3.h(i4, true, true);
                        h.d();
                        ln7 ln7Var = new ln7(new boolean[1], h, eeVar3, (byte) 25);
                        zArr[0] = true;
                        HashSet hashSet = r78.b;
                        long j4 = j3;
                        hashSet.add(Long.valueOf(j4));
                        r78.j(j4, 300000L);
                        c.D(i5).t0(nd5Var2, new ji1(j4, ln7Var, context2, i5, f6cVar2, d51Var), new pnc(ln7Var, j4, tL_messageActionStarGiftOnchainOffer, (byte) 5), new ju(j4, ln7Var, (byte) 24));
                    }
                });
                alertDialog$Builder.o();
                return;
        }
    }

    public a58(Context context, String[] strArr, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, int i, se5 se5Var, String str, f6c f6cVar) {
        this.b = context;
        this.e = strArr;
        this.f = tL_messages_requestUrlAuth;
        this.c = i;
        this.g = se5Var;
        this.h = str;
        this.d = f6cVar;
    }
}
