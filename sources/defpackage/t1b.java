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
public final class t1b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public t1b(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, ohc ohcVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 9;
        this.b = walletEngine2;
        this.d = atomicBoolean;
        this.c = ohcVar;
        this.e = wallettransaction;
        this.f = str;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        zv9 zv9Var = null;
        int i = 0;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                List list = (List) obj5;
                ohc ohcVar = (ohc) obj4;
                TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = (TLRPC.TL_inputStorePaymentStarsTopup) obj3;
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    zd4.b("StarsController.buy queryProductDetails done: no products");
                    gl.d3(new v45(ohcVar, (byte) 4));
                    return;
                }
                pt8 pt8Var = (pt8) list.get(0);
                mt8 a = pt8Var.a();
                if (a == null) {
                    zd4.b("StarsController.buy queryProductDetails done: no details");
                    gl.d3(new v45(ohcVar, (byte) 5));
                    return;
                }
                tL_inputStorePaymentStarsTopup.currency = a.c;
                tL_inputStorePaymentStarsTopup.amount = (long) (Math.pow(10.0d, ni0.h().g(tL_starsTopupOption.currency)) * (a.b / 1000000.0d));
                ni0.h().c(pt8Var.c, new fw(ohcVar, (byte) 17));
                ni0.h().h = new v45(ohcVar, (byte) 6);
                zd4.b("StarsController.buy launchBillingFlow");
                ni0 h = ni0.h();
                k5 a2 = k5.a(dgc.t0);
                t07 t07Var = new t07((byte) 7, false);
                t07Var.V((pt8) list.get(0));
                h.k(activity, a2, tL_inputStorePaymentStarsTopup, Collections.singletonList(t07Var.u()));
                return;
            case 1:
                TLObject tLObject = (TLObject) obj3;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj2;
                vhc vhcVar = (vhc) obj;
                int i2 = ((j2b) obj5).a;
                ((hd) obj4).dismiss();
                if (tLObject instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject;
                    fg7.s1(i2).j4(tL_payments_savedStarGifts.users, false);
                    fg7.s1(i2).c4(tL_payments_savedStarGifts.chats, false);
                    while (i < tL_payments_savedStarGifts.gifts.size()) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(i);
                        if (((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) && ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id == savedStarGift.msg_id) || ((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) && ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id == savedStarGift.saved_id)) {
                            zv9Var = savedStarGift;
                        } else {
                            i++;
                        }
                    }
                }
                vhcVar.a(zv9Var);
                return;
            case 2:
                u9b u9bVar = (u9b) obj5;
                String str2 = (String) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TextView textView = (TextView) obj;
                u9bVar.f2 = 0;
                String str3 = u9bVar.e2;
                if (str3 != null && str3.equals(str2)) {
                    if (tL_error == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                        textView.setText(ue6.M0(2131748981, null));
                        cub.X(textView, etb.w6, u9bVar.H0);
                        u9bVar.g2 = true;
                        return;
                    }
                    textView.setText(ue6.M0(2131748976, null));
                    cub.X(textView, etb.p7, u9bVar.H0);
                    u9bVar.g2 = false;
                    return;
                }
                return;
            case 3:
                TLObject tLObject3 = (TLObject) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((TLRPC.TL_messages_getStickers) obj4).emoticon;
                bab babVar = ((aab) obj5).a;
                if (str4.equals(babVar.S)) {
                    babVar.P = 0;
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
                            babVar.J.put(arrayList, babVar.S);
                            if (size == 0) {
                                babVar.K.add(arrayList);
                            }
                            babVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ueb uebVar = (ueb) obj5;
                TLObject tLObject4 = (TLObject) obj3;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                zeb zebVar = uebVar.a0;
                ((hd) obj4).dismiss();
                if (tLObject4 instanceof TL_phone.groupCallStreamRtmpUrl) {
                    c33[] c33VarArr = new c33[1];
                    Context context = uebVar.getContext();
                    int i3 = zeb.T1;
                    int i4 = zebVar.a;
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject4;
                    if (!zebVar.B1) {
                        zv9Var = new zv9(uebVar, c33VarArr, (byte) 15);
                    }
                    c33 c33Var = new c33(context, i4, getgroupcallstreamrtmpurl, groupcallstreamrtmpurl, zv9Var, new d73());
                    c33VarArr[0] = c33Var;
                    c33Var.show();
                    return;
                } else if (tL_error2 != null) {
                    px0 px0Var = zebVar.c;
                    int i5 = zeb.T1;
                    new p31(px0Var, zebVar.H0).g0(tL_error2, true);
                    return;
                } else {
                    return;
                }
            case 5:
                yjb yjbVar = (yjb) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj3;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                        h31 I = p31.b0(S).I(2131624034, ue6.M0(2131746575, null), ue6.M0(2131746574, null));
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
                        vi7.a0(yjbVar.a).l2(userFull, false);
                    }
                    if (tL_error3 != null && (str = tL_error3.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yjbVar.b.getContext());
                        String M0 = ue6.M0(2131746571, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = ue6.M0(2131746572, null);
                        m00.u(null, 2131747548, alertDialog$Builder, null);
                        return;
                    }
                    et2.u(null, 2131743524, p31.b0(S), 2131624012, 36);
                    return;
                }
                return;
            case 6:
                ((pxb) obj5).e((ViewGroup) obj4, (atb) obj3, (em0) obj2, (igb) obj);
                return;
            case 7:
                q6c q6cVar = (q6c) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                hx5 hx5Var = (hx5) obj2;
                hx5 hx5Var2 = (hx5) obj;
                ov1 ov1Var = q6cVar.s;
                if (((fg7) obj4).p2(q6cVar.f, tL_forumTopic.id, null)) {
                    hx5Var.v();
                    pt7.n(q6cVar.e).G(q6cVar.f, tL_forumTopic.id, false);
                    if (p31.a(ov1Var)) {
                        p31.z(ov1Var, 4, 0, q6cVar.h).j();
                        return;
                    }
                    return;
                }
                hx5Var.N(hx5Var2);
                return;
            case 8:
                gac gacVar = (gac) obj5;
                z77 z77Var = (z77) obj4;
                String str5 = (String) obj3;
                h21 h21Var = (h21) obj2;
                z77Var.k.originalLanguage = str5;
                gacVar.getMessagesStorage().Z1(h21Var.a, z77Var.k);
                gacVar.L.remove(h21Var);
                ((cq2) obj).a(str5);
                return;
            case 9:
                ((WalletEngine2) obj5).lambda$emulateSendNFT$22((AtomicBoolean) obj3, (ohc) obj4, (TL_wallet.walletTransaction) obj2, (String) obj);
                return;
            case 10:
                ((WalletEngine2) obj5).lambda$prepareSend$52((qhc) obj4, (TL_wallet.sendTransfer) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                bw8 bw8Var = (bw8) obj3;
                String str6 = (String) obj2;
                tu0 tu0Var = (tu0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    boolean z = r11.a;
                    webView.onPause();
                    webView.destroy();
                    gl.C2(webView);
                    gl.C2(bw8Var);
                    try {
                        zv9Var = new JSONObject(str6);
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                    tu0Var.a(zv9Var);
                    return;
                }
                return;
        }
    }

    public t1b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
