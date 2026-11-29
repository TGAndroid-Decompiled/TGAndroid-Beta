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
public final class e85 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public e85(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        long j;
        byte b = this.a;
        ol1 ol1Var = null;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                hm.c3(new y75(tLObject, (ArrayList) obj3, (ArrayList) obj2, (my4) obj, (byte) 2));
                return;
            case 1:
                ff5 ff5Var = (ff5) obj3;
                String str = (String) obj;
                gf5 gf5Var = ff5Var.r;
                if (Objects.equals(ff5Var.h, (String) obj2) && (tLObject instanceof TLRPC.TL_messages_foundStickerSets)) {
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
                        if (!gf5Var.O || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList t0 = iu6.d0(gf5.a0(gf5Var)).t0(gf5Var.e0());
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
                    hm.c3(new y75(ff5Var, arrayList, arrayList3, str, (byte) 5));
                    return;
                }
                return;
            case 2:
                String str3 = LaunchActivity.C1;
                hm.c3(new my4((LaunchActivity) obj3, tLObject, (TLRPC.TL_messages_requestUrlAuth) obj2, (String) obj, tL_error, (byte) 12));
                return;
            case 3:
                String str4 = LaunchActivity.C1;
                hm.c3(new my4((Object) ((LaunchActivity) obj3), (Object) ((hi5) obj2), tLObject, (TLObject) ((TLRPC.TL_wallPaper) obj), tL_error, (byte) 10));
                return;
            case 4:
                String str5 = LaunchActivity.C1;
                hm.c3(new my4((LaunchActivity) obj3, tLObject, (ie) obj2, (hi5) obj, tL_error, (byte) 13));
                return;
            case 5:
                hm.c3(new my4((Object) ((c86) obj3), tL_error, (Object) tLObject, (Object) ((TLRPC.TL_inputInvoiceSlug) obj2), (Object) ((String) obj), (byte) 14));
                return;
            case 6:
                hm.c3(new gu5((te6) obj3, (ie[]) obj2, (TLRPC.TL_messageMediaVenue) obj, (byte) 19));
                return;
            case 7:
                hm.c3(new my4((KeyEvent.Callback) ((dh6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TLRPC.TL_auth_resendCode) obj), (byte) 16));
                return;
            case 8:
                hm.c3(new my4((KeyEvent.Callback) ((gi6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.verifyEmail) obj), (byte) 18));
                return;
            case 9:
                hm.c3(new my4((KeyEvent.Callback) ((gi6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.sendVerifyEmailCode) obj), (byte) 17));
                return;
            case 10:
                hm.c3(new my4((Object) ((bj6) obj3), (Object) tLObject, (Object) ((TLRPC.TL_inputInvoicePremiumAuthCode) obj2), (Object) ((TLRPC.TL_inputStorePaymentAuthCode) obj), (Object) tL_error, (byte) 19));
                return;
            case 11:
                iu6 iu6Var = (iu6) obj3;
                TLRPC.TL_messages_faveSticker tL_messages_faveSticker = (TLRPC.TL_messages_faveSticker) obj;
                if (tL_error != null && ae4.r(tL_error.text) && obj2 != null) {
                    iu6Var.getFileRefController().u(new Object[]{tL_messages_faveSticker}, obj2);
                    return;
                } else {
                    hm.c3(new gr6(iu6Var, (byte) 7));
                    return;
                }
            case 12:
                iu6 iu6Var2 = (iu6) obj3;
                TLRPC.TL_messages_saveRecentSticker tL_messages_saveRecentSticker = (TLRPC.TL_messages_saveRecentSticker) obj;
                if (tL_error != null && ae4.r(tL_error.text) && obj2 != null) {
                    iu6Var2.getFileRefController().u(new Object[]{tL_messages_saveRecentSticker}, obj2);
                    return;
                }
                return;
            case 13:
                hm.c3(new l07(tL_error, (c61) obj3, (q71) obj2, (Runnable) obj, (byte) 4));
                return;
            case 14:
                a97 a97Var = (a97) obj3;
                String str6 = (String) obj2;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) obj;
                a97Var.getClass();
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        ol1Var = q4b.f0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    hm.c3(new mp6(a97Var, (TL_stats.TL_statsGraphError) tLObject, (byte) 19));
                }
                hm.c3(new my4((Object) a97Var, tL_error, (Object) ol1Var, (Object) str6, (Object) tL_loadAsyncGraph, (byte) 21));
                return;
            case 15:
                x87 x87Var = (x87) obj3;
                String str7 = (String) obj2;
                p4b p4bVar = (p4b) obj;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        ol1Var = q4b.f0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), x87Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(x87Var.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                hm.c3(new l07(x87Var, ol1Var, str7, p4bVar, (byte) 5));
                return;
            case 16:
                ye7 ye7Var = (ye7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_createChat tL_messages_createChat = (TLRPC.TL_messages_createChat) obj;
                if (tL_error != null) {
                    hm.c3(new rb7(ye7Var, tL_error, eVar, tL_messages_createChat, (byte) 1));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) tLObject;
                    ye7Var.Z3(tL_messages_invitedUsers.updates, false);
                    hm.c3(new bg2(ye7Var, tL_messages_invitedUsers, (byte) 9));
                    return;
                } else {
                    return;
                }
            case 17:
                ye7 ye7Var2 = (ye7) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_createChannel tL_channels_createChannel = (TLRPC.TL_channels_createChannel) obj;
                if (tL_error != null) {
                    hm.c3(new rb7(ye7Var2, tL_error, eVar2, tL_channels_createChannel, (byte) 2));
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                ye7Var2.Z3(updates, false);
                hm.c3(new sa7(ye7Var2, updates, (byte) 6));
                return;
            case 18:
                ye7 ye7Var3 = (ye7) obj3;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && ae4.r(tL_error.text)) {
                    ye7Var3.getFileRefController().u(new Object[]{tL_messages_saveGif}, obj2);
                    return;
                }
                return;
            case 19:
                hm.c3(new my4((Object) ((ye7) obj3), tL_error, (Object) tLObject, (Object) ((Long) obj2), (Object) ((h04) obj), (byte) 24));
                return;
            case 20:
                ye7 ye7Var4 = (ye7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                String str8 = (String) obj;
                if ((tLObject instanceof TLRPC.TL_boolTrue) && chatFull != null) {
                    hm.c3(new aj6(ye7Var4, chatFull, str8, (byte) 28));
                    return;
                }
                return;
            case 21:
                ye7 ye7Var5 = (ye7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    boolean T = de2.T(chat);
                    int i3 = tL_messages_affectedHistory.pts;
                    int i4 = tL_messages_affectedHistory.pts_count;
                    if (T) {
                        ye7Var5.W3(i3, i4, chat.id);
                    } else {
                        ye7Var5.X3(i3, -1, i4);
                    }
                    nh7 messagesStorage = ye7Var5.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = user.id;
                    }
                    messagesStorage.e2(j, null, false, 0, 0, false, null);
                    return;
                }
                return;
            case 22:
                ye7 ye7Var6 = (ye7) obj3;
                ec7 ec7Var = (ec7) obj2;
                hb2 hb2Var = (hb2) obj;
                ye7Var6.getClass();
                if (tLObject != null) {
                    ye7Var6.Z3((TLRPC.Updates) tLObject, false);
                    hm.c3(new tc7(ye7Var6, (byte) 11));
                    if (ec7Var != null) {
                        ec7Var.run();
                        return;
                    }
                    return;
                } else if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                    if (hb2Var != null) {
                        hb2Var.run();
                        return;
                    }
                    return;
                } else if (ec7Var != null) {
                    ec7Var.run();
                    return;
                } else {
                    return;
                }
            case 23:
                hm.c3(new my4((KeyEvent.Callback) ((xn7) obj3), (TLObject) ((TLRPC.TL_contacts_importedContacts) tLObject), (Object) ((TLRPC.TL_inputPhoneContact) obj2), tL_error, (TLObject) ((TLRPC.TL_contacts_importContacts) obj), (byte) 29));
                return;
            case 24:
                hm.c3(new hr7((f38) obj3, tL_error, (Bundle) obj2, tLObject, (TLRPC.TL_auth_resendCode) obj, (byte) 2));
                return;
            case 25:
                p pVar = (p) obj3;
                vn7 vn7Var = (vn7) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    hm.c3(new kf7(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, vn7Var, (byte) 21));
                    return;
                } else {
                    hm.c3(new k48(pVar, tL_error, tLObject2, (byte) 2));
                    return;
                }
            case 26:
                p pVar2 = (p) obj3;
                pVar2.getClass();
                hm.c3(new hr7(pVar2, tL_error, tLObject, (String) obj2, (TL_account.getPassword) obj, (byte) 3));
                return;
            case 27:
                hm.c3(new l07((r88) obj3, tLObject, (TL_stories.StoryItem) obj2, (rfc) obj, (byte) 18));
                return;
            case 28:
                hm.c3(new l07((pd8) obj3, tLObject, (aec) obj2, (TLRPC.Photo) obj, (byte) 22));
                return;
            default:
                hm.c3(new hr7((zp8) obj3, tLObject, (TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj, tL_error, (byte) 9));
                return;
        }
    }
}
