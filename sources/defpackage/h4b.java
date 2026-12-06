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
public final class h4b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public h4b(jhb jhbVar, wd wdVar, TLObject tLObject, TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = jhbVar;
        this.b = wdVar;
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
        iy9 iy9Var = null;
        r4 = null;
        TL_stars.SavedStarGift savedStarGift = null;
        int i = 0;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.b;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                x4b x4bVar = (x4b) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                fkc fkcVar = (fkc) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) obj;
                if (tL_error != null) {
                    fkcVar.a(Boolean.FALSE, tL_error.text);
                    return;
                }
                if (tLObject instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                    paymentForm.invoice.recurring = true;
                    qh7.s1(x4bVar.a).k4(paymentForm.users, false);
                    pVar = new p(paymentForm, tL_inputInvoiceStars, null);
                } else if (tLObject instanceof TLRPC.PaymentReceipt) {
                    pVar = new p((TLRPC.PaymentReceipt) tLObject);
                }
                if (pVar != null) {
                    pVar.a1 = new rqa(fkcVar, (byte) 7);
                    e Q = LaunchActivity.Q();
                    if (Q != 0) {
                        if (ul.u1(Q)) {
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
                fkcVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
            case 1:
                List list = (List) obj5;
                fkc fkcVar2 = (fkc) obj3;
                TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = (TLRPC.TL_inputStorePaymentStarsTopup) obj4;
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    if4.b("StarsController.buy queryProductDetails done: no products");
                    ul.e3(new f65(fkcVar2, (byte) 4));
                    return;
                }
                sv8 sv8Var = (sv8) list.get(0);
                pv8 a = sv8Var.a();
                if (a == null) {
                    if4.b("StarsController.buy queryProductDetails done: no details");
                    ul.e3(new f65(fkcVar2, (byte) 5));
                    return;
                }
                tL_inputStorePaymentStarsTopup.currency = a.c;
                tL_inputStorePaymentStarsTopup.amount = (long) (Math.pow(10.0d, gj0.h().g(tL_starsTopupOption.currency)) * (a.b / 1000000.0d));
                gj0.h().c(sv8Var.c, new yw(fkcVar2, (byte) 17));
                gj0.h().h = new f65(fkcVar2, (byte) 6);
                if4.b("StarsController.buy launchBillingFlow");
                gj0 h = gj0.h();
                k5 a2 = k5.a(uic.t0);
                e27 e27Var = new e27((byte) 7, false);
                e27Var.T((sv8) list.get(0));
                h.k(activity, a2, tL_inputStorePaymentStarsTopup, Collections.singletonList(e27Var.q()));
                return;
            case 2:
                TLObject tLObject2 = (TLObject) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj3;
                mkc mkcVar = (mkc) obj;
                int i2 = ((x4b) obj5).a;
                ((wd) obj4).dismiss();
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    qh7.s1(i2).k4(tL_payments_savedStarGifts.users, false);
                    qh7.s1(i2).d4(tL_payments_savedStarGifts.chats, false);
                    while (i < tL_payments_savedStarGifts.gifts.size()) {
                        TL_stars.SavedStarGift savedStarGift2 = tL_payments_savedStarGifts.gifts.get(i);
                        if (((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) && ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id == savedStarGift2.msg_id) || ((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) && ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id == savedStarGift2.saved_id)) {
                            savedStarGift = savedStarGift2;
                        } else {
                            i++;
                        }
                    }
                }
                mkcVar.a(savedStarGift);
                return;
            case 3:
                icb icbVar = (icb) obj5;
                String str2 = (String) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj4;
                TLObject tLObject3 = (TLObject) obj2;
                TextView textView = (TextView) obj;
                icbVar.f2 = 0;
                String str3 = icbVar.e2;
                if (str3 != null && str3.equals(str2)) {
                    if (tL_error2 == null && (tLObject3 instanceof TLRPC.TL_boolTrue)) {
                        textView.setText(fg6.M0(2131748982, null));
                        qwb.X(textView, svb.w6, icbVar.H0);
                        icbVar.g2 = true;
                        return;
                    }
                    textView.setText(fg6.M0(2131748977, null));
                    qwb.X(textView, svb.p7, icbVar.H0);
                    icbVar.g2 = false;
                    return;
                }
                return;
            case 4:
                TLObject tLObject4 = (TLObject) obj2;
                ArrayList arrayList = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((TLRPC.TL_messages_getStickers) obj4).emoticon;
                pcb pcbVar = ((ocb) obj5).a;
                if (str4.equals(pcbVar.S)) {
                    pcbVar.P = 0;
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
                            pcbVar.J.put(arrayList, pcbVar.S);
                            if (size == 0) {
                                pcbVar.K.add(arrayList);
                            }
                            pcbVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                jhb jhbVar = (jhb) obj5;
                TLObject tLObject5 = (TLObject) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                ohb ohbVar = jhbVar.a0;
                ((wd) obj3).dismiss();
                if (tLObject5 instanceof TL_phone.groupCallStreamRtmpUrl) {
                    a43[] a43VarArr = new a43[1];
                    Context context = jhbVar.getContext();
                    int i3 = ohb.T1;
                    int i4 = ohbVar.a;
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject5;
                    if (!ohbVar.B1) {
                        iy9Var = new iy9(jhbVar, a43VarArr, (byte) 15);
                    }
                    a43 a43Var = new a43(context, i4, getgroupcallstreamrtmpurl, groupcallstreamrtmpurl, iy9Var, new b83());
                    a43VarArr[0] = a43Var;
                    a43Var.show();
                    return;
                } else if (tL_error3 != null) {
                    hy0 hy0Var = ohbVar.c;
                    int i5 = ohb.T1;
                    new h41(hy0Var, ohbVar.H0).g0(tL_error3, true);
                    return;
                } else {
                    return;
                }
            case 6:
                mmb mmbVar = (mmb) obj5;
                TLObject tLObject6 = (TLObject) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj3;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                        z31 I = h41.b0(S).I(2131624034, fg6.M0(2131746533, null), fg6.M0(2131746532, null));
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
                        gk7.a0(mmbVar.a).m2(userFull, false);
                    }
                    if (tL_error4 != null && (str = tL_error4.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mmbVar.b.getContext());
                        String M0 = fg6.M0(2131746529, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M0;
                        wdVar.U = fg6.M0(2131746530, null);
                        f10.u(null, 2131747506, alertDialog$Builder, null);
                        return;
                    }
                    gu2.u(null, 2131743476, h41.b0(S), 2131624012, 36);
                    return;
                }
                return;
            case 7:
                ((e0c) obj5).e((ViewGroup) obj4, (nvb) obj3, (wm0) obj2, (xib) obj);
                return;
            case 8:
                d9c d9cVar = (d9c) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                sy5 sy5Var = (sy5) obj2;
                sy5 sy5Var2 = (sy5) obj;
                gw1 gw1Var = d9cVar.s;
                if (((qh7) obj4).p2(d9cVar.f, tL_forumTopic.id, null)) {
                    sy5Var.v();
                    xv7.n(d9cVar.e).G(d9cVar.f, tL_forumTopic.id, false);
                    if (h41.a(gw1Var)) {
                        h41.z(gw1Var, 4, 0, d9cVar.h).j();
                        return;
                    }
                    return;
                }
                sy5Var.N(sy5Var2);
                return;
            case 9:
                tcc tccVar = (tcc) obj5;
                k97 k97Var = (k97) obj4;
                String str5 = (String) obj3;
                z21 z21Var = (z21) obj2;
                k97Var.k.originalLanguage = str5;
                tccVar.getMessagesStorage().a2(z21Var.a, k97Var.k);
                tccVar.M.remove(z21Var);
                ((uq2) obj).a(str5);
                return;
            case 10:
                ((WalletEngine2) obj5).lambda$emulateSendNFT$22((AtomicBoolean) obj4, (fkc) obj3, (TL_wallet.walletTransaction) obj2, (String) obj);
                return;
            case 11:
                ((WalletEngine2) obj5).lambda$prepareSend$52((hkc) obj4, (TL_wallet.sendTransfer) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                gy8 gy8Var = (gy8) obj3;
                String str6 = (String) obj2;
                lv0 lv0Var = (lv0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    boolean z = j21.a;
                    webView.onPause();
                    webView.destroy();
                    ul.D2(webView);
                    ul.D2(gy8Var);
                    try {
                        jSONObject = new JSONObject(str6);
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                    lv0Var.a(jSONObject);
                    return;
                }
                return;
        }
    }

    public h4b(mmb mmbVar, TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        this.a = (byte) 6;
        this.c = mmbVar;
        this.e = tLObject;
        this.b = userFull;
        this.f = tL_birthday;
        this.d = tL_error;
    }

    public h4b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public h4b(Object obj, Object obj2, TLObject tLObject, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = tLObject;
        this.b = obj3;
        this.f = obj4;
    }

    public h4b(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = tLObject;
        this.e = tLObject2;
        this.f = callback;
    }
}
