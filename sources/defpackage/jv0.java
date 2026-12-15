package defpackage;

import android.app.Activity;
import android.os.SystemClock;
import android.util.LongSparseArray;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class jv0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public jv0(ko6 ko6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = ko6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        zl7 messagesStorage;
        byte b = this.a;
        TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                bm.f3(new vg7((zw0) obj4, tLObject, (ww0) obj3, (String) obj2, (String) obj, (byte) 6));
                return;
            case 1:
                zw0 zw0Var = (zw0) obj4;
                zw0Var.getClass();
                bm.f3(new zf7((Object) zw0Var, (Object) tLObject, (Object) ((TLRPC.TL_messages_requestUrlAuth) obj3), (String) obj2, (TLObject) tL_error, (Object) ((String) obj), (byte) 3));
                return;
            case 2:
                dh1 dh1Var = (dh1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                de deVar = (de) obj;
                ih1 ih1Var = dh1Var.a.n;
                if (tL_error == null) {
                    tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) tLObject;
                    for (int i = 0; i < tL_messages_exportedChatInvite.users.size(); i++) {
                        TLRPC.User user = tL_messages_exportedChatInvite.users.get(i);
                        if (ih1Var.B0 == null) {
                            ih1Var.B0 = new HashMap();
                        }
                        ih1Var.B0.put(Long.valueOf(user.id), user);
                    }
                }
                bm.f3(new vg7(dh1Var, tL_chatInviteExported, tL_messages_exportedChatInvite, zArr, deVar, (byte) 14));
                return;
            case 3:
                bm.f3(new kp1((pc2) obj4, (de[]) obj3, (TLRPC.Chat) obj2, (gj5) obj, (byte) 8));
                return;
            case 4:
                bm.f3(new vg7((xf2) obj4, tL_error, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj2, (TLRPC.TL_channels_editCreator) obj, (byte) 23));
                return;
            case 5:
                bm.f3(new vg7((nb4) obj4, tLObject, (TLRPC.TL_getFactCheck) obj3, (ArrayList) obj2, (HashMap) obj, (byte) 28));
                return;
            case 6:
                bm.f3(new zf7((p35) obj4, (de) obj3, tLObject, (ae7) obj2, (xmc) obj, tL_error, (byte) 10));
                return;
            case 7:
                bk6 bk6Var = (bk6) obj4;
                ak6 ak6Var = (ak6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        bk6Var.b.remove(ak6Var);
                        bk6Var.a.l(ak6Var.a);
                        bk6Var.l(ak6Var, 1);
                        bk6Var.G.delete(iArr[0]);
                        bm.f3(new wj6(bk6Var, ak6Var, (byte) 1));
                        return;
                    }
                    return;
                }
                if ((tL_messages_editMessage.flags & 8) != 0) {
                    ak6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                boolean z = false;
                for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                    TLRPC.Update update = updates.updates.get(i2);
                    if (update instanceof TL_update.TL_updateEditMessage) {
                        ak6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                    } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                        ak6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                    }
                    z = true;
                }
                if (z) {
                    bk6Var.l(ak6Var, 0);
                }
                bk6Var.getMessagesController().Z3(updates, false);
                return;
            case 8:
                ko6 ko6Var = (ko6) obj4;
                ko6Var.getClass();
                bm.f3(new l25((byte) 15, ko6Var, (String) obj2, (String) obj, (String) obj3, tL_error));
                return;
            case 9:
                bm.f3(new zf7((p77) obj4, (String) obj2, tL_error, tLObject, (lj7) obj3, (zl7) obj));
                return;
            case 10:
                lj7 lj7Var = (lj7) obj4;
                xxb xxbVar = (xxb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = d6d.e(xxbVar.b);
                if (wallPaper != null) {
                    try {
                        wf4 fileLoader = lj7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        bm.E(e, wf4.L(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                bm.f3(new zf7(lj7Var, wallPaper, tL_wallPaperSettings, xxbVar, e, str, (byte) 0));
                return;
            case 11:
                lj7 lj7Var2 = (lj7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        lj7Var2.i0(chat, user2, chat2, i3);
                    }
                    lj7Var2.W3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    return;
                }
                return;
            case 12:
                bm.f3(new zf7((su7) obj4, (ou7) obj3, tLObject, tL_error, (ArrayList) obj, (String) obj2, (byte) 24));
                return;
            case 13:
                bm.f3(new zf7((r98) obj4, tL_error, (String) obj2, (x88) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                return;
            case 14:
                bm.f3(new b98((c98) obj4, tL_error, (i38) obj3, (xt4) obj2, (TL_account.verifyEmail) obj, (byte) 0));
                return;
            case 15:
                bm.f3(new b98((byte) 3, (ef8) obj4, (seb) obj3, (TL_stories.StoryItem) obj2, (wjb) obj, tL_error));
                return;
            case 16:
                bm.f3(new b98((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (TLRPC.GlobalPrivacySettings) obj2, (TL_account.setGlobalPrivacySettings) obj, (byte) 7));
                return;
            case 17:
                bm.f3(new zf7((ok9) obj4, tLObject, (CharSequence) obj3, tL_error, (byte[]) obj, (String) obj2, (byte) 26));
                return;
            case 18:
                bm.f3(new b98(tLObject, (HashMap) obj4, (boolean[]) obj3, (y05) obj2, (ua8) obj, (byte) 17));
                return;
            case 19:
                s6a s6aVar = (s6a) obj4;
                Activity activity = (Activity) obj3;
                de deVar2 = (de) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    TLRPC.messages_DhConfig messages_dhconfig = (TLRPC.messages_DhConfig) tLObject;
                    if (tLObject instanceof TLRPC.TL_messages_dhConfig) {
                        byte[] bArr = messages_dhconfig.p;
                        int i4 = messages_dhconfig.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            bm.f3(new vh7(activity, deVar2, (byte) 1));
                            return;
                        }
                        zl7 messagesStorage2 = s6aVar.getMessagesStorage();
                        byte[] bArr2 = messages_dhconfig.p;
                        messagesStorage2.I();
                        messagesStorage2.y = bArr2;
                        zl7 messagesStorage3 = s6aVar.getMessagesStorage();
                        int i5 = messages_dhconfig.g;
                        messagesStorage3.I();
                        messagesStorage3.E = i5;
                        zl7 messagesStorage4 = s6aVar.getMessagesStorage();
                        int i6 = messages_dhconfig.version;
                        messagesStorage4.I();
                        messagesStorage4.x = i6;
                        zl7 messagesStorage5 = s6aVar.getMessagesStorage();
                        zl7 messagesStorage6 = s6aVar.getMessagesStorage();
                        messagesStorage6.I();
                        int i7 = messagesStorage6.x;
                        zl7 messagesStorage7 = s6aVar.getMessagesStorage();
                        messagesStorage7.I();
                        int i8 = messagesStorage7.E;
                        zl7 messagesStorage8 = s6aVar.getMessagesStorage();
                        messagesStorage8.I();
                        messagesStorage5.a.b(new ir1(messagesStorage5, i7, i8, messagesStorage8.y, (byte) 10));
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    s6aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(messagesStorage.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    zl7 messagesStorage9 = s6aVar.getMessagesStorage();
                    messagesStorage9.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage9.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = s6aVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    s6aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new ro0(s6aVar, activity, deVar2, bArr3, user3, (byte) 14), 2);
                    return;
                }
                s6aVar.f.clear();
                bm.f3(new o6a(s6aVar, activity, deVar2, (byte) 0));
                return;
            case 20:
                qga qgaVar = (qga) obj4;
                ab7 ab7Var = (ab7) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                to6 to6Var = qgaVar.x;
                if (tL_error == null) {
                    to6Var.k(ab7Var.E1(), 0L);
                    qgaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    to6Var.k(ab7Var.E1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                bm.f3(new eq9(qgaVar, str2, runnable, (byte) 17));
                return;
            case 21:
                bm.f3(new p6a((Object) ((s4b) obj4), tLObject, (Object) ((t25[]) obj3), (Object) ((Long) obj2), (Object) ((jza) obj), (Object) tL_error, (byte) 6));
                return;
            case 22:
                s4b s4bVar = (s4b) obj4;
                s4bVar.getClass();
                bm.f3(new p6a((Object) s4bVar, tLObject, (Object) ((CharSequence) obj3), (Object) ((TL_stars.TL_starGiftUnique) obj2), (Object) ((TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj), (Object) tL_error, (byte) 5));
                return;
            case 23:
                bm.f3(new n6b((Object) ((d7b) obj4), (Object) ((de) obj3), tLObject, (Object) ((TL_stars.InputSavedStarGift) obj2), (Object) ((xmc) obj), (byte) 2));
                return;
            case 24:
                bm.f3(new p6a((Object) ((d7b) obj4), tLObject, (Object) ((ab7) obj3), (Object) ((TLRPC.TL_inputInvoiceMessage) obj2), (Object) ((hp1) obj), (Object) tL_error, (byte) 10));
                return;
            case 25:
                t6b t6bVar = (t6b) obj4;
                t6bVar.getClass();
                bm.f3(new p6a((Object) t6bVar, tLObject, (Object) ((TL_stars.TL_starGiftCollection) obj3), (Object) ((u6b) obj2), (Object) ((xmc) obj), (Object) tL_error, (byte) 11));
                return;
            case 26:
                vj8 vj8Var = (vj8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                t2b t2bVar = (t2b) obj;
                if (tL_error != null && xg4.r(tL_error.text) && obj3 != null) {
                    xg4.n(vj8Var.a).u(new Object[]{tL_messages_getAttachedStickers, t2bVar}, obj3);
                    return;
                } else {
                    t2bVar.run(tLObject, tL_error);
                    return;
                }
            case 27:
                bm.f3(new n6b((Object) ((web) obj4), (Object) ((TLRPC.TL_messages_getStickers) obj3), tLObject, (Object) ((ArrayList) obj2), (Object) ((LongSparseArray) obj), (byte) 4));
                return;
            default:
                dib dibVar = (dib) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                uv9 uv9Var = (uv9) obj;
                if (tL_error != null && xg4.r(tL_error.text) && storyItem != null) {
                    xg4.n(dibVar.a).u(new Object[]{tL_messages_getAttachedStickers2, uv9Var}, storyItem);
                    return;
                } else {
                    uv9Var.run(tLObject, tL_error);
                    return;
                }
        }
    }

    public jv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public jv0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public jv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}
