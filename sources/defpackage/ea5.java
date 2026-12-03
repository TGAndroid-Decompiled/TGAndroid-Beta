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
public final class ea5 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ea5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        long j;
        byte b = this.a;
        pl1 pl1Var = null;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ol.d3(new y95(tLObject, (ArrayList) obj3, (ArrayList) obj2, (b05) obj, (byte) 2));
                return;
            case 1:
                fh5 fh5Var = (fh5) obj3;
                String str = (String) obj;
                gh5 gh5Var = fh5Var.r;
                if (Objects.equals(fh5Var.h, (String) obj2) && (tLObject instanceof TLRPC.TL_messages_foundStickerSets)) {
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
                        if (!gh5Var.O || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList t0 = gw6.d0(gh5.a0(gh5Var)).t0(gh5Var.e0());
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
                    ol.d3(new y95(fh5Var, arrayList, arrayList3, str, (byte) 5));
                    return;
                }
                return;
            case 2:
                String str3 = LaunchActivity.C1;
                ol.d3(new b05((LaunchActivity) obj3, tLObject, (TLRPC.TL_messages_requestUrlAuth) obj2, (String) obj, tL_error, (byte) 12));
                return;
            case 3:
                String str4 = LaunchActivity.C1;
                ol.d3(new b05((Object) ((LaunchActivity) obj3), (Object) ((nk5) obj2), tLObject, (TLObject) ((TLRPC.TL_wallPaper) obj), tL_error, (byte) 10));
                return;
            case 4:
                String str5 = LaunchActivity.C1;
                ol.d3(new b05((LaunchActivity) obj3, tLObject, (pd) obj2, (nk5) obj, tL_error, (byte) 13));
                return;
            case 5:
                ol.d3(new b05((Object) ((ba6) obj3), tL_error, (Object) tLObject, (Object) ((TLRPC.TL_inputInvoiceSlug) obj2), (Object) ((String) obj), (byte) 14));
                return;
            case 6:
                ol.d3(new ow5((ug6) obj3, (pd[]) obj2, (TLRPC.TL_messageMediaVenue) obj, (byte) 18));
                return;
            case 7:
                ol.d3(new b05((KeyEvent.Callback) ((ej6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TLRPC.TL_auth_resendCode) obj), (byte) 16));
                return;
            case 8:
                ol.d3(new b05((KeyEvent.Callback) ((gk6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.verifyEmail) obj), (byte) 18));
                return;
            case 9:
                ol.d3(new b05((KeyEvent.Callback) ((gk6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.sendVerifyEmailCode) obj), (byte) 17));
                return;
            case 10:
                ol.d3(new b05((Object) ((zk6) obj3), (Object) tLObject, (Object) ((TLRPC.TL_inputInvoicePremiumAuthCode) obj2), (Object) ((TLRPC.TL_inputStorePaymentAuthCode) obj), (Object) tL_error, (byte) 19));
                return;
            case 11:
                gw6 gw6Var = (gw6) obj3;
                TLRPC.TL_messages_faveSticker tL_messages_faveSticker = (TLRPC.TL_messages_faveSticker) obj;
                if (tL_error != null && pf4.r(tL_error.text) && obj2 != null) {
                    gw6Var.getFileRefController().u(new Object[]{tL_messages_faveSticker}, obj2);
                    return;
                } else {
                    ol.d3(new ft6(gw6Var, (byte) 7));
                    return;
                }
            case 12:
                gw6 gw6Var2 = (gw6) obj3;
                TLRPC.TL_messages_saveRecentSticker tL_messages_saveRecentSticker = (TLRPC.TL_messages_saveRecentSticker) obj;
                if (tL_error != null && pf4.r(tL_error.text) && obj2 != null) {
                    gw6Var2.getFileRefController().u(new Object[]{tL_messages_saveRecentSticker}, obj2);
                    return;
                }
                return;
            case 13:
                ol.d3(new k27(tL_error, (a61) obj3, (o71) obj2, (Runnable) obj, (byte) 4));
                return;
            case 14:
                bb7 bb7Var = (bb7) obj3;
                String str6 = (String) obj2;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) obj;
                bb7Var.getClass();
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        pl1Var = o7b.f0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    ol.d3(new lr6(bb7Var, (TL_stats.TL_statsGraphError) tLObject, (byte) 18));
                }
                ol.d3(new b05((Object) bb7Var, tL_error, (Object) pl1Var, (Object) str6, (Object) tL_loadAsyncGraph, (byte) 21));
                return;
            case 15:
                ya7 ya7Var = (ya7) obj3;
                String str7 = (String) obj2;
                n7b n7bVar = (n7b) obj;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        pl1Var = o7b.f0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), ya7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(ya7Var.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                ol.d3(new k27(ya7Var, pl1Var, str7, n7bVar, (byte) 5));
                return;
            case 16:
                yg7 yg7Var = (yg7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_createChat tL_messages_createChat = (TLRPC.TL_messages_createChat) obj;
                if (tL_error != null) {
                    ol.d3(new qd7(yg7Var, tL_error, eVar, tL_messages_createChat, (byte) 1));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) tLObject;
                    yg7Var.X3(tL_messages_invitedUsers.updates, false);
                    ol.d3(new lg2(yg7Var, tL_messages_invitedUsers, (byte) 9));
                    return;
                } else {
                    return;
                }
            case 17:
                yg7 yg7Var2 = (yg7) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_createChannel tL_channels_createChannel = (TLRPC.TL_channels_createChannel) obj;
                if (tL_error != null) {
                    ol.d3(new qd7(yg7Var2, tL_error, eVar2, tL_channels_createChannel, (byte) 2));
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                yg7Var2.X3(updates, false);
                ol.d3(new vc7(yg7Var2, updates, (byte) 5));
                return;
            case 18:
                yg7 yg7Var3 = (yg7) obj3;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && pf4.r(tL_error.text)) {
                    yg7Var3.getFileRefController().u(new Object[]{tL_messages_saveGif}, obj2);
                    return;
                }
                return;
            case 19:
                ol.d3(new b05((Object) ((yg7) obj3), tL_error, (Object) tLObject, (Object) ((Long) obj2), (Object) ((f14) obj), (byte) 24));
                return;
            case 20:
                yg7 yg7Var4 = (yg7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                String str8 = (String) obj;
                if ((tLObject instanceof TLRPC.TL_boolTrue) && chatFull != null) {
                    ol.d3(new il6(yg7Var4, chatFull, str8, (byte) 27));
                    return;
                }
                return;
            case 21:
                yg7 yg7Var5 = (yg7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    boolean T = ne2.T(chat);
                    int i3 = tL_messages_affectedHistory.pts;
                    int i4 = tL_messages_affectedHistory.pts_count;
                    if (T) {
                        yg7Var5.U3(i3, i4, chat.id);
                    } else {
                        yg7Var5.V3(i3, -1, i4);
                    }
                    oj7 messagesStorage = yg7Var5.getMessagesStorage();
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
                yg7 yg7Var6 = (yg7) obj3;
                ce7 ce7Var = (ce7) obj2;
                xb2 xb2Var = (xb2) obj;
                yg7Var6.getClass();
                if (tLObject != null) {
                    yg7Var6.X3((TLRPC.Updates) tLObject, false);
                    ol.d3(new se7(yg7Var6, (byte) 11));
                    if (ce7Var != null) {
                        ce7Var.run();
                        return;
                    }
                    return;
                } else if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                    if (xb2Var != null) {
                        xb2Var.run();
                        return;
                    }
                    return;
                } else if (ce7Var != null) {
                    ce7Var.run();
                    return;
                } else {
                    return;
                }
            case 23:
                ol.d3(new b05((KeyEvent.Callback) ((tp7) obj3), (TLObject) ((TLRPC.TL_contacts_importedContacts) tLObject), (Object) ((TLRPC.TL_inputPhoneContact) obj2), tL_error, (TLObject) ((TLRPC.TL_contacts_importContacts) obj), (byte) 29));
                return;
            case 24:
                ol.d3(new k27((fr7) obj3, (cu1) obj2, tLObject, (f85) obj, (byte) 13));
                return;
            case 25:
                ol.d3(new yt7((w58) obj3, tL_error, (Bundle) obj2, tLObject, (TLRPC.TL_auth_resendCode) obj, (byte) 2));
                return;
            case 26:
                p pVar = (p) obj3;
                rp7 rp7Var = (rp7) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    ol.d3(new th7(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, rp7Var, (byte) 26));
                    return;
                } else {
                    ol.d3(new b78(pVar, tL_error, tLObject2, (byte) 2));
                    return;
                }
            case 27:
                p pVar2 = (p) obj3;
                pVar2.getClass();
                ol.d3(new yt7(pVar2, tL_error, tLObject, (String) obj2, (TL_account.getPassword) obj, (byte) 3));
                return;
            case 28:
                ol.d3(new k27((hb8) obj3, tLObject, (TL_stories.StoryItem) obj2, (pic) obj, (byte) 19));
                return;
            default:
                ol.d3(new k27((hg8) obj3, tLObject, (xgc) obj2, (TLRPC.Photo) obj, (byte) 23));
                return;
        }
    }
}
