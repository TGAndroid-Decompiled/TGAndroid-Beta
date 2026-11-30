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
public final class o0b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public o0b(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, ggc ggcVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 9;
        this.b = walletEngine2;
        this.d = atomicBoolean;
        this.c = ggcVar;
        this.e = wallettransaction;
        this.f = str;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        wu9 wu9Var = null;
        int i = 0;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                List list = (List) obj5;
                ggc ggcVar = (ggc) obj4;
                TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = (TLRPC.TL_inputStorePaymentStarsTopup) obj3;
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    ed4.b("StarsController.buy queryProductDetails done: no products");
                    hl.d3(new y35(ggcVar, (byte) 4));
                    return;
                }
                ls8 ls8Var = (ls8) list.get(0);
                is8 a = ls8Var.a();
                if (a == null) {
                    ed4.b("StarsController.buy queryProductDetails done: no details");
                    hl.d3(new y35(ggcVar, (byte) 5));
                    return;
                }
                tL_inputStorePaymentStarsTopup.currency = a.c;
                tL_inputStorePaymentStarsTopup.amount = (long) (Math.pow(10.0d, di0.h().g(tL_starsTopupOption.currency)) * (a.b / 1000000.0d));
                di0.h().c(ls8Var.c, new gw(ggcVar, (byte) 17));
                di0.h().h = new y35(ggcVar, (byte) 6);
                ed4.b("StarsController.buy launchBillingFlow");
                di0 h = di0.h();
                k5 a2 = k5.a(wec.t0);
                vz6 vz6Var = new vz6((byte) 7, false);
                vz6Var.O((ls8) list.get(0));
                h.k(activity, a2, tL_inputStorePaymentStarsTopup, Collections.singletonList(vz6Var.e()));
                return;
            case 1:
                TLObject tLObject = (TLObject) obj3;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj2;
                ngc ngcVar = (ngc) obj;
                int i2 = ((e1b) obj5).a;
                ((id) obj4).dismiss();
                if (tLObject instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject;
                    ef7.s1(i2).j4(tL_payments_savedStarGifts.users, false);
                    ef7.s1(i2).c4(tL_payments_savedStarGifts.chats, false);
                    while (i < tL_payments_savedStarGifts.gifts.size()) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(i);
                        if (((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) && ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id == savedStarGift.msg_id) || ((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) && ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id == savedStarGift.saved_id)) {
                            wu9Var = savedStarGift;
                        } else {
                            i++;
                        }
                    }
                }
                ngcVar.a(wu9Var);
                return;
            case 2:
                p8b p8bVar = (p8b) obj5;
                String str2 = (String) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TextView textView = (TextView) obj;
                p8bVar.j2 = 0;
                String str3 = p8bVar.i2;
                if (str3 != null && str3.equals(str2)) {
                    if (tL_error == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                        textView.setText(xd6.M0(2131748981, null));
                        vsb.X(textView, xrb.w6, p8bVar.J0);
                        p8bVar.k2 = true;
                        return;
                    }
                    textView.setText(xd6.M0(2131748976, null));
                    vsb.X(textView, xrb.p7, p8bVar.J0);
                    p8bVar.k2 = false;
                    return;
                }
                return;
            case 3:
                TLObject tLObject3 = (TLObject) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((TLRPC.TL_messages_getStickers) obj4).emoticon;
                w8b w8bVar = ((v8b) obj5).a;
                if (str4.equals(w8bVar.S)) {
                    w8bVar.P = 0;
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
                            w8bVar.J.put(arrayList, w8bVar.S);
                            if (size == 0) {
                                w8bVar.K.add(arrayList);
                            }
                            w8bVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                pdb pdbVar = (pdb) obj5;
                TLObject tLObject4 = (TLObject) obj3;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                udb udbVar = pdbVar.a0;
                ((id) obj4).dismiss();
                if (tLObject4 instanceof TL_phone.groupCallStreamRtmpUrl) {
                    i23[] i23VarArr = new i23[1];
                    Context context = pdbVar.getContext();
                    int i3 = udb.X1;
                    int i4 = udbVar.a;
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject4;
                    if (!udbVar.F1) {
                        wu9Var = new wu9(pdbVar, i23VarArr, (byte) 15);
                    }
                    i23 i23Var = new i23(context, i4, getgroupcallstreamrtmpurl, groupcallstreamrtmpurl, wu9Var, new j63());
                    i23VarArr[0] = i23Var;
                    i23Var.show();
                    return;
                } else if (tL_error2 != null) {
                    ex0 ex0Var = udbVar.c;
                    int i5 = udb.X1;
                    new e31(ex0Var, udbVar.J0).g0(tL_error2, true);
                    return;
                } else {
                    return;
                }
            case 5:
                sib sibVar = (sib) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj3;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                        w21 I = e31.b0(S).I(2131624034, xd6.M0(2131746577, null), xd6.M0(2131746576, null));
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
                        uh7.a0(sibVar.a).l2(userFull, false);
                    }
                    if (tL_error3 != null && (str = tL_error3.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sibVar.b.getContext());
                        String M0 = xd6.M0(2131746573, null);
                        id idVar = alertDialog$Builder.a;
                        idVar.S = M0;
                        idVar.U = xd6.M0(2131746574, null);
                        b00.u(null, 2131747550, alertDialog$Builder, null);
                        return;
                    }
                    ls2.u(null, 2131743526, e31.b0(S), 2131624012, 36);
                    return;
                }
                return;
            case 6:
                ((hwb) obj5).e((ViewGroup) obj4, (trb) obj3, (tl0) obj2, (dfb) obj);
                return;
            case 7:
                j5c j5cVar = (j5c) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                jw5 jw5Var = (jw5) obj2;
                jw5 jw5Var2 = (jw5) obj;
                cv1 cv1Var = j5cVar.s;
                if (((ef7) obj4).p2(j5cVar.f, tL_forumTopic.id, null)) {
                    jw5Var.v();
                    ls7.n(j5cVar.e).G(j5cVar.f, tL_forumTopic.id, false);
                    if (e31.a(cv1Var)) {
                        e31.z(cv1Var, 4, 0, j5cVar.h).j();
                        return;
                    }
                    return;
                }
                jw5Var.N(jw5Var2);
                return;
            case 8:
                y8c y8cVar = (y8c) obj5;
                a77 a77Var = (a77) obj4;
                String str5 = (String) obj3;
                w11 w11Var = (w11) obj2;
                a77Var.k.originalLanguage = str5;
                y8cVar.getMessagesStorage().Z1(w11Var.a, a77Var.k);
                y8cVar.L.remove(w11Var);
                ((jp2) obj).a(str5);
                return;
            case 9:
                ((WalletEngine2) obj5).lambda$emulateSendNFT$22((AtomicBoolean) obj3, (ggc) obj4, (TL_wallet.walletTransaction) obj2, (String) obj);
                return;
            case 10:
                ((WalletEngine2) obj5).lambda$prepareSend$52((igc) obj4, (TL_wallet.sendTransfer) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                xu8 xu8Var = (xu8) obj3;
                String str6 = (String) obj2;
                hu0 hu0Var = (hu0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    boolean z = g11.a;
                    webView.onPause();
                    webView.destroy();
                    hl.C2(webView);
                    hl.C2(xu8Var);
                    try {
                        wu9Var = new JSONObject(str6);
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                    hu0Var.a(wu9Var);
                    return;
                }
                return;
        }
    }

    public o0b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
