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
public final class j75 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public j75(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        long j;
        byte b = this.a;
        qk1 qk1Var = null;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                gl.d3(new d75(tLObject, (ArrayList) obj3, (ArrayList) obj2, (qx4) obj, (byte) 2));
                return;
            case 1:
                ke5 ke5Var = (ke5) obj3;
                String str = (String) obj;
                le5 le5Var = ke5Var.r;
                if (Objects.equals(ke5Var.h, (String) obj2) && (tLObject instanceof TLRPC.TL_messages_foundStickerSets)) {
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
                        if (!le5Var.O || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList t0 = ot6.d0(le5.Y(le5Var)).t0(le5Var.c0());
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
                    gl.d3(new d75(ke5Var, arrayList, arrayList3, str, (byte) 5));
                    return;
                }
                return;
            case 2:
                String str3 = LaunchActivity.C1;
                gl.d3(new qx4((LaunchActivity) obj3, tLObject, (TLRPC.TL_messages_requestUrlAuth) obj2, (String) obj, tL_error, (byte) 12));
                return;
            case 3:
                String str4 = LaunchActivity.C1;
                gl.d3(new qx4((Object) ((LaunchActivity) obj3), (Object) ((sh5) obj2), tLObject, (TLObject) ((TLRPC.TL_wallPaper) obj), tL_error, (byte) 10));
                return;
            case 4:
                String str5 = LaunchActivity.C1;
                gl.d3(new qx4((LaunchActivity) obj3, tLObject, (hd) obj2, (sh5) obj, tL_error, (byte) 13));
                return;
            case 5:
                gl.d3(new qx4((Object) ((h76) obj3), tL_error, (Object) tLObject, (Object) ((TLRPC.TL_inputInvoiceSlug) obj2), (Object) ((String) obj), (byte) 14));
                return;
            case 6:
                gl.d3(new lt5((yd6) obj3, (hd[]) obj2, (TLRPC.TL_messageMediaVenue) obj, (byte) 19));
                return;
            case 7:
                gl.d3(new qx4((KeyEvent.Callback) ((ig6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TLRPC.TL_auth_resendCode) obj), (byte) 16));
                return;
            case 8:
                gl.d3(new qx4((KeyEvent.Callback) ((kh6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.verifyEmail) obj), (byte) 18));
                return;
            case 9:
                gl.d3(new qx4((KeyEvent.Callback) ((kh6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.sendVerifyEmailCode) obj), (byte) 17));
                return;
            case 10:
                gl.d3(new qx4((Object) ((ei6) obj3), (Object) tLObject, (Object) ((TLRPC.TL_inputInvoicePremiumAuthCode) obj2), (Object) ((TLRPC.TL_inputStorePaymentAuthCode) obj), (Object) tL_error, (byte) 19));
                return;
            case 11:
                ot6 ot6Var = (ot6) obj3;
                TLRPC.TL_messages_faveSticker tL_messages_faveSticker = (TLRPC.TL_messages_faveSticker) obj;
                if (tL_error != null && td4.r(tL_error.text) && obj2 != null) {
                    ot6Var.getFileRefController().u(new Object[]{tL_messages_faveSticker}, obj2);
                    return;
                } else {
                    gl.d3(new mq6(ot6Var, (byte) 7));
                    return;
                }
            case 12:
                ot6 ot6Var2 = (ot6) obj3;
                TLRPC.TL_messages_saveRecentSticker tL_messages_saveRecentSticker = (TLRPC.TL_messages_saveRecentSticker) obj;
                if (tL_error != null && td4.r(tL_error.text) && obj2 != null) {
                    ot6Var2.getFileRefController().u(new Object[]{tL_messages_saveRecentSticker}, obj2);
                    return;
                }
                return;
            case 13:
                gl.d3(new sz6(tL_error, (d51) obj3, (r61) obj2, (Runnable) obj, (byte) 4));
                return;
            case 14:
                g87 g87Var = (g87) obj3;
                String str6 = (String) obj2;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) obj;
                g87Var.getClass();
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        qk1Var = k4b.d0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    gl.d3(new ro6(g87Var, (TL_stats.TL_statsGraphError) tLObject, (byte) 18));
                }
                gl.d3(new qx4((Object) g87Var, tL_error, (Object) qk1Var, (Object) str6, (Object) tL_loadAsyncGraph, (byte) 21));
                return;
            case 15:
                d87 d87Var = (d87) obj3;
                String str7 = (String) obj2;
                j4b j4bVar = (j4b) obj;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        qk1Var = k4b.d0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), d87Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(d87Var.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                gl.d3(new sz6(d87Var, qk1Var, str7, j4bVar, (byte) 5));
                return;
            case 16:
                ce7 ce7Var = (ce7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_createChat tL_messages_createChat = (TLRPC.TL_messages_createChat) obj;
                if (tL_error != null) {
                    gl.d3(new va7(ce7Var, tL_error, eVar, tL_messages_createChat, (byte) 1));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) tLObject;
                    ce7Var.Y3(tL_messages_invitedUsers.updates, false);
                    gl.d3(new ef2(ce7Var, tL_messages_invitedUsers, (byte) 9));
                    return;
                } else {
                    return;
                }
            case 17:
                ce7 ce7Var2 = (ce7) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_createChannel tL_channels_createChannel = (TLRPC.TL_channels_createChannel) obj;
                if (tL_error != null) {
                    gl.d3(new va7(ce7Var2, tL_error, eVar2, tL_channels_createChannel, (byte) 2));
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                ce7Var2.Y3(updates, false);
                gl.d3(new aa7(ce7Var2, updates, (byte) 5));
                return;
            case 18:
                ce7 ce7Var3 = (ce7) obj3;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && td4.r(tL_error.text)) {
                    ce7Var3.getFileRefController().u(new Object[]{tL_messages_saveGif}, obj2);
                    return;
                }
                return;
            case 19:
                gl.d3(new qx4((Object) ((ce7) obj3), tL_error, (Object) tLObject, (Object) ((Long) obj2), (Object) ((lz3) obj), (byte) 24));
                return;
            case 20:
                ce7 ce7Var4 = (ce7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                String str8 = (String) obj;
                if ((tLObject instanceof TLRPC.TL_boolTrue) && chatFull != null) {
                    gl.d3(new di6(ce7Var4, chatFull, str8, (byte) 28));
                    return;
                }
                return;
            case 21:
                ce7 ce7Var5 = (ce7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    boolean T = fd2.T(chat);
                    int i3 = tL_messages_affectedHistory.pts;
                    int i4 = tL_messages_affectedHistory.pts_count;
                    if (T) {
                        ce7Var5.V3(i3, i4, chat.id);
                    } else {
                        ce7Var5.W3(i3, -1, i4);
                    }
                    rg7 messagesStorage = ce7Var5.getMessagesStorage();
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
                ce7 ce7Var6 = (ce7) obj3;
                hb7 hb7Var = (hb7) obj2;
                la2 la2Var = (la2) obj;
                ce7Var6.getClass();
                if (tLObject != null) {
                    ce7Var6.Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new xb7(ce7Var6, (byte) 11));
                    if (hb7Var != null) {
                        hb7Var.run();
                        return;
                    }
                    return;
                } else if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                    if (la2Var != null) {
                        la2Var.run();
                        return;
                    }
                    return;
                } else if (hb7Var != null) {
                    hb7Var.run();
                    return;
                } else {
                    return;
                }
            case 23:
                gl.d3(new qx4((KeyEvent.Callback) ((cn7) obj3), (TLObject) ((TLRPC.TL_contacts_importedContacts) tLObject), (Object) ((TLRPC.TL_inputPhoneContact) obj2), tL_error, (TLObject) ((TLRPC.TL_contacts_importContacts) obj), (byte) 29));
                return;
            case 24:
                gl.d3(new sz6((go7) obj3, (dt1) obj2, tLObject, (l55) obj, (byte) 13));
                return;
            case 25:
                gl.d3(new xq7((v28) obj3, tL_error, (Bundle) obj2, tLObject, (TLRPC.TL_auth_resendCode) obj, (byte) 2));
                return;
            case 26:
                p pVar = (p) obj3;
                an7 an7Var = (an7) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    gl.d3(new oe7(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, an7Var, (byte) 26));
                    return;
                } else {
                    gl.d3(new a48(pVar, tL_error, tLObject2, (byte) 2));
                    return;
                }
            case 27:
                p pVar2 = (p) obj3;
                pVar2.getClass();
                gl.d3(new xq7(pVar2, tL_error, tLObject, (String) obj2, (TL_account.getPassword) obj, (byte) 3));
                return;
            case 28:
                gl.d3(new sz6((h88) obj3, tLObject, (TL_stories.StoryItem) obj2, (gfc) obj, (byte) 19));
                return;
            default:
                gl.d3(new sz6((fd8) obj3, tLObject, (pdc) obj2, (TLRPC.Photo) obj, (byte) 23));
                return;
        }
    }
}
