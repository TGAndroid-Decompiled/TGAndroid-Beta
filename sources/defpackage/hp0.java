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

    public hp0(t7a t7aVar, TLRPC.DecryptedMessage decryptedMessage, TLRPC.EncryptedChat encryptedChat, TLRPC.Message message, dc7 dc7Var, String str) {
        this.a = (byte) 14;
        this.e = t7aVar;
        this.b = decryptedMessage;
        this.c = encryptedChat;
        this.d = message;
        this.f = dc7Var;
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
                nm.h3(new di7(tL_error, (ubf) ((rp0) obj5), tLObject, (mk7) obj4, (g7c) obj3, (e) obj2, (ubf) ((rp0) obj), (byte) 2));
                return;
            case 1:
                nm.h3(new di7(tL_error, (ubf) obj5, tLObject, (mk7) obj4, (g7c) obj3, (e) obj2, (ubf) obj, (byte) 3));
                return;
            case 2:
                nm.h3(new qg7(tLObject, (String[]) obj5, (FrameLayout) obj4, (od6) obj3, (dz0) obj2, (ule) obj, (byte) 5));
                return;
            case 3:
                nm.h3(new qg7((Object) ((yv1) obj5), (Object) ((mr1) obj4), (Object) ((pd2) obj3), (String) obj2, tLObject, (Object) ((CharacterStyle) obj), (byte) 7));
                return;
            case 4:
                nm.h3(new di7((yv1) obj5, tL_error, (TLObject) obj4, tLObject, (ao1) obj3, (String) obj2, (mr1) obj));
                return;
            case 5:
                nm.h3(new di7((kv1) obj5, (ze) obj4, tLObject, (HashSet) obj3, (a7c) obj2, (dc7) obj, tL_error));
                return;
            case 6:
                String str2 = LaunchActivity.I1;
                nm.h3(new di7((LaunchActivity) obj5, (ze) obj4, tL_error, (String) obj3, (Bundle) obj2, tLObject, (cpd) obj));
                return;
            case 7:
                uo6 uo6Var = (uo6) obj5;
                ebc ebcVar = (ebc) obj4;
                Purchase purchase = (Purchase) obj3;
                o7e o7eVar = (o7e) obj2;
                me5 me5Var = (me5) obj;
                if (tLObject instanceof y1d) {
                    y1d y1dVar = (y1d) tLObject;
                    ArrayList A0 = mk7.A0(y1dVar, r0d.class);
                    int size = A0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = A0.get(i2);
                        i2++;
                        nm.h3(new un6(uo6Var, ebcVar, (r0d) obj6, (byte) 6));
                    }
                    uo6Var.w.getMessagesController().d4(y1dVar, false);
                    ck0.h().d(purchase, o7eVar.purpose, null);
                    nm.h3(new qo6(uo6Var, (byte) 4));
                    return;
                } else if (tL_error != null) {
                    nm.h3(new yy5(me5Var, (byte) 26));
                    return;
                } else {
                    return;
                }
            case 8:
                nm.h3(new qg7(tL_error, (Context) obj5, (ule) obj4, (w61) obj3, (j81) obj2, (Runnable) obj, (byte) 22));
                return;
            case 9:
                final mk7 mk7Var = (mk7) obj4;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) obj5;
                final xle xleVar = (xle) obj3;
                obc obcVar = (obc) obj2;
                final wle wleVar = (wle) obj;
                if (tL_theme != null) {
                    l = tL_theme.title;
                } else {
                    l = xleVar.l();
                }
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf > 0) {
                    l = l.substring(0, lastIndexOf);
                }
                if (tLObject != null) {
                    TLRPC.Document document2 = (TLRPC.Document) tLObject;
                    z5c z5cVar = new z5c((byte) 0);
                    z5cVar.access_hash = document2.access_hash;
                    z5cVar.id = document2.id;
                    z5cVar.file_reference = document2.file_reference;
                    if (tL_theme != null && tL_theme.creator) {
                        ?? tLMethod = new TLMethod();
                        ?? tLObject2 = new TLObject();
                        tLObject2.id = tL_theme.id;
                        tLObject2.access_hash = tL_theme.access_hash;
                        tLMethod.theme = tLObject2;
                        tLMethod.slug = tL_theme.slug;
                        tLMethod.title = l;
                        tLMethod.document = z5cVar;
                        if (obcVar != null) {
                            ArrayList<obc> arrayList = new ArrayList<>();
                            tLMethod.settings = arrayList;
                            arrayList.add(obcVar);
                        }
                        tLMethod.format = "android";
                        mk7Var.getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
                            @Override
                            public final void run(final TLObject tLObject3, TLRPC.TL_error tL_error2) {
                                switch (r4) {
                                    case 0:
                                        final mk7 mk7Var2 = mk7Var;
                                        final xle xleVar2 = xleVar;
                                        final wle wleVar2 = wleVar;
                                        nm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                boolean z;
                                                byte b2 = r5;
                                                wle wleVar3 = wleVar2;
                                                xle xleVar3 = xleVar2;
                                                TLObject tLObject4 = tLObject3;
                                                mk7 mk7Var3 = mk7Var2;
                                                switch (b2) {
                                                    case 0:
                                                        if (tLObject4 instanceof TLRPC.TL_theme) {
                                                            yle.I1(xleVar3, wleVar3, (TLRPC.TL_theme) tLObject4, mk7Var3.currentAccount, false);
                                                            if (xleVar3 == yle.J) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            mk7Var3.l2(xleVar3, wleVar3, z);
                                                            mk7Var3.getNotificationCenter().k(184, xleVar3, wleVar3);
                                                            return;
                                                        }
                                                        mk7Var3.getNotificationCenter().k(185, xleVar3, wleVar3);
                                                        return;
                                                    default:
                                                        if (tLObject4 instanceof TLRPC.TL_theme) {
                                                            yle.I1(xleVar3, wleVar3, (TLRPC.TL_theme) tLObject4, mk7Var3.currentAccount, false);
                                                            mk7Var3.getNotificationCenter().k(184, xleVar3, wleVar3);
                                                            return;
                                                        }
                                                        mk7Var3.getNotificationCenter().k(185, xleVar3, wleVar3);
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        final mk7 mk7Var3 = mk7Var;
                                        final xle xleVar3 = xleVar;
                                        final wle wleVar3 = wleVar;
                                        nm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                boolean z;
                                                byte b2 = r5;
                                                wle wleVar32 = wleVar3;
                                                xle xleVar32 = xleVar3;
                                                TLObject tLObject4 = tLObject3;
                                                mk7 mk7Var32 = mk7Var3;
                                                switch (b2) {
                                                    case 0:
                                                        if (tLObject4 instanceof TLRPC.TL_theme) {
                                                            yle.I1(xleVar32, wleVar32, (TLRPC.TL_theme) tLObject4, mk7Var32.currentAccount, false);
                                                            if (xleVar32 == yle.J) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            mk7Var32.l2(xleVar32, wleVar32, z);
                                                            mk7Var32.getNotificationCenter().k(184, xleVar32, wleVar32);
                                                            return;
                                                        }
                                                        mk7Var32.getNotificationCenter().k(185, xleVar32, wleVar32);
                                                        return;
                                                    default:
                                                        if (tLObject4 instanceof TLRPC.TL_theme) {
                                                            yle.I1(xleVar32, wleVar32, (TLRPC.TL_theme) tLObject4, mk7Var32.currentAccount, false);
                                                            mk7Var32.getNotificationCenter().k(184, xleVar32, wleVar32);
                                                            return;
                                                        }
                                                        mk7Var32.getNotificationCenter().k(185, xleVar32, wleVar32);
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
                    tLMethod2.document = z5cVar;
                    if (tL_theme != null && !TextUtils.isEmpty(tL_theme.slug)) {
                        str = tL_theme.slug;
                    }
                    tLMethod2.slug = str;
                    tLMethod2.title = l;
                    if (obcVar != null) {
                        ArrayList<obc> arrayList2 = new ArrayList<>();
                        tLMethod2.settings = arrayList2;
                        arrayList2.add(obcVar);
                    }
                    mk7Var.getConnectionsManager().sendRequest(tLMethod2, new RequestDelegate() {
                        @Override
                        public final void run(final TLObject tLObject3, TLRPC.TL_error tL_error2) {
                            switch (r4) {
                                case 0:
                                    final mk7 mk7Var2 = mk7Var;
                                    final xle xleVar2 = xleVar;
                                    final wle wleVar2 = wleVar;
                                    nm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z;
                                            byte b2 = r5;
                                            wle wleVar32 = wleVar2;
                                            xle xleVar32 = xleVar2;
                                            TLObject tLObject4 = tLObject3;
                                            mk7 mk7Var32 = mk7Var2;
                                            switch (b2) {
                                                case 0:
                                                    if (tLObject4 instanceof TLRPC.TL_theme) {
                                                        yle.I1(xleVar32, wleVar32, (TLRPC.TL_theme) tLObject4, mk7Var32.currentAccount, false);
                                                        if (xleVar32 == yle.J) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        mk7Var32.l2(xleVar32, wleVar32, z);
                                                        mk7Var32.getNotificationCenter().k(184, xleVar32, wleVar32);
                                                        return;
                                                    }
                                                    mk7Var32.getNotificationCenter().k(185, xleVar32, wleVar32);
                                                    return;
                                                default:
                                                    if (tLObject4 instanceof TLRPC.TL_theme) {
                                                        yle.I1(xleVar32, wleVar32, (TLRPC.TL_theme) tLObject4, mk7Var32.currentAccount, false);
                                                        mk7Var32.getNotificationCenter().k(184, xleVar32, wleVar32);
                                                        return;
                                                    }
                                                    mk7Var32.getNotificationCenter().k(185, xleVar32, wleVar32);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    final mk7 mk7Var3 = mk7Var;
                                    final xle xleVar3 = xleVar;
                                    final wle wleVar3 = wleVar;
                                    nm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z;
                                            byte b2 = r5;
                                            wle wleVar32 = wleVar3;
                                            xle xleVar32 = xleVar3;
                                            TLObject tLObject4 = tLObject3;
                                            mk7 mk7Var32 = mk7Var3;
                                            switch (b2) {
                                                case 0:
                                                    if (tLObject4 instanceof TLRPC.TL_theme) {
                                                        yle.I1(xleVar32, wleVar32, (TLRPC.TL_theme) tLObject4, mk7Var32.currentAccount, false);
                                                        if (xleVar32 == yle.J) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        mk7Var32.l2(xleVar32, wleVar32, z);
                                                        mk7Var32.getNotificationCenter().k(184, xleVar32, wleVar32);
                                                        return;
                                                    }
                                                    mk7Var32.getNotificationCenter().k(185, xleVar32, wleVar32);
                                                    return;
                                                default:
                                                    if (tLObject4 instanceof TLRPC.TL_theme) {
                                                        yle.I1(xleVar32, wleVar32, (TLRPC.TL_theme) tLObject4, mk7Var32.currentAccount, false);
                                                        mk7Var32.getNotificationCenter().k(184, xleVar32, wleVar32);
                                                        return;
                                                    }
                                                    mk7Var32.getNotificationCenter().k(185, xleVar32, wleVar32);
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
                nm.h3(new un6(mk7Var, xleVar, wleVar, (byte) 27));
                return;
            case 10:
                mk7 mk7Var2 = (mk7) obj4;
                ze zeVar = (ze) obj5;
                nr1 nr1Var = (nr1) obj3;
                e eVar = (e) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null) {
                    nm.h3(new qg7(mk7Var2, zeVar, nr1Var, tLObject, eVar, bundle, (byte) 23));
                    return;
                }
                return;
            case 11:
                nm.h3(new qg7((Object) ((ov7) obj5), (Object) ((ev) obj4), (Object) ((od6) obj3), (String) obj2, tLObject, (Object) ((CharacterStyle) obj), (byte) 25));
                return;
            case 12:
                nm.h3(new di7((ua8) obj5, tLObject, (String) obj4, (upc) obj3, (l01) obj2, tL_error, (kf4) obj));
                return;
            case 13:
                t7a t7aVar = (t7a) obj5;
                Activity activity = (Activity) obj4;
                ze zeVar2 = (ze) obj3;
                byte[] bArr2 = (byte[]) obj2;
                k2d k2dVar = (k2d) obj;
                if (tL_error == null) {
                    nm.h3(new i3a(t7aVar, activity, zeVar2, tLObject, bArr2, k2dVar, (byte) 2));
                    return;
                }
                t7aVar.f.clear();
                nm.h3(new q7a(t7aVar, activity, zeVar2, (byte) 1));
                return;
            case 14:
                t7a t7aVar2 = (t7a) obj5;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj4;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) obj3;
                TLRPC.Message message = (TLRPC.Message) obj2;
                dc7 dc7Var = (dc7) obj;
                if (tL_error == null && (decryptedMessage.action instanceof TLRPC.TL_decryptedMessageActionNotifyLayer)) {
                    TLRPC.EncryptedChat c1 = t7aVar2.getMessagesController().c1(Integer.valueOf(encryptedChat2.id));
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
                            t7aVar2.getMessagesStorage().c2(encryptedChat);
                        } catch (Throwable th) {
                            ug4.g(th, true);
                        }
                    }
                    t7aVar2.a.remove(Integer.valueOf(encryptedChat.id));
                    int i3 = encryptedChat.layer;
                    Typeface typeface2 = nm.a;
                    encryptedChat.layer = (i3 & (-65536)) | 151;
                    cn7 messagesStorage = t7aVar2.getMessagesStorage();
                    messagesStorage.a.b(new zk7(messagesStorage, encryptedChat, (byte) 2));
                }
                if (tL_error == null) {
                    String str3 = message.attachPath;
                    ogd ogdVar = (ogd) tLObject;
                    aec aecVar = message.action;
                    if (aecVar instanceof TLRPC.TL_messageEncryptedAction) {
                        TLRPC.DecryptedMessageAction decryptedMessageAction = aecVar.encryptedAction;
                        if ((decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) || (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                            message.date = ogdVar.date;
                        }
                    }
                    if (dc7Var != null) {
                        d2c d2cVar = ogdVar.file;
                        if (d2cVar instanceof e2c) {
                            TLRPC.Message message2 = dc7Var.k;
                            TLRPC.MessageMedia messageMedia = message2.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (photo = messageMedia.photo) != null) {
                                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) h50.g(1, photo.sizes);
                                String str4 = photoSize.location.volume_id + "_" + photoSize.location.local_id;
                                TLRPC.TL_fileEncryptedLocation tL_fileEncryptedLocation = new TLRPC.TL_fileEncryptedLocation();
                                photoSize.location = tL_fileEncryptedLocation;
                                TLRPC.DecryptedMessageMedia decryptedMessageMedia = decryptedMessage.media;
                                tL_fileEncryptedLocation.key = decryptedMessageMedia.key;
                                tL_fileEncryptedLocation.iv = decryptedMessageMedia.iv;
                                tL_fileEncryptedLocation.dc_id = d2cVar.dc_id;
                                tL_fileEncryptedLocation.volume_id = d2cVar.id;
                                tL_fileEncryptedLocation.secret = d2cVar.access_hash;
                                tL_fileEncryptedLocation.local_id = d2cVar.key_fingerprint;
                                File file = new File(pg4.B(4), str4.concat(".jpg"));
                                t7aVar2.getFileLoader().getClass();
                                file.renameTo(pg4.L(photoSize));
                                zt5.z().O(str4, photoSize.location.volume_id + "_" + photoSize.location.local_id, au5.i(photoSize, message2.media.photo), true);
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(message2);
                                t7aVar2.getMessagesStorage().p1(arrayList3, false, true, false, 0, false, 0, 0L);
                            } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (document = messageMedia.document) != null) {
                                messageMedia.document = new TLRPC.TL_documentEncrypted();
                                TLRPC.Document document3 = message2.media.document;
                                document3.id = d2cVar.id;
                                document3.access_hash = d2cVar.access_hash;
                                document3.date = document.date;
                                document3.attributes = document.attributes;
                                document3.mime_type = document.mime_type;
                                document3.size = d2cVar.size;
                                TLRPC.DecryptedMessageMedia decryptedMessageMedia2 = decryptedMessage.media;
                                document3.key = decryptedMessageMedia2.key;
                                document3.iv = decryptedMessageMedia2.iv;
                                ArrayList<TLRPC.PhotoSize> arrayList4 = document.thumbs;
                                document3.thumbs = arrayList4;
                                document3.dc_id = d2cVar.dc_id;
                                if (arrayList4.isEmpty()) {
                                    TLRPC.TL_photoSizeEmpty tL_photoSizeEmpty = new TLRPC.TL_photoSizeEmpty();
                                    tL_photoSizeEmpty.type = "s";
                                    message2.media.document.thumbs.add(tL_photoSizeEmpty);
                                }
                                String str5 = message2.attachPath;
                                if (str5 != null && str5.startsWith(pg4.B(4).getAbsolutePath())) {
                                    File file2 = new File(message2.attachPath);
                                    pg4 fileLoader = t7aVar2.getFileLoader();
                                    TLRPC.Document document4 = message2.media.document;
                                    fileLoader.getClass();
                                    if (file2.renameTo(pg4.L(document4))) {
                                        dc7Var.z0 = dc7Var.y0;
                                        dc7Var.y0 = false;
                                        message2.attachPath = "";
                                    }
                                }
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(message2);
                                t7aVar2.getMessagesStorage().p1(arrayList5, false, true, false, 0, false, 0, 0L);
                            }
                            i = dc7Var.t1();
                        }
                    }
                    t7aVar2.getMessagesStorage().a.b(new ya6(t7aVar2, message, ogdVar, i, (byte) 28));
                    return;
                }
                t7aVar2.getMessagesStorage().S0(0, message);
                nm.h3(new po9(t7aVar2, message, (byte) 27));
                return;
            case 15:
                nm.h3(new i3a((yba) obj5, tL_error, (p5c) obj4, (k2d) obj3, (TwoStepVerificationActivity) obj2, (htd) obj, (byte) 3));
                return;
            case 16:
                nm.h3(new i3a((oha) obj5, tLObject, (TLRPC.InputMedia) obj4, (aha) obj3, (String) obj2, (dc7) obj, (byte) 6));
                return;
            case 17:
                nm.h3(new di7((h7b) obj5, tLObject, (dc7) obj4, (c7c) obj3, (ubf) obj2, (v41) obj, tL_error));
                return;
            case 18:
                nm.h3(new i3a((meb) obj5, tLObject, (EditTextBoldCursor) obj4, (TextView) obj3, (TextView) obj2, (int[]) obj, (byte) 14));
                return;
            default:
                nm.h3(new i3a((int[]) obj5, tLObject, (mk7) obj4, (k2d[]) obj3, (fyf) obj2, (n62) obj, (byte) 19));
                return;
        }
    }

    public hp0(mk7 mk7Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = mk7Var;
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
