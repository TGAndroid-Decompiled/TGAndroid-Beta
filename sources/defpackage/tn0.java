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
public final class tn0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public tn0(q2a q2aVar, TLRPC.DecryptedMessage decryptedMessage, TLRPC.EncryptedChat encryptedChat, TLRPC.Message message, a87 a87Var, String str) {
        this.a = (byte) 15;
        this.e = q2aVar;
        this.b = decryptedMessage;
        this.c = encryptedChat;
        this.d = message;
        this.f = a87Var;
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
                gl.d3(new ce7(tL_error, (shc) ((eo0) obj5), tLObject, (fg7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (shc) ((eo0) obj), (byte) 2));
                return;
            case 1:
                gl.d3(new ce7(tL_error, (shc) obj5, tLObject, (fg7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (shc) obj, (byte) 3));
                return;
            case 2:
                gl.d3(new jc7(tLObject, (String[]) obj5, (FrameLayout) obj4, (t96) obj3, (yx0) obj2, (ysb) obj, (byte) 5));
                return;
            case 3:
                gl.d3(new jc7((Object) ((ov1) obj5), (Object) ((qq1) obj4), (Object) ((yc2) obj3), (String) obj2, tLObject, (Object) ((CharacterStyle) obj), (byte) 7));
                return;
            case 4:
                gl.d3(new ce7((jr7) ((ov1) obj5), tL_error, (TLObject) obj4, (Object) tLObject, (Object) ((dn1) obj3), (Object) ((String) obj2), (Object) ((qq1) obj), (byte) 6));
                return;
            case 5:
                gl.d3(new ce7((yu1) obj5, (hd) obj4, tLObject, (HashSet) obj3, (TLRPC.TL_inputGroupCallInviteMessage) obj2, (a87) obj, tL_error));
                return;
            case 6:
                String str2 = LaunchActivity.C1;
                gl.d3(new ce7((LaunchActivity) obj5, (hd) obj4, tL_error, (String) obj3, (Bundle) obj2, tLObject, (TL_account.sendConfirmPhoneCode) obj));
                return;
            case 7:
                gk6 gk6Var = (gk6) obj5;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj4;
                Purchase purchase = (Purchase) obj3;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj2;
                f95 f95Var = (f95) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = fg7.z0(updates, TL_update.TL_updateSentPhoneCode.class);
                    int size = z0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = z0.get(i2);
                        i2++;
                        gl.d3(new vv5(gk6Var, tL_inputStorePaymentAuthCode, (TL_update.TL_updateSentPhoneCode) obj6, (byte) 29));
                    }
                    gk6Var.w.getMessagesController().Y3(updates, false);
                    ni0.h().d(purchase, tL_payments_canPurchaseStore.purpose, null);
                    gl.d3(new ck6(gk6Var, (byte) 4));
                    return;
                } else if (tL_error != null) {
                    gl.d3(new ac6(f95Var, (byte) 12));
                    return;
                } else {
                    return;
                }
            case 8:
                gl.d3(new ce7((jr7) ((xk6) obj5), tL_error, tLObject, (Object) ((Bundle) obj4), (Object) ((String) obj3), (Object) ((vn3) obj2), (Object) ((TLObject) obj), (byte) 14));
                return;
            case 9:
                gl.d3(new jc7(tL_error, (Context) obj5, (ysb) obj4, (o51) obj3, (c71) obj2, (Runnable) obj, (byte) 20));
                return;
            case 10:
                final fg7 fg7Var = (fg7) obj4;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) obj5;
                final btb btbVar = (btb) obj3;
                TLRPC.TL_inputThemeSettings tL_inputThemeSettings = (TLRPC.TL_inputThemeSettings) obj2;
                final atb atbVar = (atb) obj;
                if (tL_theme != null) {
                    l = tL_theme.title;
                } else {
                    l = btbVar.l();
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
                        fg7Var.getConnectionsManager().sendRequest(updatetheme, new RequestDelegate() {
                            @Override
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (r4) {
                                    case 0:
                                        final fg7 fg7Var2 = fg7Var;
                                        final btb btbVar2 = btbVar;
                                        final atb atbVar2 = atbVar;
                                        gl.d3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                boolean z;
                                                byte b2 = r5;
                                                atb atbVar3 = atbVar2;
                                                btb btbVar3 = btbVar2;
                                                TLObject tLObject3 = tLObject2;
                                                fg7 fg7Var3 = fg7Var2;
                                                switch (b2) {
                                                    case 0:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            ctb.G1(btbVar3, atbVar3, (TLRPC.TL_theme) tLObject3, fg7Var3.currentAccount, false);
                                                            if (btbVar3 == ctb.J) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            fg7Var3.h2(btbVar3, atbVar3, z);
                                                            fg7Var3.getNotificationCenter().k(182, btbVar3, atbVar3);
                                                            return;
                                                        }
                                                        fg7Var3.getNotificationCenter().k(183, btbVar3, atbVar3);
                                                        return;
                                                    default:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            ctb.G1(btbVar3, atbVar3, (TLRPC.TL_theme) tLObject3, fg7Var3.currentAccount, false);
                                                            fg7Var3.getNotificationCenter().k(182, btbVar3, atbVar3);
                                                            return;
                                                        }
                                                        fg7Var3.getNotificationCenter().k(183, btbVar3, atbVar3);
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        final fg7 fg7Var3 = fg7Var;
                                        final btb btbVar3 = btbVar;
                                        final atb atbVar3 = atbVar;
                                        gl.d3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                boolean z;
                                                byte b2 = r5;
                                                atb atbVar32 = atbVar3;
                                                btb btbVar32 = btbVar3;
                                                TLObject tLObject3 = tLObject2;
                                                fg7 fg7Var32 = fg7Var3;
                                                switch (b2) {
                                                    case 0:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            ctb.G1(btbVar32, atbVar32, (TLRPC.TL_theme) tLObject3, fg7Var32.currentAccount, false);
                                                            if (btbVar32 == ctb.J) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            fg7Var32.h2(btbVar32, atbVar32, z);
                                                            fg7Var32.getNotificationCenter().k(182, btbVar32, atbVar32);
                                                            return;
                                                        }
                                                        fg7Var32.getNotificationCenter().k(183, btbVar32, atbVar32);
                                                        return;
                                                    default:
                                                        if (tLObject3 instanceof TLRPC.TL_theme) {
                                                            ctb.G1(btbVar32, atbVar32, (TLRPC.TL_theme) tLObject3, fg7Var32.currentAccount, false);
                                                            fg7Var32.getNotificationCenter().k(182, btbVar32, atbVar32);
                                                            return;
                                                        }
                                                        fg7Var32.getNotificationCenter().k(183, btbVar32, atbVar32);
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
                    fg7Var.getConnectionsManager().sendRequest(createtheme, new RequestDelegate() {
                        @Override
                        public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                            switch (r4) {
                                case 0:
                                    final fg7 fg7Var2 = fg7Var;
                                    final btb btbVar2 = btbVar;
                                    final atb atbVar2 = atbVar;
                                    gl.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z;
                                            byte b2 = r5;
                                            atb atbVar32 = atbVar2;
                                            btb btbVar32 = btbVar2;
                                            TLObject tLObject3 = tLObject2;
                                            fg7 fg7Var32 = fg7Var2;
                                            switch (b2) {
                                                case 0:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        ctb.G1(btbVar32, atbVar32, (TLRPC.TL_theme) tLObject3, fg7Var32.currentAccount, false);
                                                        if (btbVar32 == ctb.J) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        fg7Var32.h2(btbVar32, atbVar32, z);
                                                        fg7Var32.getNotificationCenter().k(182, btbVar32, atbVar32);
                                                        return;
                                                    }
                                                    fg7Var32.getNotificationCenter().k(183, btbVar32, atbVar32);
                                                    return;
                                                default:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        ctb.G1(btbVar32, atbVar32, (TLRPC.TL_theme) tLObject3, fg7Var32.currentAccount, false);
                                                        fg7Var32.getNotificationCenter().k(182, btbVar32, atbVar32);
                                                        return;
                                                    }
                                                    fg7Var32.getNotificationCenter().k(183, btbVar32, atbVar32);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    final fg7 fg7Var3 = fg7Var;
                                    final btb btbVar3 = btbVar;
                                    final atb atbVar3 = atbVar;
                                    gl.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z;
                                            byte b2 = r5;
                                            atb atbVar32 = atbVar3;
                                            btb btbVar32 = btbVar3;
                                            TLObject tLObject3 = tLObject2;
                                            fg7 fg7Var32 = fg7Var3;
                                            switch (b2) {
                                                case 0:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        ctb.G1(btbVar32, atbVar32, (TLRPC.TL_theme) tLObject3, fg7Var32.currentAccount, false);
                                                        if (btbVar32 == ctb.J) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        fg7Var32.h2(btbVar32, atbVar32, z);
                                                        fg7Var32.getNotificationCenter().k(182, btbVar32, atbVar32);
                                                        return;
                                                    }
                                                    fg7Var32.getNotificationCenter().k(183, btbVar32, atbVar32);
                                                    return;
                                                default:
                                                    if (tLObject3 instanceof TLRPC.TL_theme) {
                                                        ctb.G1(btbVar32, atbVar32, (TLRPC.TL_theme) tLObject3, fg7Var32.currentAccount, false);
                                                        fg7Var32.getNotificationCenter().k(182, btbVar32, atbVar32);
                                                        return;
                                                    }
                                                    fg7Var32.getNotificationCenter().k(183, btbVar32, atbVar32);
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
                gl.d3(new pk6(fg7Var, btbVar, atbVar, (byte) 21));
                return;
            case 11:
                fg7 fg7Var2 = (fg7) obj4;
                hd hdVar = (hd) obj5;
                rq1 rq1Var = (rq1) obj3;
                e eVar = (e) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null) {
                    gl.d3(new jc7(fg7Var2, hdVar, rq1Var, tLObject, eVar, bundle, (byte) 21));
                    return;
                }
                return;
            case 12:
                gl.d3(new jc7((Object) ((pq7) obj5), (Object) ((pt1) obj4), (Object) ((t96) obj3), (String) obj2, tLObject, (Object) ((CharacterStyle) obj), (byte) 23));
                return;
            case 13:
                gl.d3(new ce7((q48) obj5, tLObject, (String) obj4, (TLRPC.TL_secureRequiredType) obj3, (r48) obj2, tL_error, (ap4) obj));
                return;
            case 14:
                q2a q2aVar = (q2a) obj5;
                Activity activity = (Activity) obj4;
                hd hdVar2 = (hd) obj3;
                byte[] bArr2 = (byte[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tL_error == null) {
                    gl.d3(new jc7(q2aVar, activity, hdVar2, tLObject, bArr2, user, (byte) 29));
                    return;
                }
                q2aVar.f.clear();
                gl.d3(new n2a(q2aVar, activity, hdVar2, (byte) 1));
                return;
            case 15:
                q2a q2aVar2 = (q2a) obj5;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj4;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) obj3;
                TLRPC.Message message = (TLRPC.Message) obj2;
                a87 a87Var = (a87) obj;
                if (tL_error == null && (decryptedMessage.action instanceof TLRPC.TL_decryptedMessageActionNotifyLayer)) {
                    TLRPC.EncryptedChat a1 = q2aVar2.getMessagesController().a1(Integer.valueOf(encryptedChat2.id));
                    if (a1 == null) {
                        encryptedChat = encryptedChat2;
                    } else {
                        encryptedChat = a1;
                    }
                    byte[] bArr3 = encryptedChat.key_hash;
                    if (bArr3 == null) {
                        byte[] bArr4 = encryptedChat.auth_key;
                        Typeface typeface = gl.a;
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
                            q2aVar2.getMessagesStorage().X1(encryptedChat);
                        } catch (Throwable th) {
                            ae4.g(th, true);
                        }
                    }
                    q2aVar2.a.remove(Integer.valueOf(encryptedChat.id));
                    int i4 = encryptedChat.layer;
                    Typeface typeface2 = gl.a;
                    encryptedChat.layer = (i4 & (-65536)) | 151;
                    vi7 messagesStorage = q2aVar2.getMessagesStorage();
                    messagesStorage.a.c(new vg7(messagesStorage, encryptedChat, (byte) 2));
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
                    if (a87Var != null) {
                        TLRPC.EncryptedFile encryptedFile = messages_sentencryptedmessage.file;
                        if (encryptedFile instanceof TLRPC.TL_encryptedFile) {
                            TLRPC.Message message2 = a87Var.k;
                            TLRPC.MessageMedia messageMedia = message2.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (photo = messageMedia.photo) != null) {
                                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) m00.g(1, photo.sizes);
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
                                File file = new File(vd4.A(4), str4.concat(".jpg"));
                                q2aVar2.getFileLoader().getClass();
                                file.renameTo(vd4.J(photoSize));
                                iq5.z().N(str4, photoSize.location.volume_id + "_" + photoSize.location.local_id, jq5.i(photoSize, message2.media.photo), true);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(message2);
                                q2aVar2.getMessagesStorage().k1(arrayList, false, true, false, 0, false, 0, 0L);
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
                                if (str5 != null && str5.startsWith(vd4.A(4).getAbsolutePath())) {
                                    File file2 = new File(message2.attachPath);
                                    vd4 fileLoader = q2aVar2.getFileLoader();
                                    TLRPC.Document document4 = message2.media.document;
                                    fileLoader.getClass();
                                    if (file2.renameTo(vd4.J(document4))) {
                                        a87Var.z0 = a87Var.y0;
                                        a87Var.y0 = false;
                                        message2.attachPath = "";
                                    }
                                }
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(message2);
                                q2aVar2.getMessagesStorage().k1(arrayList3, false, true, false, 0, false, 0, 0L);
                            }
                            i = a87Var.o1();
                        }
                    }
                    q2aVar2.getMessagesStorage().a.c(new b76(q2aVar2, message, messages_sentencryptedmessage, i, (byte) 25));
                    return;
                }
                q2aVar2.getMessagesStorage().N0(0, message);
                gl.d3(new iq9(q2aVar2, message, (byte) 20));
                return;
            case 16:
                gl.d3(new m6a((w6a) obj5, tL_error, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TLRPC.User) obj3, (TwoStepVerificationActivity) obj2, (TLRPC.TL_channels_editCreator) obj, (byte) 0));
                return;
            case 17:
                gl.d3(new m6a((nca) obj5, tLObject, (TLRPC.InputMedia) obj4, (yba) obj3, (String) obj2, (a87) obj, (byte) 3));
                return;
            case 18:
                gl.d3(new ce7((i2b) obj5, tLObject, (a87) obj4, (TLRPC.InputInvoice) obj3, (shc) obj2, (p31) obj, tL_error));
                return;
            case 19:
                gl.d3(new m6a((t9b) obj5, tLObject, (EditTextBoldCursor) obj4, (TextView) obj3, (TextView) obj2, (int[]) obj, (byte) 11));
                return;
            default:
                gl.d3(new m6a((int[]) obj5, tLObject, (fg7) obj4, (TLRPC.User[]) obj3, (h2d) obj2, (b62) obj, (byte) 16));
                return;
        }
    }

    public tn0(fg7 fg7Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.e = obj;
        this.c = obj2;
        this.d = obj3;
        this.f = obj4;
    }

    public tn0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
