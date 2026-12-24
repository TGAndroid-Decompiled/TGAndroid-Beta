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
public final class p68 implements kyc {
    public final byte a = 1;
    public final Context b;
    public final int c;
    public final h8c d;
    public final Object e;
    public final TLObject f;
    public final Object g;
    public final Object h;

    public p68(Context context, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx, we5 we5Var, h8c h8cVar, d61 d61Var) {
        this.b = context;
        this.c = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = tL_payments_starGiftOnchainOfferTx;
        this.g = we5Var;
        this.d = h8cVar;
        this.h = d61Var;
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
                ConnectionsManager.getInstance(this.c).sendRequestTyped(tLMethod_messages_checkUrlAuthMatchCode, new oc((byte) 0), new jx0(efVar, (cg5) obj3, (String) obj2, this.d, (byte) 14));
                return;
            default:
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj4;
                TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) tLObject;
                final we5 we5Var = (we5) obj3;
                final d61 d61Var = (d61) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = tL_payments_starGiftOnchainOfferTx.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, tL_messageActionStarGiftOnchainOffer.amount - j);
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i > 0) {
                    b = 0;
                    a0 = xo6.a0(null, null, 2131749408, z98.n(j), z98.n(max));
                } else {
                    b = 0;
                    a0 = xo6.a0(null, null, 2131749406, z98.n(max));
                }
                SpannableStringBuilder W2 = cn.W2(a0);
                if (i > 0) {
                    String n = z98.n(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = n;
                    M0 = xo6.a0(null, null, 2131749407, objArr);
                } else {
                    M0 = xo6.M0(2131749410, null);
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
                we5Var.h = walletonchaingiftactionoffercancel;
                we5Var.i = starGift;
                final long j3 = tL_messageActionStarGiftOnchainOffer.offer_id;
                final boolean[] zArr = new boolean[1];
                g98.j(j3, Long.MAX_VALUE);
                final h8c h8cVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, h8cVar, context);
                a98 a98Var = new a98(zArr, j3, b3);
                ef efVar2 = alertDialog$Builder.a;
                efVar2.setOnDismissListener(a98Var);
                efVar2.V = xo6.M0(2131749404, null);
                efVar2.X = W2;
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                final int i3 = this.c;
                alertDialog$Builder.j(M0, new we() {
                    @Override
                    public final void y(ef efVar3, int i4) {
                        we5 we5Var2 = we5Var;
                        Context context2 = context;
                        int i5 = i3;
                        h8c h8cVar2 = h8cVar;
                        if (!x88.U0(context2, i5, h8cVar2, we5Var2.b + longValue, 2131749473)) {
                            return;
                        }
                        l31 h = efVar3.h(i4, true, true);
                        h.d();
                        vn7 vn7Var = new vn7(new boolean[1], h, efVar3, (byte) 29);
                        zArr[0] = true;
                        HashSet hashSet = g98.b;
                        long j4 = j3;
                        hashSet.add(Long.valueOf(j4));
                        g98.j(j4, 300000L);
                        c.F(i5).w0(we5Var2, new hj1(j4, vn7Var, context2, i5, h8cVar2, d61Var), new vpc(vn7Var, j4, tL_messageActionStarGiftOnchainOffer, (byte) 5), new jv(j4, vn7Var, (byte) 24));
                    }
                });
                alertDialog$Builder.o();
                return;
        }
    }

    public p68(Context context, String[] strArr, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, int i, cg5 cg5Var, String str, h8c h8cVar) {
        this.b = context;
        this.e = strArr;
        this.f = tLMethod_messages_requestUrlAuth;
        this.c = i;
        this.g = cg5Var;
        this.h = str;
        this.d = h8cVar;
    }
}
