package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.p;
public final class keb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public keb(TLObject tLObject, yuc yucVar, TLRPC.TL_error tL_error, String str, TLObject tLObject2) {
        this.a = (byte) 10;
        this.e = tLObject;
        this.c = yucVar;
        this.d = tL_error;
        this.b = str;
        this.f = tLObject2;
    }

    @Override
    public final void run() {
        String str;
        String M0;
        byte b = this.a;
        p pVar = null;
        JSONObject jSONObject = null;
        String str2 = null;
        tv9 tv9Var = null;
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
                afb afbVar = (afb) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                rvc rvcVar = (rvc) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) obj;
                if (tL_error != null) {
                    rvcVar.a(Boolean.FALSE, tL_error.text);
                    return;
                }
                if (tLObject instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                    paymentForm.invoice.recurring = true;
                    ep7.s1(afbVar.a).k4(paymentForm.users, false);
                    pVar = new p(paymentForm, tL_inputInvoiceStars, null);
                } else if (tLObject instanceof TLRPC.PaymentReceipt) {
                    pVar = new p((TLRPC.PaymentReceipt) tLObject);
                }
                if (pVar != null) {
                    pVar.d1 = new uva(rvcVar, (byte) 10);
                    e Q = LaunchActivity.Q();
                    if (Q != 0) {
                        if (cm.v1(Q)) {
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
                rvcVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
            case 1:
                List list = (List) obj5;
                rvc rvcVar2 = (rvc) obj3;
                TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = (TLRPC.TL_inputStorePaymentStarsTopup) obj4;
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    pj4.b("StarsController.buy queryProductDetails done: no products");
                    cm.f3(new sc5(rvcVar2, (byte) 4));
                    return;
                }
                n49 n49Var = (n49) list.get(0);
                j49 a = n49Var.a();
                if (a == null) {
                    pj4.b("StarsController.buy queryProductDetails done: no details");
                    cm.f3(new sc5(rvcVar2, (byte) 5));
                    return;
                }
                tL_inputStorePaymentStarsTopup.currency = a.c;
                tL_inputStorePaymentStarsTopup.amount = (long) (Math.pow(10.0d, yj0.h().g(tL_starsTopupOption.currency)) * (a.b / 1000000.0d));
                yj0.h().c(n49Var.c, new fx(rvcVar2, (byte) 17));
                yj0.h().h = new sc5(rvcVar2, (byte) 6);
                pj4.b("StarsController.buy launchBillingFlow");
                yj0 h = yj0.h();
                k5 a2 = k5.a(ztc.w0);
                ?? obj7 = new Object();
                obj7.W((n49) list.get(0));
                h.k(activity, a2, tL_inputStorePaymentStarsTopup, Collections.singletonList(obj7.o()));
                return;
            case 2:
                TLObject tLObject2 = (TLObject) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj3;
                yvc yvcVar = (yvc) obj;
                int i2 = ((afb) obj5).a;
                ((ee) obj4).dismiss();
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    ep7.s1(i2).k4(tL_payments_savedStarGifts.users, false);
                    ep7.s1(i2).d4(tL_payments_savedStarGifts.chats, false);
                    while (i < tL_payments_savedStarGifts.gifts.size()) {
                        TL_stars.SavedStarGift savedStarGift2 = tL_payments_savedStarGifts.gifts.get(i);
                        if (((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) && ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id == savedStarGift2.msg_id) || ((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) && ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id == savedStarGift2.saved_id)) {
                            savedStarGift = savedStarGift2;
                        } else {
                            i++;
                        }
                    }
                }
                yvcVar.a(savedStarGift);
                return;
            case 3:
                lmb lmbVar = (lmb) obj5;
                String str3 = (String) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj4;
                TLObject tLObject3 = (TLObject) obj2;
                TextView textView = (TextView) obj;
                lmbVar.i2 = 0;
                String str4 = lmbVar.h2;
                if (str4 != null && str4.equals(str3)) {
                    if (tL_error2 == null && (tLObject3 instanceof TLRPC.TL_boolTrue)) {
                        textView.setText(on6.M0(2131748920, null));
                        m7c.X(textView, j6c.q6, lmbVar.K0);
                        lmbVar.j2 = true;
                        return;
                    }
                    textView.setText(on6.M0(2131748915, null));
                    m7c.X(textView, j6c.j7, lmbVar.K0);
                    lmbVar.j2 = false;
                    return;
                }
                return;
            case 4:
                TLObject tLObject4 = (TLObject) obj2;
                ArrayList arrayList = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str5 = ((TLRPC.TL_messages_getStickers) obj4).emoticon;
                smb smbVar = ((rmb) obj5).a;
                if (str5.equals(smbVar.V)) {
                    smbVar.S = 0;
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
                            smbVar.M.put(arrayList, smbVar.V);
                            if (size == 0) {
                                smbVar.N.add(arrayList);
                            }
                            smbVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                prb prbVar = (prb) obj5;
                TLObject tLObject5 = (TLObject) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                urb urbVar = prbVar.d0;
                ((ee) obj3).dismiss();
                if (tLObject5 instanceof TL_phone.groupCallStreamRtmpUrl) {
                    v53[] v53VarArr = new v53[1];
                    Context context = prbVar.getContext();
                    int i3 = urb.W1;
                    int i4 = urbVar.a;
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject5;
                    if (!urbVar.E1) {
                        tv9Var = new tv9(prbVar, v53VarArr, (byte) 18);
                    }
                    v53 v53Var = new v53(context, i4, getgroupcallstreamrtmpurl, groupcallstreamrtmpurl, tv9Var, new y93());
                    v53VarArr[0] = v53Var;
                    v53Var.show();
                    return;
                } else if (tL_error3 != null) {
                    az0 az0Var = urbVar.c;
                    int i5 = urb.W1;
                    new d51(az0Var, urbVar.K0).g0(tL_error3, true);
                    return;
                } else {
                    return;
                }
            case 6:
                bxb bxbVar = (bxb) obj5;
                TLObject tLObject6 = (TLObject) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj3;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                        w41 I = d51.b0(S).I(2131624048, on6.M0(2131746464, null), on6.M0(2131746463, null));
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
                        sr7.a0(bxbVar.a).p2(userFull, false);
                    }
                    if (tL_error4 != null && (str = tL_error4.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bxbVar.b.getContext());
                        String M02 = on6.M0(2131746460, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M02;
                        eeVar.X = on6.M0(2131746461, null);
                        y40.v(null, 2131747437, alertDialog$Builder, null);
                        return;
                    }
                    xv2.v(null, 2131743401, d51.b0(S), 2131624012, 36);
                    return;
                }
                return;
            case 7:
                ((fbc) obj5).e((ViewGroup) obj4, (f6c) obj3, (tn0) obj2, (etb) obj);
                return;
            case 8:
                ekc ekcVar = (ekc) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                y56 y56Var = (y56) obj2;
                y56 y56Var2 = (y56) obj;
                zw1 zw1Var = ekcVar.s;
                if (((ep7) obj4).p2(ekcVar.f, tL_forumTopic.id, null)) {
                    y56Var.v();
                    t38.n(ekcVar.e).G(ekcVar.f, tL_forumTopic.id, false);
                    if (d51.a(zw1Var)) {
                        d51.z(zw1Var, 4, 0, ekcVar.h).j();
                        return;
                    }
                    return;
                }
                y56Var.N(y56Var2);
                return;
            case 9:
                boc bocVar = (boc) obj5;
                ug7 ug7Var = (ug7) obj4;
                String str6 = (String) obj3;
                w31 w31Var = (w31) obj2;
                ug7Var.k.originalLanguage = str6;
                bocVar.getMessagesStorage().c2(w31Var.a, ug7Var.k);
                bocVar.P.remove(w31Var);
                ((ps2) obj).a(str6);
                return;
            case 10:
                yuc yucVar = (yuc) obj5;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj4;
                String str7 = (String) obj3;
                TLObject tLObject7 = (TLObject) obj;
                if (!(((TLObject) obj2) instanceof TL_fragment.TL_assignUsernameResultAssigned)) {
                    d51 d51Var = yucVar.m;
                    if (tL_error5 != null) {
                        str2 = tL_error5.text;
                    }
                    bvc.h(d51Var, str2);
                    return;
                }
                Runnable runnable = yucVar.l;
                if (runnable != null) {
                    runnable.run();
                }
                int i7 = yucVar.b;
                jz0 jz0Var = yucVar.c;
                String str8 = yucVar.d;
                if (tLObject7 instanceof TLRPC.User) {
                    M0 = muc.r((TLRPC.User) tLObject7);
                } else if (tLObject7 instanceof TLRPC.Chat) {
                    M0 = ((TLRPC.Chat) tLObject7).title;
                } else {
                    M0 = on6.M0(2131750443, null);
                }
                String a0 = on6.a0(null, null, 2131750465, str7, M0);
                f6c f6cVar = yucVar.f;
                if (!jz0Var.L) {
                    jz0Var.dismiss();
                }
                Context context2 = jz0Var.getContext();
                SpannableStringBuilder V2 = cm.V2(a0);
                TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo = new TL_fragment.TL_getCollectibleInfo();
                TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                tL_inputCollectibleUsername.username = str8;
                tL_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                ConnectionsManager.getInstance(i7).sendRequest(tL_getCollectibleInfo, new xv0((Object) context2, str8, (Object) f6cVar, (Object) V2, (byte) 29));
                return;
            case 11:
                ((WalletEngine2) obj5).lambda$emulateSendNFT$22((AtomicBoolean) obj4, (rvc) obj3, (TL_wallet.walletTransaction) obj2, (String) obj);
                return;
            case 12:
                ((WalletEngine2) obj5).lambda$prepareSend$52((tvc) obj4, (TL_wallet.sendTransfer) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                d79 d79Var = (d79) obj3;
                String str9 = (String) obj2;
                ew0 ew0Var = (ew0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    boolean z = g31.a;
                    webView.onPause();
                    webView.destroy();
                    cm.E2(webView);
                    cm.E2(d79Var);
                    try {
                        jSONObject = new JSONObject(str9);
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                    ew0Var.a(jSONObject);
                    return;
                }
                return;
        }
    }

    public keb(bxb bxbVar, TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        this.a = (byte) 6;
        this.c = bxbVar;
        this.e = tLObject;
        this.b = userFull;
        this.f = tL_birthday;
        this.d = tL_error;
    }

    public keb(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public keb(Object obj, Object obj2, TLObject tLObject, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = tLObject;
        this.b = obj3;
        this.f = obj4;
    }

    public keb(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = tLObject;
        this.e = tLObject2;
        this.f = callback;
    }

    public keb(prb prbVar, ee eeVar, TLObject tLObject, TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = prbVar;
        this.b = eeVar;
        this.e = tLObject;
        this.f = getgroupcallstreamrtmpurl;
        this.d = tL_error;
    }
}
