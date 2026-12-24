package defpackage;

import android.os.Bundle;
import android.widget.Toast;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tlgen.TLMethod_account_sendVerifyEmailCode;
import org.telegram.tlgen.TLMethod_account_verifyEmail;
import org.telegram.tlgen.TLMethod_auth_resendCode;
import org.telegram.tlgen.TLMethod_channels_createChannel;
import org.telegram.tlgen.TLMethod_contacts_importContacts;
import org.telegram.tlgen.TLMethod_messages_createChat;
import org.telegram.tlgen.TLMethod_messages_faveSticker;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.tlgen.TLMethod_messages_saveGif;
import org.telegram.tlgen.TLMethod_messages_saveRecentSticker;
import org.telegram.tlgen.TLMethod_stats_loadAsyncGraph;
import org.telegram.tlgen.TLMethod_upload_getCdnFile;
import org.telegram.tlgen.TLMethod_upload_getFile;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class jd5 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public jd5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        long j;
        byte b = this.a;
        xl1 xl1Var = null;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                bm.g3(new hd5(tLObject, (ArrayList) obj3, (ArrayList) obj2, (n25) obj, (byte) 1));
                return;
            case 1:
                jk5 jk5Var = (jk5) obj3;
                String str = (String) obj;
                kk5 kk5Var = jk5Var.r;
                if (Objects.equals(jk5Var.h, (String) obj2) && (tLObject instanceof TLRPC.TL_messages_foundStickerSets)) {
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
                        if (!kk5Var.O || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList u0 = uz6.e0(kk5.a0(kk5Var)).u0(kk5Var.e0());
                    int size2 = u0.size();
                    while (i < size2) {
                        Object obj4 = u0.get(i);
                        i++;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj4;
                        String str2 = tL_messages_stickerSet2.set.short_name;
                        Locale locale = Locale.ROOT;
                        if (str2.toLowerCase(locale).contains(trim) || tL_messages_stickerSet2.set.title.toLowerCase(locale).contains(trim)) {
                            arrayList3.add(tL_messages_stickerSet2);
                        }
                    }
                    bm.g3(new hd5(jk5Var, arrayList, arrayList3, str, (byte) 4));
                    return;
                }
                return;
            case 2:
                String str3 = LaunchActivity.G1;
                bm.g3(new n25((LaunchActivity) obj3, tLObject, (TLMethod_messages_requestUrlAuth) obj2, (String) obj, tL_error, (byte) 13));
                return;
            case 3:
                String str4 = LaunchActivity.G1;
                bm.g3(new n25((LaunchActivity) obj3, (n86) obj2, tLObject, (TLRPC.TL_wallPaper) obj, tL_error, (byte) 14));
                return;
            case 4:
                String str5 = LaunchActivity.G1;
                bm.g3(new n25((LaunchActivity) obj3, tLObject, (de) obj2, (n86) obj, tL_error, (byte) 11));
                return;
            case 5:
                bm.g3(new n25((byte) 15, (jd6) obj3, tLObject, (TLRPC.TL_inputInvoiceSlug) obj2, (String) obj, tL_error));
                return;
            case 6:
                bm.g3(new sz5((ck6) obj3, (de[]) obj2, (TLRPC.TL_messageMediaVenue) obj, (byte) 22));
                return;
            case 7:
                bm.g3(new n25((uya) ((nm6) obj3), tLObject, (Bundle) obj2, tL_error, (TLMethod) ((TLMethod_auth_resendCode) obj), (byte) 17));
                return;
            case 8:
                bm.g3(new n25((uya) ((qn6) obj3), tLObject, (Bundle) obj2, tL_error, (TLMethod) ((TLMethod_account_verifyEmail) obj), (byte) 18));
                return;
            case 9:
                bm.g3(new n25((uya) ((qn6) obj3), tLObject, (Bundle) obj2, tL_error, (TLMethod) ((TLMethod_account_sendVerifyEmailCode) obj), (byte) 19));
                return;
            case 10:
                bm.g3(new n25((ko6) obj3, tLObject, (TLRPC.TL_inputInvoicePremiumAuthCode) obj2, (TLRPC.TL_inputStorePaymentAuthCode) obj, tL_error, (byte) 21));
                return;
            case 11:
                ((zr6) obj3).e((xr6) obj2, (TLMethod_upload_getCdnFile) obj, tLObject, tL_error);
                return;
            case 12:
                ((zr6) obj3).e((xr6) obj2, (TLMethod_upload_getFile) obj, tLObject, tL_error);
                return;
            case 13:
                ((AtomicReference) obj3).set(tLObject);
                ((AtomicReference) obj2).set(tL_error);
                ((CountDownLatch) obj).countDown();
                return;
            case 14:
                uz6 uz6Var = (uz6) obj3;
                TLMethod_messages_faveSticker tLMethod_messages_faveSticker = (TLMethod_messages_faveSticker) obj;
                if (tL_error != null && vg4.r(tL_error.text) && obj2 != null) {
                    uz6Var.getFileRefController().u(new Object[]{tLMethod_messages_faveSticker}, obj2);
                    return;
                } else {
                    bm.g3(new tw6(uz6Var, (byte) 7));
                    return;
                }
            case 15:
                uz6 uz6Var2 = (uz6) obj3;
                TLMethod_messages_saveRecentSticker tLMethod_messages_saveRecentSticker = (TLMethod_messages_saveRecentSticker) obj;
                if (tL_error != null && vg4.r(tL_error.text) && obj2 != null) {
                    uz6Var2.getFileRefController().u(new Object[]{tLMethod_messages_saveRecentSticker}, obj2);
                    return;
                }
                return;
            case 16:
                bm.g3(new h67(tL_error, (l61) obj3, (z71) obj2, (Runnable) obj, (byte) 3));
                return;
            case 17:
                pe7 pe7Var = (pe7) obj3;
                String str6 = (String) obj2;
                TLMethod_stats_loadAsyncGraph tLMethod_stats_loadAsyncGraph = (TLMethod_stats_loadAsyncGraph) obj;
                pe7Var.getClass();
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        xl1Var = pdb.f0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    bm.g3(new xo6(pe7Var, (TL_stats.TL_statsGraphError) tLObject, (byte) 24));
                }
                bm.g3(new n25((byte) 22, pe7Var, xl1Var, str6, tLMethod_stats_loadAsyncGraph, tL_error));
                return;
            case 18:
                me7 me7Var = (me7) obj3;
                String str7 = (String) obj2;
                odb odbVar = (odb) obj;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        xl1Var = pdb.f0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), me7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(me7Var.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                bm.g3(new h67(me7Var, xl1Var, str7, odbVar, (byte) 4));
                return;
            case 19:
                pk7 pk7Var = (pk7) obj3;
                e eVar = (e) obj2;
                TLMethod_messages_createChat tLMethod_messages_createChat = (TLMethod_messages_createChat) obj;
                if (tL_error != null) {
                    bm.g3(new og7(pk7Var, tL_error, eVar, tLMethod_messages_createChat, (byte) 2));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) tLObject;
                    pk7Var.b4(tL_messages_invitedUsers.updates, false);
                    bm.g3(new ch2(pk7Var, tL_messages_invitedUsers, (byte) 9));
                    return;
                } else {
                    return;
                }
            case 20:
                pk7 pk7Var2 = (pk7) obj3;
                e eVar2 = (e) obj2;
                TLMethod_channels_createChannel tLMethod_channels_createChannel = (TLMethod_channels_createChannel) obj;
                if (tL_error != null) {
                    bm.g3(new og7(pk7Var2, tL_error, eVar2, tLMethod_channels_createChannel, (byte) 1));
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                pk7Var2.b4(updates, false);
                bm.g3(new uf7(pk7Var2, updates, (byte) 8));
                return;
            case 21:
                pk7 pk7Var3 = (pk7) obj3;
                TLMethod_messages_saveGif tLMethod_messages_saveGif = (TLMethod_messages_saveGif) obj;
                if (tL_error != null && vg4.r(tL_error.text)) {
                    pk7Var3.getFileRefController().u(new Object[]{tLMethod_messages_saveGif}, obj2);
                    return;
                }
                return;
            case 22:
                bm.g3(new n25((byte) 25, (pk7) obj3, tLObject, (Long) obj2, (c24) obj, tL_error));
                return;
            case 23:
                pk7 pk7Var4 = (pk7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                String str8 = (String) obj;
                if ((tLObject instanceof TLRPC.TL_boolTrue) && chatFull != null) {
                    bm.g3(new ki7(pk7Var4, chatFull, str8, (byte) 2));
                    return;
                }
                return;
            case 24:
                pk7 pk7Var5 = (pk7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    boolean T = bf2.T(chat);
                    int i3 = tL_messages_affectedHistory.pts;
                    int i4 = tL_messages_affectedHistory.pts_count;
                    if (T) {
                        pk7Var5.Y3(i3, i4, chat.id);
                    } else {
                        pk7Var5.Z3(i3, -1, i4);
                    }
                    en7 messagesStorage = pk7Var5.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = user.id;
                    }
                    messagesStorage.i2(j, null, false, 0, 0, false, null);
                    return;
                }
                return;
            case 25:
                pk7 pk7Var6 = (pk7) obj3;
                vh7 vh7Var = (vh7) obj2;
                jc2 jc2Var = (jc2) obj;
                pk7Var6.getClass();
                if (tLObject != null) {
                    pk7Var6.b4((TLRPC.Updates) tLObject, false);
                    bm.g3(new ai7(pk7Var6, (byte) 13));
                    if (vh7Var != null) {
                        vh7Var.run();
                        return;
                    }
                    return;
                } else if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                    if (jc2Var != null) {
                        jc2Var.run();
                        return;
                    }
                    return;
                } else if (vh7Var != null) {
                    vh7Var.run();
                    return;
                } else {
                    return;
                }
            case 26:
                bm.g3(new ht7((jt7) obj3, (TLRPC.TL_contacts_importedContacts) tLObject, (TLRPC.TL_inputPhoneContact) obj2, tL_error, (TLMethod_contacts_importContacts) obj, (byte) 0));
                return;
            case 27:
                bm.g3(new h67((hv7) obj3, (au1) obj2, tLObject, (db5) obj, (byte) 12));
                return;
            case 28:
                bm.g3(new ht7((Object) ((fb8) obj3), tL_error, (Object) ((Bundle) obj2), (Object) tLObject, (TLObject) ((TLMethod_auth_resendCode) obj), (byte) 3));
                return;
            default:
                p pVar = (p) obj3;
                b08 b08Var = (b08) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    bm.g3(new w38(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, b08Var, (byte) 5));
                    return;
                } else {
                    bm.g3(new w38(pVar, tL_error, tLMethod, (byte) 6));
                    return;
                }
        }
    }
}
