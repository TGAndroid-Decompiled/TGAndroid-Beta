package defpackage;

import android.app.Activity;
import android.content.Context;
import android.util.LongSparseArray;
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
public final class l2b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public l2b(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, iic iicVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 9;
        this.b = walletEngine2;
        this.d = atomicBoolean;
        this.c = iicVar;
        this.e = wallettransaction;
        this.f = str;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        ow9 ow9Var = null;
        int i = 0;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                List list = (List) obj5;
                iic iicVar = (iic) obj4;
                TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = (TLRPC.TL_inputStorePaymentStarsTopup) obj3;
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    ue4.b("StarsController.buy queryProductDetails done: no products");
                    ol.d3(new p55(iicVar, (byte) 4));
                    return;
                }
                fu8 fu8Var = (fu8) list.get(0);
                bu8 a = fu8Var.a();
                if (a == null) {
                    ue4.b("StarsController.buy queryProductDetails done: no details");
                    ol.d3(new p55(iicVar, (byte) 5));
                    return;
                }
                tL_inputStorePaymentStarsTopup.currency = a.c;
                tL_inputStorePaymentStarsTopup.amount = (long) (Math.pow(10.0d, aj0.h().g(tL_starsTopupOption.currency)) * (a.b / 1000000.0d));
                aj0.h().c(fu8Var.c, new sw(iicVar, (byte) 17));
                aj0.h().h = new p55(iicVar, (byte) 6);
                ue4.b("StarsController.buy launchBillingFlow");
                aj0 h = aj0.h();
                k5 a2 = k5.a(xgc.t0);
                m17 m17Var = new m17((byte) 7, false);
                m17Var.V((fu8) list.get(0));
                h.k(activity, a2, tL_inputStorePaymentStarsTopup, Collections.singletonList(m17Var.t()));
                return;
            case 1:
                TLObject tLObject = (TLObject) obj3;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj2;
                pic picVar = (pic) obj;
                int i2 = ((b3b) obj5).a;
                ((pd) obj4).dismiss();
                if (tLObject instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject;
                    yg7.s1(i2).i4(tL_payments_savedStarGifts.users, false);
                    yg7.s1(i2).b4(tL_payments_savedStarGifts.chats, false);
                    while (i < tL_payments_savedStarGifts.gifts.size()) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(i);
                        if (((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) && ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id == savedStarGift.msg_id) || ((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) && ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id == savedStarGift.saved_id)) {
                            ow9Var = savedStarGift;
                        } else {
                            i++;
                        }
                    }
                }
                picVar.a(ow9Var);
                return;
            case 2:
                mab mabVar = (mab) obj5;
                String str2 = (String) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TextView textView = (TextView) obj;
                mabVar.f2 = 0;
                String str3 = mabVar.e2;
                if (str3 != null && str3.equals(str2)) {
                    if (tL_error == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                        textView.setText(of6.M0(2131748981, null));
                        uub.X(textView, wtb.w6, mabVar.H0);
                        mabVar.g2 = true;
                        return;
                    }
                    textView.setText(of6.M0(2131748976, null));
                    uub.X(textView, wtb.p7, mabVar.H0);
                    mabVar.g2 = false;
                    return;
                }
                return;
            case 3:
                TLObject tLObject3 = (TLObject) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((TLRPC.TL_messages_getStickers) obj4).emoticon;
                tab tabVar = ((sab) obj5).a;
                if (str4.equals(tabVar.S)) {
                    tabVar.P = 0;
                    if (tLObject3 instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject3;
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
                            tabVar.J.put(arrayList, tabVar.S);
                            if (size == 0) {
                                tabVar.K.add(arrayList);
                            }
                            tabVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                mfb mfbVar = (mfb) obj5;
                TLObject tLObject4 = (TLObject) obj3;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                rfb rfbVar = mfbVar.a0;
                ((pd) obj4).dismiss();
                if (tLObject4 instanceof TL_phone.groupCallStreamRtmpUrl) {
                    v33[] v33VarArr = new v33[1];
                    Context context = mfbVar.getContext();
                    int i3 = rfb.T1;
                    int i4 = rfbVar.a;
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject4;
                    if (!rfbVar.B1) {
                        ow9Var = new ow9(mfbVar, v33VarArr, (byte) 15);
                    }
                    v33 v33Var = new v33(context, i4, getgroupcallstreamrtmpurl, groupcallstreamrtmpurl, ow9Var, new w73());
                    v33VarArr[0] = v33Var;
                    v33Var.show();
                    return;
                } else if (tL_error2 != null) {
                    by0 by0Var = rfbVar.c;
                    int i5 = rfb.T1;
                    new b41(by0Var, rfbVar.H0).g0(tL_error2, true);
                    return;
                } else {
                    return;
                }
            case 5:
                qkb qkbVar = (qkb) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj3;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                        t31 I = b41.b0(S).I(2131624034, of6.M0(2131746572, null), of6.M0(2131746571, null));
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
                        oj7.a0(qkbVar.a).l2(userFull, false);
                    }
                    if (tL_error3 != null && (str = tL_error3.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qkbVar.b.getContext());
                        String M0 = of6.M0(2131746568, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        pdVar.U = of6.M0(2131746569, null);
                        z00.u(null, 2131747545, alertDialog$Builder, null);
                        return;
                    }
                    wt2.v(null, 2131743520, b41.b0(S), 2131624012, 36);
                    return;
                }
                return;
            case 6:
                ((hyb) obj5).e((ViewGroup) obj4, (rtb) obj3, (qm0) obj2, (ahb) obj);
                return;
            case 7:
                i7c i7cVar = (i7c) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                by5 by5Var = (by5) obj2;
                by5 by5Var2 = (by5) obj;
                bw1 bw1Var = i7cVar.s;
                if (((yg7) obj4).p2(i7cVar.f, tL_forumTopic.id, null)) {
                    by5Var.v();
                    eu7.n(i7cVar.e).G(i7cVar.f, tL_forumTopic.id, false);
                    if (b41.a(bw1Var)) {
                        b41.z(bw1Var, 4, 0, i7cVar.h).j();
                        return;
                    }
                    return;
                }
                by5Var.N(by5Var2);
                return;
            case 8:
                yac yacVar = (yac) obj5;
                s87 s87Var = (s87) obj4;
                String str5 = (String) obj3;
                t21 t21Var = (t21) obj2;
                s87Var.k.originalLanguage = str5;
                yacVar.getMessagesStorage().Z1(t21Var.a, s87Var.k);
                yacVar.L.remove(t21Var);
                ((pq2) obj).a(str5);
                return;
            case 9:
                ((WalletEngine2) obj5).lambda$emulateSendNFT$22((AtomicBoolean) obj3, (iic) obj4, (TL_wallet.walletTransaction) obj2, (String) obj);
                return;
            case 10:
                ((WalletEngine2) obj5).lambda$prepareSend$52((kic) obj4, (TL_wallet.sendTransfer) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                rw8 rw8Var = (rw8) obj3;
                String str6 = (String) obj2;
                fv0 fv0Var = (fv0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    boolean z = d21.a;
                    webView.onPause();
                    webView.destroy();
                    ol.C2(webView);
                    ol.C2(rw8Var);
                    try {
                        ow9Var = new JSONObject(str6);
                    } catch (Exception e) {
                        ue4.g(e, true);
                    }
                    fv0Var.a(ow9Var);
                    return;
                }
                return;
        }
    }

    public l2b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
