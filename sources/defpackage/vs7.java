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
public final class vs7 implements rfc {
    public final byte a = 1;
    public final Context b;
    public final int c;
    public final wqb d;
    public final Object e;
    public final TLObject f;
    public final Object g;
    public final Object h;

    public vs7(Context context, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx, t45 t45Var, wqb wqbVar, d41 d41Var) {
        this.b = context;
        this.c = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = tL_payments_starGiftOnchainOfferTx;
        this.g = t45Var;
        this.d = wqbVar;
        this.h = d41Var;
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
                ie ieVar = new ie(3, null, this.b);
                ieVar.q(200L);
                TLRPC.TL_messages_checkUrlAuthMatchCode tL_messages_checkUrlAuthMatchCode = new TLRPC.TL_messages_checkUrlAuthMatchCode();
                ((String[]) obj4)[0] = str;
                tL_messages_checkUrlAuthMatchCode.match_code = str;
                tL_messages_checkUrlAuthMatchCode.url = ((TLRPC.TL_messages_requestUrlAuth) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(tL_messages_checkUrlAuthMatchCode, new lc((byte) 0), new nv0(ieVar, (p55) obj3, (String) obj2, this.d, (byte) 13));
                return;
            default:
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj4;
                TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) tLObject;
                final t45 t45Var = (t45) obj3;
                final d41 d41Var = (d41) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = tL_payments_starGiftOnchainOfferTx.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, tL_messageActionStarGiftOnchainOffer.amount - j);
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i > 0) {
                    b = 0;
                    a0 = nd6.a0(null, null, 2131749479, nv7.l(j), nv7.l(max));
                } else {
                    b = 0;
                    a0 = nd6.a0(null, null, 2131749477, nv7.l(max));
                }
                SpannableStringBuilder S2 = hm.S2(a0);
                if (i > 0) {
                    String l = nv7.l(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = l;
                    M0 = nd6.a0(null, null, 2131749478, objArr);
                } else {
                    M0 = nd6.M0(2131749481, null);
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
                t45Var.h = walletonchaingiftactionoffercancel;
                t45Var.i = starGift;
                final long j3 = tL_messageActionStarGiftOnchainOffer.offer_id;
                final boolean[] zArr = new boolean[1];
                av7.j(j3, Long.MAX_VALUE);
                final wqb wqbVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, wqbVar, context);
                uu7 uu7Var = new uu7(zArr, j3, b3);
                ie ieVar2 = alertDialog$Builder.a;
                ieVar2.setOnDismissListener(uu7Var);
                ieVar2.S = nd6.M0(2131749475, null);
                ieVar2.U = S2;
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                final int i3 = this.c;
                alertDialog$Builder.j(M0, new fe() {
                    @Override
                    public final void v(ie ieVar3, int i4) {
                        t45 t45Var2 = t45Var;
                        Context context2 = context;
                        int i5 = i3;
                        wqb wqbVar2 = wqbVar;
                        if (!ru7.Z0(context2, i5, wqbVar2, t45Var2.b + longValue, 2131749544)) {
                            return;
                        }
                        l11 g = ieVar3.g(i4, true, true);
                        g.d();
                        kf7 kf7Var = new kf7(new boolean[1], g, ieVar3, (byte) 15);
                        zArr[0] = true;
                        HashSet hashSet = av7.b;
                        long j4 = j3;
                        hashSet.add(Long.valueOf(j4));
                        av7.j(j4, 300000L);
                        c.C(i5).p0(t45Var2, new dh1(j4, kf7Var, context2, i5, wqbVar2, d41Var), new q7c(kf7Var, j4, tL_messageActionStarGiftOnchainOffer, (byte) 5), new ju(j4, kf7Var, (byte) 22));
                    }
                });
                alertDialog$Builder.o();
                return;
        }
    }

    public vs7(Context context, String[] strArr, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, int i, p55 p55Var, String str, wqb wqbVar) {
        this.b = context;
        this.e = strArr;
        this.f = tL_messages_requestUrlAuth;
        this.c = i;
        this.g = p55Var;
        this.h = str;
        this.d = wqbVar;
    }
}
