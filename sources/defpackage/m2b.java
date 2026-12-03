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
public final class m2b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public m2b(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, jic jicVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 9;
        this.b = walletEngine2;
        this.d = atomicBoolean;
        this.c = jicVar;
        this.e = wallettransaction;
        this.f = str;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        pw9 pw9Var = null;
        int i = 0;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                List list = (List) obj5;
                jic jicVar = (jic) obj4;
                TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = (TLRPC.TL_inputStorePaymentStarsTopup) obj3;
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    ve4.b("StarsController.buy queryProductDetails done: no products");
                    pl.e3(new r55(jicVar, (byte) 4));
                    return;
                }
                gu8 gu8Var = (gu8) list.get(0);
                cu8 a = gu8Var.a();
                if (a == null) {
                    ve4.b("StarsController.buy queryProductDetails done: no details");
                    pl.e3(new r55(jicVar, (byte) 5));
                    return;
                }
                tL_inputStorePaymentStarsTopup.currency = a.c;
                tL_inputStorePaymentStarsTopup.amount = (long) (Math.pow(10.0d, bj0.h().g(tL_starsTopupOption.currency)) * (a.b / 1000000.0d));
                bj0.h().c(gu8Var.c, new tw(jicVar, (byte) 17));
                bj0.h().h = new r55(jicVar, (byte) 6);
                ve4.b("StarsController.buy launchBillingFlow");
                bj0 h = bj0.h();
                k5 a2 = k5.a(ygc.t0);
                o17 o17Var = new o17((byte) 7, false);
                o17Var.V((gu8) list.get(0));
                h.k(activity, a2, tL_inputStorePaymentStarsTopup, Collections.singletonList(o17Var.t()));
                return;
            case 1:
                TLObject tLObject = (TLObject) obj3;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj2;
                qic qicVar = (qic) obj;
                int i2 = ((c3b) obj5).a;
                ((qd) obj4).dismiss();
                if (tLObject instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject;
                    ah7.s1(i2).k4(tL_payments_savedStarGifts.users, false);
                    ah7.s1(i2).d4(tL_payments_savedStarGifts.chats, false);
                    while (i < tL_payments_savedStarGifts.gifts.size()) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(i);
                        if (((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) && ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id == savedStarGift.msg_id) || ((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) && ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id == savedStarGift.saved_id)) {
                            pw9Var = savedStarGift;
                        } else {
                            i++;
                        }
                    }
                }
                qicVar.a(pw9Var);
                return;
            case 2:
                nab nabVar = (nab) obj5;
                String str2 = (String) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TextView textView = (TextView) obj;
                nabVar.f2 = 0;
                String str3 = nabVar.e2;
                if (str3 != null && str3.equals(str2)) {
                    if (tL_error == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                        textView.setText(qf6.M0(2131748981, null));
                        uub.X(textView, wtb.w6, nabVar.H0);
                        nabVar.g2 = true;
                        return;
                    }
                    textView.setText(qf6.M0(2131748976, null));
                    uub.X(textView, wtb.p7, nabVar.H0);
                    nabVar.g2 = false;
                    return;
                }
                return;
            case 3:
                TLObject tLObject3 = (TLObject) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((TLRPC.TL_messages_getStickers) obj4).emoticon;
                uab uabVar = ((tab) obj5).a;
                if (str4.equals(uabVar.S)) {
                    uabVar.P = 0;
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
                            uabVar.J.put(arrayList, uabVar.S);
                            if (size == 0) {
                                uabVar.K.add(arrayList);
                            }
                            uabVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                nfb nfbVar = (nfb) obj5;
                TLObject tLObject4 = (TLObject) obj3;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                sfb sfbVar = nfbVar.a0;
                ((qd) obj4).dismiss();
                if (tLObject4 instanceof TL_phone.groupCallStreamRtmpUrl) {
                    w33[] w33VarArr = new w33[1];
                    Context context = nfbVar.getContext();
                    int i3 = sfb.T1;
                    int i4 = sfbVar.a;
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject4;
                    if (!sfbVar.B1) {
                        pw9Var = new pw9(nfbVar, w33VarArr, (byte) 15);
                    }
                    w33 w33Var = new w33(context, i4, getgroupcallstreamrtmpurl, groupcallstreamrtmpurl, pw9Var, new x73());
                    w33VarArr[0] = w33Var;
                    w33Var.show();
                    return;
                } else if (tL_error2 != null) {
                    cy0 cy0Var = sfbVar.c;
                    int i5 = sfb.T1;
                    new c41(cy0Var, sfbVar.H0).g0(tL_error2, true);
                    return;
                } else {
                    return;
                }
            case 5:
                rkb rkbVar = (rkb) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj3;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                        u31 I = c41.b0(S).I(2131624034, qf6.M0(2131746572, null), qf6.M0(2131746571, null));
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
                        pj7.a0(rkbVar.a).m2(userFull, false);
                    }
                    if (tL_error3 != null && (str = tL_error3.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rkbVar.b.getContext());
                        String M0 = qf6.M0(2131746568, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = qf6.M0(2131746569, null);
                        a10.u(null, 2131747545, alertDialog$Builder, null);
                        return;
                    }
                    zt2.v(null, 2131743517, c41.b0(S), 2131624012, 36);
                    return;
                }
                return;
            case 6:
                ((hyb) obj5).e((ViewGroup) obj4, (stb) obj3, (rm0) obj2, (bhb) obj);
                return;
            case 7:
                j7c j7cVar = (j7c) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                dy5 dy5Var = (dy5) obj2;
                dy5 dy5Var2 = (dy5) obj;
                cw1 cw1Var = j7cVar.s;
                if (((ah7) obj4).p2(j7cVar.f, tL_forumTopic.id, null)) {
                    dy5Var.v();
                    fu7.n(j7cVar.e).G(j7cVar.f, tL_forumTopic.id, false);
                    if (c41.a(cw1Var)) {
                        c41.z(cw1Var, 4, 0, j7cVar.h).j();
                        return;
                    }
                    return;
                }
                dy5Var.N(dy5Var2);
                return;
            case 8:
                zac zacVar = (zac) obj5;
                u87 u87Var = (u87) obj4;
                String str5 = (String) obj3;
                u21 u21Var = (u21) obj2;
                u87Var.k.originalLanguage = str5;
                zacVar.getMessagesStorage().a2(u21Var.a, u87Var.k);
                zacVar.L.remove(u21Var);
                ((qq2) obj).a(str5);
                return;
            case 9:
                ((WalletEngine2) obj5).lambda$emulateSendNFT$22((AtomicBoolean) obj3, (jic) obj4, (TL_wallet.walletTransaction) obj2, (String) obj);
                return;
            case 10:
                ((WalletEngine2) obj5).lambda$prepareSend$52((lic) obj4, (TL_wallet.sendTransfer) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                sw8 sw8Var = (sw8) obj3;
                String str6 = (String) obj2;
                gv0 gv0Var = (gv0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    boolean z = e21.a;
                    webView.onPause();
                    webView.destroy();
                    pl.D2(webView);
                    pl.D2(sw8Var);
                    try {
                        pw9Var = new JSONObject(str6);
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                    gv0Var.a(pw9Var);
                    return;
                }
                return;
        }
    }

    public m2b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
