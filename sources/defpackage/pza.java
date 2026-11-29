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
public final class pza implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public pza(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, kfc kfcVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 9;
        this.b = walletEngine2;
        this.d = atomicBoolean;
        this.c = kfcVar;
        this.e = wallettransaction;
        this.f = str;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        xt9 xt9Var = null;
        int i = 0;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                List list = (List) obj5;
                kfc kfcVar = (kfc) obj4;
                TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = (TLRPC.TL_inputStorePaymentStarsTopup) obj3;
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    fd4.b("StarsController.buy queryProductDetails done: no products");
                    hm.c3(new y35(kfcVar, (byte) 4));
                    return;
                }
                kr8 kr8Var = (kr8) list.get(0);
                hr8 a = kr8Var.a();
                if (a == null) {
                    fd4.b("StarsController.buy queryProductDetails done: no details");
                    hm.c3(new y35(kfcVar, (byte) 5));
                    return;
                }
                tL_inputStorePaymentStarsTopup.currency = a.c;
                tL_inputStorePaymentStarsTopup.amount = (long) (Math.pow(10.0d, dj0.h().g(tL_starsTopupOption.currency)) * (a.b / 1000000.0d));
                dj0.h().c(kr8Var.c, new gx(kfcVar, (byte) 17));
                dj0.h().h = new y35(kfcVar, (byte) 6);
                fd4.b("StarsController.buy launchBillingFlow");
                dj0 h = dj0.h();
                k5 a2 = k5.a(aec.t0);
                si2 si2Var = new si2((byte) 9, false);
                si2Var.T((kr8) list.get(0));
                h.k(activity, a2, tL_inputStorePaymentStarsTopup, Collections.singletonList(si2Var.u()));
                return;
            case 1:
                TLObject tLObject = (TLObject) obj3;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj2;
                rfc rfcVar = (rfc) obj;
                int i2 = ((e0b) obj5).a;
                ((ie) obj4).dismiss();
                if (tLObject instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject;
                    ye7.t1(i2).k4(tL_payments_savedStarGifts.users, false);
                    ye7.t1(i2).d4(tL_payments_savedStarGifts.chats, false);
                    while (i < tL_payments_savedStarGifts.gifts.size()) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(i);
                        if (((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) && ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id == savedStarGift.msg_id) || ((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) && ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id == savedStarGift.saved_id)) {
                            xt9Var = savedStarGift;
                        } else {
                            i++;
                        }
                    }
                }
                rfcVar.a(xt9Var);
                return;
            case 2:
                p7b p7bVar = (p7b) obj5;
                String str2 = (String) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TextView textView = (TextView) obj;
                p7bVar.j2 = 0;
                String str3 = p7bVar.i2;
                if (str3 != null && str3.equals(str2)) {
                    if (tL_error == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                        textView.setText(nd6.M0(2131748957, null));
                        asb.X(textView, brb.w6, p7bVar.J0);
                        p7bVar.k2 = true;
                        return;
                    }
                    textView.setText(nd6.M0(2131748952, null));
                    asb.X(textView, brb.p7, p7bVar.J0);
                    p7bVar.k2 = false;
                    return;
                }
                return;
            case 3:
                TLObject tLObject3 = (TLObject) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((TLRPC.TL_messages_getStickers) obj4).emoticon;
                w7b w7bVar = ((v7b) obj5).a;
                if (str4.equals(w7bVar.S)) {
                    w7bVar.P = 0;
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
                            w7bVar.J.put(arrayList, w7bVar.S);
                            if (size == 0) {
                                w7bVar.K.add(arrayList);
                            }
                            w7bVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                rcb rcbVar = (rcb) obj5;
                TLObject tLObject4 = (TLObject) obj3;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                wcb wcbVar = rcbVar.a0;
                ((ie) obj4).dismiss();
                if (tLObject4 instanceof TL_phone.groupCallStreamRtmpUrl) {
                    e33[] e33VarArr = new e33[1];
                    Context context = rcbVar.getContext();
                    int i3 = wcb.X1;
                    int i4 = wcbVar.a;
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject4;
                    if (!wcbVar.F1) {
                        xt9Var = new xt9(rcbVar, e33VarArr, (byte) 15);
                    }
                    e33 e33Var = new e33(context, i4, getgroupcallstreamrtmpurl, groupcallstreamrtmpurl, xt9Var, new f73());
                    e33VarArr[0] = e33Var;
                    e33Var.show();
                    return;
                } else if (tL_error2 != null) {
                    dy0 dy0Var = wcbVar.c;
                    int i5 = wcb.X1;
                    new d41(dy0Var, wcbVar.J0).g0(tL_error2, true);
                    return;
                } else {
                    return;
                }
            case 5:
                vhb vhbVar = (vhb) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj3;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                        v31 I = d41.b0(S).I(2131624034, nd6.M0(2131746553, null), nd6.M0(2131746552, null));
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
                        nh7.a0(vhbVar.a).l2(userFull, false);
                    }
                    if (tL_error3 != null && (str = tL_error3.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vhbVar.b.getContext());
                        String M0 = nd6.M0(2131746549, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        ieVar.U = nd6.M0(2131746550, null);
                        b10.u(null, 2131747526, alertDialog$Builder, null);
                        return;
                    }
                    ht2.v(null, 2131743502, d41.b0(S), 2131624012, 36);
                    return;
                }
                return;
            case 6:
                ((mvb) obj5).e((ViewGroup) obj4, (wqb) obj3, (tm0) obj2, (feb) obj);
                return;
            case 7:
                m4c m4cVar = (m4c) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                bw5 bw5Var = (bw5) obj2;
                bw5 bw5Var2 = (bw5) obj;
                zv1 zv1Var = m4cVar.s;
                if (((ye7) obj4).q2(m4cVar.f, tL_forumTopic.id, null)) {
                    bw5Var.u();
                    nr7.n(m4cVar.e).G(m4cVar.f, tL_forumTopic.id, false);
                    if (d41.a(zv1Var)) {
                        d41.z(zv1Var, 4, 0, m4cVar.h).j();
                        return;
                    }
                    return;
                }
                bw5Var.L(bw5Var2);
                return;
            case 8:
                b8c b8cVar = (b8c) obj5;
                s67 s67Var = (s67) obj4;
                String str5 = (String) obj3;
                v21 v21Var = (v21) obj2;
                s67Var.k.originalLanguage = str5;
                b8cVar.getMessagesStorage().Z1(v21Var.a, s67Var.k);
                b8cVar.L.remove(v21Var);
                ((fq2) obj).a(str5);
                return;
            case 9:
                ((WalletEngine2) obj5).lambda$emulateSendNFT$22((AtomicBoolean) obj3, (kfc) obj4, (TL_wallet.walletTransaction) obj2, (String) obj);
                return;
            case 10:
                ((WalletEngine2) obj5).lambda$prepareSend$52((mfc) obj4, (TL_wallet.sendTransfer) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                xt8 xt8Var = (xt8) obj3;
                String str6 = (String) obj2;
                hv0 hv0Var = (hv0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    boolean z = f21.a;
                    webView.onPause();
                    webView.destroy();
                    hm.B2(webView);
                    hm.B2(xt8Var);
                    try {
                        xt9Var = new JSONObject(str6);
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                    hv0Var.a(xt9Var);
                    return;
                }
                return;
        }
    }

    public pza(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
