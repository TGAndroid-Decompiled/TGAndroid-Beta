package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class l69 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public l69(c4b c4bVar, String str, TL_account.inputSimStatus inputsimstatus, rx9 rx9Var) {
        this.a = (byte) 27;
        this.b = c4bVar;
        this.d = str;
        this.c = inputsimstatus;
        this.e = rx9Var;
    }

    private final void a() {
        TL_account.inputSimStatus inputsimstatus;
        int i;
        String str;
        String str2;
        c4b c4bVar = (c4b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        rx9 rx9Var = (rx9) this.e;
        String str3 = "fallback";
        if (!(tLObject instanceof shc)) {
            StringBuilder sb = new StringBuilder("requestSimBindNative error ");
            if (tL_error != null) {
                str2 = tL_error.text;
            } else {
                str2 = null;
            }
            sb.append(str2);
            c4bVar.v(sb.toString());
            if (tL_error != null && !"SIM_BIND_UNAVAILABLE".equals(tL_error.text)) {
                str3 = tL_error.text;
            }
            rx9Var.a(str3);
            return;
        }
        String str4 = ((shc) tLObject).nonce;
        g4b d = h4b.d(c4bVar.d, a.b, c4bVar.a());
        if (!d.b && (inputsimstatus = d.a) != null && inputsimstatus.status == w8c.simMatchStatusMatched && !inputsimstatus.ambiguous) {
            if (inputsimstatus != null && (inputsimstatus.flags & 2) != 0) {
                i = inputsimstatus.matched_subscription_id;
            } else {
                i = -1;
            }
            if (i > 0) {
                if (c4bVar.a) {
                    str = "recovery";
                } else {
                    str = "bind";
                }
                inputsimstatus.trigger = str;
                inputsimstatus.seq = c4bVar.w();
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                inputsimstatus.fresh = true;
                ?? tLMethod = new TLMethod();
                tLMethod.nonce = str4;
                tLMethod.status = inputsimstatus;
                c4bVar.getConnectionsManager().sendRequest(tLMethod, new ok2((Object) c4bVar, (Object) inputsimstatus, (Object) rx9Var, true, (Object) str4, (byte) 5), 2);
                return;
            }
        }
        c4bVar.v("native: no match on the live check");
        rx9Var.a("fallback");
    }

    private final void b() {
        geb gebVar = (geb) this.b;
        TLObject tLObject = (TLObject) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
        String str = (String) this.d;
        if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
            TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
            if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !gebVar.L && gebVar.g3 == nftitem && TextUtils.equals(gebVar.F2, str)) {
                kq7.w1(gebVar.a).q4(tL_payments_uniqueStarGift.users, false);
                kq7.w1(gebVar.a).j4(tL_payments_uniqueStarGift.chats, false);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                c.T(nftitem.gift, tL_starGiftUnique);
                nftitem.gift = tL_starGiftUnique;
                gebVar.m2(str, tL_starGiftUnique, gebVar.D2);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l69.run():void");
    }

    public l69(a38 a38Var, TLObject tLObject, Object obj, String str, byte b) {
        this.a = b;
        this.b = a38Var;
        this.c = tLObject;
        this.e = obj;
        this.d = str;
    }

    public l69(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public l69(String str, rhe rheVar, e eVar, qhe qheVar) {
        this.a = (byte) 7;
        this.d = str;
        this.b = rheVar;
        this.c = eVar;
        this.e = qheVar;
    }
}
