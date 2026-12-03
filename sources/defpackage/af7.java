package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.p;
public final class af7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public af7(dda ddaVar, TLRPC.TL_messages_editMessage tL_messages_editMessage, u87 u87Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = ddaVar;
        this.d = tL_messages_editMessage;
        this.f = u87Var;
        this.e = eVar;
        this.b = z;
    }

    private final void a() {
        TLRPC.FileLocation fileLocation;
        int i;
        int i2;
        TLRPC.VideoSize y;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        sl3 sl3Var = ((dl3) this.c).a;
        int i9 = 0;
        if (tL_error == null) {
            TLRPC.User X1 = sl3Var.getMessagesController().X1(Long.valueOf(sl3Var.getUserConfig().e()));
            if (X1 == null) {
                X1 = sl3Var.getUserConfig().f();
                if (X1 != null) {
                    sl3Var.getMessagesController().j4(X1, false, false);
                } else {
                    return;
                }
            } else {
                sl3Var.getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = qe4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = qe4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = qe4.y(1000, tL_photos_photo.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            X1.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (x != null) {
                tL_userProfilePhoto.photo_small = x.location;
            }
            if (x2 != null) {
                tL_userProfilePhoto.photo_big = x2.location;
            }
            if (x != null && sl3Var.i4 != null) {
                i6 = ((e) sl3Var).currentAccount;
                qe4.H(i6);
                File L = qe4.L(x, null, true, true);
                i7 = ((e) sl3Var).currentAccount;
                qe4.H(i7);
                qe4.L(sl3Var.i4, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(sl3Var.i4.volume_id);
                sb.append("_");
                String k = ep9.k(sb, sl3Var.i4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                String k2 = ep9.k(sb2, x.location.local_id, "@50_50");
                dr5 z = dr5.z();
                i8 = ((e) sl3Var).currentAccount;
                z.P(k, k2, er5.m(i8, 1, X1));
            }
            if (y != null && str != null) {
                i5 = ((e) sl3Var).currentAccount;
                qe4.H(i5);
                new File(str).renameTo(qe4.L(y, "mp4", true, true));
            } else if (x2 != null && sl3Var.j4 != null) {
                i3 = ((e) sl3Var).currentAccount;
                qe4.H(i3);
                File L2 = qe4.L(x2, null, true, true);
                i4 = ((e) sl3Var).currentAccount;
                qe4.H(i4);
                qe4.L(sl3Var.j4, null, true, true).renameTo(L2);
            }
            sl3Var.getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            i9 = 0;
            sl3Var.getMessagesStorage().o1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = sl3Var.getMessagesController().Y1(sl3Var.getUserConfig().e());
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                sl3Var.getMessagesStorage().m2(Y1, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        sl3Var.i4 = fileLocation;
        sl3Var.j4 = fileLocation;
        es7 notificationCenter = sl3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i9] = Integer.valueOf(ah7.u5);
        notificationCenter.k(2, objArr);
        sl3Var.getNotificationCenter().k(es7.j0, new Object[i9]);
        sl3Var.getUserConfig().u(true);
        i = ((e) sl3Var).currentAccount;
        ah7.s1(i).w4(0L, "USERPIC_SETUP");
        sl3Var.q5();
        u31 u31Var = sl3Var.k4;
        if (u31Var != null) {
            l31 l31Var = (l31) u31Var.e;
            vn vnVar = l31Var.d;
            if (this.b) {
                i2 = 2131742335;
            } else {
                i2 = 2131742337;
            }
            vnVar.c(qf6.M0(i2, null), true, true);
            l31Var.setProgress(1.0f);
            o21 button = l31Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            op8.t(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), k63.h, 360L);
            u31 u31Var2 = sl3Var.k4;
            u31Var2.j = 5000;
            u31Var2.i(false);
            sl3Var.k4.i(true);
        }
    }

    private final void b() {
        a44 a44Var = (a44) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        a44Var.a.remove(str2);
        s44 s44Var = a44Var.b;
        x34 x34Var = s44Var.k0;
        HashMap hashMap = s44Var.m0;
        boolean z = x34Var.w;
        boolean z2 = this.b;
        if (z && x34Var.x.equals(str)) {
            s44Var.k0.E(str, "", false, true, z2, str2, tLObject);
        } else if (z2 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
            a44Var.a(str, false);
        } else if ((tLObject instanceof TLRPC.messages_BotResults) && !hashMap.containsKey(str2)) {
            hashMap.put(str2, (TLRPC.messages_BotResults) tLObject);
        }
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af7.c():void");
    }

    private final void d() {
        ((p) this.c).y0(this.b, (String) this.d, (String) this.e, (TL_account.updatePasswordSettings) this.f);
    }

    private final void e() {
        ((p) this.c).x0((TLRPC.TL_error) this.d, this.b, (TLObject) this.e, (String) this.f);
    }

    private final void f() {
        ko9.f((e) this.e, (Context) this.c, (stb) this.d, (un9) this.f, this.b);
    }

    private final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af7.g():void");
    }

    private final void h() {
        dda ddaVar = (dda) this.c;
        TLObject tLObject = (TLObject) this.e;
        pca pcaVar = (pca) this.f;
        ddaVar.h0(((TLRPC.Message) this.d).id, this.b);
        if (tLObject instanceof TLRPC.TL_messages_addPollAnswer) {
            TLRPC.PollAnswer pollAnswer = ((TLRPC.TL_messages_addPollAnswer) tLObject).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = pcaVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = pcaVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = pcaVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = pcaVar.t;
            }
        } else if (tLObject instanceof TL_ephemeral.TL_sendMessage) {
            TLObject tLObject2 = pcaVar.c;
            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = pcaVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = pcaVar.t;
                }
            }
            TL_ephemeral.TL_sendMessage tL_sendMessage = (TL_ephemeral.TL_sendMessage) tLObject;
            TLRPC.InputMedia inputMedia4 = tL_sendMessage.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_sendMessage.media = pcaVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                tL_sendMessage.media = pcaVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_editMessage) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) tLObject;
            TLRPC.InputMedia inputMedia5 = tL_messages_editMessage.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_editMessage.media = pcaVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_editMessage.media = pcaVar.t;
            }
        }
        pcaVar.p = true;
        ddaVar.L(pcaVar, -1);
    }

    private final void i() {
        TLRPC.Message message;
        dda ddaVar = (dda) this.c;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
        u87 u87Var = (u87) this.f;
        int sendRequest = ddaVar.getConnectionsManager().sendRequest(tL_messages_editMessage, new xh2(ddaVar, this.b, u87Var, tL_messages_editMessage, (e) this.e, (byte) 4));
        if (u87Var != null && (message = u87Var.k) != null) {
            message.reqId = sendRequest;
        }
    }

    private final void j() {
        int i;
        byte b;
        TLRPC.Document document;
        double d;
        double d2;
        e eVar = (e) this.e;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.c;
        TLRPC.Document document2 = (TLRPC.Document) this.d;
        cw1 cw1Var = (cw1) this.f;
        File w = wdb.w(eVar.getCurrentAccount(), "webp");
        int o = mka.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        float f = i;
        double d3 = (f * 512.0f) / 512.0f;
        if (((float) Math.floor(d3)) > f) {
            f = (float) Math.floor(d3);
        }
        float f2 = f;
        Bitmap createBitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
        try {
            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
        } catch (Throwable th) {
            ve4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        ms6 ms6Var = new ms6(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(ms6Var);
        nkc nkcVar = new nkc();
        nkcVar.a = (byte) 0;
        nkcVar.C = tL_messages_stickerSet;
        qe4.H(ygc.t0);
        nkcVar.j = qe4.L(document2, null, true, true).getAbsolutePath();
        nkcVar.c = 0.0f;
        nkcVar.d = 0.0f;
        nkcVar.f = 1.0f;
        nkcVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        nkcVar.q = floor;
        nkcVar.r = floor;
        nkcVar.v = 2.0f;
        nkcVar.B = document2;
        if (u87.L2(document2, true) || u87.O4(document2)) {
            boolean L2 = u87.L2(document2, true);
            byte b2 = nkcVar.b;
            if (L2) {
                b = 1;
            } else {
                b = 4;
            }
            nkcVar.b = (byte) (b2 | b);
        }
        ArrayList arrayList2 = new ArrayList();
        ms6Var.p = arrayList2;
        arrayList2.add(nkcVar);
        ms6Var.t = 3000L;
        if (u87.L2(document2, true)) {
            qe4.H(ygc.t0);
            File L = qe4.L(document2, null, true, true);
            if (L != null) {
                try {
                    RLottieNative a = RLottieNative.a(L.getAbsolutePath(), null, null, null, 0, null);
                    if (a != null) {
                        int[] iArr = a.a;
                        int i2 = iArr[0];
                        int i3 = iArr[1];
                        a.d();
                        d = 1000.0d;
                        d2 = i2 / i3;
                    } else {
                        d = 1000.0d;
                        d2 = 0.0d;
                    }
                    ms6Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
        } else if (u87.O4(document2)) {
            ms6Var.t = (long) (u87.H0(document2) * 1000.0d);
        }
        PhotoViewer.r0().T1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.r0().o1(arrayList, 0, 11, false, new Object(), cw1Var);
        PhotoViewer r0 = PhotoViewer.r0();
        boolean z = this.b;
        if (z) {
            document = document2;
        } else {
            document = null;
        }
        r0.V(document2, document, true, null);
        py2 e2 = py2.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void k() {
        int i;
        ohb ohbVar = (ohb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        wdb wdbVar = (wdb) this.f;
        try {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            if (this.b) {
                i = 95;
            } else {
                i = 99;
            }
            bitmap.compress(compressFormat, i, new FileOutputStream(file));
        } catch (Exception e) {
            ve4.g(e, true);
        }
        pl.e3(new jya(ohbVar, wdbVar, file, (byte) 21));
    }

    private final void l() {
        ((pdc) this.c).A0((TLObject) this.d, this.b, (String) this.e, (TL_account.passwordInputSettings) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af7.run():void");
    }

    public af7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public af7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public af7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public af7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public af7(TLRPC.payments_GiveawayInfo payments_giveawayinfo, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = payments_giveawayinfo;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public af7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
