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
public final class d08 implements cqc {
    public final byte a = 1;
    public final Context b;
    public final int c;
    public final k0c d;
    public final Object e;
    public final TLObject f;
    public final Object g;
    public final Object h;

    public d08(Context context, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx, h95 h95Var, k0c k0cVar, j41 j41Var) {
        this.b = context;
        this.c = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = tL_payments_starGiftOnchainOfferTx;
        this.g = h95Var;
        this.d = k0cVar;
        this.h = j41Var;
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
                de deVar = new de(3, null, this.b);
                deVar.r(200L);
                TLMethod_messages_checkUrlAuthMatchCode tLMethod_messages_checkUrlAuthMatchCode = new TLMethod_messages_checkUrlAuthMatchCode();
                ((String[]) obj4)[0] = str;
                tLMethod_messages_checkUrlAuthMatchCode.match_code = str;
                tLMethod_messages_checkUrlAuthMatchCode.url = ((TLMethod_messages_requestUrlAuth) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(tLMethod_messages_checkUrlAuthMatchCode, new tc((byte) 0), new sv0(deVar, (la5) obj3, (String) obj2, this.d, (byte) 14));
                return;
            default:
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj4;
                TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) tLObject;
                final h95 h95Var = (h95) obj3;
                final j41 j41Var = (j41) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = tL_payments_starGiftOnchainOfferTx.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, tL_messageActionStarGiftOnchainOffer.amount - j);
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i > 0) {
                    b = 0;
                    a0 = wi6.a0(null, null, 2131749441, l38.n(j), l38.n(max));
                } else {
                    b = 0;
                    a0 = wi6.a0(null, null, 2131749439, l38.n(max));
                }
                SpannableStringBuilder W2 = bm.W2(a0);
                if (i > 0) {
                    String n = l38.n(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = n;
                    M0 = wi6.a0(null, null, 2131749440, objArr);
                } else {
                    M0 = wi6.M0(2131749443, null);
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
                h95Var.h = walletonchaingiftactionoffercancel;
                h95Var.i = starGift;
                final long j3 = tL_messageActionStarGiftOnchainOffer.offer_id;
                final boolean[] zArr = new boolean[1];
                t28.j(j3, Long.MAX_VALUE);
                final k0c k0cVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, k0cVar, context);
                n28 n28Var = new n28(zArr, j3, b3);
                de deVar2 = alertDialog$Builder.a;
                deVar2.setOnDismissListener(n28Var);
                deVar2.S = wi6.M0(2131749437, null);
                deVar2.U = W2;
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                final int i3 = this.c;
                alertDialog$Builder.j(M0, new vd() {
                    @Override
                    public final void u(de deVar3, int i4) {
                        h95 h95Var2 = h95Var;
                        Context context2 = context;
                        int i5 = i3;
                        k0c k0cVar2 = k0cVar;
                        if (!k28.U0(context2, i5, k0cVar2, h95Var2.b + longValue, 2131749506)) {
                            return;
                        }
                        r11 h = deVar3.h(i4, true, true);
                        h.d();
                        ki7 ki7Var = new ki7(new boolean[1], h, deVar3, (byte) 28);
                        zArr[0] = true;
                        HashSet hashSet = t28.b;
                        long j4 = j3;
                        hashSet.add(Long.valueOf(j4));
                        t28.j(j4, 300000L);
                        c.F(i5).w0(h95Var2, new mh1(j4, ki7Var, context2, i5, k0cVar2, j41Var), new ohc(ki7Var, j4, tL_messageActionStarGiftOnchainOffer, (byte) 5), new hu(j4, ki7Var, (byte) 24));
                    }
                });
                alertDialog$Builder.o();
                return;
        }
    }

    public d08(Context context, String[] strArr, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, int i, la5 la5Var, String str, k0c k0cVar) {
        this.b = context;
        this.e = strArr;
        this.f = tLMethod_messages_requestUrlAuth;
        this.c = i;
        this.g = la5Var;
        this.h = str;
        this.d = k0cVar;
    }
}
