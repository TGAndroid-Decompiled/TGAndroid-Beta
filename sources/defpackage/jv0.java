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

    public jv0(lo6 lo6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = lo6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        am7 messagesStorage;
        byte b = this.a;
        TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                bm.f3(new wg7((zw0) obj4, tLObject, (ww0) obj3, (String) obj2, (String) obj, (byte) 6));
                return;
            case 1:
                zw0 zw0Var = (zw0) obj4;
                zw0Var.getClass();
                bm.f3(new ag7((Object) zw0Var, (Object) tLObject, (Object) ((TLRPC.TL_messages_requestUrlAuth) obj3), (String) obj2, (TLObject) tL_error, (Object) ((String) obj), (byte) 3));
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
                bm.f3(new wg7(dh1Var, tL_chatInviteExported, tL_messages_exportedChatInvite, zArr, deVar, (byte) 14));
                return;
            case 3:
                bm.f3(new kp1((pc2) obj4, (de[]) obj3, (TLRPC.Chat) obj2, (hj5) obj, (byte) 8));
                return;
            case 4:
                bm.f3(new wg7((xf2) obj4, tL_error, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj2, (TLRPC.TL_channels_editCreator) obj, (byte) 23));
                return;
            case 5:
                bm.f3(new wg7((ob4) obj4, tLObject, (TLRPC.TL_getFactCheck) obj3, (ArrayList) obj2, (HashMap) obj, (byte) 28));
                return;
            case 6:
                bm.f3(new ag7((q35) obj4, (de) obj3, tLObject, (be7) obj2, (zmc) obj, tL_error, (byte) 10));
                return;
            case 7:
                ck6 ck6Var = (ck6) obj4;
                bk6 bk6Var = (bk6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        ck6Var.b.remove(bk6Var);
                        ck6Var.a.l(bk6Var.a);
                        ck6Var.l(bk6Var, 1);
                        ck6Var.G.delete(iArr[0]);
                        bm.f3(new xj6(ck6Var, bk6Var, (byte) 1));
                        return;
                    }
                    return;
                }
                if ((tL_messages_editMessage.flags & 8) != 0) {
                    bk6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                boolean z = false;
                for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                    TLRPC.Update update = updates.updates.get(i2);
                    if (update instanceof TL_update.TL_updateEditMessage) {
                        bk6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                    } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                        bk6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                    }
                    z = true;
                }
                if (z) {
                    ck6Var.l(bk6Var, 0);
                }
                ck6Var.getMessagesController().Z3(updates, false);
                return;
            case 8:
                lo6 lo6Var = (lo6) obj4;
                lo6Var.getClass();
                bm.f3(new m25((byte) 15, lo6Var, (String) obj2, (String) obj, (String) obj3, tL_error));
                return;
            case 9:
                bm.f3(new ag7((q77) obj4, (String) obj2, tL_error, tLObject, (mj7) obj3, (am7) obj));
                return;
            case 10:
                mj7 mj7Var = (mj7) obj4;
                zxb zxbVar = (zxb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = f6d.e(zxbVar.b);
                if (wallPaper != null) {
                    try {
                        xf4 fileLoader = mj7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        bm.E(e, xf4.L(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                bm.f3(new ag7(mj7Var, wallPaper, tL_wallPaperSettings, zxbVar, e, str, (byte) 0));
                return;
            case 11:
                mj7 mj7Var2 = (mj7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        mj7Var2.i0(chat, user2, chat2, i3);
                    }
                    mj7Var2.W3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    return;
                }
                return;
            case 12:
                bm.f3(new ag7((tu7) obj4, (pu7) obj3, tLObject, tL_error, (ArrayList) obj, (String) obj2, (byte) 24));
                return;
            case 13:
                bm.f3(new ag7((s98) obj4, tL_error, (String) obj2, (y88) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                return;
            case 14:
                bm.f3(new c98((d98) obj4, tL_error, (j38) obj3, (yt4) obj2, (TL_account.verifyEmail) obj, (byte) 0));
                return;
            case 15:
                bm.f3(new c98((byte) 3, (ff8) obj4, (teb) obj3, (TL_stories.StoryItem) obj2, (zjb) obj, tL_error));
                return;
            case 16:
                bm.f3(new c98((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (TLRPC.GlobalPrivacySettings) obj2, (TL_account.setGlobalPrivacySettings) obj, (byte) 7));
                return;
            case 17:
                bm.f3(new ag7((pk9) obj4, tLObject, (CharSequence) obj3, tL_error, (byte[]) obj, (String) obj2, (byte) 26));
                return;
            case 18:
                bm.f3(new c98(tLObject, (HashMap) obj4, (boolean[]) obj3, (z05) obj2, (va8) obj, (byte) 17));
                return;
            case 19:
                t6a t6aVar = (t6a) obj4;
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
                            bm.f3(new wh7(activity, deVar2, (byte) 1));
                            return;
                        }
                        am7 messagesStorage2 = t6aVar.getMessagesStorage();
                        byte[] bArr2 = messages_dhconfig.p;
                        messagesStorage2.I();
                        messagesStorage2.y = bArr2;
                        am7 messagesStorage3 = t6aVar.getMessagesStorage();
                        int i5 = messages_dhconfig.g;
                        messagesStorage3.I();
                        messagesStorage3.E = i5;
                        am7 messagesStorage4 = t6aVar.getMessagesStorage();
                        int i6 = messages_dhconfig.version;
                        messagesStorage4.I();
                        messagesStorage4.x = i6;
                        am7 messagesStorage5 = t6aVar.getMessagesStorage();
                        am7 messagesStorage6 = t6aVar.getMessagesStorage();
                        messagesStorage6.I();
                        int i7 = messagesStorage6.x;
                        am7 messagesStorage7 = t6aVar.getMessagesStorage();
                        messagesStorage7.I();
                        int i8 = messagesStorage7.E;
                        am7 messagesStorage8 = t6aVar.getMessagesStorage();
                        messagesStorage8.I();
                        messagesStorage5.a.b(new ir1(messagesStorage5, i7, i8, messagesStorage8.y, (byte) 10));
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    t6aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(messagesStorage.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    am7 messagesStorage9 = t6aVar.getMessagesStorage();
                    messagesStorage9.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage9.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = t6aVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    t6aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new ro0(t6aVar, activity, deVar2, bArr3, user3, (byte) 14), 2);
                    return;
                }
                t6aVar.f.clear();
                bm.f3(new p6a(t6aVar, activity, deVar2, (byte) 0));
                return;
            case 20:
                rga rgaVar = (rga) obj4;
                bb7 bb7Var = (bb7) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                uo6 uo6Var = rgaVar.x;
                if (tL_error == null) {
                    uo6Var.k(bb7Var.E1(), 0L);
                    rgaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    uo6Var.k(bb7Var.E1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                bm.f3(new fq9(rgaVar, str2, runnable, (byte) 17));
                return;
            case 21:
                bm.f3(new q6a((Object) ((t4b) obj4), tLObject, (Object) ((u25[]) obj3), (Object) ((Long) obj2), (Object) ((kza) obj), (Object) tL_error, (byte) 6));
                return;
            case 22:
                t4b t4bVar = (t4b) obj4;
                t4bVar.getClass();
                bm.f3(new q6a((Object) t4bVar, tLObject, (Object) ((CharSequence) obj3), (Object) ((TL_stars.TL_starGiftUnique) obj2), (Object) ((TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj), (Object) tL_error, (byte) 5));
                return;
            case 23:
                bm.f3(new o6b((Object) ((e7b) obj4), (Object) ((de) obj3), tLObject, (Object) ((TL_stars.InputSavedStarGift) obj2), (Object) ((zmc) obj), (byte) 2));
                return;
            case 24:
                bm.f3(new q6a((Object) ((e7b) obj4), tLObject, (Object) ((bb7) obj3), (Object) ((TLRPC.TL_inputInvoiceMessage) obj2), (Object) ((hp1) obj), (Object) tL_error, (byte) 10));
                return;
            case 25:
                u6b u6bVar = (u6b) obj4;
                u6bVar.getClass();
                bm.f3(new q6a((Object) u6bVar, tLObject, (Object) ((TL_stars.TL_starGiftCollection) obj3), (Object) ((v6b) obj2), (Object) ((zmc) obj), (Object) tL_error, (byte) 11));
                return;
            case 26:
                wj8 wj8Var = (wj8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                u2b u2bVar = (u2b) obj;
                if (tL_error != null && yg4.r(tL_error.text) && obj3 != null) {
                    yg4.n(wj8Var.a).u(new Object[]{tL_messages_getAttachedStickers, u2bVar}, obj3);
                    return;
                } else {
                    u2bVar.run(tLObject, tL_error);
                    return;
                }
            case 27:
                bm.f3(new o6b((Object) ((xeb) obj4), (Object) ((TLRPC.TL_messages_getStickers) obj3), tLObject, (Object) ((ArrayList) obj2), (Object) ((LongSparseArray) obj), (byte) 4));
                return;
            default:
                gib gibVar = (gib) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                vv9 vv9Var = (vv9) obj;
                if (tL_error != null && yg4.r(tL_error.text) && storyItem != null) {
                    yg4.n(gibVar.a).u(new Object[]{tL_messages_getAttachedStickers2, vv9Var}, storyItem);
                    return;
                } else {
                    vv9Var.run(tLObject, tL_error);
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
