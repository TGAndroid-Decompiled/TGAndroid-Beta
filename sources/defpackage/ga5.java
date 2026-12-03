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
public final class ga5 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ga5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        long j;
        byte b = this.a;
        ql1 ql1Var = null;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                pl.e3(new aa5(tLObject, (ArrayList) obj3, (ArrayList) obj2, (d05) obj, (byte) 2));
                return;
            case 1:
                hh5 hh5Var = (hh5) obj3;
                String str = (String) obj;
                ih5 ih5Var = hh5Var.r;
                if (Objects.equals(hh5Var.h, (String) obj2) && (tLObject instanceof TLRPC.TL_messages_foundStickerSets)) {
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
                        if (!ih5Var.O || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList t0 = iw6.d0(ih5.a0(ih5Var)).t0(ih5Var.e0());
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
                    pl.e3(new aa5(hh5Var, arrayList, arrayList3, str, (byte) 5));
                    return;
                }
                return;
            case 2:
                String str3 = LaunchActivity.C1;
                pl.e3(new d05((LaunchActivity) obj3, tLObject, (TLRPC.TL_messages_requestUrlAuth) obj2, (String) obj, tL_error, (byte) 12));
                return;
            case 3:
                String str4 = LaunchActivity.C1;
                pl.e3(new d05((Object) ((LaunchActivity) obj3), (Object) ((pk5) obj2), tLObject, (TLObject) ((TLRPC.TL_wallPaper) obj), tL_error, (byte) 10));
                return;
            case 4:
                String str5 = LaunchActivity.C1;
                pl.e3(new d05((LaunchActivity) obj3, tLObject, (qd) obj2, (pk5) obj, tL_error, (byte) 13));
                return;
            case 5:
                pl.e3(new d05((byte) 14, (da6) obj3, tLObject, (TLRPC.TL_inputInvoiceSlug) obj2, (String) obj, tL_error));
                return;
            case 6:
                pl.e3(new qw5((wg6) obj3, (qd[]) obj2, (TLRPC.TL_messageMediaVenue) obj, (byte) 18));
                return;
            case 7:
                pl.e3(new d05((KeyEvent.Callback) ((gj6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TLRPC.TL_auth_resendCode) obj), (byte) 16));
                return;
            case 8:
                pl.e3(new d05((KeyEvent.Callback) ((ik6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.verifyEmail) obj), (byte) 18));
                return;
            case 9:
                pl.e3(new d05((KeyEvent.Callback) ((ik6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.sendVerifyEmailCode) obj), (byte) 17));
                return;
            case 10:
                pl.e3(new d05((Object) ((bl6) obj3), (Object) tLObject, (Object) ((TLRPC.TL_inputInvoicePremiumAuthCode) obj2), (Object) ((TLRPC.TL_inputStorePaymentAuthCode) obj), (Object) tL_error, (byte) 19));
                return;
            case 11:
                iw6 iw6Var = (iw6) obj3;
                TLRPC.TL_messages_faveSticker tL_messages_faveSticker = (TLRPC.TL_messages_faveSticker) obj;
                if (tL_error != null && rf4.r(tL_error.text) && obj2 != null) {
                    iw6Var.getFileRefController().u(new Object[]{tL_messages_faveSticker}, obj2);
                    return;
                } else {
                    pl.e3(new ht6(iw6Var, (byte) 7));
                    return;
                }
            case 12:
                iw6 iw6Var2 = (iw6) obj3;
                TLRPC.TL_messages_saveRecentSticker tL_messages_saveRecentSticker = (TLRPC.TL_messages_saveRecentSticker) obj;
                if (tL_error != null && rf4.r(tL_error.text) && obj2 != null) {
                    iw6Var2.getFileRefController().u(new Object[]{tL_messages_saveRecentSticker}, obj2);
                    return;
                }
                return;
            case 13:
                pl.e3(new m27(tL_error, (b61) obj3, (p71) obj2, (Runnable) obj, (byte) 4));
                return;
            case 14:
                db7 db7Var = (db7) obj3;
                String str6 = (String) obj2;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) obj;
                db7Var.getClass();
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        ql1Var = p7b.f0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    pl.e3(new nr6(db7Var, (TL_stats.TL_statsGraphError) tLObject, (byte) 18));
                }
                pl.e3(new d05((byte) 21, db7Var, ql1Var, str6, tL_loadAsyncGraph, tL_error));
                return;
            case 15:
                ab7 ab7Var = (ab7) obj3;
                String str7 = (String) obj2;
                o7b o7bVar = (o7b) obj;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        ql1Var = p7b.f0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), ab7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(ab7Var.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                pl.e3(new m27(ab7Var, ql1Var, str7, o7bVar, (byte) 5));
                return;
            case 16:
                ah7 ah7Var = (ah7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_createChat tL_messages_createChat = (TLRPC.TL_messages_createChat) obj;
                if (tL_error != null) {
                    pl.e3(new dd7(ah7Var, tL_error, eVar, tL_messages_createChat, (byte) 2));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) tLObject;
                    ah7Var.Z3(tL_messages_invitedUsers.updates, false);
                    pl.e3(new mg2(ah7Var, tL_messages_invitedUsers, (byte) 9));
                    return;
                } else {
                    return;
                }
            case 17:
                ah7 ah7Var2 = (ah7) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_createChannel tL_channels_createChannel = (TLRPC.TL_channels_createChannel) obj;
                if (tL_error != null) {
                    pl.e3(new dd7(ah7Var2, tL_error, eVar2, tL_channels_createChannel, (byte) 1));
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                ah7Var2.Z3(updates, false);
                pl.e3(new hd7(ah7Var2, updates, (byte) 2));
                return;
            case 18:
                ah7 ah7Var3 = (ah7) obj3;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && rf4.r(tL_error.text)) {
                    ah7Var3.getFileRefController().u(new Object[]{tL_messages_saveGif}, obj2);
                    return;
                }
                return;
            case 19:
                pl.e3(new d05((byte) 24, (ah7) obj3, tLObject, (Long) obj2, (g14) obj, tL_error));
                return;
            case 20:
                ah7 ah7Var4 = (ah7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                String str8 = (String) obj;
                if ((tLObject instanceof TLRPC.TL_boolTrue) && chatFull != null) {
                    pl.e3(new kl6(ah7Var4, chatFull, str8, (byte) 27));
                    return;
                }
                return;
            case 21:
                ah7 ah7Var5 = (ah7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    boolean T = oe2.T(chat);
                    int i3 = tL_messages_affectedHistory.pts;
                    int i4 = tL_messages_affectedHistory.pts_count;
                    if (T) {
                        ah7Var5.W3(i3, i4, chat.id);
                    } else {
                        ah7Var5.X3(i3, -1, i4);
                    }
                    pj7 messagesStorage = ah7Var5.getMessagesStorage();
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
                ah7 ah7Var6 = (ah7) obj3;
                ie7 ie7Var = (ie7) obj2;
                yb2 yb2Var = (yb2) obj;
                ah7Var6.getClass();
                if (tLObject != null) {
                    ah7Var6.Z3((TLRPC.Updates) tLObject, false);
                    pl.e3(new oe7(ah7Var6, (byte) 12));
                    if (ie7Var != null) {
                        ie7Var.run();
                        return;
                    }
                    return;
                } else if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                    if (yb2Var != null) {
                        yb2Var.run();
                        return;
                    }
                    return;
                } else if (ie7Var != null) {
                    ie7Var.run();
                    return;
                } else {
                    return;
                }
            case 23:
                pl.e3(new d05((KeyEvent.Callback) ((up7) obj3), (TLObject) ((TLRPC.TL_contacts_importedContacts) tLObject), (Object) ((TLRPC.TL_inputPhoneContact) obj2), tL_error, (TLObject) ((TLRPC.TL_contacts_importContacts) obj), (byte) 29));
                return;
            case 24:
                pl.e3(new m27((gr7) obj3, (du1) obj2, tLObject, (h85) obj, (byte) 13));
                return;
            case 25:
                pl.e3(new zt7((x58) obj3, tL_error, (Bundle) obj2, tLObject, (TLRPC.TL_auth_resendCode) obj, (byte) 2));
                return;
            case 26:
                p pVar = (p) obj3;
                sp7 sp7Var = (sp7) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    pl.e3(new vh7(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, sp7Var, (byte) 26));
                    return;
                } else {
                    pl.e3(new c78(pVar, tL_error, tLObject2, (byte) 2));
                    return;
                }
            case 27:
                p pVar2 = (p) obj3;
                pVar2.getClass();
                pl.e3(new zt7(pVar2, tL_error, tLObject, (String) obj2, (TL_account.getPassword) obj, (byte) 3));
                return;
            case 28:
                pl.e3(new m27((ib8) obj3, tLObject, (TL_stories.StoryItem) obj2, (qic) obj, (byte) 19));
                return;
            default:
                pl.e3(new m27((ig8) obj3, tLObject, (ygc) obj2, (TLRPC.Photo) obj, (byte) 23));
                return;
        }
    }
}
