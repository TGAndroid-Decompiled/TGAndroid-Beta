package defpackage;

import android.app.Activity;
import android.content.Context;
import android.util.LongSparseArray;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.p;
public final class n6b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public n6b(sjb sjbVar, de deVar, TLObject tLObject, TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = sjbVar;
        this.b = deVar;
        this.e = tLObject;
        this.f = getgroupcallstreamrtmpurl;
        this.d = tL_error;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        p pVar = null;
        JSONObject jSONObject = null;
        to9 to9Var = null;
        r3 = null;
        TL_stars.SavedStarGift savedStarGift = null;
        int i = 0;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.b;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                d7b d7bVar = (d7b) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                qmc qmcVar = (qmc) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) obj;
                if (tL_error != null) {
                    qmcVar.a(Boolean.FALSE, tL_error.text);
                    return;
                }
                if (tLObject instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                    paymentForm.invoice.recurring = true;
                    lj7.s1(d7bVar.a).k4(paymentForm.users, false);
                    pVar = new p(paymentForm, tL_inputInvoiceStars, null);
                } else if (tLObject instanceof TLRPC.PaymentReceipt) {
                    pVar = new p((TLRPC.PaymentReceipt) tLObject);
                }
                if (pVar != null) {
                    pVar.a1 = new mpa(qmcVar, (byte) 8);
                    e Q = LaunchActivity.Q();
                    if (Q != 0) {
                        if (bm.v1(Q)) {
                            ?? obj6 = new Object();
                            obj6.a = true;
                            Q.showAsSheet(pVar, obj6);
                            return;
                        }
                        Q.presentFragment(pVar);
                        return;
                    }
                    return;
                }
                qmcVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
            case 1:
                List list = (List) obj5;
                qmc qmcVar2 = (qmc) obj3;
                TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = (TLRPC.TL_inputStorePaymentStarsTopup) obj4;
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    bg4.b("StarsController.buy queryProductDetails done: no products");
                    bm.f3(new b85(qmcVar2, (byte) 4));
                    return;
                }
                rx8 rx8Var = (rx8) list.get(0);
                ox8 a = rx8Var.a();
                if (a == null) {
                    bg4.b("StarsController.buy queryProductDetails done: no details");
                    bm.f3(new b85(qmcVar2, (byte) 5));
                    return;
                }
                tL_inputStorePaymentStarsTopup.currency = a.c;
                tL_inputStorePaymentStarsTopup.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_starsTopupOption.currency)) * (a.b / 1000000.0d));
                mj0.h().c(rx8Var.c, new dx(qmcVar2, (byte) 17));
                mj0.h().h = new b85(qmcVar2, (byte) 6);
                bg4.b("StarsController.buy launchBillingFlow");
                mj0 h = mj0.h();
                k5 a2 = k5.a(dlc.t0);
                u37 u37Var = new u37((byte) 7, false);
                u37Var.T((rx8) list.get(0));
                h.k(activity, a2, tL_inputStorePaymentStarsTopup, Collections.singletonList(u37Var.h()));
                return;
            case 2:
                TLObject tLObject2 = (TLObject) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj3;
                xmc xmcVar = (xmc) obj;
                int i2 = ((d7b) obj5).a;
                ((de) obj4).dismiss();
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    lj7.s1(i2).k4(tL_payments_savedStarGifts.users, false);
                    lj7.s1(i2).d4(tL_payments_savedStarGifts.chats, false);
                    while (i < tL_payments_savedStarGifts.gifts.size()) {
                        TL_stars.SavedStarGift savedStarGift2 = tL_payments_savedStarGifts.gifts.get(i);
                        if (((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) && ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id == savedStarGift2.msg_id) || ((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) && ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id == savedStarGift2.saved_id)) {
                            savedStarGift = savedStarGift2;
                        } else {
                            i++;
                        }
                    }
                }
                xmcVar.a(savedStarGift);
                return;
            case 3:
                peb pebVar = (peb) obj5;
                String str2 = (String) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj4;
                TLObject tLObject3 = (TLObject) obj2;
                TextView textView = (TextView) obj;
                pebVar.f2 = 0;
                String str3 = pebVar.e2;
                if (str3 != null && str3.equals(str2)) {
                    if (tL_error2 == null && (tLObject3 instanceof TLRPC.TL_boolTrue)) {
                        textView.setText(hi6.M0(2131748956, null));
                        ezb.X(textView, cyb.q6, pebVar.H0);
                        pebVar.g2 = true;
                        return;
                    }
                    textView.setText(hi6.M0(2131748951, null));
                    ezb.X(textView, cyb.j7, pebVar.H0);
                    pebVar.g2 = false;
                    return;
                }
                return;
            case 4:
                TLObject tLObject4 = (TLObject) obj2;
                ArrayList arrayList = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((TLRPC.TL_messages_getStickers) obj4).emoticon;
                xeb xebVar = ((web) obj5).a;
                if (str4.equals(xebVar.S)) {
                    xebVar.P = 0;
                    if (tLObject4 instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject4;
                        int size = arrayList.size();
                        int size2 = tL_messages_stickers.stickers.size();
                        while (i < size2) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i);
                            if (longSparseArray.indexOfKey(document.id) < 0) {
                                arrayList.add(document);
                            }
                            i++;
                        }
                        if (size != arrayList.size()) {
                            xebVar.J.put(arrayList, xebVar.S);
                            if (size == 0) {
                                xebVar.K.add(arrayList);
                            }
                            xebVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                sjb sjbVar = (sjb) obj5;
                TLObject tLObject5 = (TLObject) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                yjb yjbVar = sjbVar.a0;
                ((de) obj3).dismiss();
                if (tLObject5 instanceof TL_phone.groupCallStreamRtmpUrl) {
                    r43[] r43VarArr = new r43[1];
                    Context context = sjbVar.getContext();
                    int i3 = yjb.T1;
                    int i4 = yjbVar.a;
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject5;
                    if (!yjbVar.B1) {
                        to9Var = new to9(sjbVar, r43VarArr, (byte) 18);
                    }
                    r43 r43Var = new r43(context, i4, getgroupcallstreamrtmpurl, groupcallstreamrtmpurl, to9Var, new s83());
                    r43VarArr[0] = r43Var;
                    r43Var.show();
                    return;
                } else if (tL_error3 != null) {
                    my0 my0Var = yjbVar.c;
                    int i5 = yjb.T1;
                    new m41(my0Var, yjbVar.H0).g0(tL_error3, true);
                    return;
                } else {
                    return;
                }
            case 6:
                wob wobVar = (wob) obj5;
                TLObject tLObject6 = (TLObject) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj3;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                        e41 I = m41.b0(S).I(2131624034, hi6.M0(2131746500, null), hi6.M0(2131746499, null));
                        I.j = 5000;
                        I.j();
                        return;
                    }
                    if (userFull != null) {
                        int i6 = userFull.flags2;
                        if (tL_birthday == null) {
                            userFull.flags2 = i6 & (-33);
                        } else {
                            userFull.flags2 = i6 | 32;
                        }
                        userFull.birthday = tL_birthday;
                        zl7.a0(wobVar.a).p2(userFull, false);
                    }
                    if (tL_error4 != null && (str = tL_error4.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wobVar.b.getContext());
                        String M0 = hi6.M0(2131746496, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = hi6.M0(2131746497, null);
                        o40.v(null, 2131747473, alertDialog$Builder, null);
                        return;
                    }
                    zu2.u(null, 2131743437, m41.b0(S), 2131624012, 36);
                    return;
                }
                return;
            case 7:
                ((s2c) obj5).e((ViewGroup) obj4, (yxb) obj3, (cn0) obj2, (hlb) obj);
                return;
            case 8:
                rbc rbcVar = (rbc) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                s06 s06Var = (s06) obj2;
                s06 s06Var2 = (s06) obj;
                gw1 gw1Var = rbcVar.s;
                if (((lj7) obj4).p2(rbcVar.f, tL_forumTopic.id, null)) {
                    s06Var.v();
                    px7.n(rbcVar.e).G(rbcVar.f, tL_forumTopic.id, false);
                    if (m41.a(gw1Var)) {
                        m41.z(gw1Var, 4, 0, rbcVar.h).j();
                        return;
                    }
                    return;
                }
                s06Var.N(s06Var2);
                return;
            case 9:
                hfc hfcVar = (hfc) obj5;
                ab7 ab7Var = (ab7) obj4;
                String str5 = (String) obj3;
                e31 e31Var = (e31) obj2;
                ab7Var.k.originalLanguage = str5;
                hfcVar.getMessagesStorage().c2(e31Var.a, ab7Var.k);
                hfcVar.M.remove(e31Var);
                ((kr2) obj).a(str5);
                return;
            case 10:
                ((WalletEngine2) obj5).lambda$emulateSendNFT$22((AtomicBoolean) obj4, (qmc) obj3, (TL_wallet.walletTransaction) obj2, (String) obj);
                return;
            case 11:
                ((WalletEngine2) obj5).lambda$prepareSend$52((smc) obj4, (TL_wallet.sendTransfer) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                j09 j09Var = (j09) obj3;
                String str6 = (String) obj2;
                qv0 qv0Var = (qv0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    boolean z = o21.a;
                    webView.onPause();
                    webView.destroy();
                    bm.E2(webView);
                    bm.E2(j09Var);
                    try {
                        jSONObject = new JSONObject(str6);
                    } catch (Exception e) {
                        bg4.g(e, true);
                    }
                    qv0Var.a(jSONObject);
                    return;
                }
                return;
        }
    }

    public n6b(wob wobVar, TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        this.a = (byte) 6;
        this.c = wobVar;
        this.e = tLObject;
        this.b = userFull;
        this.f = tL_birthday;
        this.d = tL_error;
    }

    public n6b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public n6b(Object obj, Object obj2, TLObject tLObject, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = tLObject;
        this.b = obj3;
        this.f = obj4;
    }

    public n6b(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = tLObject;
        this.e = tLObject2;
        this.f = callback;
    }
}
