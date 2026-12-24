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
public final class hq0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public hq0(bga bgaVar, TLRPC.DecryptedMessage decryptedMessage, TLRPC.EncryptedChat encryptedChat, TLRPC.Message message, fi7 fi7Var, String str) {
        this.a = (byte) 14;
        this.e = bgaVar;
        this.b = decryptedMessage;
        this.c = encryptedChat;
        this.d = message;
        this.f = fi7Var;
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
                cn.g3(new lo7(tL_error, (kyc) ((sq0) obj5), tLObject, (pq7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (kyc) ((sq0) obj), (byte) 2));
                return;
            case 1:
                cn.g3(new lo7(tL_error, (kyc) obj5, tLObject, (pq7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (kyc) obj, (byte) 3));
                return;
            case 2:
                cn.g3(new gm7(tLObject, (String[]) obj5, (FrameLayout) obj4, (vj6) obj3, (i01) obj2, (h8c) obj, (byte) 5));
                return;
            case 3:
                cn.g3(new gm7((Object) ((yx1) obj5), (Object) ((ct1) obj4), (Object) ((eg2) obj3), (String) obj2, tLObject, (Object) ((CharacterStyle) obj), (byte) 7));
                return;
            case 4:
                cn.g3(new lo7((yx1) obj5, tL_error, (TLObject) obj4, tLObject, (qp1) obj3, (String) obj2, (ct1) obj));
                return;
            case 5:
                cn.g3(new lo7((ix1) obj5, (ef) obj4, tLObject, (HashSet) obj3, (TLRPC.TL_inputGroupCallInviteMessage) obj2, (fi7) obj, tL_error));
                return;
            case 6:
                String str2 = LaunchActivity.J1;
                cn.g3(new lo7((LaunchActivity) obj5, (ef) obj4, tL_error, (String) obj3, (Bundle) obj2, tLObject, (TLMethod_account_sendConfirmPhoneCode) obj));
                return;
            case 7:
                nu6 nu6Var = (nu6) obj5;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj4;
                Purchase purchase = (Purchase) obj3;
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = (TLMethod_payments_canPurchaseStore) obj2;
                xi5 xi5Var = (xi5) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = pq7.z0(updates, TL_update.TL_updateSentPhoneCode.class);
                    int size = z0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = z0.get(i2);
                        i2++;
                        cn.g3(new yt6(nu6Var, tL_inputStorePaymentAuthCode, (TL_update.TL_updateSentPhoneCode) obj6, (byte) 5));
                    }
                    nu6Var.w.getMessagesController().d4(updates, false);
                    yk0.h().d(purchase, tLMethod_payments_canPurchaseStore.purpose, null);
                    cn.g3(new ju6(nu6Var, (byte) 4));
                    return;
                } else if (tL_error != null) {
                    cn.g3(new u46(xi5Var, (byte) 22));
                    return;
                } else {
                    return;
                }
            case 8:
                cn.g3(new gm7(tL_error, (Context) obj5, (h8c) obj4, (f81) obj3, (t91) obj2, (Runnable) obj, (byte) 22));
                return;
            case 9:
                final pq7 pq7Var = (pq7) obj4;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) obj5;
                final k8c k8cVar = (k8c) obj3;
                TLRPC.TL_inputThemeSettings tL_inputThemeSettings = (TLRPC.TL_inputThemeSettings) obj2;
                final j8c j8cVar = (j8c) obj;
                if (tL_theme != null) {
                    l = tL_theme.title;
                } else {
                    l = k8cVar.l();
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
                        pq7Var.getConnectionsManager().sendRequest(tLMethod_account_updateTheme, new RequestDelegate() {
                            @Override
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (r4) {
                                    case 0:
                                        final pq7 pq7Var2 = pq7Var;
                                        final k8c k8cVar2 = k8cVar;
                                        final j8c j8cVar2 = j8cVar;
                                        cn.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                boolean z;
                                                byte b2 = r5;
                                                j8c j8cVar3 = j8cVar2;
                                                k8c k8cVar3 = k8cVar2;
                                                TLObject tLObject3 = tLObject2;
                                                pq7 pq7Var3 = pq7Var2;
                                                switch (b2) {
                                                    case 0:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            l8c.I1(k8cVar3, j8cVar3, (TLRPC.TL_theme) tLObject3, pq7Var3.currentAccount, false);
                                                            if (k8cVar3 == l8c.J) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            pq7Var3.k2(k8cVar3, j8cVar3, z);
                                                            pq7Var3.getNotificationCenter().k(184, k8cVar3, j8cVar3);
                                                            return;
                                                        }
                                                        pq7Var3.getNotificationCenter().k(185, k8cVar3, j8cVar3);
                                                        return;
                                                    default:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            l8c.I1(k8cVar3, j8cVar3, (TLRPC.TL_theme) tLObject3, pq7Var3.currentAccount, false);
                                                            pq7Var3.getNotificationCenter().k(184, k8cVar3, j8cVar3);
                                                            return;
                                                        }
                                                        pq7Var3.getNotificationCenter().k(185, k8cVar3, j8cVar3);
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        final pq7 pq7Var3 = pq7Var;
                                        final k8c k8cVar3 = k8cVar;
                                        final j8c j8cVar3 = j8cVar;
                                        cn.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                boolean z;
                                                byte b2 = r5;
                                                j8c j8cVar32 = j8cVar3;
                                                k8c k8cVar32 = k8cVar3;
                                                TLObject tLObject3 = tLObject2;
                                                pq7 pq7Var32 = pq7Var3;
                                                switch (b2) {
                                                    case 0:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            l8c.I1(k8cVar32, j8cVar32, (TLRPC.TL_theme) tLObject3, pq7Var32.currentAccount, false);
                                                            if (k8cVar32 == l8c.J) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            pq7Var32.k2(k8cVar32, j8cVar32, z);
                                                            pq7Var32.getNotificationCenter().k(184, k8cVar32, j8cVar32);
                                                            return;
                                                        }
                                                        pq7Var32.getNotificationCenter().k(185, k8cVar32, j8cVar32);
                                                        return;
                                                    default:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            l8c.I1(k8cVar32, j8cVar32, (TLRPC.TL_theme) tLObject3, pq7Var32.currentAccount, false);
                                                            pq7Var32.getNotificationCenter().k(184, k8cVar32, j8cVar32);
                                                            return;
                                                        }
                                                        pq7Var32.getNotificationCenter().k(185, k8cVar32, j8cVar32);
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
                    pq7Var.getConnectionsManager().sendRequest(tLMethod_account_createTheme, new RequestDelegate() {
                        @Override
                        public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                            switch (r4) {
                                case 0:
                                    final pq7 pq7Var2 = pq7Var;
                                    final k8c k8cVar2 = k8cVar;
                                    final j8c j8cVar2 = j8cVar;
                                    cn.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z;
                                            byte b2 = r5;
                                            j8c j8cVar32 = j8cVar2;
                                            k8c k8cVar32 = k8cVar2;
                                            TLObject tLObject3 = tLObject2;
                                            pq7 pq7Var32 = pq7Var2;
                                            switch (b2) {
                                                case 0:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        l8c.I1(k8cVar32, j8cVar32, (TLRPC.TL_theme) tLObject3, pq7Var32.currentAccount, false);
                                                        if (k8cVar32 == l8c.J) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        pq7Var32.k2(k8cVar32, j8cVar32, z);
                                                        pq7Var32.getNotificationCenter().k(184, k8cVar32, j8cVar32);
                                                        return;
                                                    }
                                                    pq7Var32.getNotificationCenter().k(185, k8cVar32, j8cVar32);
                                                    return;
                                                default:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        l8c.I1(k8cVar32, j8cVar32, (TLRPC.TL_theme) tLObject3, pq7Var32.currentAccount, false);
                                                        pq7Var32.getNotificationCenter().k(184, k8cVar32, j8cVar32);
                                                        return;
                                                    }
                                                    pq7Var32.getNotificationCenter().k(185, k8cVar32, j8cVar32);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    final pq7 pq7Var3 = pq7Var;
                                    final k8c k8cVar3 = k8cVar;
                                    final j8c j8cVar3 = j8cVar;
                                    cn.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z;
                                            byte b2 = r5;
                                            j8c j8cVar32 = j8cVar3;
                                            k8c k8cVar32 = k8cVar3;
                                            TLObject tLObject3 = tLObject2;
                                            pq7 pq7Var32 = pq7Var3;
                                            switch (b2) {
                                                case 0:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        l8c.I1(k8cVar32, j8cVar32, (TLRPC.TL_theme) tLObject3, pq7Var32.currentAccount, false);
                                                        if (k8cVar32 == l8c.J) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        pq7Var32.k2(k8cVar32, j8cVar32, z);
                                                        pq7Var32.getNotificationCenter().k(184, k8cVar32, j8cVar32);
                                                        return;
                                                    }
                                                    pq7Var32.getNotificationCenter().k(185, k8cVar32, j8cVar32);
                                                    return;
                                                default:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        l8c.I1(k8cVar32, j8cVar32, (TLRPC.TL_theme) tLObject3, pq7Var32.currentAccount, false);
                                                        pq7Var32.getNotificationCenter().k(184, k8cVar32, j8cVar32);
                                                        return;
                                                    }
                                                    pq7Var32.getNotificationCenter().k(185, k8cVar32, j8cVar32);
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
                cn.g3(new yt6(pq7Var, k8cVar, j8cVar, (byte) 23));
                return;
            case 10:
                pq7 pq7Var2 = (pq7) obj4;
                ef efVar = (ef) obj5;
                dt1 dt1Var = (dt1) obj3;
                e eVar = (e) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null) {
                    cn.g3(new gm7(pq7Var2, efVar, dt1Var, tLObject, eVar, bundle, (byte) 23));
                    return;
                }
                return;
            case 11:
                cn.g3(new gm7((Object) ((r18) obj5), (Object) ((xv1) obj4), (Object) ((vj6) obj3), (String) obj2, tLObject, (Object) ((CharacterStyle) obj), (byte) 25));
                return;
            case 12:
                cn.g3(new lo7((ch8) obj5, tLObject, (String) obj4, (TLRPC.TL_secureRequiredType) obj3, (dh8) obj2, tL_error, (ct4) obj));
                return;
            case 13:
                bga bgaVar = (bga) obj5;
                Activity activity = (Activity) obj4;
                ef efVar2 = (ef) obj3;
                byte[] bArr2 = (byte[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tL_error == null) {
                    cn.g3(new nba(bgaVar, activity, efVar2, tLObject, bArr2, user, (byte) 2));
                    return;
                }
                bgaVar.f.clear();
                cn.g3(new xfa(bgaVar, activity, efVar2, (byte) 1));
                return;
            case 14:
                bga bgaVar2 = (bga) obj5;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj4;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) obj3;
                TLRPC.Message message = (TLRPC.Message) obj2;
                fi7 fi7Var = (fi7) obj;
                if (tL_error == null && (decryptedMessage.action instanceof TLRPC.TL_decryptedMessageActionNotifyLayer)) {
                    TLRPC.EncryptedChat b1 = bgaVar2.getMessagesController().b1(Integer.valueOf(encryptedChat2.id));
                    if (b1 == null) {
                        encryptedChat = encryptedChat2;
                    } else {
                        encryptedChat = b1;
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
                            bgaVar2.getMessagesStorage().a2(encryptedChat);
                        } catch (Throwable th) {
                            tk4.g(th, true);
                        }
                    }
                    bgaVar2.a.remove(Integer.valueOf(encryptedChat.id));
                    int i3 = encryptedChat.layer;
                    Typeface typeface2 = cn.a;
                    encryptedChat.layer = (i3 & (-65536)) | 151;
                    et7 messagesStorage = bgaVar2.getMessagesStorage();
                    messagesStorage.a.b(new er7(messagesStorage, encryptedChat, (byte) 2));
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
                    if (fi7Var != null) {
                        TLRPC.EncryptedFile encryptedFile = messages_sentencryptedmessage.file;
                        if (encryptedFile instanceof TLRPC.TL_encryptedFile) {
                            TLRPC.Message message2 = fi7Var.k;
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
                                File file = new File(ok4.B(4), str4.concat(".jpg"));
                                bgaVar2.getFileLoader().getClass();
                                file.renameTo(ok4.L(photoSize));
                                wz5.z().O(str4, photoSize.location.volume_id + "_" + photoSize.location.local_id, xz5.i(photoSize, message2.media.photo), true);
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(message2);
                                bgaVar2.getMessagesStorage().n1(arrayList3, false, true, false, 0, false, 0, 0L);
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
                                if (str5 != null && str5.startsWith(ok4.B(4).getAbsolutePath())) {
                                    File file2 = new File(message2.attachPath);
                                    ok4 fileLoader = bgaVar2.getFileLoader();
                                    TLRPC.Document document4 = message2.media.document;
                                    fileLoader.getClass();
                                    if (file2.renameTo(ok4.L(document4))) {
                                        fi7Var.z0 = fi7Var.y0;
                                        fi7Var.y0 = false;
                                        message2.attachPath = "";
                                    }
                                }
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(message2);
                                bgaVar2.getMessagesStorage().n1(arrayList5, false, true, false, 0, false, 0, 0L);
                            }
                            i = fi7Var.s1();
                        }
                    }
                    bgaVar2.getMessagesStorage().a.b(new dh6(bgaVar2, message, messages_sentencryptedmessage, i, (byte) 27));
                    return;
                }
                bgaVar2.getMessagesStorage().Q0(0, message);
                cn.g3(new hw9(bgaVar2, message, (byte) 27));
                return;
            case 15:
                cn.g3(new nba((nka) obj5, tL_error, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TLRPC.User) obj3, (TwoStepVerificationActivity) obj2, (TLMethod_channels_editCreator_layer222) obj, (byte) 3));
                return;
            case 16:
                cn.g3(new nba((eqa) obj5, tLObject, (TLRPC.InputMedia) obj4, (qpa) obj3, (String) obj2, (fi7) obj, (byte) 6));
                return;
            case 17:
                cn.g3(new lo7((ygb) obj5, tLObject, (fi7) obj4, (TLRPC.InputInvoice) obj3, (kyc) obj2, (d61) obj, tL_error));
                return;
            case 18:
                cn.g3(new nba((iob) obj5, tLObject, (EditTextBoldCursor) obj4, (TextView) obj3, (TextView) obj2, (int[]) obj, (byte) 14));
                return;
            default:
                cn.g3(new nba((int[]) obj5, tLObject, (pq7) obj4, (TLRPC.User[]) obj3, (rkd) obj2, (t82) obj, (byte) 19));
                return;
        }
    }

    public hq0(pq7 pq7Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.e = obj;
        this.c = obj2;
        this.d = obj3;
        this.f = obj4;
    }

    public hq0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
