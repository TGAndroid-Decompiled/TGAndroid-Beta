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
public final class l95 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public l95(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        long j;
        byte b = this.a;
        cl1 cl1Var = null;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                gl.d3(new f95(tLObject, (ArrayList) obj3, (ArrayList) obj2, (iz4) obj, (byte) 2));
                return;
            case 1:
                mg5 mg5Var = (mg5) obj3;
                String str = (String) obj;
                ng5 ng5Var = mg5Var.r;
                if (Objects.equals(mg5Var.h, (String) obj2) && (tLObject instanceof TLRPC.TL_messages_foundStickerSets)) {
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
                        if (!ng5Var.O || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList t0 = ov6.d0(ng5.Z(ng5Var)).t0(ng5Var.d0());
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
                    gl.d3(new f95(mg5Var, arrayList, arrayList3, str, (byte) 5));
                    return;
                }
                return;
            case 2:
                String str3 = LaunchActivity.C1;
                gl.d3(new iz4((LaunchActivity) obj3, tLObject, (TLRPC.TL_messages_requestUrlAuth) obj2, (String) obj, tL_error, (byte) 12));
                return;
            case 3:
                String str4 = LaunchActivity.C1;
                gl.d3(new iz4((Object) ((LaunchActivity) obj3), (Object) ((uj5) obj2), tLObject, (TLObject) ((TLRPC.TL_wallPaper) obj), tL_error, (byte) 10));
                return;
            case 4:
                String str5 = LaunchActivity.C1;
                gl.d3(new iz4((LaunchActivity) obj3, tLObject, (hd) obj2, (uj5) obj, tL_error, (byte) 13));
                return;
            case 5:
                gl.d3(new iz4((Object) ((i96) obj3), tL_error, (Object) tLObject, (Object) ((TLRPC.TL_inputInvoiceSlug) obj2), (Object) ((String) obj), (byte) 14));
                return;
            case 6:
                gl.d3(new vv5((bg6) obj3, (hd[]) obj2, (TLRPC.TL_messageMediaVenue) obj, (byte) 18));
                return;
            case 7:
                gl.d3(new iz4((KeyEvent.Callback) ((li6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TLRPC.TL_auth_resendCode) obj), (byte) 16));
                return;
            case 8:
                gl.d3(new iz4((KeyEvent.Callback) ((nj6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.verifyEmail) obj), (byte) 18));
                return;
            case 9:
                gl.d3(new iz4((KeyEvent.Callback) ((nj6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.sendVerifyEmailCode) obj), (byte) 17));
                return;
            case 10:
                gl.d3(new iz4((Object) ((gk6) obj3), (Object) tLObject, (Object) ((TLRPC.TL_inputInvoicePremiumAuthCode) obj2), (Object) ((TLRPC.TL_inputStorePaymentAuthCode) obj), (Object) tL_error, (byte) 19));
                return;
            case 11:
                ov6 ov6Var = (ov6) obj3;
                TLRPC.TL_messages_faveSticker tL_messages_faveSticker = (TLRPC.TL_messages_faveSticker) obj;
                if (tL_error != null && ve4.r(tL_error.text) && obj2 != null) {
                    ov6Var.getFileRefController().u(new Object[]{tL_messages_faveSticker}, obj2);
                    return;
                } else {
                    gl.d3(new ns6(ov6Var, (byte) 7));
                    return;
                }
            case 12:
                ov6 ov6Var2 = (ov6) obj3;
                TLRPC.TL_messages_saveRecentSticker tL_messages_saveRecentSticker = (TLRPC.TL_messages_saveRecentSticker) obj;
                if (tL_error != null && ve4.r(tL_error.text) && obj2 != null) {
                    ov6Var2.getFileRefController().u(new Object[]{tL_messages_saveRecentSticker}, obj2);
                    return;
                }
                return;
            case 13:
                gl.d3(new s17(tL_error, (o51) obj3, (c71) obj2, (Runnable) obj, (byte) 4));
                return;
            case 14:
                ja7 ja7Var = (ja7) obj3;
                String str6 = (String) obj2;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) obj;
                ja7Var.getClass();
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        cl1Var = v6b.e0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    gl.d3(new tq6(ja7Var, (TL_stats.TL_statsGraphError) tLObject, (byte) 18));
                }
                gl.d3(new iz4((Object) ja7Var, tL_error, (Object) cl1Var, (Object) str6, (Object) tL_loadAsyncGraph, (byte) 21));
                return;
            case 15:
                ga7 ga7Var = (ga7) obj3;
                String str7 = (String) obj2;
                u6b u6bVar = (u6b) obj;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        cl1Var = v6b.e0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), ga7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(ga7Var.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                gl.d3(new s17(ga7Var, cl1Var, str7, u6bVar, (byte) 5));
                return;
            case 16:
                fg7 fg7Var = (fg7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_createChat tL_messages_createChat = (TLRPC.TL_messages_createChat) obj;
                if (tL_error != null) {
                    gl.d3(new yc7(fg7Var, tL_error, eVar, tL_messages_createChat, (byte) 1));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) tLObject;
                    fg7Var.Y3(tL_messages_invitedUsers.updates, false);
                    gl.d3(new yf2(fg7Var, tL_messages_invitedUsers, (byte) 9));
                    return;
                } else {
                    return;
                }
            case 17:
                fg7 fg7Var2 = (fg7) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_createChannel tL_channels_createChannel = (TLRPC.TL_channels_createChannel) obj;
                if (tL_error != null) {
                    gl.d3(new yc7(fg7Var2, tL_error, eVar2, tL_channels_createChannel, (byte) 2));
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                fg7Var2.Y3(updates, false);
                gl.d3(new dc7(fg7Var2, updates, (byte) 5));
                return;
            case 18:
                fg7 fg7Var3 = (fg7) obj3;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && ve4.r(tL_error.text)) {
                    fg7Var3.getFileRefController().u(new Object[]{tL_messages_saveGif}, obj2);
                    return;
                }
                return;
            case 19:
                gl.d3(new iz4((Object) ((fg7) obj3), tL_error, (Object) tLObject, (Object) ((Long) obj2), (Object) ((l04) obj), (byte) 24));
                return;
            case 20:
                fg7 fg7Var4 = (fg7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                String str8 = (String) obj;
                if ((tLObject instanceof TLRPC.TL_boolTrue) && chatFull != null) {
                    gl.d3(new pk6(fg7Var4, chatFull, str8, (byte) 27));
                    return;
                }
                return;
            case 21:
                fg7 fg7Var5 = (fg7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    boolean T = ae2.T(chat);
                    int i3 = tL_messages_affectedHistory.pts;
                    int i4 = tL_messages_affectedHistory.pts_count;
                    if (T) {
                        fg7Var5.V3(i3, i4, chat.id);
                    } else {
                        fg7Var5.W3(i3, -1, i4);
                    }
                    vi7 messagesStorage = fg7Var5.getMessagesStorage();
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
                fg7 fg7Var6 = (fg7) obj3;
                kd7 kd7Var = (kd7) obj2;
                kb2 kb2Var = (kb2) obj;
                fg7Var6.getClass();
                if (tLObject != null) {
                    fg7Var6.Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new ae7(fg7Var6, (byte) 11));
                    if (kd7Var != null) {
                        kd7Var.run();
                        return;
                    }
                    return;
                } else if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                    if (kb2Var != null) {
                        kb2Var.run();
                        return;
                    }
                    return;
                } else if (kd7Var != null) {
                    kd7Var.run();
                    return;
                } else {
                    return;
                }
            case 23:
                gl.d3(new iz4((KeyEvent.Callback) ((ep7) obj3), (TLObject) ((TLRPC.TL_contacts_importedContacts) tLObject), (Object) ((TLRPC.TL_inputPhoneContact) obj2), tL_error, (TLObject) ((TLRPC.TL_contacts_importContacts) obj), (byte) 29));
                return;
            case 24:
                gl.d3(new s17((pq7) obj3, (pt1) obj2, tLObject, (m75) obj, (byte) 13));
                return;
            case 25:
                gl.d3(new it7((f58) obj3, tL_error, (Bundle) obj2, tLObject, (TLRPC.TL_auth_resendCode) obj, (byte) 2));
                return;
            case 26:
                p pVar = (p) obj3;
                cp7 cp7Var = (cp7) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    gl.d3(new zg7(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, cp7Var, (byte) 25));
                    return;
                } else {
                    gl.d3(new k68(pVar, tL_error, tLObject2, (byte) 2));
                    return;
                }
            case 27:
                p pVar2 = (p) obj3;
                pVar2.getClass();
                gl.d3(new it7(pVar2, tL_error, tLObject, (String) obj2, (TL_account.getPassword) obj, (byte) 3));
                return;
            case 28:
                gl.d3(new s17((ra8) obj3, tLObject, (TL_stories.StoryItem) obj2, (shc) obj, (byte) 19));
                return;
            default:
                gl.d3(new s17((rf8) obj3, tLObject, (bgc) obj2, (TLRPC.Photo) obj, (byte) 23));
                return;
        }
    }
}
