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
public final class ev0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ev0(im6 im6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = im6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gk7 messagesStorage;
        byte b = this.a;
        TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ul.e3(new cf7((uw0) obj4, tLObject, (sw0) obj3, (String) obj2, (String) obj, (byte) 6));
                return;
            case 1:
                uw0 uw0Var = (uw0) obj4;
                uw0Var.getClass();
                ul.e3(new ge7((Object) uw0Var, (Object) tLObject, (Object) ((TLRPC.TL_messages_requestUrlAuth) obj3), (String) obj2, (TLObject) tL_error, (Object) ((String) obj), (byte) 3));
                return;
            case 2:
                yg1 yg1Var = (yg1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                wd wdVar = (wd) obj;
                dh1 dh1Var = yg1Var.a.n;
                if (tL_error == null) {
                    tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) tLObject;
                    for (int i = 0; i < tL_messages_exportedChatInvite.users.size(); i++) {
                        TLRPC.User user = tL_messages_exportedChatInvite.users.get(i);
                        if (dh1Var.B0 == null) {
                            dh1Var.B0 = new HashMap();
                        }
                        dh1Var.B0.put(Long.valueOf(user.id), user);
                    }
                }
                ul.e3(new cf7(yg1Var, tL_chatInviteExported, tL_messages_exportedChatInvite, zArr, wdVar, (byte) 14));
                return;
            case 3:
                ul.e3(new jp1((hc2) obj4, (wd[]) obj3, (TLRPC.Chat) obj2, (gh5) obj, (byte) 8));
                return;
            case 4:
                ul.e3(new cf7((lf2) obj4, tL_error, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj2, (TLRPC.TL_channels_editCreator) obj, (byte) 23));
                return;
            case 5:
                ul.e3(new cf7((ua4) obj4, tLObject, (TLRPC.TL_getFactCheck) obj3, (ArrayList) obj2, (HashMap) obj, (byte) 28));
                return;
            case 6:
                ul.e3(new ge7((w15) obj4, (wd) obj3, tLObject, (hc7) obj2, (mkc) obj, tL_error, (byte) 10));
                return;
            case 7:
                zh6 zh6Var = (zh6) obj4;
                yh6 yh6Var = (yh6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        zh6Var.b.remove(yh6Var);
                        zh6Var.a.l(yh6Var.a);
                        zh6Var.l(yh6Var, 1);
                        zh6Var.G.delete(iArr[0]);
                        ul.e3(new uh6(zh6Var, yh6Var, (byte) 1));
                        return;
                    }
                    return;
                }
                if ((tL_messages_editMessage.flags & 8) != 0) {
                    yh6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                boolean z = false;
                for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                    TLRPC.Update update = updates.updates.get(i2);
                    if (update instanceof TL_update.TL_updateEditMessage) {
                        yh6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                    } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                        yh6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                    }
                    z = true;
                }
                if (z) {
                    zh6Var.l(yh6Var, 0);
                }
                zh6Var.getMessagesController().Z3(updates, false);
                return;
            case 8:
                im6 im6Var = (im6) obj4;
                im6Var.getClass();
                ul.e3(new r05((byte) 15, im6Var, (String) obj2, (String) obj, (String) obj3, tL_error));
                return;
            case 9:
                ul.e3(new ge7((z57) obj4, (String) obj2, tL_error, tLObject, (qh7) obj3, (gk7) obj));
                return;
            case 10:
                qh7 qh7Var = (qh7) obj4;
                mvb mvbVar = (mvb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = p3d.e(mvbVar.b);
                if (wallPaper != null) {
                    try {
                        df4 fileLoader = qh7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        ul.E(e, df4.L(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                ul.e3(new ge7(qh7Var, wallPaper, tL_wallPaperSettings, mvbVar, e, str, (byte) 0));
                return;
            case 11:
                qh7 qh7Var2 = (qh7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        qh7Var2.i0(chat, user2, chat2, i3);
                    }
                    qh7Var2.W3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    return;
                }
                return;
            case 12:
                ul.e3(new ge7((at7) obj4, (ws7) obj3, tLObject, tL_error, (ArrayList) obj, (String) obj2, (byte) 24));
                return;
            case 13:
                ul.e3(new ge7((r78) obj4, tL_error, (String) obj2, (z68) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                return;
            case 14:
                ul.e3(new rv7((c78) obj4, tL_error, (k58) obj3, (et4) obj2, (TL_account.verifyEmail) obj, (byte) 1));
                return;
            case 15:
                ul.e3(new rv7((dd8) obj4, (geb) obj3, tL_error, (TL_stories.StoryItem) obj2, (mhb) obj, (byte) 4));
                return;
            case 16:
                ul.e3(new rv7((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (TLRPC.GlobalPrivacySettings) obj2, (TL_account.setGlobalPrivacySettings) obj, (byte) 8));
                return;
            case 17:
                ul.e3(new ge7((oi9) obj4, tLObject, (CharSequence) obj3, tL_error, (byte[]) obj, (String) obj2, (byte) 26));
                return;
            case 18:
                z4a z4aVar = (z4a) obj4;
                Activity activity = (Activity) obj3;
                wd wdVar2 = (wd) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    TLRPC.messages_DhConfig messages_dhconfig = (TLRPC.messages_DhConfig) tLObject;
                    if (tLObject instanceof TLRPC.TL_messages_dhConfig) {
                        byte[] bArr = messages_dhconfig.p;
                        int i4 = messages_dhconfig.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            ul.e3(new cg7(activity, wdVar2, (byte) 1));
                            return;
                        }
                        gk7 messagesStorage2 = z4aVar.getMessagesStorage();
                        byte[] bArr2 = messages_dhconfig.p;
                        messagesStorage2.I();
                        messagesStorage2.y = bArr2;
                        gk7 messagesStorage3 = z4aVar.getMessagesStorage();
                        int i5 = messages_dhconfig.g;
                        messagesStorage3.I();
                        messagesStorage3.E = i5;
                        gk7 messagesStorage4 = z4aVar.getMessagesStorage();
                        int i6 = messages_dhconfig.version;
                        messagesStorage4.I();
                        messagesStorage4.x = i6;
                        gk7 messagesStorage5 = z4aVar.getMessagesStorage();
                        gk7 messagesStorage6 = z4aVar.getMessagesStorage();
                        messagesStorage6.I();
                        int i7 = messagesStorage6.x;
                        gk7 messagesStorage7 = z4aVar.getMessagesStorage();
                        messagesStorage7.I();
                        int i8 = messagesStorage7.E;
                        gk7 messagesStorage8 = z4aVar.getMessagesStorage();
                        messagesStorage8.I();
                        messagesStorage5.a.b(new hr1(messagesStorage5, i7, i8, messagesStorage8.y, (byte) 10));
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    z4aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(messagesStorage.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    gk7 messagesStorage9 = z4aVar.getMessagesStorage();
                    messagesStorage9.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage9.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = z4aVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    z4aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new lo0(z4aVar, activity, wdVar2, bArr3, user3, (byte) 14), 2);
                    return;
                }
                z4aVar.f.clear();
                ul.e3(new v4a(z4aVar, activity, wdVar2, (byte) 0));
                return;
            case 19:
                vea veaVar = (vea) obj4;
                k97 k97Var = (k97) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                qm6 qm6Var = veaVar.x;
                if (tL_error == null) {
                    qm6Var.k(k97Var.E1(), 0L);
                    veaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    qm6Var.k(k97Var.E1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                ul.e3(new et9(veaVar, str2, runnable, (byte) 14));
                return;
            case 20:
                ul.e3(new w4a((Object) ((m2b) obj4), tLObject, (Object) ((z05[]) obj3), (Object) ((Long) obj2), (Object) ((et9) obj), (Object) tL_error, (byte) 6));
                return;
            case 21:
                m2b m2bVar = (m2b) obj4;
                m2bVar.getClass();
                ul.e3(new w4a((Object) m2bVar, tLObject, (Object) ((CharSequence) obj3), (Object) ((TL_stars.TL_starGiftUnique) obj2), (Object) ((TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj), (Object) tL_error, (byte) 5));
                return;
            case 22:
                ul.e3(new h4b((Object) ((x4b) obj4), (Object) ((wd) obj3), tLObject, (Object) ((TL_stars.InputSavedStarGift) obj2), (Object) ((mkc) obj), (byte) 2));
                return;
            case 23:
                ul.e3(new w4a((Object) ((x4b) obj4), tLObject, (Object) ((k97) obj3), (Object) ((TLRPC.TL_inputInvoiceMessage) obj2), (Object) ((hp1) obj), (Object) tL_error, (byte) 10));
                return;
            case 24:
                n4b n4bVar = (n4b) obj4;
                n4bVar.getClass();
                ul.e3(new w4a((Object) n4bVar, tLObject, (Object) ((TL_stars.TL_starGiftCollection) obj3), (Object) ((o4b) obj2), (Object) ((mkc) obj), (Object) tL_error, (byte) 11));
                return;
            case 25:
                vh8 vh8Var = (vh8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                xza xzaVar = (xza) obj;
                if (tL_error != null && eg4.r(tL_error.text) && obj3 != null) {
                    eg4.n(vh8Var.a).u(new Object[]{tL_messages_getAttachedStickers, xzaVar}, obj3);
                    return;
                } else {
                    xzaVar.run(tLObject, tL_error);
                    return;
                }
            case 26:
                ul.e3(new h4b((Object) ((ocb) obj4), (Object) ((TLRPC.TL_messages_getStickers) obj3), tLObject, (Object) ((ArrayList) obj2), (Object) ((LongSparseArray) obj), (byte) 4));
                return;
            default:
                ufb ufbVar = (ufb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                yt9 yt9Var = (yt9) obj;
                if (tL_error != null && eg4.r(tL_error.text) && storyItem != null) {
                    eg4.n(ufbVar.a).u(new Object[]{tL_messages_getAttachedStickers2, yt9Var}, storyItem);
                    return;
                } else {
                    yt9Var.run(tLObject, tL_error);
                    return;
                }
        }
    }

    public ev0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public ev0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public ev0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}
