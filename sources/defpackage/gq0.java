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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_createTheme;
import org.telegram.tlgen.TLMethod_account_sendConfirmPhoneCode;
import org.telegram.tlgen.TLMethod_account_updateTheme;
import org.telegram.tlgen.TLMethod_channels_editCreator_layer222;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class gq0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public gq0(bfa bfaVar, TLRPC.DecryptedMessage decryptedMessage, TLRPC.EncryptedChat encryptedChat, TLRPC.Message message, qh7 qh7Var, String str) {
        this.a = (byte) 14;
        this.e = bfaVar;
        this.b = decryptedMessage;
        this.c = encryptedChat;
        this.d = message;
        this.f = qh7Var;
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
                cn.g3(new xn7(tL_error, (cxc) ((rq0) obj5), tLObject, (cq7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (cxc) ((rq0) obj), (byte) 2));
                return;
            case 1:
                cn.g3(new xn7(tL_error, (cxc) obj5, tLObject, (cq7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (cxc) obj, (byte) 3));
                return;
            case 2:
                cn.g3(new ol7(tLObject, (String[]) obj5, (FrameLayout) obj4, (tj6) obj3, (h01) obj2, (z6c) obj, (byte) 5));
                return;
            case 3:
                cn.g3(new ol7((Object) ((wx1) obj5), (Object) ((at1) obj4), (Object) ((dg2) obj3), (String) obj2, tLObject, (Object) ((CharacterStyle) obj), (byte) 7));
                return;
            case 4:
                cn.g3(new xn7((wx1) obj5, tL_error, (TLObject) obj4, tLObject, (op1) obj3, (String) obj2, (at1) obj));
                return;
            case 5:
                cn.g3(new xn7((gx1) obj5, (ef) obj4, tLObject, (HashSet) obj3, (TLRPC.TL_inputGroupCallInviteMessage) obj2, (qh7) obj, tL_error));
                return;
            case 6:
                String str2 = LaunchActivity.I1;
                cn.g3(new xn7((LaunchActivity) obj5, (ef) obj4, tL_error, (String) obj3, (Bundle) obj2, tLObject, (TLMethod_account_sendConfirmPhoneCode) obj));
                return;
            case 7:
                ku6 ku6Var = (ku6) obj5;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj4;
                Purchase purchase = (Purchase) obj3;
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = (TLMethod_payments_canPurchaseStore) obj2;
                ti5 ti5Var = (ti5) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList A0 = cq7.A0(updates, TL_update.TL_updateSentPhoneCode.class);
                    int size = A0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = A0.get(i2);
                        i2++;
                        cn.g3(new vt6((Object) ku6Var, (Object) tL_inputStorePaymentAuthCode, (Object) ((TL_update.TL_updateSentPhoneCode) obj6), (byte) 5));
                    }
                    ku6Var.w.getMessagesController().e4(updates, false);
                    yk0.h().d(purchase, tLMethod_payments_canPurchaseStore.purpose, null);
                    cn.g3(new gu6(ku6Var, (byte) 4));
                    return;
                } else if (tL_error != null) {
                    cn.g3(new q46(ti5Var, (byte) 24));
                    return;
                } else {
                    return;
                }
            case 8:
                cn.g3(new ol7(tL_error, (Context) obj5, (z6c) obj4, (d81) obj3, (r91) obj2, (Runnable) obj, (byte) 22));
                return;
            case 9:
                final cq7 cq7Var = (cq7) obj4;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) obj5;
                final c7c c7cVar = (c7c) obj3;
                TLRPC.TL_inputThemeSettings tL_inputThemeSettings = (TLRPC.TL_inputThemeSettings) obj2;
                final b7c b7cVar = (b7c) obj;
                if (tL_theme != null) {
                    l = tL_theme.title;
                } else {
                    l = c7cVar.l();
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
                        TLMethod_account_updateTheme tLMethod_account_updateTheme = new TLMethod_account_updateTheme();
                        TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
                        tL_inputTheme.id = tL_theme.id;
                        tL_inputTheme.access_hash = tL_theme.access_hash;
                        tLMethod_account_updateTheme.theme = tL_inputTheme;
                        tLMethod_account_updateTheme.slug = tL_theme.slug;
                        tLMethod_account_updateTheme.title = l;
                        tLMethod_account_updateTheme.document = tL_inputDocument;
                        if (tL_inputThemeSettings != null) {
                            ArrayList<TLRPC.TL_inputThemeSettings> arrayList = new ArrayList<>();
                            tLMethod_account_updateTheme.settings = arrayList;
                            arrayList.add(tL_inputThemeSettings);
                        }
                        tLMethod_account_updateTheme.format = "android";
                        cq7Var.getConnectionsManager().sendRequest(tLMethod_account_updateTheme, new RequestDelegate() {
                            @Override
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (r4) {
                                    case 0:
                                        final cq7 cq7Var2 = cq7Var;
                                        final c7c c7cVar2 = c7cVar;
                                        final b7c b7cVar2 = b7cVar;
                                        cn.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                boolean z;
                                                byte b2 = r5;
                                                b7c b7cVar3 = b7cVar2;
                                                c7c c7cVar3 = c7cVar2;
                                                TLObject tLObject3 = tLObject2;
                                                cq7 cq7Var3 = cq7Var2;
                                                switch (b2) {
                                                    case 0:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            d7c.I1(c7cVar3, b7cVar3, (TLRPC.TL_theme) tLObject3, cq7Var3.currentAccount, false);
                                                            if (c7cVar3 == d7c.J) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            cq7Var3.l2(c7cVar3, b7cVar3, z);
                                                            cq7Var3.getNotificationCenter().k(184, c7cVar3, b7cVar3);
                                                            return;
                                                        }
                                                        cq7Var3.getNotificationCenter().k(185, c7cVar3, b7cVar3);
                                                        return;
                                                    default:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            d7c.I1(c7cVar3, b7cVar3, (TLRPC.TL_theme) tLObject3, cq7Var3.currentAccount, false);
                                                            cq7Var3.getNotificationCenter().k(184, c7cVar3, b7cVar3);
                                                            return;
                                                        }
                                                        cq7Var3.getNotificationCenter().k(185, c7cVar3, b7cVar3);
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        final cq7 cq7Var3 = cq7Var;
                                        final c7c c7cVar3 = c7cVar;
                                        final b7c b7cVar3 = b7cVar;
                                        cn.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                boolean z;
                                                byte b2 = r5;
                                                b7c b7cVar32 = b7cVar3;
                                                c7c c7cVar32 = c7cVar3;
                                                TLObject tLObject3 = tLObject2;
                                                cq7 cq7Var32 = cq7Var3;
                                                switch (b2) {
                                                    case 0:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            d7c.I1(c7cVar32, b7cVar32, (TLRPC.TL_theme) tLObject3, cq7Var32.currentAccount, false);
                                                            if (c7cVar32 == d7c.J) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            cq7Var32.l2(c7cVar32, b7cVar32, z);
                                                            cq7Var32.getNotificationCenter().k(184, c7cVar32, b7cVar32);
                                                            return;
                                                        }
                                                        cq7Var32.getNotificationCenter().k(185, c7cVar32, b7cVar32);
                                                        return;
                                                    default:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            d7c.I1(c7cVar32, b7cVar32, (TLRPC.TL_theme) tLObject3, cq7Var32.currentAccount, false);
                                                            cq7Var32.getNotificationCenter().k(184, c7cVar32, b7cVar32);
                                                            return;
                                                        }
                                                        cq7Var32.getNotificationCenter().k(185, c7cVar32, b7cVar32);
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
                    TLMethod_account_createTheme tLMethod_account_createTheme = new TLMethod_account_createTheme();
                    tLMethod_account_createTheme.document = tL_inputDocument;
                    if (tL_theme != null && !TextUtils.isEmpty(tL_theme.slug)) {
                        str = tL_theme.slug;
                    }
                    tLMethod_account_createTheme.slug = str;
                    tLMethod_account_createTheme.title = l;
                    if (tL_inputThemeSettings != null) {
                        ArrayList<TLRPC.TL_inputThemeSettings> arrayList2 = new ArrayList<>();
                        tLMethod_account_createTheme.settings = arrayList2;
                        arrayList2.add(tL_inputThemeSettings);
                    }
                    cq7Var.getConnectionsManager().sendRequest(tLMethod_account_createTheme, new RequestDelegate() {
                        @Override
                        public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                            switch (r4) {
                                case 0:
                                    final cq7 cq7Var2 = cq7Var;
                                    final c7c c7cVar2 = c7cVar;
                                    final b7c b7cVar2 = b7cVar;
                                    cn.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z;
                                            byte b2 = r5;
                                            b7c b7cVar32 = b7cVar2;
                                            c7c c7cVar32 = c7cVar2;
                                            TLObject tLObject3 = tLObject2;
                                            cq7 cq7Var32 = cq7Var2;
                                            switch (b2) {
                                                case 0:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        d7c.I1(c7cVar32, b7cVar32, (TLRPC.TL_theme) tLObject3, cq7Var32.currentAccount, false);
                                                        if (c7cVar32 == d7c.J) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        cq7Var32.l2(c7cVar32, b7cVar32, z);
                                                        cq7Var32.getNotificationCenter().k(184, c7cVar32, b7cVar32);
                                                        return;
                                                    }
                                                    cq7Var32.getNotificationCenter().k(185, c7cVar32, b7cVar32);
                                                    return;
                                                default:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        d7c.I1(c7cVar32, b7cVar32, (TLRPC.TL_theme) tLObject3, cq7Var32.currentAccount, false);
                                                        cq7Var32.getNotificationCenter().k(184, c7cVar32, b7cVar32);
                                                        return;
                                                    }
                                                    cq7Var32.getNotificationCenter().k(185, c7cVar32, b7cVar32);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    final cq7 cq7Var3 = cq7Var;
                                    final c7c c7cVar3 = c7cVar;
                                    final b7c b7cVar3 = b7cVar;
                                    cn.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z;
                                            byte b2 = r5;
                                            b7c b7cVar32 = b7cVar3;
                                            c7c c7cVar32 = c7cVar3;
                                            TLObject tLObject3 = tLObject2;
                                            cq7 cq7Var32 = cq7Var3;
                                            switch (b2) {
                                                case 0:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        d7c.I1(c7cVar32, b7cVar32, (TLRPC.TL_theme) tLObject3, cq7Var32.currentAccount, false);
                                                        if (c7cVar32 == d7c.J) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        cq7Var32.l2(c7cVar32, b7cVar32, z);
                                                        cq7Var32.getNotificationCenter().k(184, c7cVar32, b7cVar32);
                                                        return;
                                                    }
                                                    cq7Var32.getNotificationCenter().k(185, c7cVar32, b7cVar32);
                                                    return;
                                                default:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        d7c.I1(c7cVar32, b7cVar32, (TLRPC.TL_theme) tLObject3, cq7Var32.currentAccount, false);
                                                        cq7Var32.getNotificationCenter().k(184, c7cVar32, b7cVar32);
                                                        return;
                                                    }
                                                    cq7Var32.getNotificationCenter().k(185, c7cVar32, b7cVar32);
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
                cn.g3(new vt6(cq7Var, c7cVar, b7cVar, (byte) 23));
                return;
            case 10:
                cq7 cq7Var2 = (cq7) obj4;
                ef efVar = (ef) obj5;
                bt1 bt1Var = (bt1) obj3;
                e eVar = (e) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null) {
                    cn.g3(new ol7(cq7Var2, efVar, bt1Var, tLObject, eVar, bundle, (byte) 23));
                    return;
                }
                return;
            case 11:
                cn.g3(new ol7((Object) ((d18) obj5), (Object) ((vv1) obj4), (Object) ((tj6) obj3), (String) obj2, tLObject, (Object) ((CharacterStyle) obj), (byte) 25));
                return;
            case 12:
                cn.g3(new xn7((cg8) obj5, tLObject, (String) obj4, (TLRPC.TL_secureRequiredType) obj3, (dg8) obj2, tL_error, (at4) obj));
                return;
            case 13:
                bfa bfaVar = (bfa) obj5;
                Activity activity = (Activity) obj4;
                ef efVar2 = (ef) obj3;
                byte[] bArr2 = (byte[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tL_error == null) {
                    cn.g3(new naa(bfaVar, activity, efVar2, tLObject, bArr2, user, (byte) 2));
                    return;
                }
                bfaVar.f.clear();
                cn.g3(new xea(bfaVar, activity, efVar2, (byte) 1));
                return;
            case 14:
                bfa bfaVar2 = (bfa) obj5;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj4;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) obj3;
                TLRPC.Message message = (TLRPC.Message) obj2;
                qh7 qh7Var = (qh7) obj;
                if (tL_error == null && (decryptedMessage.action instanceof TLRPC.TL_decryptedMessageActionNotifyLayer)) {
                    TLRPC.EncryptedChat c1 = bfaVar2.getMessagesController().c1(Integer.valueOf(encryptedChat2.id));
                    if (c1 == null) {
                        encryptedChat = encryptedChat2;
                    } else {
                        encryptedChat = c1;
                    }
                    byte[] bArr3 = encryptedChat.key_hash;
                    if (bArr3 == null) {
                        byte[] bArr4 = encryptedChat.auth_key;
                        Typeface typeface = cn.a;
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
                            bfaVar2.getMessagesStorage().a2(encryptedChat);
                        } catch (Throwable th) {
                            rk4.g(th, true);
                        }
                    }
                    bfaVar2.a.remove(Integer.valueOf(encryptedChat.id));
                    int i3 = encryptedChat.layer;
                    Typeface typeface2 = cn.a;
                    encryptedChat.layer = (i3 & (-65536)) | 151;
                    qs7 messagesStorage = bfaVar2.getMessagesStorage();
                    messagesStorage.a.b(new qq7(messagesStorage, encryptedChat, (byte) 2));
                }
                if (tL_error == null) {
                    String str3 = message.attachPath;
                    TLRPC.messages_SentEncryptedMessage messages_sentencryptedmessage = (TLRPC.messages_SentEncryptedMessage) tLObject;
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageEncryptedAction) {
                        TLRPC.DecryptedMessageAction decryptedMessageAction = messageAction.encryptedAction;
                        if ((decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) || (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                            message.date = messages_sentencryptedmessage.date;
                        }
                    }
                    if (qh7Var != null) {
                        TLRPC.EncryptedFile encryptedFile = messages_sentencryptedmessage.file;
                        if (encryptedFile instanceof TLRPC.TL_encryptedFile) {
                            TLRPC.Message message2 = qh7Var.k;
                            TLRPC.MessageMedia messageMedia = message2.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (photo = messageMedia.photo) != null) {
                                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) y50.g(1, photo.sizes);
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
                                File file = new File(mk4.B(4), str4.concat(".jpg"));
                                bfaVar2.getFileLoader().getClass();
                                file.renameTo(mk4.L(photoSize));
                                sz5.z().O(str4, photoSize.location.volume_id + "_" + photoSize.location.local_id, tz5.i(photoSize, message2.media.photo), true);
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(message2);
                                bfaVar2.getMessagesStorage().n1(arrayList3, false, true, false, 0, false, 0, 0L);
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
                                if (str5 != null && str5.startsWith(mk4.B(4).getAbsolutePath())) {
                                    File file2 = new File(message2.attachPath);
                                    mk4 fileLoader = bfaVar2.getFileLoader();
                                    TLRPC.Document document4 = message2.media.document;
                                    fileLoader.getClass();
                                    if (file2.renameTo(mk4.L(document4))) {
                                        qh7Var.z0 = qh7Var.y0;
                                        qh7Var.y0 = false;
                                        message2.attachPath = "";
                                    }
                                }
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(message2);
                                bfaVar2.getMessagesStorage().n1(arrayList5, false, true, false, 0, false, 0, 0L);
                            }
                            i = qh7Var.s1();
                        }
                    }
                    bfaVar2.getMessagesStorage().a.b(new bh6(bfaVar2, message, messages_sentencryptedmessage, i, (byte) 27));
                    return;
                }
                bfaVar2.getMessagesStorage().Q0(0, message);
                cn.g3(new qy9(bfaVar2, message, (byte) 23));
                return;
            case 15:
                cn.g3(new naa((mja) obj5, tL_error, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TLRPC.User) obj3, (TwoStepVerificationActivity) obj2, (TLMethod_channels_editCreator_layer222) obj, (byte) 3));
                return;
            case 16:
                cn.g3(new naa((epa) obj5, tLObject, (TLRPC.InputMedia) obj4, (qoa) obj3, (String) obj2, (qh7) obj, (byte) 6));
                return;
            case 17:
                cn.g3(new xn7((zfb) obj5, tLObject, (qh7) obj4, (TLRPC.InputInvoice) obj3, (cxc) obj2, (b61) obj, tL_error));
                return;
            case 18:
                cn.g3(new naa((jnb) obj5, tLObject, (EditTextBoldCursor) obj4, (TextView) obj3, (TextView) obj2, (int[]) obj, (byte) 14));
                return;
            default:
                cn.g3(new naa((int[]) obj5, tLObject, (cq7) obj4, (TLRPC.User[]) obj3, (ijd) obj2, (r82) obj, (byte) 19));
                return;
        }
    }

    public gq0(cq7 cq7Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.e = obj;
        this.c = obj2;
        this.d = obj3;
        this.f = obj4;
    }

    public gq0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
