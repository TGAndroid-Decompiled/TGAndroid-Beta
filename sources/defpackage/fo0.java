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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class fo0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public fo0(h3a h3aVar, TLRPC.DecryptedMessage decryptedMessage, TLRPC.EncryptedChat encryptedChat, TLRPC.Message message, t87 t87Var, String str) {
        this.a = (byte) 15;
        this.e = h3aVar;
        this.b = decryptedMessage;
        this.c = encryptedChat;
        this.d = message;
        this.f = t87Var;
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
                ol.d3(new ve7(tL_error, (qic) ((qo0) obj5), tLObject, (zg7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (qic) ((qo0) obj), (byte) 2));
                return;
            case 1:
                ol.d3(new ve7(tL_error, (qic) obj5, tLObject, (zg7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (qic) obj, (byte) 3));
                return;
            case 2:
                ol.d3(new cd7(tLObject, (String[]) obj5, (FrameLayout) obj4, (na6) obj3, (ky0) obj2, (stb) obj, (byte) 5));
                return;
            case 3:
                ol.d3(new cd7((Object) ((bw1) obj5), (Object) ((dr1) obj4), (Object) ((ld2) obj3), (String) obj2, tLObject, (Object) ((CharacterStyle) obj), (byte) 7));
                return;
            case 4:
                ol.d3(new ve7((as7) ((bw1) obj5), tL_error, (TLObject) obj4, (Object) tLObject, (Object) ((qn1) obj3), (Object) ((String) obj2), (Object) ((dr1) obj), (byte) 6));
                return;
            case 5:
                ol.d3(new ve7((lv1) obj5, (pd) obj4, tLObject, (HashSet) obj3, (TLRPC.TL_inputGroupCallInviteMessage) obj2, (t87) obj, tL_error));
                return;
            case 6:
                String str2 = LaunchActivity.C1;
                ol.d3(new ve7((LaunchActivity) obj5, (pd) obj4, tL_error, (String) obj3, (Bundle) obj2, tLObject, (TL_account.sendConfirmPhoneCode) obj));
                return;
            case 7:
                al6 al6Var = (al6) obj5;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj4;
                Purchase purchase = (Purchase) obj3;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj2;
                z95 z95Var = (z95) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = zg7.z0(updates, TL_update.TL_updateSentPhoneCode.class);
                    int size = z0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = z0.get(i2);
                        i2++;
                        ol.d3(new pw5(al6Var, tL_inputStorePaymentAuthCode, (TL_update.TL_updateSentPhoneCode) obj6, (byte) 29));
                    }
                    al6Var.w.getMessagesController().X3(updates, false);
                    aj0.h().d(purchase, tL_payments_canPurchaseStore.purpose, null);
                    ol.d3(new wk6(al6Var, (byte) 4));
                    return;
                } else if (tL_error != null) {
                    ol.d3(new qc6(z95Var, (byte) 13));
                    return;
                } else {
                    return;
                }
            case 8:
                ol.d3(new ve7((as7) ((rl6) obj5), tL_error, tLObject, (Object) ((Bundle) obj4), (Object) ((String) obj3), (Object) ((no3) obj2), (Object) ((TLObject) obj), (byte) 14));
                return;
            case 9:
                ol.d3(new cd7(tL_error, (Context) obj5, (stb) obj4, (a61) obj3, (o71) obj2, (Runnable) obj, (byte) 20));
                return;
            case 10:
                final zg7 zg7Var = (zg7) obj4;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) obj5;
                final wtb wtbVar = (wtb) obj3;
                TLRPC.TL_inputThemeSettings tL_inputThemeSettings = (TLRPC.TL_inputThemeSettings) obj2;
                final vtb vtbVar = (vtb) obj;
                if (tL_theme != null) {
                    l = tL_theme.title;
                } else {
                    l = wtbVar.l();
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
                        TL_account.updateTheme updatetheme = new TL_account.updateTheme();
                        TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
                        tL_inputTheme.id = tL_theme.id;
                        tL_inputTheme.access_hash = tL_theme.access_hash;
                        updatetheme.theme = tL_inputTheme;
                        updatetheme.slug = tL_theme.slug;
                        int i3 = updatetheme.flags;
                        updatetheme.title = l;
                        updatetheme.document = tL_inputDocument;
                        updatetheme.flags = i3 | 7;
                        if (tL_inputThemeSettings != null) {
                            updatetheme.settings = tL_inputThemeSettings;
                            updatetheme.flags = i3 | 15;
                        }
                        updatetheme.format = "android";
                        zg7Var.getConnectionsManager().sendRequest(updatetheme, new RequestDelegate() {
                            @Override
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (r4) {
                                    case 0:
                                        final zg7 zg7Var2 = zg7Var;
                                        final wtb wtbVar2 = wtbVar;
                                        final vtb vtbVar2 = vtbVar;
                                        ol.d3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                boolean z;
                                                byte b2 = r5;
                                                vtb vtbVar3 = vtbVar2;
                                                wtb wtbVar3 = wtbVar2;
                                                TLObject tLObject3 = tLObject2;
                                                zg7 zg7Var3 = zg7Var2;
                                                switch (b2) {
                                                    case 0:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            xtb.G1(wtbVar3, vtbVar3, (TLRPC.TL_theme) tLObject3, zg7Var3.currentAccount, false);
                                                            if (wtbVar3 == xtb.J) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            zg7Var3.h2(wtbVar3, vtbVar3, z);
                                                            zg7Var3.getNotificationCenter().k(182, wtbVar3, vtbVar3);
                                                            return;
                                                        }
                                                        zg7Var3.getNotificationCenter().k(183, wtbVar3, vtbVar3);
                                                        return;
                                                    default:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            xtb.G1(wtbVar3, vtbVar3, (TLRPC.TL_theme) tLObject3, zg7Var3.currentAccount, false);
                                                            zg7Var3.getNotificationCenter().k(182, wtbVar3, vtbVar3);
                                                            return;
                                                        }
                                                        zg7Var3.getNotificationCenter().k(183, wtbVar3, vtbVar3);
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        final zg7 zg7Var3 = zg7Var;
                                        final wtb wtbVar3 = wtbVar;
                                        final vtb vtbVar3 = vtbVar;
                                        ol.d3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                boolean z;
                                                byte b2 = r5;
                                                vtb vtbVar32 = vtbVar3;
                                                wtb wtbVar32 = wtbVar3;
                                                TLObject tLObject3 = tLObject2;
                                                zg7 zg7Var32 = zg7Var3;
                                                switch (b2) {
                                                    case 0:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            xtb.G1(wtbVar32, vtbVar32, (TLRPC.TL_theme) tLObject3, zg7Var32.currentAccount, false);
                                                            if (wtbVar32 == xtb.J) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            zg7Var32.h2(wtbVar32, vtbVar32, z);
                                                            zg7Var32.getNotificationCenter().k(182, wtbVar32, vtbVar32);
                                                            return;
                                                        }
                                                        zg7Var32.getNotificationCenter().k(183, wtbVar32, vtbVar32);
                                                        return;
                                                    default:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            xtb.G1(wtbVar32, vtbVar32, (TLRPC.TL_theme) tLObject3, zg7Var32.currentAccount, false);
                                                            zg7Var32.getNotificationCenter().k(182, wtbVar32, vtbVar32);
                                                            return;
                                                        }
                                                        zg7Var32.getNotificationCenter().k(183, wtbVar32, vtbVar32);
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
                    TL_account.createTheme createtheme = new TL_account.createTheme();
                    createtheme.document = tL_inputDocument;
                    createtheme.flags |= 4;
                    if (tL_theme != null && !TextUtils.isEmpty(tL_theme.slug)) {
                        str = tL_theme.slug;
                    }
                    createtheme.slug = str;
                    createtheme.title = l;
                    if (tL_inputThemeSettings != null) {
                        createtheme.settings = tL_inputThemeSettings;
                        createtheme.flags |= 8;
                    }
                    zg7Var.getConnectionsManager().sendRequest(createtheme, new RequestDelegate() {
                        @Override
                        public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                            switch (r4) {
                                case 0:
                                    final zg7 zg7Var2 = zg7Var;
                                    final wtb wtbVar2 = wtbVar;
                                    final vtb vtbVar2 = vtbVar;
                                    ol.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z;
                                            byte b2 = r5;
                                            vtb vtbVar32 = vtbVar2;
                                            wtb wtbVar32 = wtbVar2;
                                            TLObject tLObject3 = tLObject2;
                                            zg7 zg7Var32 = zg7Var2;
                                            switch (b2) {
                                                case 0:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        xtb.G1(wtbVar32, vtbVar32, (TLRPC.TL_theme) tLObject3, zg7Var32.currentAccount, false);
                                                        if (wtbVar32 == xtb.J) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        zg7Var32.h2(wtbVar32, vtbVar32, z);
                                                        zg7Var32.getNotificationCenter().k(182, wtbVar32, vtbVar32);
                                                        return;
                                                    }
                                                    zg7Var32.getNotificationCenter().k(183, wtbVar32, vtbVar32);
                                                    return;
                                                default:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        xtb.G1(wtbVar32, vtbVar32, (TLRPC.TL_theme) tLObject3, zg7Var32.currentAccount, false);
                                                        zg7Var32.getNotificationCenter().k(182, wtbVar32, vtbVar32);
                                                        return;
                                                    }
                                                    zg7Var32.getNotificationCenter().k(183, wtbVar32, vtbVar32);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    final zg7 zg7Var3 = zg7Var;
                                    final wtb wtbVar3 = wtbVar;
                                    final vtb vtbVar3 = vtbVar;
                                    ol.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z;
                                            byte b2 = r5;
                                            vtb vtbVar32 = vtbVar3;
                                            wtb wtbVar32 = wtbVar3;
                                            TLObject tLObject3 = tLObject2;
                                            zg7 zg7Var32 = zg7Var3;
                                            switch (b2) {
                                                case 0:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        xtb.G1(wtbVar32, vtbVar32, (TLRPC.TL_theme) tLObject3, zg7Var32.currentAccount, false);
                                                        if (wtbVar32 == xtb.J) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        zg7Var32.h2(wtbVar32, vtbVar32, z);
                                                        zg7Var32.getNotificationCenter().k(182, wtbVar32, vtbVar32);
                                                        return;
                                                    }
                                                    zg7Var32.getNotificationCenter().k(183, wtbVar32, vtbVar32);
                                                    return;
                                                default:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        xtb.G1(wtbVar32, vtbVar32, (TLRPC.TL_theme) tLObject3, zg7Var32.currentAccount, false);
                                                        zg7Var32.getNotificationCenter().k(182, wtbVar32, vtbVar32);
                                                        return;
                                                    }
                                                    zg7Var32.getNotificationCenter().k(183, wtbVar32, vtbVar32);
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
                ol.d3(new jl6(zg7Var, wtbVar, vtbVar, (byte) 21));
                return;
            case 11:
                zg7 zg7Var2 = (zg7) obj4;
                pd pdVar = (pd) obj5;
                er1 er1Var = (er1) obj3;
                e eVar = (e) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null) {
                    ol.d3(new cd7(zg7Var2, pdVar, er1Var, tLObject, eVar, bundle, (byte) 21));
                    return;
                }
                return;
            case 12:
                ol.d3(new cd7((Object) ((gr7) obj5), (Object) ((cu1) obj4), (Object) ((na6) obj3), (String) obj2, tLObject, (Object) ((CharacterStyle) obj), (byte) 23));
                return;
            case 13:
                ol.d3(new ve7((h58) obj5, tLObject, (String) obj4, (TLRPC.TL_secureRequiredType) obj3, (i58) obj2, tL_error, (tp4) obj));
                return;
            case 14:
                h3a h3aVar = (h3a) obj5;
                Activity activity = (Activity) obj4;
                pd pdVar2 = (pd) obj3;
                byte[] bArr2 = (byte[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tL_error == null) {
                    ol.d3(new cd7(h3aVar, activity, pdVar2, tLObject, bArr2, user, (byte) 29));
                    return;
                }
                h3aVar.f.clear();
                ol.d3(new e3a(h3aVar, activity, pdVar2, (byte) 1));
                return;
            case 15:
                h3a h3aVar2 = (h3a) obj5;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj4;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) obj3;
                TLRPC.Message message = (TLRPC.Message) obj2;
                t87 t87Var = (t87) obj;
                if (tL_error == null && (decryptedMessage.action instanceof TLRPC.TL_decryptedMessageActionNotifyLayer)) {
                    TLRPC.EncryptedChat a1 = h3aVar2.getMessagesController().a1(Integer.valueOf(encryptedChat2.id));
                    if (a1 == null) {
                        encryptedChat = encryptedChat2;
                    } else {
                        encryptedChat = a1;
                    }
                    byte[] bArr3 = encryptedChat.key_hash;
                    if (bArr3 == null) {
                        byte[] bArr4 = encryptedChat.auth_key;
                        Typeface typeface = ol.a;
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
                            h3aVar2.getMessagesStorage().X1(encryptedChat);
                        } catch (Throwable th) {
                            ve4.g(th, true);
                        }
                    }
                    h3aVar2.a.remove(Integer.valueOf(encryptedChat.id));
                    int i4 = encryptedChat.layer;
                    Typeface typeface2 = ol.a;
                    encryptedChat.layer = (i4 & (-65536)) | 151;
                    pj7 messagesStorage = h3aVar2.getMessagesStorage();
                    messagesStorage.a.c(new oh7(messagesStorage, encryptedChat, (byte) 2));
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
                    if (t87Var != null) {
                        TLRPC.EncryptedFile encryptedFile = messages_sentencryptedmessage.file;
                        if (encryptedFile instanceof TLRPC.TL_encryptedFile) {
                            TLRPC.Message message2 = t87Var.k;
                            TLRPC.MessageMedia messageMedia = message2.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (photo = messageMedia.photo) != null) {
                                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) z00.g(1, photo.sizes);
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
                                File file = new File(qe4.A(4), str4.concat(".jpg"));
                                h3aVar2.getFileLoader().getClass();
                                file.renameTo(qe4.J(photoSize));
                                cr5.z().O(str4, photoSize.location.volume_id + "_" + photoSize.location.local_id, dr5.i(photoSize, message2.media.photo), true);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(message2);
                                h3aVar2.getMessagesStorage().k1(arrayList, false, true, false, 0, false, 0, 0L);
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
                                ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                                document3.thumbs = arrayList2;
                                document3.dc_id = encryptedFile.dc_id;
                                if (arrayList2.isEmpty()) {
                                    TLRPC.TL_photoSizeEmpty tL_photoSizeEmpty = new TLRPC.TL_photoSizeEmpty();
                                    tL_photoSizeEmpty.type = "s";
                                    message2.media.document.thumbs.add(tL_photoSizeEmpty);
                                }
                                String str5 = message2.attachPath;
                                if (str5 != null && str5.startsWith(qe4.A(4).getAbsolutePath())) {
                                    File file2 = new File(message2.attachPath);
                                    qe4 fileLoader = h3aVar2.getFileLoader();
                                    TLRPC.Document document4 = message2.media.document;
                                    fileLoader.getClass();
                                    if (file2.renameTo(qe4.J(document4))) {
                                        t87Var.z0 = t87Var.y0;
                                        t87Var.y0 = false;
                                        message2.attachPath = "";
                                    }
                                }
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(message2);
                                h3aVar2.getMessagesStorage().k1(arrayList3, false, true, false, 0, false, 0, 0L);
                            }
                            i = t87Var.o1();
                        }
                    }
                    h3aVar2.getMessagesStorage().a.c(new v76(h3aVar2, message, messages_sentencryptedmessage, i, (byte) 26));
                    return;
                }
                h3aVar2.getMessagesStorage().N0(0, message);
                ol.d3(new ap9(h3aVar2, message, (byte) 21));
                return;
            case 16:
                ol.d3(new d7a((n7a) obj5, tL_error, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TLRPC.User) obj3, (TwoStepVerificationActivity) obj2, (TLRPC.TL_channels_editCreator) obj, (byte) 0));
                return;
            case 17:
                ol.d3(new d7a((dda) obj5, tLObject, (TLRPC.InputMedia) obj4, (pca) obj3, (String) obj2, (t87) obj, (byte) 3));
                return;
            case 18:
                ol.d3(new ve7((c3b) obj5, tLObject, (t87) obj4, (TLRPC.InputInvoice) obj3, (qic) obj2, (b41) obj, tL_error));
                return;
            case 19:
                ol.d3(new d7a((nab) obj5, tLObject, (EditTextBoldCursor) obj4, (TextView) obj3, (TextView) obj2, (int[]) obj, (byte) 11));
                return;
            default:
                ol.d3(new d7a((int[]) obj5, tLObject, (zg7) obj4, (TLRPC.User[]) obj3, (h3d) obj2, (o62) obj, (byte) 16));
                return;
        }
    }

    public fo0(zg7 zg7Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.e = obj;
        this.c = obj2;
        this.d = obj3;
        this.f = obj4;
    }

    public fo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
