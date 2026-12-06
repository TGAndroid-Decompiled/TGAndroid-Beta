package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.Toast;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class ua5 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ua5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        vl1 vl1Var;
        vl1 vl1Var2;
        long j;
        byte b = this.a;
        vl1 vl1Var3 = null;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ul.e3(new oa5(tLObject, (ArrayList) obj3, (ArrayList) obj2, (r05) obj, (byte) 2));
                return;
            case 1:
                vh5 vh5Var = (vh5) obj3;
                String str = (String) obj;
                wh5 wh5Var = vh5Var.r;
                if (Objects.equals(vh5Var.h, (String) obj2) && (tLObject instanceof TLRPC.TL_messages_foundStickerSets)) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList<TLRPC.StickerSetCovered> arrayList2 = ((TLRPC.TL_messages_foundStickerSets) tLObject).sets;
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        TLRPC.StickerSetCovered stickerSetCovered = arrayList2.get(i2);
                        i2++;
                        TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCovered;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = new TLRPC.TL_messages_stickerSet();
                        TLRPC.StickerSet stickerSet = stickerSetCovered2.set;
                        tL_messages_stickerSet.set = stickerSet;
                        tL_messages_stickerSet.documents = stickerSetCovered2.covers;
                        if (!wh5Var.O || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList t0 = yw6.d0(wh5.a0(wh5Var)).t0(wh5Var.e0());
                    int size2 = t0.size();
                    while (i < size2) {
                        Object obj4 = t0.get(i);
                        i++;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj4;
                        String str2 = tL_messages_stickerSet2.set.short_name;
                        Locale locale = Locale.ROOT;
                        if (str2.toLowerCase(locale).contains(trim) || tL_messages_stickerSet2.set.title.toLowerCase(locale).contains(trim)) {
                            arrayList3.add(tL_messages_stickerSet2);
                        }
                    }
                    ul.e3(new oa5(vh5Var, arrayList, arrayList3, str, (byte) 5));
                    return;
                }
                return;
            case 2:
                String str3 = LaunchActivity.C1;
                ul.e3(new r05((LaunchActivity) obj3, tLObject, (TLRPC.TL_messages_requestUrlAuth) obj2, (String) obj, tL_error, (byte) 12));
                return;
            case 3:
                String str4 = LaunchActivity.C1;
                ul.e3(new r05((Object) ((LaunchActivity) obj3), (Object) ((uh5) obj2), tLObject, (TLObject) ((TLRPC.TL_wallPaper) obj), tL_error, (byte) 10));
                return;
            case 4:
                String str5 = LaunchActivity.C1;
                ul.e3(new r05((LaunchActivity) obj3, tLObject, (wd) obj2, (uh5) obj, tL_error, (byte) 13));
                return;
            case 5:
                ul.e3(new r05((byte) 14, (sa6) obj3, tLObject, (TLRPC.TL_inputInvoiceSlug) obj2, (String) obj, tL_error));
                return;
            case 6:
                ul.e3(new dx5((lh6) obj3, (wd[]) obj2, (TLRPC.TL_messageMediaVenue) obj, (byte) 19));
                return;
            case 7:
                ul.e3(new r05((KeyEvent.Callback) ((vj6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TLRPC.TL_auth_resendCode) obj), (byte) 16));
                return;
            case 8:
                ul.e3(new r05((KeyEvent.Callback) ((xk6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.verifyEmail) obj), (byte) 18));
                return;
            case 9:
                ul.e3(new r05((KeyEvent.Callback) ((xk6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.sendVerifyEmailCode) obj), (byte) 17));
                return;
            case 10:
                ul.e3(new r05((Object) ((rl6) obj3), (Object) tLObject, (Object) ((TLRPC.TL_inputInvoicePremiumAuthCode) obj2), (Object) ((TLRPC.TL_inputStorePaymentAuthCode) obj), (Object) tL_error, (byte) 19));
                return;
            case 11:
                yw6 yw6Var = (yw6) obj3;
                TLRPC.TL_messages_faveSticker tL_messages_faveSticker = (TLRPC.TL_messages_faveSticker) obj;
                if (tL_error != null && eg4.r(tL_error.text) && obj2 != null) {
                    yw6Var.getFileRefController().u(new Object[]{tL_messages_faveSticker}, obj2);
                    return;
                } else {
                    ul.e3(new xt6(yw6Var, (byte) 7));
                    return;
                }
            case 12:
                yw6 yw6Var2 = (yw6) obj3;
                TLRPC.TL_messages_saveRecentSticker tL_messages_saveRecentSticker = (TLRPC.TL_messages_saveRecentSticker) obj;
                if (tL_error != null && eg4.r(tL_error.text) && obj2 != null) {
                    yw6Var2.getFileRefController().u(new Object[]{tL_messages_saveRecentSticker}, obj2);
                    return;
                }
                return;
            case 13:
                ul.e3(new c37(tL_error, (g61) obj3, (u71) obj2, (Runnable) obj, (byte) 4));
                return;
            case 14:
                tb7 tb7Var = (tb7) obj3;
                String str6 = (String) obj2;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) obj;
                tb7Var.getClass();
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        vl1Var2 = l9b.f0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                        vl1Var2 = null;
                    }
                    vl1Var = vl1Var2;
                } else {
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        ul.e3(new qq6(tb7Var, (TL_stats.TL_statsGraphError) tLObject, (byte) 20));
                    }
                    vl1Var = null;
                }
                ul.e3(new r05((byte) 21, tb7Var, vl1Var, str6, tL_loadAsyncGraph, tL_error));
                return;
            case 15:
                qb7 qb7Var = (qb7) obj3;
                String str7 = (String) obj2;
                k9b k9bVar = (k9b) obj;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        vl1Var3 = l9b.f0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), qb7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(qb7Var.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                ul.e3(new c37(qb7Var, vl1Var3, str7, k9bVar, (byte) 5));
                return;
            case 16:
                qh7 qh7Var = (qh7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_createChat tL_messages_createChat = (TLRPC.TL_messages_createChat) obj;
                if (tL_error != null) {
                    ul.e3(new ie7(qh7Var, tL_error, eVar, tL_messages_createChat, (byte) 2));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) tLObject;
                    qh7Var.Z3(tL_messages_invitedUsers.updates, false);
                    ul.e3(new qg2(qh7Var, tL_messages_invitedUsers, (byte) 9));
                    return;
                } else {
                    return;
                }
            case 17:
                qh7 qh7Var2 = (qh7) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_createChannel tL_channels_createChannel = (TLRPC.TL_channels_createChannel) obj;
                if (tL_error != null) {
                    ul.e3(new ie7(qh7Var2, tL_error, eVar2, tL_channels_createChannel, (byte) 1));
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                qh7Var2.Z3(updates, false);
                ul.e3(new od7(qh7Var2, updates, (byte) 5));
                return;
            case 18:
                qh7 qh7Var3 = (qh7) obj3;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && eg4.r(tL_error.text)) {
                    qh7Var3.getFileRefController().u(new Object[]{tL_messages_saveGif}, obj2);
                    return;
                }
                return;
            case 19:
                ul.e3(new r05((byte) 23, (qh7) obj3, tLObject, (Long) obj2, (k14) obj, tL_error));
                return;
            case 20:
                qh7 qh7Var4 = (qh7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                String str8 = (String) obj;
                if ((tLObject instanceof TLRPC.TL_boolTrue) && chatFull != null) {
                    ul.e3(new ql6(qh7Var4, chatFull, str8, (byte) 28));
                    return;
                }
                return;
            case 21:
                qh7 qh7Var5 = (qh7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    boolean T = se2.T(chat);
                    int i3 = tL_messages_affectedHistory.pts;
                    int i4 = tL_messages_affectedHistory.pts_count;
                    if (T) {
                        qh7Var5.W3(i3, i4, chat.id);
                    } else {
                        qh7Var5.X3(i3, -1, i4);
                    }
                    gk7 messagesStorage = qh7Var5.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = user.id;
                    }
                    messagesStorage.f2(j, null, false, 0, 0, false, null);
                    return;
                }
                return;
            case 22:
                qh7 qh7Var6 = (qh7) obj3;
                we7 we7Var = (we7) obj2;
                cc2 cc2Var = (cc2) obj;
                qh7Var6.getClass();
                if (tLObject != null) {
                    qh7Var6.Z3((TLRPC.Updates) tLObject, false);
                    ul.e3(new ef7(qh7Var6, (byte) 12));
                    if (we7Var != null) {
                        we7Var.run();
                        return;
                    }
                    return;
                } else if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                    if (cc2Var != null) {
                        cc2Var.run();
                        return;
                    }
                    return;
                } else if (we7Var != null) {
                    we7Var.run();
                    return;
                } else {
                    return;
                }
            case 23:
                ul.e3(new r05((KeyEvent.Callback) ((kq7) obj3), (TLObject) ((TLRPC.TL_contacts_importedContacts) tLObject), (Object) ((TLRPC.TL_inputPhoneContact) obj2), tL_error, (TLObject) ((TLRPC.TL_contacts_importContacts) obj), (byte) 29));
                return;
            case 24:
                ul.e3(new c37((hs7) obj3, (hu1) obj2, tLObject, (v85) obj, (byte) 13));
                return;
            case 25:
                ul.e3(new rv7((n78) obj3, tL_error, (Bundle) obj2, tLObject, (TLRPC.TL_auth_resendCode) obj, (byte) 2));
                return;
            case 26:
                p pVar = (p) obj3;
                b58 b58Var = (b58) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    ul.e3(new ci7(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, b58Var, (byte) 27));
                    return;
                } else {
                    ul.e3(new s88(pVar, tL_error, tLObject2, (byte) 2));
                    return;
                }
            case 27:
                p pVar2 = (p) obj3;
                pVar2.getClass();
                ul.e3(new rv7(pVar2, tL_error, tLObject, (String) obj2, (TL_account.getPassword) obj, (byte) 3));
                return;
            case 28:
                ul.e3(new c37((yc8) obj3, tLObject, (TL_stories.StoryItem) obj2, (mkc) obj, (byte) 19));
                return;
            default:
                ul.e3(new c37((wh8) obj3, tLObject, (uic) obj2, (TLRPC.Photo) obj, (byte) 23));
                return;
        }
    }
}
