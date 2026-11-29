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
public final class av0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public av0(rj6 rj6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = rj6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nh7 messagesStorage;
        byte b = this.a;
        TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                hm.c3(new pc7((qw0) obj4, tLObject, (ow0) obj3, (String) obj2, (String) obj, (byte) 6));
                return;
            case 1:
                qw0 qw0Var = (qw0) obj4;
                qw0Var.getClass();
                hm.c3(new cb7((kp7) qw0Var, (Object) tLObject, (Object) ((TLRPC.TL_messages_requestUrlAuth) obj3), (String) obj2, (TLObject) tL_error, (Object) ((String) obj), (byte) 3));
                return;
            case 2:
                rg1 rg1Var = (rg1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                ie ieVar = (ie) obj;
                wg1 wg1Var = rg1Var.a.n;
                if (tL_error == null) {
                    tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) tLObject;
                    for (int i = 0; i < tL_messages_exportedChatInvite.users.size(); i++) {
                        TLRPC.User user = tL_messages_exportedChatInvite.users.get(i);
                        if (wg1Var.B0 == null) {
                            wg1Var.B0 = new HashMap();
                        }
                        wg1Var.B0.put(Long.valueOf(user.id), user);
                    }
                }
                hm.c3(new pc7(rg1Var, tL_chatInviteExported, tL_messages_exportedChatInvite, zArr, ieVar, (byte) 14));
                return;
            case 3:
                hm.c3(new bp1((rb2) obj4, (ie[]) obj3, (TLRPC.Chat) obj2, (re5) obj, (byte) 8));
                return;
            case 4:
                hm.c3(new pc7((Object) ((we2) obj4), tL_error, (Object) ((TLRPC.TL_inputCheckPasswordSRP) obj3), (Object) ((TwoStepVerificationActivity) obj2), (Object) ((TLRPC.TL_channels_editCreator) obj), (byte) 23));
                return;
            case 5:
                hm.c3(new pc7((t94) obj4, tLObject, (TLRPC.TL_getFactCheck) obj3, (ArrayList) obj2, (HashMap) obj, (byte) 28));
                return;
            case 6:
                hm.c3(new cb7((rz4) obj4, (ie) obj3, tLObject, (o97) obj2, (rfc) obj, tL_error, (byte) 9));
                return;
            case 7:
                hf6 hf6Var = (hf6) obj4;
                gf6 gf6Var = (gf6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        hf6Var.b.remove(gf6Var);
                        hf6Var.a.l(gf6Var.a);
                        hf6Var.l(gf6Var, 1);
                        hf6Var.G.delete(iArr[0]);
                        hm.c3(new cf6(hf6Var, gf6Var, (byte) 1));
                        return;
                    }
                    return;
                }
                if ((tL_messages_editMessage.flags & 8) != 0) {
                    gf6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                boolean z = false;
                for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                    TLRPC.Update update = updates.updates.get(i2);
                    if (update instanceof TL_update.TL_updateEditMessage) {
                        gf6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                    } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                        gf6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                    }
                    z = true;
                }
                if (z) {
                    hf6Var.l(gf6Var, 0);
                }
                hf6Var.getMessagesController().Z3(updates, false);
                return;
            case 8:
                rj6 rj6Var = (rj6) obj4;
                rj6Var.getClass();
                hm.c3(new my4((Object) rj6Var, tL_error, (Object) ((String) obj2), (Object) ((String) obj), (Object) ((String) obj3), (byte) 15));
                return;
            case 9:
                hm.c3(new cb7((i37) obj4, (String) obj2, tL_error, tLObject, (ye7) obj3, (nh7) obj));
                return;
            case 10:
                ye7 ye7Var = (ye7) obj4;
                vqb vqbVar = (vqb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = lyc.e(vqbVar.b);
                if (wallPaper != null) {
                    try {
                        ad4 fileLoader = ye7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        hm.E(e, ad4.J(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                hm.c3(new cb7(ye7Var, wallPaper, tL_wallPaperSettings, vqbVar, e, str, (byte) 0));
                return;
            case 11:
                ye7 ye7Var2 = (ye7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        ye7Var2.i0(chat, user2, chat2, i3);
                    }
                    ye7Var2.W3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    return;
                }
                return;
            case 12:
                hm.c3(new cb7((j38) obj4, tL_error, (String) obj2, (r28) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                return;
            case 13:
                hm.c3(new hr7((u28) obj4, tL_error, (c97) obj3, (do4) obj2, (TL_account.verifyEmail) obj, (byte) 1));
                return;
            case 14:
                hm.c3(new hr7((x88) obj4, (wbb) obj3, tL_error, (TL_stories.StoryItem) obj2, (ucb) obj, (byte) 4));
                return;
            case 15:
                hm.c3(new hr7((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (TLRPC.GlobalPrivacySettings) obj2, (TL_account.setGlobalPrivacySettings) obj, (byte) 8));
                return;
            case 16:
                hm.c3(new cb7((he9) obj4, tLObject, (CharSequence) obj3, tL_error, (byte[]) obj, (String) obj2, (byte) 21));
                return;
            case 17:
                p0a p0aVar = (p0a) obj4;
                Activity activity = (Activity) obj3;
                ie ieVar2 = (ie) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    TLRPC.messages_DhConfig messages_dhconfig = (TLRPC.messages_DhConfig) tLObject;
                    if (tLObject instanceof TLRPC.TL_messages_dhConfig) {
                        byte[] bArr = messages_dhconfig.p;
                        int i4 = messages_dhconfig.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            hm.c3(new kd7(activity, ieVar2, (byte) 1));
                            return;
                        }
                        nh7 messagesStorage2 = p0aVar.getMessagesStorage();
                        byte[] bArr2 = messages_dhconfig.p;
                        messagesStorage2.I();
                        messagesStorage2.y = bArr2;
                        nh7 messagesStorage3 = p0aVar.getMessagesStorage();
                        int i5 = messages_dhconfig.g;
                        messagesStorage3.I();
                        messagesStorage3.E = i5;
                        nh7 messagesStorage4 = p0aVar.getMessagesStorage();
                        int i6 = messages_dhconfig.version;
                        messagesStorage4.I();
                        messagesStorage4.x = i6;
                        nh7 messagesStorage5 = p0aVar.getMessagesStorage();
                        nh7 messagesStorage6 = p0aVar.getMessagesStorage();
                        messagesStorage6.I();
                        int i7 = messagesStorage6.x;
                        nh7 messagesStorage7 = p0aVar.getMessagesStorage();
                        messagesStorage7.I();
                        int i8 = messagesStorage7.E;
                        nh7 messagesStorage8 = p0aVar.getMessagesStorage();
                        messagesStorage8.I();
                        messagesStorage5.a.c(new ar1(messagesStorage5, i7, i8, messagesStorage8.y, (byte) 10));
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    p0aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(messagesStorage.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    nh7 messagesStorage9 = p0aVar.getMessagesStorage();
                    messagesStorage9.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage9.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = p0aVar.getMessagesController().r1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    p0aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new io0(p0aVar, activity, ieVar2, bArr3, user3, (byte) 13), 2);
                    return;
                }
                p0aVar.f.clear();
                hm.c3(new m0a(p0aVar, activity, ieVar2, (byte) 0));
                return;
            case 18:
                jaa jaaVar = (jaa) obj4;
                s67 s67Var = (s67) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                zj6 zj6Var = jaaVar.x;
                if (tL_error == null) {
                    zj6Var.k(s67Var.D1(), 0L);
                    jaaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    zj6Var.k(s67Var.D1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                hm.c3(new cu9(jaaVar, str2, runnable, (byte) 7));
                return;
            case 19:
                hm.c3(new zua((sxa) obj4, tLObject, (uy4[]) obj3, (Long) obj2, (cu9) obj, tL_error, (byte) 1));
                return;
            case 20:
                sxa sxaVar = (sxa) obj4;
                sxaVar.getClass();
                hm.c3(new zua(sxaVar, tLObject, (CharSequence) obj3, (TL_stars.TL_starGiftUnique) obj2, (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj, tL_error, (byte) 0));
                return;
            case 21:
                hm.c3(new pza((e0b) obj4, (ie) obj3, tLObject, (TL_stars.InputSavedStarGift) obj2, (rfc) obj, (byte) 1));
                return;
            case 22:
                hm.c3(new zua((e0b) obj4, tLObject, (s67) obj3, (TLRPC.TL_inputInvoiceMessage) obj2, (zo1) obj, tL_error, (byte) 5));
                return;
            case 23:
                uza uzaVar = (uza) obj4;
                uzaVar.getClass();
                hm.c3(new zua(uzaVar, tLObject, (TL_stars.TL_starGiftCollection) obj3, (vza) obj2, (rfc) obj, tL_error, (byte) 6));
                return;
            case 24:
                od8 od8Var = (od8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                dva dvaVar = (dva) obj;
                if (tL_error != null && ae4.r(tL_error.text) && obj3 != null) {
                    ae4.n(od8Var.a).u(new Object[]{tL_messages_getAttachedStickers, dvaVar}, obj3);
                    return;
                } else {
                    dvaVar.run(tLObject, tL_error);
                    return;
                }
            case 25:
                hm.c3(new pza((v7b) obj4, (TLRPC.TL_messages_getStickers) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 3));
                return;
            default:
                zab zabVar = (zab) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                qs9 qs9Var = (qs9) obj;
                if (tL_error != null && ae4.r(tL_error.text) && storyItem != null) {
                    ae4.n(zabVar.a).u(new Object[]{tL_messages_getAttachedStickers2, qs9Var}, storyItem);
                    return;
                } else {
                    qs9Var.run(tLObject, tL_error);
                    return;
                }
        }
    }

    public av0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public av0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public av0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}
