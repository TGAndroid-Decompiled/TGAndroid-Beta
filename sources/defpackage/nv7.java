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
public final class nv7 implements qic {
    public final byte a = 1;
    public final Context b;
    public final int c;
    public final stb d;
    public final Object e;
    public final TLObject f;
    public final Object g;
    public final Object h;

    public nv7(Context context, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx, k65 k65Var, stb stbVar, b41 b41Var) {
        this.b = context;
        this.c = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = tL_payments_starGiftOnchainOfferTx;
        this.g = k65Var;
        this.d = stbVar;
        this.h = b41Var;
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
                pd pdVar = new pd(3, null, this.b);
                pdVar.q(200L);
                TLRPC.TL_messages_checkUrlAuthMatchCode tL_messages_checkUrlAuthMatchCode = new TLRPC.TL_messages_checkUrlAuthMatchCode();
                ((String[]) obj4)[0] = str;
                tL_messages_checkUrlAuthMatchCode.match_code = str;
                tL_messages_checkUrlAuthMatchCode.url = ((TLRPC.TL_messages_requestUrlAuth) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(tL_messages_checkUrlAuthMatchCode, new pc((byte) 0), new lv0(pdVar, (p75) obj3, (String) obj2, this.d, (byte) 14));
                return;
            default:
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj4;
                TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) tLObject;
                final k65 k65Var = (k65) obj3;
                final b41 b41Var = (b41) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = tL_payments_starGiftOnchainOfferTx.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, tL_messageActionStarGiftOnchainOffer.amount - j);
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i > 0) {
                    b = 0;
                    a0 = pf6.a0(null, null, 2131749503, gy7.l(j), gy7.l(max));
                } else {
                    b = 0;
                    a0 = pf6.a0(null, null, 2131749501, gy7.l(max));
                }
                SpannableStringBuilder T2 = ol.T2(a0);
                if (i > 0) {
                    String l = gy7.l(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = l;
                    M0 = pf6.a0(null, null, 2131749502, objArr);
                } else {
                    M0 = pf6.M0(2131749505, null);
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
                k65Var.h = walletonchaingiftactionoffercancel;
                k65Var.i = starGift;
                final long j3 = tL_messageActionStarGiftOnchainOffer.offer_id;
                final boolean[] zArr = new boolean[1];
                tx7.j(j3, Long.MAX_VALUE);
                final stb stbVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, stbVar, context);
                nx7 nx7Var = new nx7(zArr, j3, b3);
                pd pdVar2 = alertDialog$Builder.a;
                pdVar2.setOnDismissListener(nx7Var);
                pdVar2.S = pf6.M0(2131749499, null);
                pdVar2.U = T2;
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                final int i3 = this.c;
                alertDialog$Builder.j(M0, new md() {
                    @Override
                    public final void n(pd pdVar3, int i4) {
                        k65 k65Var2 = k65Var;
                        Context context2 = context;
                        int i5 = i3;
                        stb stbVar2 = stbVar;
                        if (!kx7.T0(context2, i5, stbVar2, k65Var2.b + longValue, 2131749568)) {
                            return;
                        }
                        j11 g = pdVar3.g(i4, true, true);
                        g.d();
                        uh7 uh7Var = new uh7(new boolean[1], g, pdVar3, (byte) 20);
                        zArr[0] = true;
                        HashSet hashSet = tx7.b;
                        long j4 = j3;
                        hashSet.add(Long.valueOf(j4));
                        tx7.j(j4, 300000L);
                        c.D(i5).s0(k65Var2, new eh1(j4, uh7Var, context2, i5, stbVar2, b41Var), new oac(uh7Var, j4, tL_messageActionStarGiftOnchainOffer, (byte) 5), new vt(j4, uh7Var, (byte) 22));
                    }
                });
                alertDialog$Builder.o();
                return;
        }
    }

    public nv7(Context context, String[] strArr, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, int i, p75 p75Var, String str, stb stbVar) {
        this.b = context;
        this.e = strArr;
        this.f = tL_messages_requestUrlAuth;
        this.c = i;
        this.g = p75Var;
        this.h = str;
        this.d = stbVar;
    }
}
