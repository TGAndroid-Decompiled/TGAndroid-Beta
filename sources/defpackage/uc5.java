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
public final class uc5 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public uc5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        am1 am1Var;
        am1 am1Var2;
        long j;
        byte b = this.a;
        am1 am1Var3 = null;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                bm.f3(new eb5(tLObject, (ArrayList) obj3, (ArrayList) obj2, (j25) obj, (byte) 3));
                return;
            case 1:
                tj5 tj5Var = (tj5) obj3;
                String str = (String) obj;
                uj5 uj5Var = tj5Var.r;
                if (Objects.equals(tj5Var.h, (String) obj2) && (tLObject instanceof TLRPC.TL_messages_foundStickerSets)) {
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
                        if (!uj5Var.O || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList t0 = my6.d0(uj5.b0(uj5Var)).t0(uj5Var.f0());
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
                    bm.f3(new eb5(tj5Var, arrayList, arrayList3, str, (byte) 6));
                    return;
                }
                return;
            case 2:
                String str3 = LaunchActivity.D1;
                bm.f3(new j25((LaunchActivity) obj3, tLObject, (TLRPC.TL_messages_requestUrlAuth) obj2, (String) obj, tL_error, (byte) 13));
                return;
            case 3:
                String str4 = LaunchActivity.D1;
                bm.f3(new j25((Object) ((LaunchActivity) obj3), (Object) ((x76) obj2), tLObject, (TLObject) ((TLRPC.TL_wallPaper) obj), tL_error, (byte) 11));
                return;
            case 4:
                String str5 = LaunchActivity.D1;
                bm.f3(new j25((LaunchActivity) obj3, tLObject, (de) obj2, (x76) obj, tL_error, (byte) 10));
                return;
            case 5:
                bm.f3(new j25((byte) 14, (sc6) obj3, tLObject, (TLRPC.TL_inputInvoiceSlug) obj2, (String) obj, tL_error));
                return;
            case 6:
                bm.f3(new pz5((lj6) obj3, (de[]) obj2, (TLRPC.TL_messageMediaVenue) obj, (byte) 20));
                return;
            case 7:
                bm.f3(new j25((KeyEvent.Callback) ((vl6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TLRPC.TL_auth_resendCode) obj), (byte) 16));
                return;
            case 8:
                bm.f3(new j25((KeyEvent.Callback) ((ym6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.verifyEmail) obj), (byte) 18));
                return;
            case 9:
                bm.f3(new j25((KeyEvent.Callback) ((ym6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.sendVerifyEmailCode) obj), (byte) 17));
                return;
            case 10:
                bm.f3(new j25((Object) ((sn6) obj3), (Object) tLObject, (Object) ((TLRPC.TL_inputInvoicePremiumAuthCode) obj2), (Object) ((TLRPC.TL_inputStorePaymentAuthCode) obj), (Object) tL_error, (byte) 19));
                return;
            case 11:
                my6 my6Var = (my6) obj3;
                TLRPC.TL_messages_faveSticker tL_messages_faveSticker = (TLRPC.TL_messages_faveSticker) obj;
                if (tL_error != null && vg4.r(tL_error.text) && obj2 != null) {
                    my6Var.getFileRefController().u(new Object[]{tL_messages_faveSticker}, obj2);
                    return;
                } else {
                    bm.f3(new lv6(my6Var, (byte) 7));
                    return;
                }
            case 12:
                my6 my6Var2 = (my6) obj3;
                TLRPC.TL_messages_saveRecentSticker tL_messages_saveRecentSticker = (TLRPC.TL_messages_saveRecentSticker) obj;
                if (tL_error != null && vg4.r(tL_error.text) && obj2 != null) {
                    my6Var2.getFileRefController().u(new Object[]{tL_messages_saveRecentSticker}, obj2);
                    return;
                }
                return;
            case 13:
                bm.f3(new u37(tL_error, (o61) obj3, (c81) obj2, (Runnable) obj, (byte) 5));
                return;
            case 14:
                id7 id7Var = (id7) obj3;
                String str6 = (String) obj2;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) obj;
                id7Var.getClass();
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        am1Var2 = pbb.g0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                        am1Var2 = null;
                    }
                    am1Var = am1Var2;
                } else {
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        bm.f3(new lo6(id7Var, (TL_stats.TL_statsGraphError) tLObject, (byte) 22));
                    }
                    am1Var = null;
                }
                bm.f3(new j25((byte) 20, id7Var, am1Var, str6, tL_loadAsyncGraph, tL_error));
                return;
            case 15:
                fd7 fd7Var = (fd7) obj3;
                String str7 = (String) obj2;
                obb obbVar = (obb) obj;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        am1Var3 = pbb.g0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), fd7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(fd7Var.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                bm.f3(new u37(fd7Var, am1Var3, str7, obbVar, (byte) 6));
                return;
            case 16:
                ij7 ij7Var = (ij7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_createChat tL_messages_createChat = (TLRPC.TL_messages_createChat) obj;
                if (tL_error != null) {
                    bm.f3(new yf7(ij7Var, tL_error, eVar, tL_messages_createChat, (byte) 2));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) tLObject;
                    ij7Var.Z3(tL_messages_invitedUsers.updates, false);
                    bm.f3(new ch2(ij7Var, tL_messages_invitedUsers, (byte) 9));
                    return;
                } else {
                    return;
                }
            case 17:
                ij7 ij7Var2 = (ij7) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_createChannel tL_channels_createChannel = (TLRPC.TL_channels_createChannel) obj;
                if (tL_error != null) {
                    bm.f3(new yf7(ij7Var2, tL_error, eVar2, tL_channels_createChannel, (byte) 1));
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                ij7Var2.Z3(updates, false);
                bm.f3(new xe7(ij7Var2, updates, (byte) 7));
                return;
            case 18:
                ij7 ij7Var3 = (ij7) obj3;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && vg4.r(tL_error.text)) {
                    ij7Var3.getFileRefController().u(new Object[]{tL_messages_saveGif}, obj2);
                    return;
                }
                return;
            case 19:
                bm.f3(new j25((byte) 22, (ij7) obj3, tLObject, (Long) obj2, (a24) obj, tL_error));
                return;
            case 20:
                ij7 ij7Var4 = (ij7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                String str8 = (String) obj;
                if ((tLObject instanceof TLRPC.TL_boolTrue) && chatFull != null) {
                    bm.f3(new rn6(ij7Var4, chatFull, str8, (byte) 29));
                    return;
                }
                return;
            case 21:
                ij7 ij7Var5 = (ij7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    boolean T = bf2.T(chat);
                    int i3 = tL_messages_affectedHistory.pts;
                    int i4 = tL_messages_affectedHistory.pts_count;
                    if (T) {
                        ij7Var5.W3(i3, i4, chat.id);
                    } else {
                        ij7Var5.X3(i3, -1, i4);
                    }
                    wl7 messagesStorage = ij7Var5.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = user.id;
                    }
                    messagesStorage.h2(j, null, false, 0, 0, false, null);
                    return;
                }
                return;
            case 22:
                ij7 ij7Var6 = (ij7) obj3;
                mg7 mg7Var = (mg7) obj2;
                kc2 kc2Var = (kc2) obj;
                ij7Var6.getClass();
                if (tLObject != null) {
                    ij7Var6.Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new ug7(ij7Var6, (byte) 12));
                    if (mg7Var != null) {
                        mg7Var.run();
                        return;
                    }
                    return;
                } else if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                    if (kc2Var != null) {
                        kc2Var.run();
                        return;
                    }
                    return;
                } else if (mg7Var != null) {
                    mg7Var.run();
                    return;
                } else {
                    return;
                }
            case 23:
                bm.f3(new j25((KeyEvent.Callback) ((bs7) obj3), (TLObject) ((TLRPC.TL_contacts_importedContacts) tLObject), (Object) ((TLRPC.TL_inputPhoneContact) obj2), tL_error, (TLObject) ((TLRPC.TL_contacts_importContacts) obj), (byte) 28));
                return;
            case 24:
                bm.f3(new u37((yt7) obj3, (hu1) obj2, tLObject, (qa5) obj, (byte) 14));
                return;
            case 25:
                bm.f3(new y88((k98) obj3, tL_error, (Bundle) obj2, tLObject, (TLRPC.TL_auth_resendCode) obj, (byte) 1));
                return;
            case 26:
                p pVar = (p) obj3;
                p48 p48Var = (p48) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    bm.f3(new ra8(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, p48Var, (byte) 0));
                    return;
                } else {
                    bm.f3(new pa8(pVar, tL_error, tLObject2, (byte) 2));
                    return;
                }
            case 27:
                p pVar2 = (p) obj3;
                pVar2.getClass();
                bm.f3(new y88(pVar2, tL_error, tLObject, (String) obj2, (TL_account.getPassword) obj, (byte) 2));
                return;
            case 28:
                bm.f3(new u37((we8) obj3, tLObject, (TL_stories.StoryItem) obj2, (qmc) obj, (byte) 20));
                return;
            default:
                bm.f3(new u37((tj8) obj3, tLObject, (wkc) obj2, (TLRPC.Photo) obj, (byte) 24));
                return;
        }
    }
}
