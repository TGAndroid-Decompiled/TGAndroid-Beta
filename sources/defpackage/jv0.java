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
        ml7 messagesStorage;
        byte b = this.a;
        TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                bm.f3(new ig7((zw0) obj4, tLObject, (xw0) obj3, (String) obj2, (String) obj, (byte) 6));
                return;
            case 1:
                zw0 zw0Var = (zw0) obj4;
                zw0Var.getClass();
                bm.f3(new lf7((Object) zw0Var, (Object) tLObject, (Object) ((TLRPC.TL_messages_requestUrlAuth) obj3), (String) obj2, (TLObject) tL_error, (Object) ((String) obj), (byte) 3));
                return;
            case 2:
                ch1 ch1Var = (ch1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                de deVar = (de) obj;
                hh1 hh1Var = ch1Var.a.n;
                if (tL_error == null) {
                    tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) tLObject;
                    for (int i = 0; i < tL_messages_exportedChatInvite.users.size(); i++) {
                        TLRPC.User user = tL_messages_exportedChatInvite.users.get(i);
                        if (hh1Var.B0 == null) {
                            hh1Var.B0 = new HashMap();
                        }
                        hh1Var.B0.put(Long.valueOf(user.id), user);
                    }
                }
                bm.f3(new ig7(ch1Var, tL_chatInviteExported, tL_messages_exportedChatInvite, zArr, deVar, (byte) 14));
                return;
            case 3:
                bm.f3(new np1((mc2) obj4, (de[]) obj3, (TLRPC.Chat) obj2, (ki5) obj, (byte) 8));
                return;
            case 4:
                bm.f3(new ig7((pf2) obj4, tL_error, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj2, (TLRPC.TL_channels_editCreator) obj, (byte) 23));
                return;
            case 5:
                bm.f3(new ig7((ya4) obj4, tLObject, (TLRPC.TL_getFactCheck) obj3, (ArrayList) obj2, (HashMap) obj, (byte) 28));
                return;
            case 6:
                bm.f3(new lf7((a35) obj4, (de) obj3, tLObject, (md7) obj2, (glc) obj, tL_error, (byte) 10));
                return;
            case 7:
                ej6 ej6Var = (ej6) obj4;
                dj6 dj6Var = (dj6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        ej6Var.b.remove(dj6Var);
                        ej6Var.a.l(dj6Var.a);
                        ej6Var.l(dj6Var, 1);
                        ej6Var.G.delete(iArr[0]);
                        bm.f3(new zi6(ej6Var, dj6Var, (byte) 1));
                        return;
                    }
                    return;
                }
                if ((tL_messages_editMessage.flags & 8) != 0) {
                    dj6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                boolean z = false;
                for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                    TLRPC.Update update = updates.updates.get(i2);
                    if (update instanceof TL_update.TL_updateEditMessage) {
                        dj6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                    } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                        dj6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                    }
                    z = true;
                }
                if (z) {
                    ej6Var.l(dj6Var, 0);
                }
                ej6Var.getMessagesController().Z3(updates, false);
                return;
            case 8:
                nn6 nn6Var = (nn6) obj4;
                nn6Var.getClass();
                bm.f3(new v15((byte) 15, nn6Var, (String) obj2, (String) obj, (String) obj3, tL_error));
                return;
            case 9:
                bm.f3(new lf7((d77) obj4, (String) obj2, tL_error, tLObject, (xi7) obj3, (ml7) obj));
                return;
            case 10:
                xi7 xi7Var = (xi7) obj4;
                hwb hwbVar = (hwb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = k4d.e(hwbVar.b);
                if (wallPaper != null) {
                    try {
                        hf4 fileLoader = xi7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        bm.E(e, hf4.L(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                bm.f3(new lf7(xi7Var, wallPaper, tL_wallPaperSettings, hwbVar, e, str, (byte) 0));
                return;
            case 11:
                xi7 xi7Var2 = (xi7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        xi7Var2.i0(chat, user2, chat2, i3);
                    }
                    xi7Var2.W3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    return;
                }
                return;
            case 12:
                bm.f3(new lf7((fu7) obj4, (bu7) obj3, tLObject, tL_error, (ArrayList) obj, (String) obj2, (byte) 24));
                return;
            case 13:
                bm.f3(new lf7((w88) obj4, tL_error, (String) obj2, (e88) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                return;
            case 14:
                bm.f3(new ww7((h88) obj4, tL_error, (o28) obj3, (kt4) obj2, (TL_account.verifyEmail) obj, (byte) 1));
                return;
            case 15:
                bm.f3(new ww7((ie8) obj4, (xdb) obj3, tL_error, (TL_stories.StoryItem) obj2, (iib) obj, (byte) 4));
                return;
            case 16:
                bm.f3(new ww7((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (TLRPC.GlobalPrivacySettings) obj2, (TL_account.setGlobalPrivacySettings) obj, (byte) 8));
                return;
            case 17:
                bm.f3(new lf7((tj9) obj4, tLObject, (CharSequence) obj3, tL_error, (byte[]) obj, (String) obj2, (byte) 26));
                return;
            case 18:
                bm.f3(new ww7(tLObject, (HashMap) obj4, (boolean[]) obj3, (g05) obj2, (wd8) obj, (byte) 19));
                return;
            case 19:
                jl9 jl9Var = (jl9) obj4;
                jl9Var.getClass();
                bm.f3(new ww7(jl9Var, tLObject, (TL_stars.StarGift) obj3, (int[]) obj2, (g05) obj, (byte) 18));
                return;
            case 20:
                t5a t5aVar = (t5a) obj4;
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
                            bm.f3(new ih7(activity, deVar2, (byte) 1));
                            return;
                        }
                        ml7 messagesStorage2 = t5aVar.getMessagesStorage();
                        byte[] bArr2 = messages_dhconfig.p;
                        messagesStorage2.I();
                        messagesStorage2.y = bArr2;
                        ml7 messagesStorage3 = t5aVar.getMessagesStorage();
                        int i5 = messages_dhconfig.g;
                        messagesStorage3.I();
                        messagesStorage3.E = i5;
                        ml7 messagesStorage4 = t5aVar.getMessagesStorage();
                        int i6 = messages_dhconfig.version;
                        messagesStorage4.I();
                        messagesStorage4.x = i6;
                        ml7 messagesStorage5 = t5aVar.getMessagesStorage();
                        ml7 messagesStorage6 = t5aVar.getMessagesStorage();
                        messagesStorage6.I();
                        int i7 = messagesStorage6.x;
                        ml7 messagesStorage7 = t5aVar.getMessagesStorage();
                        messagesStorage7.I();
                        int i8 = messagesStorage7.E;
                        ml7 messagesStorage8 = t5aVar.getMessagesStorage();
                        messagesStorage8.I();
                        messagesStorage5.a.b(new mr1(messagesStorage5, i7, i8, messagesStorage8.y, (byte) 10));
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    t5aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(messagesStorage.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    ml7 messagesStorage9 = t5aVar.getMessagesStorage();
                    messagesStorage9.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage9.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = t5aVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    t5aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new qo0(t5aVar, activity, deVar2, bArr3, user3, (byte) 14), 2);
                    return;
                }
                t5aVar.f.clear();
                bm.f3(new p5a(t5aVar, activity, deVar2, (byte) 0));
                return;
            case 21:
                qfa qfaVar = (qfa) obj4;
                pa7 pa7Var = (pa7) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                wn6 wn6Var = qfaVar.x;
                if (tL_error == null) {
                    wn6Var.k(pa7Var.E1(), 0L);
                    qfaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    wn6Var.k(pa7Var.E1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                bm.f3(new zt9(qfaVar, str2, runnable, (byte) 14));
                return;
            case 22:
                bm.f3(new q5a((Object) ((h3b) obj4), tLObject, (Object) ((d25[]) obj3), (Object) ((Long) obj2), (Object) ((zt9) obj), (Object) tL_error, (byte) 5));
                return;
            case 23:
                h3b h3bVar = (h3b) obj4;
                h3bVar.getClass();
                bm.f3(new q5a((Object) h3bVar, tLObject, (Object) ((CharSequence) obj3), (Object) ((TL_stars.TL_starGiftUnique) obj2), (Object) ((TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj), (Object) tL_error, (byte) 6));
                return;
            case 24:
                bm.f3(new q4b((s5b) obj4, (de) obj3, tLObject, (TL_stars.InputSavedStarGift) obj2, (glc) obj, (byte) 4));
                return;
            case 25:
                bm.f3(new q5a((Object) ((s5b) obj4), tLObject, (Object) ((pa7) obj3), (Object) ((TLRPC.TL_inputInvoiceMessage) obj2), (Object) ((wj1) obj), (Object) tL_error, (byte) 10));
                return;
            case 26:
                i5b i5bVar = (i5b) obj4;
                i5bVar.getClass();
                bm.f3(new q5a((Object) i5bVar, tLObject, (Object) ((TL_stars.TL_starGiftCollection) obj3), (Object) ((j5b) obj2), (Object) ((glc) obj), (Object) tL_error, (byte) 11));
                return;
            case 27:
                aj8 aj8Var = (aj8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                u0b u0bVar = (u0b) obj;
                if (tL_error != null && ig4.r(tL_error.text) && obj3 != null) {
                    ig4.n(aj8Var.a).u(new Object[]{tL_messages_getAttachedStickers, u0bVar}, obj3);
                    return;
                } else {
                    u0bVar.run(tLObject, tL_error);
                    return;
                }
            case 28:
                bm.f3(new q4b((ldb) obj4, (TLRPC.TL_messages_getStickers) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 6));
                return;
            default:
                pgb pgbVar = (pgb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                uu9 uu9Var = (uu9) obj;
                if (tL_error != null && ig4.r(tL_error.text) && storyItem != null) {
                    ig4.n(pgbVar.a).u(new Object[]{tL_messages_getAttachedStickers2, uu9Var}, storyItem);
                    return;
                } else {
                    uu9Var.run(tLObject, tL_error);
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
