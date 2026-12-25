package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_messages_checkUrlAuthMatchCode;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class b68 implements cxc {
    public final byte a = 1;
    public final Context b;
    public final int c;
    public final z6c d;
    public final Object e;
    public final TLObject f;
    public final Object g;
    public final Object h;

    public b68(Context context, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx, se5 se5Var, z6c z6cVar, b61 b61Var) {
        this.b = context;
        this.c = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = tL_payments_starGiftOnchainOfferTx;
        this.g = se5Var;
        this.d = z6cVar;
        this.h = b61Var;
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
                ef efVar = new ef(3, null, this.b);
                efVar.r(200L);
                TLMethod_messages_checkUrlAuthMatchCode tLMethod_messages_checkUrlAuthMatchCode = new TLMethod_messages_checkUrlAuthMatchCode();
                ((String[]) obj4)[0] = str;
                tLMethod_messages_checkUrlAuthMatchCode.match_code = str;
                tLMethod_messages_checkUrlAuthMatchCode.url = ((TLMethod_messages_requestUrlAuth) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(tLMethod_messages_checkUrlAuthMatchCode, new oc((byte) 0), new ix0(efVar, (yf5) obj3, (String) obj2, this.d, (byte) 14));
                return;
            default:
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj4;
                TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) tLObject;
                final se5 se5Var = (se5) obj3;
                final b61 b61Var = (b61) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = tL_payments_starGiftOnchainOfferTx.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, tL_messageActionStarGiftOnchainOffer.amount - j);
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i > 0) {
                    b = 0;
                    a0 = uo6.a0(null, null, 2131749411, b98.n(j), b98.n(max));
                } else {
                    b = 0;
                    a0 = uo6.a0(null, null, 2131749409, b98.n(max));
                }
                SpannableStringBuilder W2 = cn.W2(a0);
                if (i > 0) {
                    String n = b98.n(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = n;
                    M0 = uo6.a0(null, null, 2131749410, objArr);
                } else {
                    M0 = uo6.M0(2131749413, null);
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
                se5Var.h = walletonchaingiftactionoffercancel;
                se5Var.i = starGift;
                final long j3 = tL_messageActionStarGiftOnchainOffer.offer_id;
                final boolean[] zArr = new boolean[1];
                j88.j(j3, Long.MAX_VALUE);
                final z6c z6cVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, z6cVar, context);
                d88 d88Var = new d88(zArr, j3, b3);
                ef efVar2 = alertDialog$Builder.a;
                efVar2.setOnDismissListener(d88Var);
                efVar2.V = uo6.M0(2131749407, null);
                efVar2.X = W2;
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                final int i3 = this.c;
                alertDialog$Builder.j(M0, new we() {
                    @Override
                    public final void y(ef efVar3, int i4) {
                        se5 se5Var2 = se5Var;
                        Context context2 = context;
                        int i5 = i3;
                        z6c z6cVar2 = z6cVar;
                        if (!a88.U0(context2, i5, z6cVar2, se5Var2.b + longValue, 2131749476)) {
                            return;
                        }
                        j31 h = efVar3.h(i4, true, true);
                        h.d();
                        gn7 gn7Var = new gn7(new boolean[1], h, efVar3, (byte) 28);
                        zArr[0] = true;
                        HashSet hashSet = j88.b;
                        long j4 = j3;
                        hashSet.add(Long.valueOf(j4));
                        j88.j(j4, 300000L);
                        c.F(i5).w0(se5Var2, new fj1(j4, gn7Var, context2, i5, z6cVar2, b61Var), new moc(gn7Var, j4, tL_messageActionStarGiftOnchainOffer, (byte) 5), new jv(j4, gn7Var, (byte) 23));
                    }
                });
                alertDialog$Builder.o();
                return;
        }
    }

    public b68(Context context, String[] strArr, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, int i, yf5 yf5Var, String str, z6c z6cVar) {
        this.b = context;
        this.e = strArr;
        this.f = tLMethod_messages_requestUrlAuth;
        this.c = i;
        this.g = yf5Var;
        this.h = str;
        this.d = z6cVar;
    }
}
