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
public final class mu0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public mu0(yk6 yk6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = yk6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        vi7 messagesStorage;
        byte b = this.a;
        TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                gl.d3(new wd7((cw0) obj4, tLObject, (aw0) obj3, (String) obj2, (String) obj, (byte) 6));
                return;
            case 1:
                cw0 cw0Var = (cw0) obj4;
                cw0Var.getClass();
                gl.d3(new jc7((Object) cw0Var, (Object) tLObject, (Object) ((TLRPC.TL_messages_requestUrlAuth) obj3), (String) obj2, (TLObject) tL_error, (Object) ((String) obj), (byte) 3));
                return;
            case 2:
                fg1 fg1Var = (fg1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                hd hdVar = (hd) obj;
                kg1 kg1Var = fg1Var.a.n;
                if (tL_error == null) {
                    tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) tLObject;
                    for (int i = 0; i < tL_messages_exportedChatInvite.users.size(); i++) {
                        TLRPC.User user = tL_messages_exportedChatInvite.users.get(i);
                        if (kg1Var.B0 == null) {
                            kg1Var.B0 = new HashMap();
                        }
                        kg1Var.B0.put(Long.valueOf(user.id), user);
                    }
                }
                gl.d3(new wd7(fg1Var, tL_chatInviteExported, tL_messages_exportedChatInvite, zArr, hdVar, (byte) 14));
                return;
            case 3:
                gl.d3(new po1((pb2) obj4, (hd[]) obj3, (TLRPC.Chat) obj2, (yf5) obj, (byte) 8));
                return;
            case 4:
                gl.d3(new wd7((Object) ((te2) obj4), tL_error, (Object) ((TLRPC.TL_inputCheckPasswordSRP) obj3), (Object) ((TwoStepVerificationActivity) obj2), (Object) ((TLRPC.TL_channels_editCreator) obj), (byte) 23));
                return;
            case 5:
                gl.d3(new wd7((x94) obj4, tLObject, (TLRPC.TL_getFactCheck) obj3, (ArrayList) obj2, (HashMap) obj, (byte) 28));
                return;
            case 6:
                gl.d3(new jc7((n05) obj4, (hd) obj3, tLObject, (va7) obj2, (shc) obj, tL_error, (byte) 10));
                return;
            case 7:
                pg6 pg6Var = (pg6) obj4;
                og6 og6Var = (og6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        pg6Var.b.remove(og6Var);
                        pg6Var.a.l(og6Var.a);
                        pg6Var.l(og6Var, 1);
                        pg6Var.G.delete(iArr[0]);
                        gl.d3(new kg6(pg6Var, og6Var, (byte) 1));
                        return;
                    }
                    return;
                }
                if ((tL_messages_editMessage.flags & 8) != 0) {
                    og6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                boolean z = false;
                for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                    TLRPC.Update update = updates.updates.get(i2);
                    if (update instanceof TL_update.TL_updateEditMessage) {
                        og6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                    } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                        og6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                    }
                    z = true;
                }
                if (z) {
                    pg6Var.l(og6Var, 0);
                }
                pg6Var.getMessagesController().Y3(updates, false);
                return;
            case 8:
                yk6 yk6Var = (yk6) obj4;
                yk6Var.getClass();
                gl.d3(new iz4((Object) yk6Var, tL_error, (Object) ((String) obj2), (Object) ((String) obj), (Object) ((String) obj3), (byte) 15));
                return;
            case 9:
                gl.d3(new jc7((p47) obj4, (String) obj2, tL_error, tLObject, (fg7) obj3, (vi7) obj));
                return;
            case 10:
                fg7 fg7Var = (fg7) obj4;
                xsb xsbVar = (xsb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = w0d.e(xsbVar.b);
                if (wallPaper != null) {
                    try {
                        vd4 fileLoader = fg7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        gl.E(e, vd4.L(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                gl.d3(new jc7(fg7Var, wallPaper, tL_wallPaperSettings, xsbVar, e, str, (byte) 0));
                return;
            case 11:
                fg7 fg7Var2 = (fg7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        fg7Var2.i0(chat, user2, chat2, i3);
                    }
                    fg7Var2.V3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    return;
                }
                return;
            case 12:
                gl.d3(new jc7((j58) obj4, tL_error, (String) obj2, (r48) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                return;
            case 13:
                gl.d3(new it7((u48) obj4, tL_error, (gg7) obj3, (ap4) obj2, (TL_account.verifyEmail) obj, (byte) 1));
                return;
            case 14:
                gl.d3(new it7((xa8) obj4, (sdb) obj3, tL_error, (TL_stories.StoryItem) obj2, (web) obj, (byte) 4));
                return;
            case 15:
                gl.d3(new it7((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (TLRPC.GlobalPrivacySettings) obj2, (TL_account.setGlobalPrivacySettings) obj, (byte) 8));
                return;
            case 16:
                gl.d3(new jc7((ig9) obj4, tLObject, (CharSequence) obj3, tL_error, (byte[]) obj, (String) obj2, (byte) 25));
                return;
            case 17:
                q2a q2aVar = (q2a) obj4;
                Activity activity = (Activity) obj3;
                hd hdVar2 = (hd) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    TLRPC.messages_DhConfig messages_dhconfig = (TLRPC.messages_DhConfig) tLObject;
                    if (tLObject instanceof TLRPC.TL_messages_dhConfig) {
                        byte[] bArr = messages_dhconfig.p;
                        int i4 = messages_dhconfig.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            gl.d3(new re7(activity, hdVar2, (byte) 1));
                            return;
                        }
                        vi7 messagesStorage2 = q2aVar.getMessagesStorage();
                        byte[] bArr2 = messages_dhconfig.p;
                        messagesStorage2.I();
                        messagesStorage2.y = bArr2;
                        vi7 messagesStorage3 = q2aVar.getMessagesStorage();
                        int i5 = messages_dhconfig.g;
                        messagesStorage3.I();
                        messagesStorage3.E = i5;
                        vi7 messagesStorage4 = q2aVar.getMessagesStorage();
                        int i6 = messages_dhconfig.version;
                        messagesStorage4.I();
                        messagesStorage4.x = i6;
                        vi7 messagesStorage5 = q2aVar.getMessagesStorage();
                        vi7 messagesStorage6 = q2aVar.getMessagesStorage();
                        messagesStorage6.I();
                        int i7 = messagesStorage6.x;
                        vi7 messagesStorage7 = q2aVar.getMessagesStorage();
                        messagesStorage7.I();
                        int i8 = messagesStorage7.E;
                        vi7 messagesStorage8 = q2aVar.getMessagesStorage();
                        messagesStorage8.I();
                        messagesStorage5.a.c(new oq1(messagesStorage5, i7, i8, messagesStorage8.y, (byte) 10));
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    q2aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(messagesStorage.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    vi7 messagesStorage9 = q2aVar.getMessagesStorage();
                    messagesStorage9.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage9.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = q2aVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    q2aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new tn0(q2aVar, activity, hdVar2, bArr3, user3, (byte) 14), 2);
                    return;
                }
                q2aVar.f.clear();
                gl.d3(new n2a(q2aVar, activity, hdVar2, (byte) 0));
                return;
            case 18:
                nca ncaVar = (nca) obj4;
                a87 a87Var = (a87) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                gl6 gl6Var = ncaVar.x;
                if (tL_error == null) {
                    gl6Var.k(a87Var.D1(), 0L);
                    ncaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    gl6Var.k(a87Var.D1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                gl.d3(new os9(ncaVar, str2, runnable, (byte) 12));
                return;
            case 19:
                gl.d3(new m6a((Object) ((wza) obj4), tLObject, (Object) ((qz4[]) obj3), (Object) ((Long) obj2), (Object) ((os9) obj), tL_error, (byte) 5));
                return;
            case 20:
                wza wzaVar = (wza) obj4;
                wzaVar.getClass();
                gl.d3(new m6a((Object) wzaVar, tLObject, (Object) ((CharSequence) obj3), (Object) ((TL_stars.TL_starGiftUnique) obj2), (Object) ((TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj), tL_error, (byte) 4));
                return;
            case 21:
                gl.d3(new s1b((i2b) obj4, (hd) obj3, tLObject, (TL_stars.InputSavedStarGift) obj2, (shc) obj, (byte) 1));
                return;
            case 22:
                gl.d3(new m6a((Object) ((i2b) obj4), tLObject, (Object) ((a87) obj3), (Object) ((TLRPC.TL_inputInvoiceMessage) obj2), (Object) ((no1) obj), tL_error, (byte) 9));
                return;
            case 23:
                x1b x1bVar = (x1b) obj4;
                x1bVar.getClass();
                gl.d3(new m6a((Object) x1bVar, tLObject, (Object) ((TL_stars.TL_starGiftCollection) obj3), (Object) ((z1b) obj2), (Object) ((shc) obj), tL_error, (byte) 10));
                return;
            case 24:
                qf8 qf8Var = (qf8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                fxa fxaVar = (fxa) obj;
                if (tL_error != null && ve4.r(tL_error.text) && obj3 != null) {
                    ve4.n(qf8Var.a).u(new Object[]{tL_messages_getAttachedStickers, fxaVar}, obj3);
                    return;
                } else {
                    fxaVar.run(tLObject, tL_error);
                    return;
                }
            case 25:
                gl.d3(new s1b((z9b) obj4, (TLRPC.TL_messages_getStickers) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 3));
                return;
            default:
                cdb cdbVar = (cdb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                ru9 ru9Var = (ru9) obj;
                if (tL_error != null && ve4.r(tL_error.text) && storyItem != null) {
                    ve4.n(cdbVar.a).u(new Object[]{tL_messages_getAttachedStickers2, ru9Var}, storyItem);
                    return;
                } else {
                    ru9Var.run(tLObject, tL_error);
                    return;
                }
        }
    }

    public mu0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public mu0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public mu0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}
