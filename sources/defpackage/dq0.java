package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.billingclient.api.Purchase;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class dq0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public dq0(tfa tfaVar, TLRPC.DecryptedMessage decryptedMessage, TLRPC.EncryptedChat encryptedChat, TLRPC.Message message, vh7 vh7Var, String str) {
        this.a = (byte) 14;
        this.e = tfaVar;
        this.b = decryptedMessage;
        this.c = encryptedChat;
        this.d = message;
        this.f = vh7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String l;
        TLRPC.Document document;
        TLRPC.Photo photo;
        TLRPC.EncryptedChat encryptedChat;
        byte[] bArr;
        byte b = this.a;
        String str = "";
        int i = 0;
        Object obj = this.f;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                an.h3(new bo7(tL_error, (qhe) ((oq0) obj5), tLObject, (kq7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (qhe) ((oq0) obj), (byte) 2));
                return;
            case 1:
                an.h3(new bo7(tL_error, (qhe) obj5, tLObject, (kq7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (qhe) obj, (byte) 3));
                return;
            case 2:
                an.h3(new ul7(tLObject, (String[]) obj5, (FrameLayout) obj4, (pj6) obj3, (d01) obj2, (krd) obj, (byte) 5));
                return;
            case 3:
                an.h3(new ul7((Object) ((rx1) obj5), (Object) ((ws1) obj4), (Object) ((wf2) obj3), (String) obj2, tLObject, (Object) ((CharacterStyle) obj), (byte) 7));
                return;
            case 4:
                an.h3(new bo7((rx1) obj5, tL_error, (TLObject) obj4, tLObject, (kp1) obj3, (String) obj2, (ws1) obj));
                return;
            case 5:
                an.h3(new bo7((bx1) obj5, (df) obj4, tLObject, (HashSet) obj3, (TLRPC.TL_inputGroupCallInviteMessage) obj2, (vh7) obj, tL_error));
                return;
            case 6:
                String str2 = LaunchActivity.I1;
                an.h3(new bo7((LaunchActivity) obj5, (df) obj4, tL_error, (String) obj3, (Bundle) obj2, tLObject, (cuc) obj));
                return;
            case 7:
                hu6 hu6Var = (hu6) obj5;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj4;
                Purchase purchase = (Purchase) obj3;
                tcd tcdVar = (tcd) obj2;
                oi5 oi5Var = (oi5) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList A0 = kq7.A0(updates, wec.class);
                    int size = A0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = A0.get(i2);
                        i2++;
                        an.h3(new rt6(hu6Var, tL_inputStorePaymentAuthCode, (wec) obj6, (byte) 5));
                    }
                    hu6Var.w.getMessagesController().f4(updates, false);
                    vk0.h().d(purchase, tcdVar.purpose, null);
                    an.h3(new du6(hu6Var, (byte) 4));
                    return;
                } else if (tL_error != null) {
                    an.h3(new m46(oi5Var, (byte) 22));
                    return;
                } else {
                    return;
                }
            case 8:
                an.h3(new ul7(tL_error, (Context) obj5, (krd) obj4, (z71) obj3, (n91) obj2, (Runnable) obj, (byte) 22));
                return;
            case 9:
                final kq7 kq7Var = (kq7) obj4;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) obj5;
                final nrd nrdVar = (nrd) obj3;
                TLRPC.TL_inputThemeSettings tL_inputThemeSettings = (TLRPC.TL_inputThemeSettings) obj2;
                final mrd mrdVar = (mrd) obj;
                if (tL_theme != null) {
                    l = tL_theme.title;
                } else {
                    l = nrdVar.l();
                }
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf > 0) {
                    l = l.substring(0, lastIndexOf);
                }
                if (tLObject != null) {
                    TLRPC.Document document2 = (TLRPC.Document) tLObject;
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_inputDocument.access_hash = document2.access_hash;
                    tL_inputDocument.id = document2.id;
                    tL_inputDocument.file_reference = document2.file_reference;
                    if (tL_theme != null && tL_theme.creator) {
                        ?? tLMethod = new TLMethod();
                        ?? tLObject2 = new TLObject();
                        tLObject2.id = tL_theme.id;
                        tLObject2.access_hash = tL_theme.access_hash;
                        tLMethod.theme = tLObject2;
                        tLMethod.slug = tL_theme.slug;
                        tLMethod.title = l;
                        tLMethod.document = tL_inputDocument;
                        if (tL_inputThemeSettings != null) {
                            ArrayList<TLRPC.TL_inputThemeSettings> arrayList = new ArrayList<>();
                            tLMethod.settings = arrayList;
                            arrayList.add(tL_inputThemeSettings);
                        }
                        tLMethod.format = "android";
                        kq7Var.getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
                            @Override
                            public final void run(final TLObject tLObject3, TLRPC.TL_error tL_error2) {
                                switch (r4) {
                                    case 0:
                                        final kq7 kq7Var2 = kq7Var;
                                        final nrd nrdVar2 = nrdVar;
                                        final mrd mrdVar2 = mrdVar;
                                        an.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                boolean z;
                                                byte b2 = r5;
                                                mrd mrdVar3 = mrdVar2;
                                                nrd nrdVar3 = nrdVar2;
                                                TLObject tLObject4 = tLObject3;
                                                kq7 kq7Var3 = kq7Var2;
                                                switch (b2) {
                                                    case 0:
                                                        if (tLObject4 instanceof TLRPC.TL_theme) {
                                                            ord.I1(nrdVar3, mrdVar3, (TLRPC.TL_theme) tLObject4, kq7Var3.currentAccount, false);
                                                            if (nrdVar3 == ord.J) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            kq7Var3.l2(nrdVar3, mrdVar3, z);
                                                            kq7Var3.getNotificationCenter().k(184, nrdVar3, mrdVar3);
                                                            return;
                                                        }
                                                        kq7Var3.getNotificationCenter().k(185, nrdVar3, mrdVar3);
                                                        return;
                                                    default:
                                                        if (tLObject4 instanceof TLRPC.TL_theme) {
                                                            ord.I1(nrdVar3, mrdVar3, (TLRPC.TL_theme) tLObject4, kq7Var3.currentAccount, false);
                                                            kq7Var3.getNotificationCenter().k(184, nrdVar3, mrdVar3);
                                                            return;
                                                        }
                                                        kq7Var3.getNotificationCenter().k(185, nrdVar3, mrdVar3);
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        final kq7 kq7Var3 = kq7Var;
                                        final nrd nrdVar3 = nrdVar;
                                        final mrd mrdVar3 = mrdVar;
                                        an.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                boolean z;
                                                byte b2 = r5;
                                                mrd mrdVar32 = mrdVar3;
                                                nrd nrdVar32 = nrdVar3;
                                                TLObject tLObject4 = tLObject3;
                                                kq7 kq7Var32 = kq7Var3;
                                                switch (b2) {
                                                    case 0:
                                                        if (tLObject4 instanceof TLRPC.TL_theme) {
                                                            ord.I1(nrdVar32, mrdVar32, (TLRPC.TL_theme) tLObject4, kq7Var32.currentAccount, false);
                                                            if (nrdVar32 == ord.J) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            kq7Var32.l2(nrdVar32, mrdVar32, z);
                                                            kq7Var32.getNotificationCenter().k(184, nrdVar32, mrdVar32);
                                                            return;
                                                        }
                                                        kq7Var32.getNotificationCenter().k(185, nrdVar32, mrdVar32);
                                                        return;
                                                    default:
                                                        if (tLObject4 instanceof TLRPC.TL_theme) {
                                                            ord.I1(nrdVar32, mrdVar32, (TLRPC.TL_theme) tLObject4, kq7Var32.currentAccount, false);
                                                            kq7Var32.getNotificationCenter().k(184, nrdVar32, mrdVar32);
                                                            return;
                                                        }
                                                        kq7Var32.getNotificationCenter().k(185, nrdVar32, mrdVar32);
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.document = tL_inputDocument;
                    if (tL_theme != null && !TextUtils.isEmpty(tL_theme.slug)) {
                        str = tL_theme.slug;
                    }
                    tLMethod2.slug = str;
                    tLMethod2.title = l;
                    if (tL_inputThemeSettings != null) {
                        ArrayList<TLRPC.TL_inputThemeSettings> arrayList2 = new ArrayList<>();
                        tLMethod2.settings = arrayList2;
                        arrayList2.add(tL_inputThemeSettings);
                    }
                    kq7Var.getConnectionsManager().sendRequest(tLMethod2, new RequestDelegate() {
                        @Override
                        public final void run(final TLObject tLObject3, TLRPC.TL_error tL_error2) {
                            switch (r4) {
                                case 0:
                                    final kq7 kq7Var2 = kq7Var;
                                    final nrd nrdVar2 = nrdVar;
                                    final mrd mrdVar2 = mrdVar;
                                    an.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z;
                                            byte b2 = r5;
                                            mrd mrdVar32 = mrdVar2;
                                            nrd nrdVar32 = nrdVar2;
                                            TLObject tLObject4 = tLObject3;
                                            kq7 kq7Var32 = kq7Var2;
                                            switch (b2) {
                                                case 0:
                                                    if (tLObject4 instanceof TLRPC.TL_theme) {
                                                        ord.I1(nrdVar32, mrdVar32, (TLRPC.TL_theme) tLObject4, kq7Var32.currentAccount, false);
                                                        if (nrdVar32 == ord.J) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        kq7Var32.l2(nrdVar32, mrdVar32, z);
                                                        kq7Var32.getNotificationCenter().k(184, nrdVar32, mrdVar32);
                                                        return;
                                                    }
                                                    kq7Var32.getNotificationCenter().k(185, nrdVar32, mrdVar32);
                                                    return;
                                                default:
                                                    if (tLObject4 instanceof TLRPC.TL_theme) {
                                                        ord.I1(nrdVar32, mrdVar32, (TLRPC.TL_theme) tLObject4, kq7Var32.currentAccount, false);
                                                        kq7Var32.getNotificationCenter().k(184, nrdVar32, mrdVar32);
                                                        return;
                                                    }
                                                    kq7Var32.getNotificationCenter().k(185, nrdVar32, mrdVar32);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    final kq7 kq7Var3 = kq7Var;
                                    final nrd nrdVar3 = nrdVar;
                                    final mrd mrdVar3 = mrdVar;
                                    an.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z;
                                            byte b2 = r5;
                                            mrd mrdVar32 = mrdVar3;
                                            nrd nrdVar32 = nrdVar3;
                                            TLObject tLObject4 = tLObject3;
                                            kq7 kq7Var32 = kq7Var3;
                                            switch (b2) {
                                                case 0:
                                                    if (tLObject4 instanceof TLRPC.TL_theme) {
                                                        ord.I1(nrdVar32, mrdVar32, (TLRPC.TL_theme) tLObject4, kq7Var32.currentAccount, false);
                                                        if (nrdVar32 == ord.J) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        kq7Var32.l2(nrdVar32, mrdVar32, z);
                                                        kq7Var32.getNotificationCenter().k(184, nrdVar32, mrdVar32);
                                                        return;
                                                    }
                                                    kq7Var32.getNotificationCenter().k(185, nrdVar32, mrdVar32);
                                                    return;
                                                default:
                                                    if (tLObject4 instanceof TLRPC.TL_theme) {
                                                        ord.I1(nrdVar32, mrdVar32, (TLRPC.TL_theme) tLObject4, kq7Var32.currentAccount, false);
                                                        kq7Var32.getNotificationCenter().k(184, nrdVar32, mrdVar32);
                                                        return;
                                                    }
                                                    kq7Var32.getNotificationCenter().k(185, nrdVar32, mrdVar32);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    return;
                }
                an.h3(new rt6(kq7Var, nrdVar, mrdVar, (byte) 24));
                return;
            case 10:
                kq7 kq7Var2 = (kq7) obj4;
                df dfVar = (df) obj5;
                xs1 xs1Var = (xs1) obj3;
                e eVar = (e) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null) {
                    an.h3(new ul7(kq7Var2, dfVar, xs1Var, tLObject, eVar, bundle, (byte) 23));
                    return;
                }
                return;
            case 11:
                an.h3(new ul7((Object) ((m18) obj5), (Object) ((qv1) obj4), (Object) ((pj6) obj3), (String) obj2, tLObject, (Object) ((CharacterStyle) obj), (byte) 25));
                return;
            case 12:
                an.h3(new bo7((xg8) obj5, tLObject, (String) obj4, (e8c) obj3, (yg8) obj2, tL_error, (us4) obj));
                return;
            case 13:
                tfa tfaVar = (tfa) obj5;
                Activity activity = (Activity) obj4;
                df dfVar2 = (df) obj3;
                byte[] bArr2 = (byte[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tL_error == null) {
                    an.h3(new fba(tfaVar, activity, dfVar2, tLObject, bArr2, user, (byte) 2));
                    return;
                }
                tfaVar.f.clear();
                an.h3(new pfa(tfaVar, activity, dfVar2, (byte) 1));
                return;
            case 14:
                tfa tfaVar2 = (tfa) obj5;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj4;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) obj3;
                TLRPC.Message message = (TLRPC.Message) obj2;
                vh7 vh7Var = (vh7) obj;
                if (tL_error == null && (decryptedMessage.action instanceof TLRPC.TL_decryptedMessageActionNotifyLayer)) {
                    TLRPC.EncryptedChat c1 = tfaVar2.getMessagesController().c1(Integer.valueOf(encryptedChat2.id));
                    if (c1 == null) {
                        encryptedChat = encryptedChat2;
                    } else {
                        encryptedChat = c1;
                    }
                    byte[] bArr3 = encryptedChat.key_hash;
                    if (bArr3 == null) {
                        byte[] bArr4 = encryptedChat.auth_key;
                        Typeface typeface = an.a;
                        byte[] bArr5 = new byte[16];
                        System.arraycopy(Utilities.n(bArr4), 0, bArr5, 0, 16);
                        encryptedChat.key_hash = bArr5;
                        bArr3 = bArr5;
                    }
                    if (bArr3.length == 16) {
                        try {
                            byte[] o = Utilities.o(bArr.length, encryptedChat2.auth_key);
                            byte[] bArr6 = new byte[36];
                            System.arraycopy(encryptedChat2.key_hash, 0, bArr6, 0, 16);
                            System.arraycopy(o, 0, bArr6, 16, 20);
                            encryptedChat.key_hash = bArr6;
                            tfaVar2.getMessagesStorage().b2(encryptedChat);
                        } catch (Throwable th) {
                            mk4.g(th, true);
                        }
                    }
                    tfaVar2.a.remove(Integer.valueOf(encryptedChat.id));
                    int i3 = encryptedChat.layer;
                    Typeface typeface2 = an.a;
                    encryptedChat.layer = (i3 & (-65536)) | 151;
                    at7 messagesStorage = tfaVar2.getMessagesStorage();
                    messagesStorage.a.b(new zq7(messagesStorage, encryptedChat, (byte) 2));
                }
                if (tL_error == null) {
                    String str3 = message.attachPath;
                    jnc jncVar = (jnc) tLObject;
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageEncryptedAction) {
                        TLRPC.DecryptedMessageAction decryptedMessageAction = messageAction.encryptedAction;
                        if ((decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) || (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                            message.date = jncVar.date;
                        }
                    }
                    if (vh7Var != null) {
                        TLRPC.EncryptedFile encryptedFile = jncVar.file;
                        if (encryptedFile instanceof TLRPC.TL_encryptedFile) {
                            TLRPC.Message message2 = vh7Var.k;
                            TLRPC.MessageMedia messageMedia = message2.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (photo = messageMedia.photo) != null) {
                                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) w50.g(1, photo.sizes);
                                String str4 = photoSize.location.volume_id + "_" + photoSize.location.local_id;
                                TLRPC.TL_fileEncryptedLocation tL_fileEncryptedLocation = new TLRPC.TL_fileEncryptedLocation();
                                photoSize.location = tL_fileEncryptedLocation;
                                TLRPC.DecryptedMessageMedia decryptedMessageMedia = decryptedMessage.media;
                                tL_fileEncryptedLocation.key = decryptedMessageMedia.key;
                                tL_fileEncryptedLocation.iv = decryptedMessageMedia.iv;
                                tL_fileEncryptedLocation.dc_id = encryptedFile.dc_id;
                                tL_fileEncryptedLocation.volume_id = encryptedFile.id;
                                tL_fileEncryptedLocation.secret = encryptedFile.access_hash;
                                tL_fileEncryptedLocation.local_id = encryptedFile.key_fingerprint;
                                File file = new File(hk4.B(4), str4.concat(".jpg"));
                                tfaVar2.getFileLoader().getClass();
                                file.renameTo(hk4.L(photoSize));
                                nz5.z().O(str4, photoSize.location.volume_id + "_" + photoSize.location.local_id, oz5.i(photoSize, message2.media.photo), true);
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(message2);
                                tfaVar2.getMessagesStorage().o1(arrayList3, false, true, false, 0, false, 0, 0L);
                            } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (document = messageMedia.document) != null) {
                                messageMedia.document = new TLRPC.TL_documentEncrypted();
                                TLRPC.Document document3 = message2.media.document;
                                document3.id = encryptedFile.id;
                                document3.access_hash = encryptedFile.access_hash;
                                document3.date = document.date;
                                document3.attributes = document.attributes;
                                document3.mime_type = document.mime_type;
                                document3.size = encryptedFile.size;
                                TLRPC.DecryptedMessageMedia decryptedMessageMedia2 = decryptedMessage.media;
                                document3.key = decryptedMessageMedia2.key;
                                document3.iv = decryptedMessageMedia2.iv;
                                ArrayList<TLRPC.PhotoSize> arrayList4 = document.thumbs;
                                document3.thumbs = arrayList4;
                                document3.dc_id = encryptedFile.dc_id;
                                if (arrayList4.isEmpty()) {
                                    TLRPC.TL_photoSizeEmpty tL_photoSizeEmpty = new TLRPC.TL_photoSizeEmpty();
                                    tL_photoSizeEmpty.type = "s";
                                    message2.media.document.thumbs.add(tL_photoSizeEmpty);
                                }
                                String str5 = message2.attachPath;
                                if (str5 != null && str5.startsWith(hk4.B(4).getAbsolutePath())) {
                                    File file2 = new File(message2.attachPath);
                                    hk4 fileLoader = tfaVar2.getFileLoader();
                                    TLRPC.Document document4 = message2.media.document;
                                    fileLoader.getClass();
                                    if (file2.renameTo(hk4.L(document4))) {
                                        vh7Var.z0 = vh7Var.y0;
                                        vh7Var.y0 = false;
                                        message2.attachPath = "";
                                    }
                                }
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(message2);
                                tfaVar2.getMessagesStorage().o1(arrayList5, false, true, false, 0, false, 0, 0L);
                            }
                            i = vh7Var.s1();
                        }
                    }
                    tfaVar2.getMessagesStorage().a.b(new wg6(tfaVar2, message, jncVar, i, (byte) 27));
                    return;
                }
                tfaVar2.getMessagesStorage().R0(0, message);
                an.h3(new wy9(tfaVar2, message, (byte) 25));
                return;
            case 15:
                an.h3(new fba((gka) obj5, tL_error, (d4c) obj4, (TLRPC.User) obj3, (TwoStepVerificationActivity) obj2, (jyc) obj, (byte) 3));
                return;
            case 16:
                an.h3(new fba((wpa) obj5, tLObject, (TLRPC.InputMedia) obj4, (ipa) obj3, (String) obj2, (vh7) obj, (byte) 6));
                return;
            case 17:
                an.h3(new bo7((sgb) obj5, tLObject, (vh7) obj4, (TLRPC.InputInvoice) obj3, (qhe) obj2, (x51) obj, tL_error));
                return;
            case 18:
                an.h3(new fba((bob) obj5, tLObject, (EditTextBoldCursor) obj4, (TextView) obj3, (TextView) obj2, (int[]) obj, (byte) 14));
                return;
            default:
                an.h3(new fba((int[]) obj5, tLObject, (kq7) obj4, (TLRPC.User[]) obj3, (y3f) obj2, (m82) obj, (byte) 19));
                return;
        }
    }

    public dq0(kq7 kq7Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.e = obj;
        this.c = obj2;
        this.d = obj3;
        this.f = obj4;
    }

    public dq0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
