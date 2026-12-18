package defpackage;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.Toast;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class sh5 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public sh5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        long j;
        byte b = this.a;
        wm1 wm1Var = null;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                cm.f3(new yf5(tLObject, (ArrayList) obj3, (ArrayList) obj2, (q65) obj, (byte) 3));
                return;
            case 1:
                qo5 qo5Var = (qo5) obj3;
                String str = (String) obj;
                ro5 ro5Var = qo5Var.r;
                if (Objects.equals(qo5Var.h, (String) obj2) && (tLObject instanceof TLRPC.TL_messages_foundStickerSets)) {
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
                        if (!ro5Var.R || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList t0 = l47.d0(ro5.h0(ro5Var)).t0(ro5Var.l0());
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
                    cm.f3(new yf5(qo5Var, arrayList, arrayList3, str, (byte) 6));
                    return;
                }
                return;
            case 2:
                String str3 = LaunchActivity.G1;
                cm.f3(new q65((LaunchActivity) obj3, tLObject, (TLRPC.TL_messages_requestUrlAuth) obj2, (String) obj, tL_error, (byte) 13));
                return;
            case 3:
                String str4 = LaunchActivity.G1;
                cm.f3(new q65((Object) ((LaunchActivity) obj3), (Object) ((xb6) obj2), tLObject, (TLObject) ((TLRPC.TL_wallPaper) obj), tL_error, (byte) 11));
                return;
            case 4:
                String str5 = LaunchActivity.G1;
                cm.f3(new q65((LaunchActivity) obj3, tLObject, (ee) obj2, (xb6) obj, tL_error, (byte) 10));
                return;
            case 5:
                cm.f3(new q65((byte) 14, (bi6) obj3, tLObject, (TLRPC.TL_inputInvoiceSlug) obj2, (String) obj, tL_error));
                return;
            case 6:
                cm.f3(new t46((vo6) obj3, (ee[]) obj2, (TLRPC.TL_messageMediaVenue) obj, (byte) 21));
                return;
            case 7:
                cm.f3(new q65((KeyEvent.Callback) ((fr6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TLRPC.TL_auth_resendCode) obj), (byte) 16));
                return;
            case 8:
                cm.f3(new q65((KeyEvent.Callback) ((is6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.verifyEmail) obj), (byte) 18));
                return;
            case 9:
                cm.f3(new q65((KeyEvent.Callback) ((is6) obj3), tLObject, (Object) ((Bundle) obj2), tL_error, (TLObject) ((TL_account.sendVerifyEmailCode) obj), (byte) 17));
                return;
            case 10:
                cm.f3(new q65((Object) ((dt6) obj3), (Object) tLObject, (Object) ((TLRPC.TL_inputInvoicePremiumAuthCode) obj2), (Object) ((TLRPC.TL_inputStorePaymentAuthCode) obj), (Object) tL_error, (byte) 19));
                return;
            case 11:
                ((qw6) obj3).e((ow6) obj2, (TLRPC.TL_upload_getCdnFile) obj, tLObject, tL_error);
                return;
            case 12:
                ((qw6) obj3).e((ow6) obj2, (TLRPC.TL_upload_getFile) obj, tLObject, tL_error);
                return;
            case 13:
                ((AtomicReference) obj3).set(tLObject);
                ((AtomicReference) obj2).set(tL_error);
                ((CountDownLatch) obj).countDown();
                return;
            case 14:
                l47 l47Var = (l47) obj3;
                TLRPC.TL_messages_faveSticker tL_messages_faveSticker = (TLRPC.TL_messages_faveSticker) obj;
                if (tL_error != null && mk4.r(tL_error.text) && obj2 != null) {
                    l47Var.getFileRefController().u(new Object[]{tL_messages_faveSticker}, obj2);
                    return;
                } else {
                    cm.f3(new k17(l47Var, (byte) 7));
                    return;
                }
            case 15:
                l47 l47Var2 = (l47) obj3;
                TLRPC.TL_messages_saveRecentSticker tL_messages_saveRecentSticker = (TLRPC.TL_messages_saveRecentSticker) obj;
                if (tL_error != null && mk4.r(tL_error.text) && obj2 != null) {
                    l47Var2.getFileRefController().u(new Object[]{tL_messages_saveRecentSticker}, obj2);
                    return;
                }
                return;
            case 16:
                cm.f3(new j37(tL_error, (f71) obj3, (t81) obj2, (Runnable) obj, (byte) 6));
                return;
            case 17:
                ej7 ej7Var = (ej7) obj3;
                String str6 = (String) obj2;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) obj;
                ej7Var.getClass();
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        wm1Var = njb.m0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    cm.f3(new kg7(ej7Var, (TL_stats.TL_statsGraphError) tLObject, (byte) 1));
                }
                cm.f3(new q65((byte) 20, ej7Var, wm1Var, str6, tL_loadAsyncGraph, tL_error));
                return;
            case 18:
                bj7 bj7Var = (bj7) obj3;
                String str7 = (String) obj2;
                ly lyVar = (ly) obj;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        wm1Var = njb.m0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), bj7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(bj7Var.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                cm.f3(new j37((Object) bj7Var, (Object) wm1Var, (Object) lyVar, str7, (byte) 7));
                return;
            case 19:
                ep7 ep7Var = (ep7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_createChat tL_messages_createChat = (TLRPC.TL_messages_createChat) obj;
                if (tL_error != null) {
                    cm.f3(new tl7(ep7Var, tL_error, eVar, tL_messages_createChat, (byte) 2));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) tLObject;
                    ep7Var.Z3(tL_messages_invitedUsers.updates, false);
                    cm.f3(new fi2(ep7Var, tL_messages_invitedUsers, (byte) 9));
                    return;
                } else {
                    return;
                }
            case 20:
                ep7 ep7Var2 = (ep7) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_createChannel tL_channels_createChannel = (TLRPC.TL_channels_createChannel) obj;
                if (tL_error != null) {
                    cm.f3(new tl7(ep7Var2, tL_error, eVar2, tL_channels_createChannel, (byte) 1));
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                ep7Var2.Z3(updates, false);
                cm.f3(new kg7(ep7Var2, updates, (byte) 16));
                return;
            case 21:
                ep7 ep7Var3 = (ep7) obj3;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && mk4.r(tL_error.text)) {
                    ep7Var3.getFileRefController().u(new Object[]{tL_messages_saveGif}, obj2);
                    return;
                }
                return;
            case 22:
                cm.f3(new q65((byte) 22, (ep7) obj3, tLObject, (Long) obj2, (y44) obj, tL_error));
                return;
            case 23:
                ep7 ep7Var4 = (ep7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                String str8 = (String) obj;
                if ((tLObject instanceof TLRPC.TL_boolTrue) && chatFull != null) {
                    cm.f3(new ln7(ep7Var4, chatFull, str8, (byte) 0));
                    return;
                }
                return;
            case 24:
                ep7 ep7Var5 = (ep7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    boolean T = dg2.T(chat);
                    int i3 = tL_messages_affectedHistory.pts;
                    int i4 = tL_messages_affectedHistory.pts_count;
                    if (T) {
                        ep7Var5.W3(i3, i4, chat.id);
                    } else {
                        ep7Var5.X3(i3, -1, i4);
                    }
                    sr7 messagesStorage = ep7Var5.getMessagesStorage();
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
                ep7 ep7Var6 = (ep7) obj3;
                hm7 hm7Var = (hm7) obj2;
                nd2 nd2Var = (nd2) obj;
                ep7Var6.getClass();
                if (tLObject != null) {
                    ep7Var6.Z3((TLRPC.Updates) tLObject, false);
                    cm.f3(new pm7(ep7Var6, (byte) 12));
                    if (hm7Var != null) {
                        hm7Var.run();
                        return;
                    }
                    return;
                } else if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                    if (nd2Var != null) {
                        nd2Var.run();
                        return;
                    }
                    return;
                } else if (hm7Var != null) {
                    hm7Var.run();
                    return;
                } else {
                    return;
                }
            case 26:
                cm.f3(new q65((KeyEvent.Callback) ((jy7) obj3), (TLObject) ((TLRPC.TL_contacts_importedContacts) tLObject), (Object) ((TLRPC.TL_inputPhoneContact) obj2), tL_error, (TLObject) ((TLRPC.TL_contacts_importContacts) obj), (byte) 28));
                return;
            case 27:
                cm.f3(new j37((e08) obj3, (zu1) obj2, tLObject, (kf5) obj, (byte) 15));
                return;
            case 28:
                cm.f3(new uf8((hg8) obj3, tL_error, (Bundle) obj2, tLObject, (TLRPC.TL_auth_resendCode) obj, (byte) 1));
                return;
            default:
                p pVar = (p) obj3;
                j18 j18Var = (j18) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    cm.f3(new yf8(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, j18Var, (byte) 2));
                    return;
                } else {
                    cm.f3(new mh8(pVar, tL_error, tLObject2, (byte) 2));
                    return;
                }
        }
    }
}
