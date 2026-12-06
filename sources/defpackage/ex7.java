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
public final class ex7 implements mkc {
    public final byte a = 1;
    public final Context b;
    public final int c;
    public final nvb d;
    public final Object e;
    public final TLObject f;
    public final Object g;
    public final Object h;

    public ex7(Context context, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx, z65 z65Var, nvb nvbVar, h41 h41Var) {
        this.b = context;
        this.c = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = tL_payments_starGiftOnchainOfferTx;
        this.g = z65Var;
        this.d = nvbVar;
        this.h = h41Var;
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
                wd wdVar = new wd(3, null, this.b);
                wdVar.t(200L);
                TLRPC.TL_messages_checkUrlAuthMatchCode tL_messages_checkUrlAuthMatchCode = new TLRPC.TL_messages_checkUrlAuthMatchCode();
                ((String[]) obj4)[0] = str;
                tL_messages_checkUrlAuthMatchCode.match_code = str;
                tL_messages_checkUrlAuthMatchCode.url = ((TLRPC.TL_messages_requestUrlAuth) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(tL_messages_checkUrlAuthMatchCode, new sc((byte) 0), new rv0(wdVar, (e85) obj3, (String) obj2, this.d, (byte) 14));
                return;
            default:
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj4;
                TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) tLObject;
                final z65 z65Var = (z65) obj3;
                final h41 h41Var = (h41) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = tL_payments_starGiftOnchainOfferTx.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, tL_messageActionStarGiftOnchainOffer.amount - j);
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i > 0) {
                    b = 0;
                    a0 = fg6.a0(null, null, 2131749504, wz7.m(j), wz7.m(max));
                } else {
                    b = 0;
                    a0 = fg6.a0(null, null, 2131749502, wz7.m(max));
                }
                SpannableStringBuilder U2 = ul.U2(a0);
                if (i > 0) {
                    String m = wz7.m(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = m;
                    M0 = fg6.a0(null, null, 2131749503, objArr);
                } else {
                    M0 = fg6.M0(2131749506, null);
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
                z65Var.h = walletonchaingiftactionoffercancel;
                z65Var.i = starGift;
                final long j3 = tL_messageActionStarGiftOnchainOffer.offer_id;
                final boolean[] zArr = new boolean[1];
                jz7.j(j3, Long.MAX_VALUE);
                final nvb nvbVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, nvbVar, context);
                dz7 dz7Var = new dz7(zArr, j3, b3);
                wd wdVar2 = alertDialog$Builder.a;
                wdVar2.setOnDismissListener(dz7Var);
                wdVar2.S = fg6.M0(2131749500, null);
                wdVar2.U = U2;
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                final int i3 = this.c;
                alertDialog$Builder.j(M0, new td() {
                    @Override
                    public final void r(wd wdVar3, int i4) {
                        z65 z65Var2 = z65Var;
                        Context context2 = context;
                        int i5 = i3;
                        nvb nvbVar2 = nvbVar;
                        if (!az7.T0(context2, i5, nvbVar2, z65Var2.b + longValue, 2131749569)) {
                            return;
                        }
                        p11 j4 = wdVar3.j(i4, true, true);
                        j4.d();
                        ci7 ci7Var = new ci7(new boolean[1], j4, wdVar3, (byte) 21);
                        zArr[0] = true;
                        HashSet hashSet = jz7.b;
                        long j5 = j3;
                        hashSet.add(Long.valueOf(j5));
                        jz7.j(j5, 300000L);
                        c.D(i5).s0(z65Var2, new kh1(j5, ci7Var, context2, i5, nvbVar2, h41Var), new hcc(ci7Var, j5, tL_messageActionStarGiftOnchainOffer, (byte) 5), new bu(j5, ci7Var, (byte) 22));
                    }
                });
                alertDialog$Builder.o();
                return;
        }
    }

    public ex7(Context context, String[] strArr, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, int i, e85 e85Var, String str, nvb nvbVar) {
        this.b = context;
        this.e = strArr;
        this.f = tL_messages_requestUrlAuth;
        this.c = i;
        this.g = e85Var;
        this.h = str;
        this.d = nvbVar;
    }
}
