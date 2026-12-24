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
public final class po0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public po0(q8a q8aVar, TLRPC.DecryptedMessage decryptedMessage, TLRPC.EncryptedChat encryptedChat, TLRPC.Message message, fc7 fc7Var, String str) {
        this.a = (byte) 14;
        this.e = q8aVar;
        this.b = decryptedMessage;
        this.c = encryptedChat;
        this.d = message;
        this.f = fc7Var;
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
                bm.g3(new li7(tL_error, (cqc) ((ap0) obj5), tLObject, (pk7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (cqc) ((ap0) obj), (byte) 2));
                return;
            case 1:
                bm.g3(new li7(tL_error, (cqc) obj5, tLObject, (pk7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (cqc) obj, (byte) 3));
                return;
            case 2:
                bm.g3(new gg7(tLObject, (String[]) obj5, (FrameLayout) obj4, (ud6) obj3, (ry0) obj2, (k0c) obj, (byte) 5));
                return;
            case 3:
                bm.g3(new gg7((Object) ((zv1) obj5), (Object) ((er1) obj4), (Object) ((yd2) obj3), (String) obj2, tLObject, (Object) ((CharacterStyle) obj), (byte) 7));
                return;
            case 4:
                bm.g3(new li7((zv1) obj5, tL_error, (TLObject) obj4, tLObject, (tn1) obj3, (String) obj2, (er1) obj));
                return;
            case 5:
                bm.g3(new li7((jv1) obj5, (de) obj4, tLObject, (HashSet) obj3, (TLRPC.TL_inputGroupCallInviteMessage) obj2, (fc7) obj, tL_error));
                return;
            case 6:
                String str2 = LaunchActivity.G1;
                bm.g3(new li7((LaunchActivity) obj5, (de) obj4, tL_error, (String) obj3, (Bundle) obj2, tLObject, (TLMethod_account_sendConfirmPhoneCode) obj));
                return;
            case 7:
                ko6 ko6Var = (ko6) obj5;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj4;
                Purchase purchase = (Purchase) obj3;
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = (TLMethod_payments_canPurchaseStore) obj2;
                hd5 hd5Var = (hd5) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = pk7.z0(updates, TL_update.TL_updateSentPhoneCode.class);
                    int size = z0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = z0.get(i2);
                        i2++;
                        bm.g3(new vn6(ko6Var, tL_inputStorePaymentAuthCode, (TL_update.TL_updateSentPhoneCode) obj6, (byte) 4));
                    }
                    ko6Var.w.getMessagesController().b4(updates, false);
                    mj0.h().d(purchase, tLMethod_payments_canPurchaseStore.purpose, null);
                    bm.g3(new go6(ko6Var, (byte) 4));
                    return;
                } else if (tL_error != null) {
                    bm.g3(new v86(hd5Var, (byte) 16));
                    return;
                } else {
                    return;
                }
            case 8:
                bm.g3(new gg7(tL_error, (Context) obj5, (k0c) obj4, (l61) obj3, (z71) obj2, (Runnable) obj, (byte) 21));
                return;
            case 9:
                final pk7 pk7Var = (pk7) obj4;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) obj5;
                final o0c o0cVar = (o0c) obj3;
                TLRPC.TL_inputThemeSettings tL_inputThemeSettings = (TLRPC.TL_inputThemeSettings) obj2;
                final n0c n0cVar = (n0c) obj;
                if (tL_theme != null) {
                    l = tL_theme.title;
                } else {
                    l = o0cVar.l();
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
                        pk7Var.getConnectionsManager().sendRequest(tLMethod_account_updateTheme, new RequestDelegate() {
                            @Override
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (r4) {
                                    case 0:
                                        final pk7 pk7Var2 = pk7Var;
                                        final o0c o0cVar2 = o0cVar;
                                        final n0c n0cVar2 = n0cVar;
                                        bm.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                boolean z;
                                                byte b2 = r5;
                                                n0c n0cVar3 = n0cVar2;
                                                o0c o0cVar3 = o0cVar2;
                                                TLObject tLObject3 = tLObject2;
                                                pk7 pk7Var3 = pk7Var2;
                                                switch (b2) {
                                                    case 0:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            p0c.H1(o0cVar3, n0cVar3, (TLRPC.TL_theme) tLObject3, pk7Var3.currentAccount, false);
                                                            if (o0cVar3 == p0c.J) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            pk7Var3.j2(o0cVar3, n0cVar3, z);
                                                            pk7Var3.getNotificationCenter().k(184, o0cVar3, n0cVar3);
                                                            return;
                                                        }
                                                        pk7Var3.getNotificationCenter().k(185, o0cVar3, n0cVar3);
                                                        return;
                                                    default:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            p0c.H1(o0cVar3, n0cVar3, (TLRPC.TL_theme) tLObject3, pk7Var3.currentAccount, false);
                                                            pk7Var3.getNotificationCenter().k(184, o0cVar3, n0cVar3);
                                                            return;
                                                        }
                                                        pk7Var3.getNotificationCenter().k(185, o0cVar3, n0cVar3);
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        final pk7 pk7Var3 = pk7Var;
                                        final o0c o0cVar3 = o0cVar;
                                        final n0c n0cVar3 = n0cVar;
                                        bm.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                boolean z;
                                                byte b2 = r5;
                                                n0c n0cVar32 = n0cVar3;
                                                o0c o0cVar32 = o0cVar3;
                                                TLObject tLObject3 = tLObject2;
                                                pk7 pk7Var32 = pk7Var3;
                                                switch (b2) {
                                                    case 0:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            p0c.H1(o0cVar32, n0cVar32, (TLRPC.TL_theme) tLObject3, pk7Var32.currentAccount, false);
                                                            if (o0cVar32 == p0c.J) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            pk7Var32.j2(o0cVar32, n0cVar32, z);
                                                            pk7Var32.getNotificationCenter().k(184, o0cVar32, n0cVar32);
                                                            return;
                                                        }
                                                        pk7Var32.getNotificationCenter().k(185, o0cVar32, n0cVar32);
                                                        return;
                                                    default:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            p0c.H1(o0cVar32, n0cVar32, (TLRPC.TL_theme) tLObject3, pk7Var32.currentAccount, false);
                                                            pk7Var32.getNotificationCenter().k(184, o0cVar32, n0cVar32);
                                                            return;
                                                        }
                                                        pk7Var32.getNotificationCenter().k(185, o0cVar32, n0cVar32);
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
                    pk7Var.getConnectionsManager().sendRequest(tLMethod_account_createTheme, new RequestDelegate() {
                        @Override
                        public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                            switch (r4) {
                                case 0:
                                    final pk7 pk7Var2 = pk7Var;
                                    final o0c o0cVar2 = o0cVar;
                                    final n0c n0cVar2 = n0cVar;
                                    bm.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z;
                                            byte b2 = r5;
                                            n0c n0cVar32 = n0cVar2;
                                            o0c o0cVar32 = o0cVar2;
                                            TLObject tLObject3 = tLObject2;
                                            pk7 pk7Var32 = pk7Var2;
                                            switch (b2) {
                                                case 0:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        p0c.H1(o0cVar32, n0cVar32, (TLRPC.TL_theme) tLObject3, pk7Var32.currentAccount, false);
                                                        if (o0cVar32 == p0c.J) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        pk7Var32.j2(o0cVar32, n0cVar32, z);
                                                        pk7Var32.getNotificationCenter().k(184, o0cVar32, n0cVar32);
                                                        return;
                                                    }
                                                    pk7Var32.getNotificationCenter().k(185, o0cVar32, n0cVar32);
                                                    return;
                                                default:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        p0c.H1(o0cVar32, n0cVar32, (TLRPC.TL_theme) tLObject3, pk7Var32.currentAccount, false);
                                                        pk7Var32.getNotificationCenter().k(184, o0cVar32, n0cVar32);
                                                        return;
                                                    }
                                                    pk7Var32.getNotificationCenter().k(185, o0cVar32, n0cVar32);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    final pk7 pk7Var3 = pk7Var;
                                    final o0c o0cVar3 = o0cVar;
                                    final n0c n0cVar3 = n0cVar;
                                    bm.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z;
                                            byte b2 = r5;
                                            n0c n0cVar32 = n0cVar3;
                                            o0c o0cVar32 = o0cVar3;
                                            TLObject tLObject3 = tLObject2;
                                            pk7 pk7Var32 = pk7Var3;
                                            switch (b2) {
                                                case 0:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        p0c.H1(o0cVar32, n0cVar32, (TLRPC.TL_theme) tLObject3, pk7Var32.currentAccount, false);
                                                        if (o0cVar32 == p0c.J) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        pk7Var32.j2(o0cVar32, n0cVar32, z);
                                                        pk7Var32.getNotificationCenter().k(184, o0cVar32, n0cVar32);
                                                        return;
                                                    }
                                                    pk7Var32.getNotificationCenter().k(185, o0cVar32, n0cVar32);
                                                    return;
                                                default:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        p0c.H1(o0cVar32, n0cVar32, (TLRPC.TL_theme) tLObject3, pk7Var32.currentAccount, false);
                                                        pk7Var32.getNotificationCenter().k(184, o0cVar32, n0cVar32);
                                                        return;
                                                    }
                                                    pk7Var32.getNotificationCenter().k(185, o0cVar32, n0cVar32);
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
                bm.g3(new vn6(pk7Var, o0cVar, n0cVar, (byte) 22));
                return;
            case 10:
                pk7 pk7Var2 = (pk7) obj4;
                de deVar = (de) obj5;
                fr1 fr1Var = (fr1) obj3;
                e eVar = (e) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null) {
                    bm.g3(new gg7(pk7Var2, deVar, fr1Var, tLObject, eVar, bundle, (byte) 22));
                    return;
                }
                return;
            case 11:
                bm.g3(new gg7((Object) ((hv7) obj5), (Object) ((au1) obj4), (Object) ((ud6) obj3), (String) obj2, tLObject, (Object) ((CharacterStyle) obj), (byte) 24));
                return;
            case 12:
                bm.g3(new li7((pa8) obj5, tLObject, (String) obj4, (TLRPC.TL_secureRequiredType) obj3, (qa8) obj2, tL_error, (xq4) obj));
                return;
            case 13:
                q8a q8aVar = (q8a) obj5;
                Activity activity = (Activity) obj4;
                de deVar2 = (de) obj3;
                byte[] bArr2 = (byte[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tL_error == null) {
                    bm.g3(new f4a(q8aVar, activity, deVar2, tLObject, bArr2, user, (byte) 1));
                    return;
                }
                q8aVar.f.clear();
                bm.g3(new n8a(q8aVar, activity, deVar2, (byte) 1));
                return;
            case 14:
                q8a q8aVar2 = (q8a) obj5;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj4;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) obj3;
                TLRPC.Message message = (TLRPC.Message) obj2;
                fc7 fc7Var = (fc7) obj;
                if (tL_error == null && (decryptedMessage.action instanceof TLRPC.TL_decryptedMessageActionNotifyLayer)) {
                    TLRPC.EncryptedChat a1 = q8aVar2.getMessagesController().a1(Integer.valueOf(encryptedChat2.id));
                    if (a1 == null) {
                        encryptedChat = encryptedChat2;
                    } else {
                        encryptedChat = a1;
                    }
                    byte[] bArr3 = encryptedChat.key_hash;
                    if (bArr3 == null) {
                        byte[] bArr4 = encryptedChat.auth_key;
                        Typeface typeface = bm.a;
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
                            q8aVar2.getMessagesStorage().a2(encryptedChat);
                        } catch (Throwable th) {
                            zf4.g(th, true);
                        }
                    }
                    q8aVar2.a.remove(Integer.valueOf(encryptedChat.id));
                    int i3 = encryptedChat.layer;
                    Typeface typeface2 = bm.a;
                    encryptedChat.layer = (i3 & (-65536)) | 151;
                    en7 messagesStorage = q8aVar2.getMessagesStorage();
                    messagesStorage.a.b(new dl7(messagesStorage, encryptedChat, (byte) 2));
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
                    if (fc7Var != null) {
                        TLRPC.EncryptedFile encryptedFile = messages_sentencryptedmessage.file;
                        if (encryptedFile instanceof TLRPC.TL_encryptedFile) {
                            TLRPC.Message message2 = fc7Var.k;
                            TLRPC.MessageMedia messageMedia = message2.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (photo = messageMedia.photo) != null) {
                                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) o40.h(1, photo.sizes);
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
                                File file = new File(uf4.B(4), str4.concat(".jpg"));
                                q8aVar2.getFileLoader().getClass();
                                file.renameTo(uf4.L(photoSize));
                                fu5.z().O(str4, photoSize.location.volume_id + "_" + photoSize.location.local_id, gu5.i(photoSize, message2.media.photo), true);
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(message2);
                                q8aVar2.getMessagesStorage().n1(arrayList3, false, true, false, 0, false, 0, 0L);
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
                                if (str5 != null && str5.startsWith(uf4.B(4).getAbsolutePath())) {
                                    File file2 = new File(message2.attachPath);
                                    uf4 fileLoader = q8aVar2.getFileLoader();
                                    TLRPC.Document document4 = message2.media.document;
                                    fileLoader.getClass();
                                    if (file2.renameTo(uf4.L(document4))) {
                                        fc7Var.z0 = fc7Var.y0;
                                        fc7Var.y0 = false;
                                        message2.attachPath = "";
                                    }
                                }
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(message2);
                                q8aVar2.getMessagesStorage().n1(arrayList5, false, true, false, 0, false, 0, 0L);
                            }
                            i = fc7Var.s1();
                        }
                    }
                    q8aVar2.getMessagesStorage().a.b(new cb6(q8aVar2, message, messages_sentencryptedmessage, i, (byte) 27));
                    return;
                }
                q8aVar2.getMessagesStorage().Q0(0, message);
                bm.g3(new ay9(q8aVar2, message, (byte) 15));
                return;
            case 15:
                bm.g3(new f4a((yca) obj5, tL_error, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TLRPC.User) obj3, (TwoStepVerificationActivity) obj2, (TLMethod_channels_editCreator_layer222) obj, (byte) 2));
                return;
            case 16:
                bm.g3(new f4a((pia) obj5, tLObject, (TLRPC.InputMedia) obj4, (bia) obj3, (String) obj2, (fc7) obj, (byte) 5));
                return;
            case 17:
                bm.g3(new li7((a9b) obj5, tLObject, (fc7) obj4, (TLRPC.InputInvoice) obj3, (cqc) obj2, (j41) obj, tL_error));
                return;
            case 18:
                bm.g3(new f4a((ngb) obj5, tLObject, (EditTextBoldCursor) obj4, (TextView) obj3, (TextView) obj2, (int[]) obj, (byte) 13));
                return;
            default:
                bm.g3(new f4a((int[]) obj5, tLObject, (pk7) obj4, (TLRPC.User[]) obj3, (dbd) obj2, (o62) obj, (byte) 18));
                return;
        }
    }

    public po0(pk7 pk7Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.e = obj;
        this.c = obj2;
        this.d = obj3;
        this.f = obj4;
    }

    public po0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
