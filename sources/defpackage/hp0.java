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
public final class hp0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public hp0(y5a y5aVar, TLRPC.DecryptedMessage decryptedMessage, TLRPC.EncryptedChat encryptedChat, TLRPC.Message message, xa7 xa7Var, String str) {
        this.a = (byte) 14;
        this.e = y5aVar;
        this.b = decryptedMessage;
        this.c = encryptedChat;
        this.d = message;
        this.f = xa7Var;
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
                nm.h3(new xg7(tL_error, (d8f) ((rp0) obj5), tLObject, (gj7) obj4, (p4c) obj3, (e) obj2, (d8f) ((rp0) obj), (byte) 2));
                return;
            case 1:
                nm.h3(new xg7(tL_error, (d8f) obj5, tLObject, (gj7) obj4, (p4c) obj3, (e) obj2, (d8f) obj, (byte) 3));
                return;
            case 2:
                nm.h3(new jf7(tLObject, (String[]) obj5, (FrameLayout) obj4, (kd6) obj3, (dz0) obj2, (wie) obj, (byte) 5));
                return;
            case 3:
                nm.h3(new jf7((Object) ((yv1) obj5), (Object) ((kr1) obj4), (Object) ((od2) obj3), (String) obj2, tLObject, (Object) ((CharacterStyle) obj), (byte) 7));
                return;
            case 4:
                nm.h3(new xg7((yv1) obj5, tL_error, (TLObject) obj4, tLObject, (zn1) obj3, (String) obj2, (kr1) obj));
                return;
            case 5:
                nm.h3(new xg7((kv1) obj5, (ze) obj4, tLObject, (HashSet) obj3, (j4c) obj2, (xa7) obj, tL_error));
                return;
            case 6:
                String str2 = LaunchActivity.I1;
                nm.h3(new xg7((LaunchActivity) obj5, (ze) obj4, tL_error, (String) obj3, (Bundle) obj2, tLObject, (hmd) obj));
                return;
            case 7:
                zn6 zn6Var = (zn6) obj5;
                n8c n8cVar = (n8c) obj4;
                Purchase purchase = (Purchase) obj3;
                r4e r4eVar = (r4e) obj2;
                ke5 ke5Var = (ke5) obj;
                if (tLObject instanceof ezc) {
                    ezc ezcVar = (ezc) tLObject;
                    ArrayList A0 = gj7.A0(ezcVar, yxc.class);
                    int size = A0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = A0.get(i2);
                        i2++;
                        nm.h3(new in6((Object) zn6Var, (Object) n8cVar, (Object) ((yxc) obj6), (byte) 5));
                    }
                    zn6Var.w.getMessagesController().f4(ezcVar, false);
                    ck0.h().d(purchase, r4eVar.purpose, null);
                    nm.h3(new vn6(zn6Var, (byte) 4));
                    return;
                } else if (tL_error != null) {
                    nm.h3(new xy5(ke5Var, (byte) 24));
                    return;
                } else {
                    return;
                }
            case 8:
                nm.h3(new jf7(tL_error, (Context) obj5, (wie) obj4, (v61) obj3, (i81) obj2, (Runnable) obj, (byte) 22));
                return;
            case 9:
                final gj7 gj7Var = (gj7) obj4;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) obj5;
                final zie zieVar = (zie) obj3;
                x8c x8cVar = (x8c) obj2;
                final yie yieVar = (yie) obj;
                if (tL_theme != null) {
                    l = tL_theme.title;
                } else {
                    l = zieVar.l();
                }
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf > 0) {
                    l = l.substring(0, lastIndexOf);
                }
                if (tLObject != null) {
                    TLRPC.Document document2 = (TLRPC.Document) tLObject;
                    i3c i3cVar = new i3c((byte) 0);
                    i3cVar.access_hash = document2.access_hash;
                    i3cVar.id = document2.id;
                    i3cVar.file_reference = document2.file_reference;
                    if (tL_theme != null && tL_theme.creator) {
                        ?? tLMethod = new TLMethod();
                        ?? tLObject2 = new TLObject();
                        tLObject2.id = tL_theme.id;
                        tLObject2.access_hash = tL_theme.access_hash;
                        tLMethod.theme = tLObject2;
                        tLMethod.slug = tL_theme.slug;
                        tLMethod.title = l;
                        tLMethod.document = i3cVar;
                        if (x8cVar != null) {
                            ArrayList<x8c> arrayList = new ArrayList<>();
                            tLMethod.settings = arrayList;
                            arrayList.add(x8cVar);
                        }
                        tLMethod.format = "android";
                        gj7Var.getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
                            @Override
                            public final void run(final TLObject tLObject3, TLRPC.TL_error tL_error2) {
                                switch (r4) {
                                    case 0:
                                        final gj7 gj7Var2 = gj7Var;
                                        final zie zieVar2 = zieVar;
                                        final yie yieVar2 = yieVar;
                                        nm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                boolean z;
                                                byte b2 = r5;
                                                yie yieVar3 = yieVar2;
                                                zie zieVar3 = zieVar2;
                                                TLObject tLObject4 = tLObject3;
                                                gj7 gj7Var3 = gj7Var2;
                                                switch (b2) {
                                                    case 0:
                                                        if (tLObject4 instanceof TLRPC.TL_theme) {
                                                            aje.I1(zieVar3, yieVar3, (TLRPC.TL_theme) tLObject4, gj7Var3.currentAccount, false);
                                                            if (zieVar3 == aje.J) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            gj7Var3.l2(zieVar3, yieVar3, z);
                                                            gj7Var3.getNotificationCenter().k(184, zieVar3, yieVar3);
                                                            return;
                                                        }
                                                        gj7Var3.getNotificationCenter().k(185, zieVar3, yieVar3);
                                                        return;
                                                    default:
                                                        if (tLObject4 instanceof TLRPC.TL_theme) {
                                                            aje.I1(zieVar3, yieVar3, (TLRPC.TL_theme) tLObject4, gj7Var3.currentAccount, false);
                                                            gj7Var3.getNotificationCenter().k(184, zieVar3, yieVar3);
                                                            return;
                                                        }
                                                        gj7Var3.getNotificationCenter().k(185, zieVar3, yieVar3);
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        final gj7 gj7Var3 = gj7Var;
                                        final zie zieVar3 = zieVar;
                                        final yie yieVar3 = yieVar;
                                        nm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                boolean z;
                                                byte b2 = r5;
                                                yie yieVar32 = yieVar3;
                                                zie zieVar32 = zieVar3;
                                                TLObject tLObject4 = tLObject3;
                                                gj7 gj7Var32 = gj7Var3;
                                                switch (b2) {
                                                    case 0:
                                                        if (tLObject4 instanceof TLRPC.TL_theme) {
                                                            aje.I1(zieVar32, yieVar32, (TLRPC.TL_theme) tLObject4, gj7Var32.currentAccount, false);
                                                            if (zieVar32 == aje.J) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            gj7Var32.l2(zieVar32, yieVar32, z);
                                                            gj7Var32.getNotificationCenter().k(184, zieVar32, yieVar32);
                                                            return;
                                                        }
                                                        gj7Var32.getNotificationCenter().k(185, zieVar32, yieVar32);
                                                        return;
                                                    default:
                                                        if (tLObject4 instanceof TLRPC.TL_theme) {
                                                            aje.I1(zieVar32, yieVar32, (TLRPC.TL_theme) tLObject4, gj7Var32.currentAccount, false);
                                                            gj7Var32.getNotificationCenter().k(184, zieVar32, yieVar32);
                                                            return;
                                                        }
                                                        gj7Var32.getNotificationCenter().k(185, zieVar32, yieVar32);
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
                    tLMethod2.document = i3cVar;
                    if (tL_theme != null && !TextUtils.isEmpty(tL_theme.slug)) {
                        str = tL_theme.slug;
                    }
                    tLMethod2.slug = str;
                    tLMethod2.title = l;
                    if (x8cVar != null) {
                        ArrayList<x8c> arrayList2 = new ArrayList<>();
                        tLMethod2.settings = arrayList2;
                        arrayList2.add(x8cVar);
                    }
                    gj7Var.getConnectionsManager().sendRequest(tLMethod2, new RequestDelegate() {
                        @Override
                        public final void run(final TLObject tLObject3, TLRPC.TL_error tL_error2) {
                            switch (r4) {
                                case 0:
                                    final gj7 gj7Var2 = gj7Var;
                                    final zie zieVar2 = zieVar;
                                    final yie yieVar2 = yieVar;
                                    nm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z;
                                            byte b2 = r5;
                                            yie yieVar32 = yieVar2;
                                            zie zieVar32 = zieVar2;
                                            TLObject tLObject4 = tLObject3;
                                            gj7 gj7Var32 = gj7Var2;
                                            switch (b2) {
                                                case 0:
                                                    if (tLObject4 instanceof TLRPC.TL_theme) {
                                                        aje.I1(zieVar32, yieVar32, (TLRPC.TL_theme) tLObject4, gj7Var32.currentAccount, false);
                                                        if (zieVar32 == aje.J) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        gj7Var32.l2(zieVar32, yieVar32, z);
                                                        gj7Var32.getNotificationCenter().k(184, zieVar32, yieVar32);
                                                        return;
                                                    }
                                                    gj7Var32.getNotificationCenter().k(185, zieVar32, yieVar32);
                                                    return;
                                                default:
                                                    if (tLObject4 instanceof TLRPC.TL_theme) {
                                                        aje.I1(zieVar32, yieVar32, (TLRPC.TL_theme) tLObject4, gj7Var32.currentAccount, false);
                                                        gj7Var32.getNotificationCenter().k(184, zieVar32, yieVar32);
                                                        return;
                                                    }
                                                    gj7Var32.getNotificationCenter().k(185, zieVar32, yieVar32);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    final gj7 gj7Var3 = gj7Var;
                                    final zie zieVar3 = zieVar;
                                    final yie yieVar3 = yieVar;
                                    nm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z;
                                            byte b2 = r5;
                                            yie yieVar32 = yieVar3;
                                            zie zieVar32 = zieVar3;
                                            TLObject tLObject4 = tLObject3;
                                            gj7 gj7Var32 = gj7Var3;
                                            switch (b2) {
                                                case 0:
                                                    if (tLObject4 instanceof TLRPC.TL_theme) {
                                                        aje.I1(zieVar32, yieVar32, (TLRPC.TL_theme) tLObject4, gj7Var32.currentAccount, false);
                                                        if (zieVar32 == aje.J) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        gj7Var32.l2(zieVar32, yieVar32, z);
                                                        gj7Var32.getNotificationCenter().k(184, zieVar32, yieVar32);
                                                        return;
                                                    }
                                                    gj7Var32.getNotificationCenter().k(185, zieVar32, yieVar32);
                                                    return;
                                                default:
                                                    if (tLObject4 instanceof TLRPC.TL_theme) {
                                                        aje.I1(zieVar32, yieVar32, (TLRPC.TL_theme) tLObject4, gj7Var32.currentAccount, false);
                                                        gj7Var32.getNotificationCenter().k(184, zieVar32, yieVar32);
                                                        return;
                                                    }
                                                    gj7Var32.getNotificationCenter().k(185, zieVar32, yieVar32);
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
                nm.h3(new in6(gj7Var, zieVar, yieVar, (byte) 26));
                return;
            case 10:
                gj7 gj7Var2 = (gj7) obj4;
                ze zeVar = (ze) obj5;
                lr1 lr1Var = (lr1) obj3;
                e eVar = (e) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null) {
                    nm.h3(new jf7(gj7Var2, zeVar, lr1Var, tLObject, eVar, bundle, (byte) 23));
                    return;
                }
                return;
            case 11:
                nm.h3(new jf7((Object) ((gu7) obj5), (Object) ((bu1) obj4), (Object) ((kd6) obj3), (String) obj2, tLObject, (Object) ((CharacterStyle) obj), (byte) 24));
                return;
            case 12:
                nm.h3(new xg7((c98) obj5, tLObject, (String) obj4, (cnc) obj3, (l01) obj2, tL_error, (jf4) obj));
                return;
            case 13:
                y5a y5aVar = (y5a) obj5;
                Activity activity = (Activity) obj4;
                ze zeVar2 = (ze) obj3;
                byte[] bArr2 = (byte[]) obj2;
                qzc qzcVar = (qzc) obj;
                if (tL_error == null) {
                    nm.h3(new p1a(y5aVar, activity, zeVar2, tLObject, bArr2, qzcVar, (byte) 2));
                    return;
                }
                y5aVar.f.clear();
                nm.h3(new u5a(y5aVar, activity, zeVar2, (byte) 1));
                return;
            case 14:
                y5a y5aVar2 = (y5a) obj5;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj4;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) obj3;
                TLRPC.Message message = (TLRPC.Message) obj2;
                xa7 xa7Var = (xa7) obj;
                if (tL_error == null && (decryptedMessage.action instanceof TLRPC.TL_decryptedMessageActionNotifyLayer)) {
                    TLRPC.EncryptedChat c1 = y5aVar2.getMessagesController().c1(Integer.valueOf(encryptedChat2.id));
                    if (c1 == null) {
                        encryptedChat = encryptedChat2;
                    } else {
                        encryptedChat = c1;
                    }
                    byte[] bArr3 = encryptedChat.key_hash;
                    if (bArr3 == null) {
                        byte[] bArr4 = encryptedChat.auth_key;
                        Typeface typeface = nm.a;
                        byte[] bArr5 = new byte[16];
                        System.arraycopy(Utilities.n(bArr4), 0, bArr5, 0, 16);
                        encryptedChat.key_hash = bArr5;
                        bArr3 = bArr5;
                    }
                    if (bArr3.length == 16) {
                        try {
                            byte[] o = Utilities.o(bArr.length, encryptedChat2.auth_key, 0);
                            byte[] bArr6 = new byte[36];
                            System.arraycopy(encryptedChat2.key_hash, 0, bArr6, 0, 16);
                            System.arraycopy(o, 0, bArr6, 16, 20);
                            encryptedChat.key_hash = bArr6;
                            y5aVar2.getMessagesStorage().b2(encryptedChat);
                        } catch (Throwable th) {
                            tg4.g(th, true);
                        }
                    }
                    y5aVar2.a.remove(Integer.valueOf(encryptedChat.id));
                    int i3 = encryptedChat.layer;
                    Typeface typeface2 = nm.a;
                    encryptedChat.layer = (i3 & (-65536)) | 151;
                    xl7 messagesStorage = y5aVar2.getMessagesStorage();
                    messagesStorage.a.b(new tj7(messagesStorage, encryptedChat, (byte) 2));
                }
                if (tL_error == null) {
                    String str3 = message.attachPath;
                    udd uddVar = (udd) tLObject;
                    ibc ibcVar = message.action;
                    if (ibcVar instanceof TLRPC.TL_messageEncryptedAction) {
                        TLRPC.DecryptedMessageAction decryptedMessageAction = ibcVar.encryptedAction;
                        if ((decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) || (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                            message.date = uddVar.date;
                        }
                    }
                    if (xa7Var != null) {
                        mzb mzbVar = uddVar.file;
                        if (mzbVar instanceof nzb) {
                            TLRPC.Message message2 = xa7Var.k;
                            TLRPC.MessageMedia messageMedia = message2.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (photo = messageMedia.photo) != null) {
                                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) h50.g(1, photo.sizes);
                                String str4 = photoSize.location.volume_id + "_" + photoSize.location.local_id;
                                TLRPC.TL_fileEncryptedLocation tL_fileEncryptedLocation = new TLRPC.TL_fileEncryptedLocation();
                                photoSize.location = tL_fileEncryptedLocation;
                                TLRPC.DecryptedMessageMedia decryptedMessageMedia = decryptedMessage.media;
                                tL_fileEncryptedLocation.key = decryptedMessageMedia.key;
                                tL_fileEncryptedLocation.iv = decryptedMessageMedia.iv;
                                tL_fileEncryptedLocation.dc_id = mzbVar.dc_id;
                                tL_fileEncryptedLocation.volume_id = mzbVar.id;
                                tL_fileEncryptedLocation.secret = mzbVar.access_hash;
                                tL_fileEncryptedLocation.local_id = mzbVar.key_fingerprint;
                                File file = new File(og4.B(4), str4.concat(".jpg"));
                                y5aVar2.getFileLoader().getClass();
                                file.renameTo(og4.L(photoSize));
                                xt5.z().O(str4, photoSize.location.volume_id + "_" + photoSize.location.local_id, yt5.i(photoSize, message2.media.photo), true);
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(message2);
                                y5aVar2.getMessagesStorage().o1(arrayList3, false, true, false, 0, false, 0, 0L);
                            } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (document = messageMedia.document) != null) {
                                messageMedia.document = new TLRPC.TL_documentEncrypted();
                                TLRPC.Document document3 = message2.media.document;
                                document3.id = mzbVar.id;
                                document3.access_hash = mzbVar.access_hash;
                                document3.date = document.date;
                                document3.attributes = document.attributes;
                                document3.mime_type = document.mime_type;
                                document3.size = mzbVar.size;
                                TLRPC.DecryptedMessageMedia decryptedMessageMedia2 = decryptedMessage.media;
                                document3.key = decryptedMessageMedia2.key;
                                document3.iv = decryptedMessageMedia2.iv;
                                ArrayList<TLRPC.PhotoSize> arrayList4 = document.thumbs;
                                document3.thumbs = arrayList4;
                                document3.dc_id = mzbVar.dc_id;
                                if (arrayList4.isEmpty()) {
                                    TLRPC.TL_photoSizeEmpty tL_photoSizeEmpty = new TLRPC.TL_photoSizeEmpty();
                                    tL_photoSizeEmpty.type = "s";
                                    message2.media.document.thumbs.add(tL_photoSizeEmpty);
                                }
                                String str5 = message2.attachPath;
                                if (str5 != null && str5.startsWith(og4.B(4).getAbsolutePath())) {
                                    File file2 = new File(message2.attachPath);
                                    og4 fileLoader = y5aVar2.getFileLoader();
                                    TLRPC.Document document4 = message2.media.document;
                                    fileLoader.getClass();
                                    if (file2.renameTo(og4.L(document4))) {
                                        xa7Var.z0 = xa7Var.y0;
                                        xa7Var.y0 = false;
                                        message2.attachPath = "";
                                    }
                                }
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(message2);
                                y5aVar2.getMessagesStorage().o1(arrayList5, false, true, false, 0, false, 0, 0L);
                            }
                            i = xa7Var.t1();
                        }
                    }
                    y5aVar2.getMessagesStorage().a.b(new ua6(y5aVar2, message, uddVar, i, (byte) 27));
                    return;
                }
                y5aVar2.getMessagesStorage().R0(0, message);
                nm.h3(new or9(y5aVar2, message, (byte) 22));
                return;
            case 15:
                nm.h3(new p1a((daa) obj5, tL_error, (y2c) obj4, (qzc) obj3, (TwoStepVerificationActivity) obj2, (mqd) obj, (byte) 3));
                return;
            case 16:
                nm.h3(new p1a((vfa) obj5, tLObject, (TLRPC.InputMedia) obj4, (hfa) obj3, (String) obj2, (xa7) obj, (byte) 6));
                return;
            case 17:
                nm.h3(new xg7((o5b) obj5, tLObject, (xa7) obj4, (l4c) obj3, (d8f) obj2, (u41) obj, tL_error));
                return;
            case 18:
                nm.h3(new p1a((tcb) obj5, tLObject, (EditTextBoldCursor) obj4, (TextView) obj3, (TextView) obj2, (int[]) obj, (byte) 14));
                return;
            default:
                nm.h3(new p1a((int[]) obj5, tLObject, (gj7) obj4, (qzc[]) obj3, (iuf) obj2, (m62) obj, (byte) 19));
                return;
        }
    }

    public hp0(gj7 gj7Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.e = obj;
        this.c = obj2;
        this.d = obj3;
        this.f = obj4;
    }

    public hp0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
