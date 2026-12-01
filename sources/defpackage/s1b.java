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
public final class s1b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public s1b(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, lhc lhcVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 9;
        this.b = walletEngine2;
        this.d = atomicBoolean;
        this.c = lhcVar;
        this.e = wallettransaction;
        this.f = str;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        yv9 yv9Var = null;
        int i = 0;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                List list = (List) obj5;
                lhc lhcVar = (lhc) obj4;
                TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = (TLRPC.TL_inputStorePaymentStarsTopup) obj3;
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    ae4.b("StarsController.buy queryProductDetails done: no products");
                    gl.d3(new w45(lhcVar, (byte) 4));
                    return;
                }
                ot8 ot8Var = (ot8) list.get(0);
                lt8 a = ot8Var.a();
                if (a == null) {
                    ae4.b("StarsController.buy queryProductDetails done: no details");
                    gl.d3(new w45(lhcVar, (byte) 5));
                    return;
                }
                tL_inputStorePaymentStarsTopup.currency = a.c;
                tL_inputStorePaymentStarsTopup.amount = (long) (Math.pow(10.0d, ni0.h().g(tL_starsTopupOption.currency)) * (a.b / 1000000.0d));
                ni0.h().c(ot8Var.c, new fw(lhcVar, (byte) 17));
                ni0.h().h = new w45(lhcVar, (byte) 6);
                ae4.b("StarsController.buy launchBillingFlow");
                ni0 h = ni0.h();
                k5 a2 = k5.a(bgc.t0);
                u07 u07Var = new u07((byte) 7, false);
                u07Var.V((ot8) list.get(0));
                h.k(activity, a2, tL_inputStorePaymentStarsTopup, Collections.singletonList(u07Var.u()));
                return;
            case 1:
                TLObject tLObject = (TLObject) obj3;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj2;
                shc shcVar = (shc) obj;
                int i2 = ((i2b) obj5).a;
                ((hd) obj4).dismiss();
                if (tLObject instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject;
                    fg7.s1(i2).j4(tL_payments_savedStarGifts.users, false);
                    fg7.s1(i2).c4(tL_payments_savedStarGifts.chats, false);
                    while (i < tL_payments_savedStarGifts.gifts.size()) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(i);
                        if (((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) && ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id == savedStarGift.msg_id) || ((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) && ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id == savedStarGift.saved_id)) {
                            yv9Var = savedStarGift;
                        } else {
                            i++;
                        }
                    }
                }
                shcVar.a(yv9Var);
                return;
            case 2:
                t9b t9bVar = (t9b) obj5;
                String str2 = (String) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TextView textView = (TextView) obj;
                t9bVar.f2 = 0;
                String str3 = t9bVar.e2;
                if (str3 != null && str3.equals(str2)) {
                    if (tL_error == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                        textView.setText(ve6.M0(2131748981, null));
                        aub.X(textView, ctb.w6, t9bVar.H0);
                        t9bVar.g2 = true;
                        return;
                    }
                    textView.setText(ve6.M0(2131748976, null));
                    aub.X(textView, ctb.p7, t9bVar.H0);
                    t9bVar.g2 = false;
                    return;
                }
                return;
            case 3:
                TLObject tLObject3 = (TLObject) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((TLRPC.TL_messages_getStickers) obj4).emoticon;
                aab aabVar = ((z9b) obj5).a;
                if (str4.equals(aabVar.S)) {
                    aabVar.P = 0;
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
                            aabVar.J.put(arrayList, aabVar.S);
                            if (size == 0) {
                                aabVar.K.add(arrayList);
                            }
                            aabVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                teb tebVar = (teb) obj5;
                TLObject tLObject4 = (TLObject) obj3;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                yeb yebVar = tebVar.a0;
                ((hd) obj4).dismiss();
                if (tLObject4 instanceof TL_phone.groupCallStreamRtmpUrl) {
                    c33[] c33VarArr = new c33[1];
                    Context context = tebVar.getContext();
                    int i3 = yeb.T1;
                    int i4 = yebVar.a;
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject4;
                    if (!yebVar.B1) {
                        yv9Var = new yv9(tebVar, c33VarArr, (byte) 15);
                    }
                    c33 c33Var = new c33(context, i4, getgroupcallstreamrtmpurl, groupcallstreamrtmpurl, yv9Var, new d73());
                    c33VarArr[0] = c33Var;
                    c33Var.show();
                    return;
                } else if (tL_error2 != null) {
                    px0 px0Var = yebVar.c;
                    int i5 = yeb.T1;
                    new p31(px0Var, yebVar.H0).g0(tL_error2, true);
                    return;
                } else {
                    return;
                }
            case 5:
                xjb xjbVar = (xjb) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj3;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                        h31 I = p31.b0(S).I(2131624034, ve6.M0(2131746577, null), ve6.M0(2131746576, null));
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
                        vi7.a0(xjbVar.a).l2(userFull, false);
                    }
                    if (tL_error3 != null && (str = tL_error3.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xjbVar.b.getContext());
                        String M0 = ve6.M0(2131746573, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = ve6.M0(2131746574, null);
                        m00.u(null, 2131747550, alertDialog$Builder, null);
                        return;
                    }
                    et2.u(null, 2131743526, p31.b0(S), 2131624012, 36);
                    return;
                }
                return;
            case 6:
                ((nxb) obj5).e((ViewGroup) obj4, (ysb) obj3, (em0) obj2, (hgb) obj);
                return;
            case 7:
                o6c o6cVar = (o6c) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                ix5 ix5Var = (ix5) obj2;
                ix5 ix5Var2 = (ix5) obj;
                ov1 ov1Var = o6cVar.s;
                if (((fg7) obj4).p2(o6cVar.f, tL_forumTopic.id, null)) {
                    ix5Var.v();
                    ot7.n(o6cVar.e).G(o6cVar.f, tL_forumTopic.id, false);
                    if (p31.a(ov1Var)) {
                        p31.z(ov1Var, 4, 0, o6cVar.h).j();
                        return;
                    }
                    return;
                }
                ix5Var.N(ix5Var2);
                return;
            case 8:
                dac dacVar = (dac) obj5;
                a87 a87Var = (a87) obj4;
                String str5 = (String) obj3;
                h21 h21Var = (h21) obj2;
                a87Var.k.originalLanguage = str5;
                dacVar.getMessagesStorage().Z1(h21Var.a, a87Var.k);
                dacVar.L.remove(h21Var);
                ((cq2) obj).a(str5);
                return;
            case 9:
                ((WalletEngine2) obj5).lambda$emulateSendNFT$22((AtomicBoolean) obj3, (lhc) obj4, (TL_wallet.walletTransaction) obj2, (String) obj);
                return;
            case 10:
                ((WalletEngine2) obj5).lambda$prepareSend$52((nhc) obj4, (TL_wallet.sendTransfer) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                aw8 aw8Var = (aw8) obj3;
                String str6 = (String) obj2;
                tu0 tu0Var = (tu0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    boolean z = r11.a;
                    webView.onPause();
                    webView.destroy();
                    gl.C2(webView);
                    gl.C2(aw8Var);
                    try {
                        yv9Var = new JSONObject(str6);
                    } catch (Exception e) {
                        ae4.g(e, true);
                    }
                    tu0Var.a(yv9Var);
                    return;
                }
                return;
        }
    }

    public s1b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
