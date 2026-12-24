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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_sendVerifyPhoneCode;
import org.telegram.tlgen.TLMethod_account_setGlobalPrivacySettings;
import org.telegram.tlgen.TLMethod_account_verifyEmail;
import org.telegram.tlgen.TLMethod_channels_editCreator_layer222;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_getAttachedStickers;
import org.telegram.tlgen.TLMethod_messages_getFactCheck;
import org.telegram.tlgen.TLMethod_messages_getStickers;
import org.telegram.tlgen.TLMethod_messages_requestEncryption;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class fv0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public fv0(cp6 cp6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = cp6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        en7 messagesStorage;
        byte b = this.a;
        TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                bm.g3(new di7((vw0) obj4, tLObject, (sw0) obj3, (String) obj2, (String) obj, (byte) 6));
                return;
            case 1:
                vw0 vw0Var = (vw0) obj4;
                vw0Var.getClass();
                bm.g3(new gg7((Object) vw0Var, (Object) tLObject, (Object) ((TLMethod_messages_requestUrlAuth) obj3), (String) obj2, (TLObject) tL_error, (Object) ((String) obj), (byte) 3));
                return;
            case 2:
                ah1 ah1Var = (ah1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                de deVar = (de) obj;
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
                bm.g3(new di7(ah1Var, tL_chatInviteExported, tL_messages_exportedChatInvite, zArr, deVar, (byte) 14));
                return;
            case 3:
                bm.g3(new hp1((oc2) obj4, (de[]) obj3, (TLRPC.Chat) obj2, (uj5) obj, (byte) 8));
                return;
            case 4:
                bm.g3(new di7((byte) 23, (xf2) obj4, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj2, (TLMethod_channels_editCreator_layer222) obj, tL_error));
                return;
            case 5:
                bm.g3(new di7((lb4) obj4, tLObject, (TLMethod_messages_getFactCheck) obj3, (ArrayList) obj2, (HashMap) obj, (byte) 29));
                return;
            case 6:
                bm.g3(new gg7((a45) obj4, (de) obj3, tLObject, (ef7) obj2, (cqc) obj, tL_error, (byte) 11));
                return;
            case 7:
                qk6 qk6Var = (qk6) obj4;
                pk6 pk6Var = (pk6) obj3;
                int[] iArr = (int[]) obj2;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        qk6Var.b.remove(pk6Var);
                        qk6Var.a.l(pk6Var.a);
                        qk6Var.l(pk6Var, 1);
                        qk6Var.G.delete(iArr[0]);
                        bm.g3(new lk6(qk6Var, pk6Var, (byte) 1));
                        return;
                    }
                    return;
                }
                if ((tLMethod_messages_editMessage.flags & 8) != 0) {
                    pk6Var.g = tLMethod_messages_editMessage.media.proximity_notification_radius;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                boolean z = false;
                for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                    TLRPC.Update update = updates.updates.get(i2);
                    if (update instanceof TL_update.TL_updateEditMessage) {
                        pk6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                    } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                        pk6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                    }
                    z = true;
                }
                if (z) {
                    qk6Var.l(pk6Var, 0);
                }
                qk6Var.getMessagesController().b4(updates, false);
                return;
            case 8:
                cp6 cp6Var = (cp6) obj4;
                cp6Var.getClass();
                bm.g3(new n25((byte) 16, cp6Var, (String) obj2, (String) obj, (String) obj3, tL_error));
                return;
            case 9:
                bm.g3(new gg7((u87) obj4, (String) obj2, tL_error, tLObject, (pk7) obj3, (en7) obj));
                return;
            case 10:
                pk7 pk7Var = (pk7) obj4;
                j0c j0cVar = (j0c) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = o9d.e(j0cVar.b);
                if (wallPaper != null) {
                    try {
                        uf4 fileLoader = pk7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        bm.E(e, uf4.M(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                bm.g3(new gg7(pk7Var, wallPaper, tL_wallPaperSettings, j0cVar, e, str, (byte) 0));
                return;
            case 11:
                pk7 pk7Var2 = (pk7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        pk7Var2.i0(chat, user2, chat2, i3);
                    }
                    pk7Var2.Y3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    return;
                }
                return;
            case 12:
                bm.g3(new gg7((yv7) obj4, (uv7) obj3, tLObject, tL_error, (ArrayList) obj, (String) obj2, (byte) 25));
                return;
            case 13:
                bm.g3(new gg7((jb8) obj4, tL_error, (String) obj2, (qa8) obj3, tLObject, (TLMethod_account_sendVerifyPhoneCode) obj));
                return;
            case 14:
                bm.g3(new ht7((Object) ((ua8) obj4), tL_error, (Object) ((a58) obj3), (Object) ((xq4) obj2), (TLObject) ((TLMethod_account_verifyEmail) obj), (byte) 2));
                return;
            case 15:
                bm.g3(new ht7((byte) 5, (vg8) obj4, (ijb) obj3, (TL_stories.StoryItem) obj2, (zlb) obj, tL_error));
                return;
            case 16:
                bm.g3(new ht7((Object) ((PrivacyControlActivity) obj4), tL_error, (Object) ((boolean[]) obj3), (Object) ((TLRPC.GlobalPrivacySettings) obj2), (TLObject) ((TLMethod_account_setGlobalPrivacySettings) obj), (byte) 9));
                return;
            case 17:
                bm.g3(new gg7((mm9) obj4, tLObject, (CharSequence) obj3, tL_error, (byte[]) obj, (String) obj2, (byte) 27));
                return;
            case 18:
                bm.g3(new ht7(tLObject, (HashMap) obj4, (boolean[]) obj3, (i15) obj2, (za9) obj, (byte) 19));
                return;
            case 19:
                q8a q8aVar = (q8a) obj4;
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
                            bm.g3(new bj7(activity, deVar2, (byte) 1));
                            return;
                        }
                        en7 messagesStorage2 = q8aVar.getMessagesStorage();
                        byte[] bArr2 = messages_dhconfig.p;
                        messagesStorage2.I();
                        messagesStorage2.y = bArr2;
                        en7 messagesStorage3 = q8aVar.getMessagesStorage();
                        int i5 = messages_dhconfig.g;
                        messagesStorage3.I();
                        messagesStorage3.E = i5;
                        en7 messagesStorage4 = q8aVar.getMessagesStorage();
                        int i6 = messages_dhconfig.version;
                        messagesStorage4.I();
                        messagesStorage4.x = i6;
                        en7 messagesStorage5 = q8aVar.getMessagesStorage();
                        en7 messagesStorage6 = q8aVar.getMessagesStorage();
                        messagesStorage6.I();
                        int i7 = messagesStorage6.x;
                        en7 messagesStorage7 = q8aVar.getMessagesStorage();
                        messagesStorage7.I();
                        int i8 = messagesStorage7.E;
                        en7 messagesStorage8 = q8aVar.getMessagesStorage();
                        messagesStorage8.I();
                        messagesStorage5.a.b(new cr1(messagesStorage5, i7, i8, messagesStorage8.y, (byte) 10));
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    q8aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(messagesStorage.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    en7 messagesStorage9 = q8aVar.getMessagesStorage();
                    messagesStorage9.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage9.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLMethod_messages_requestEncryption tLMethod_messages_requestEncryption = new TLMethod_messages_requestEncryption();
                    tLMethod_messages_requestEncryption.g_a = byteArray;
                    tLMethod_messages_requestEncryption.user_id = q8aVar.getMessagesController().s1(user3);
                    tLMethod_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    q8aVar.getConnectionsManager().sendRequest(tLMethod_messages_requestEncryption, new po0(q8aVar, activity, deVar2, bArr3, user3, (byte) 13), 2);
                    return;
                }
                q8aVar.f.clear();
                bm.g3(new n8a(q8aVar, activity, deVar2, (byte) 0));
                return;
            case 20:
                pia piaVar = (pia) obj4;
                fc7 fc7Var = (fc7) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                kp6 kp6Var = piaVar.x;
                if (tL_error == null) {
                    kp6Var.k(fc7Var.H1(), 0L);
                    piaVar.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    kp6Var.k(fc7Var.H1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                bm.g3(new za9(piaVar, str2, runnable, (byte) 23));
                return;
            case 21:
                o6b o6bVar = (o6b) obj4;
                o6bVar.getClass();
                bm.g3(new f4a(o6bVar, tLObject, (CharSequence) obj3, (TL_stars.TL_starGiftUnique) obj2, (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj, tL_error, (byte) 6));
                return;
            case 22:
                bm.g3(new f4a((o6b) obj4, tLObject, (e35[]) obj3, (Long) obj2, (dra) obj, tL_error, (byte) 7));
                return;
            case 23:
                bm.g3(new y7b((a9b) obj4, (de) obj3, tLObject, (TL_stars.InputSavedStarGift) obj2, (cqc) obj, (byte) 4));
                return;
            case 24:
                bm.g3(new f4a((a9b) obj4, tLObject, (fc7) obj3, (TLRPC.TL_inputInvoiceMessage) obj2, (ep1) obj, tL_error, (byte) 11));
                return;
            case 25:
                q8b q8bVar = (q8b) obj4;
                q8bVar.getClass();
                bm.g3(new f4a(q8bVar, tLObject, (TL_stars.TL_starGiftCollection) obj3, (r8b) obj2, (cqc) obj, tL_error, (byte) 12));
                return;
            case 26:
                ol8 ol8Var = (ol8) obj4;
                TLMethod_messages_getAttachedStickers tLMethod_messages_getAttachedStickers = (TLMethod_messages_getAttachedStickers) obj2;
                nwa nwaVar = (nwa) obj;
                if (tL_error != null && vg4.r(tL_error.text) && obj3 != null) {
                    vg4.n(ol8Var.a).u(new Object[]{tLMethod_messages_getAttachedStickers, nwaVar}, obj3);
                    return;
                } else {
                    nwaVar.run(tLObject, tL_error);
                    return;
                }
            case 27:
                bm.g3(new y7b((tgb) obj4, (TLMethod_messages_getStickers) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 6));
                return;
            default:
                hkb hkbVar = (hkb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLMethod_messages_getAttachedStickers tLMethod_messages_getAttachedStickers2 = (TLMethod_messages_getAttachedStickers) obj2;
                mca mcaVar = (mca) obj;
                if (tL_error != null && vg4.r(tL_error.text) && storyItem != null) {
                    vg4.n(hkbVar.a).u(new Object[]{tLMethod_messages_getAttachedStickers2, mcaVar}, storyItem);
                    return;
                } else {
                    mcaVar.run(tLObject, tL_error);
                    return;
                }
        }
    }

    public fv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public fv0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public fv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}
