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

    public jv0(nn6 nn6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = nn6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        zk7 messagesStorage;
        byte b = this.a;
        TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                am.f3(new vf7((zw0) obj4, tLObject, (ww0) obj3, (String) obj2, (String) obj, (byte) 6));
                return;
            case 1:
                zw0 zw0Var = (zw0) obj4;
                zw0Var.getClass();
                am.f3(new ze7((Object) zw0Var, (Object) tLObject, (Object) ((TLRPC.TL_messages_requestUrlAuth) obj3), (String) obj2, (TLObject) tL_error, (Object) ((String) obj), (byte) 3));
                return;
            case 2:
                ah1 ah1Var = (ah1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                ce ceVar = (ce) obj;
                fh1 fh1Var = ah1Var.a.n;
                if (tL_error == null) {
                    tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) tLObject;
                    for (int i = 0; i < tL_messages_exportedChatInvite.users.size(); i++) {
                        TLRPC.User user = tL_messages_exportedChatInvite.users.get(i);
                        if (fh1Var.B0 == null) {
                            fh1Var.B0 = new HashMap();
                        }
                        fh1Var.B0.put(Long.valueOf(user.id), user);
                    }
                }
                am.f3(new vf7(ah1Var, tL_chatInviteExported, tL_messages_exportedChatInvite, zArr, ceVar, (byte) 14));
                return;
            case 3:
                am.f3(new lp1((kc2) obj4, (ce[]) obj3, (TLRPC.Chat) obj2, (ji5) obj, (byte) 8));
                return;
            case 4:
                am.f3(new vf7((of2) obj4, tL_error, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj2, (TLRPC.TL_channels_editCreator) obj, (byte) 23));
                return;
            case 5:
                am.f3(new vf7((xa4) obj4, tLObject, (TLRPC.TL_getFactCheck) obj3, (ArrayList) obj2, (HashMap) obj, (byte) 28));
                return;
            case 6:
                am.f3(new ze7((a35) obj4, (ce) obj3, tLObject, (ad7) obj2, (xkc) obj, tL_error, (byte) 10));
                return;
            case 7:
                dj6 dj6Var = (dj6) obj4;
                cj6 cj6Var = (cj6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        dj6Var.b.remove(cj6Var);
                        dj6Var.a.l(cj6Var.a);
                        dj6Var.l(cj6Var, 1);
                        dj6Var.G.delete(iArr[0]);
                        am.f3(new yi6(dj6Var, cj6Var, (byte) 1));
                        return;
                    }
                    return;
                }
                if ((tL_messages_editMessage.flags & 8) != 0) {
                    cj6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                boolean z = false;
                for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                    TLRPC.Update update = updates.updates.get(i2);
                    if (update instanceof TL_update.TL_updateEditMessage) {
                        cj6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                    } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                        cj6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                    }
                    z = true;
                }
                if (z) {
                    dj6Var.l(cj6Var, 0);
                }
                dj6Var.getMessagesController().Z3(updates, false);
                return;
            case 8:
                nn6 nn6Var = (nn6) obj4;
                nn6Var.getClass();
                am.f3(new v15((byte) 15, nn6Var, (String) obj2, (String) obj, (String) obj3, tL_error));
                return;
            case 9:
                am.f3(new ze7((r67) obj4, (String) obj2, tL_error, tLObject, (li7) obj3, (zk7) obj));
                return;
            case 10:
                li7 li7Var = (li7) obj4;
                dwb dwbVar = (dwb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = a4d.e(dwbVar.b);
                if (wallPaper != null) {
                    try {
                        gf4 fileLoader = li7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        am.E(e, gf4.L(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                am.f3(new ze7(li7Var, wallPaper, tL_wallPaperSettings, dwbVar, e, str, (byte) 0));
                return;
            case 11:
                li7 li7Var2 = (li7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        li7Var2.i0(chat, user2, chat2, i3);
                    }
                    li7Var2.W3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    return;
                }
                return;
            case 12:
                am.f3(new ze7((tt7) obj4, (pt7) obj3, tLObject, tL_error, (ArrayList) obj, (String) obj2, (byte) 24));
                return;
            case 13:
                am.f3(new ze7((m88) obj4, tL_error, (String) obj2, (t78) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                return;
            case 14:
                am.f3(new w78((x78) obj4, tL_error, (w48) obj3, (it4) obj2, (TL_account.verifyEmail) obj, (byte) 0));
                return;
            case 15:
                am.f3(new w78((byte) 3, (zd8) obj4, (sdb) obj3, (TL_stories.StoryItem) obj2, (cib) obj, tL_error));
                return;
            case 16:
                am.f3(new w78((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (TLRPC.GlobalPrivacySettings) obj2, (TL_account.setGlobalPrivacySettings) obj, (byte) 7));
                return;
            case 17:
                am.f3(new ze7((kj9) obj4, tLObject, (CharSequence) obj3, tL_error, (byte[]) obj, (String) obj2, (byte) 26));
                return;
            case 18:
                am.f3(new w78(tLObject, (HashMap) obj4, (boolean[]) obj3, (g05) obj2, (p98) obj, (byte) 17));
                return;
            case 19:
                l5a l5aVar = (l5a) obj4;
                Activity activity = (Activity) obj3;
                ce ceVar2 = (ce) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    TLRPC.messages_DhConfig messages_dhconfig = (TLRPC.messages_DhConfig) tLObject;
                    if (tLObject instanceof TLRPC.TL_messages_dhConfig) {
                        byte[] bArr = messages_dhconfig.p;
                        int i4 = messages_dhconfig.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            am.f3(new vg7(activity, ceVar2, (byte) 1));
                            return;
                        }
                        zk7 messagesStorage2 = l5aVar.getMessagesStorage();
                        byte[] bArr2 = messages_dhconfig.p;
                        messagesStorage2.I();
                        messagesStorage2.y = bArr2;
                        zk7 messagesStorage3 = l5aVar.getMessagesStorage();
                        int i5 = messages_dhconfig.g;
                        messagesStorage3.I();
                        messagesStorage3.E = i5;
                        zk7 messagesStorage4 = l5aVar.getMessagesStorage();
                        int i6 = messages_dhconfig.version;
                        messagesStorage4.I();
                        messagesStorage4.x = i6;
                        zk7 messagesStorage5 = l5aVar.getMessagesStorage();
                        zk7 messagesStorage6 = l5aVar.getMessagesStorage();
                        messagesStorage6.I();
                        int i7 = messagesStorage6.x;
                        zk7 messagesStorage7 = l5aVar.getMessagesStorage();
                        messagesStorage7.I();
                        int i8 = messagesStorage7.E;
                        zk7 messagesStorage8 = l5aVar.getMessagesStorage();
                        messagesStorage8.I();
                        messagesStorage5.a.b(new kr1(messagesStorage5, i7, i8, messagesStorage8.y, (byte) 10));
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    l5aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(messagesStorage.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    zk7 messagesStorage9 = l5aVar.getMessagesStorage();
                    messagesStorage9.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage9.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = l5aVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    l5aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new ro0(l5aVar, activity, ceVar2, bArr3, user3, (byte) 14), 2);
                    return;
                }
                l5aVar.f.clear();
                am.f3(new h5a(l5aVar, activity, ceVar2, (byte) 0));
                return;
            case 20:
                ifa ifaVar = (ifa) obj4;
                ca7 ca7Var = (ca7) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                vn6 vn6Var = ifaVar.x;
                if (tL_error == null) {
                    vn6Var.k(ca7Var.E1(), 0L);
                    ifaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    vn6Var.k(ca7Var.E1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                am.f3(new ep9((Object) ifaVar, str2, (Object) runnable, (byte) 15));
                return;
            case 21:
                am.f3(new i5a((Object) ((d3b) obj4), tLObject, (Object) ((d25[]) obj3), (Object) ((Long) obj2), (Object) ((ep9) obj), (Object) tL_error, (byte) 6));
                return;
            case 22:
                d3b d3bVar = (d3b) obj4;
                d3bVar.getClass();
                am.f3(new i5a((Object) d3bVar, tLObject, (Object) ((CharSequence) obj3), (Object) ((TL_stars.TL_starGiftUnique) obj2), (Object) ((TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj), (Object) tL_error, (byte) 5));
                return;
            case 23:
                am.f3(new y4b((Object) ((o5b) obj4), (Object) ((ce) obj3), tLObject, (Object) ((TL_stars.InputSavedStarGift) obj2), (Object) ((xkc) obj), (byte) 2));
                return;
            case 24:
                am.f3(new i5a((Object) ((o5b) obj4), tLObject, (Object) ((ca7) obj3), (Object) ((TLRPC.TL_inputInvoiceMessage) obj2), (Object) ((jp1) obj), (Object) tL_error, (byte) 10));
                return;
            case 25:
                e5b e5bVar = (e5b) obj4;
                e5bVar.getClass();
                am.f3(new i5a((Object) e5bVar, tLObject, (Object) ((TL_stars.TL_starGiftCollection) obj3), (Object) ((f5b) obj2), (Object) ((xkc) obj), (Object) tL_error, (byte) 11));
                return;
            case 26:
                ri8 ri8Var = (ri8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                g1b g1bVar = (g1b) obj;
                if (tL_error != null && hg4.r(tL_error.text) && obj3 != null) {
                    hg4.n(ri8Var.a).u(new Object[]{tL_messages_getAttachedStickers, g1bVar}, obj3);
                    return;
                } else {
                    g1bVar.run(tLObject, tL_error);
                    return;
                }
            case 27:
                am.f3(new y4b((Object) ((gdb) obj4), (Object) ((TLRPC.TL_messages_getStickers) obj3), tLObject, (Object) ((ArrayList) obj2), (Object) ((LongSparseArray) obj), (byte) 4));
                return;
            default:
                kgb kgbVar = (kgb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                lu9 lu9Var = (lu9) obj;
                if (tL_error != null && hg4.r(tL_error.text) && storyItem != null) {
                    hg4.n(kgbVar.a).u(new Object[]{tL_messages_getAttachedStickers2, lu9Var}, storyItem);
                    return;
                } else {
                    lu9Var.run(tLObject, tL_error);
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
