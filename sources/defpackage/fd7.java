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
public final class fd7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public fd7(kba kbaVar, TLRPC.TL_messages_editMessage tL_messages_editMessage, a77 a77Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = kbaVar;
        this.d = tL_messages_editMessage;
        this.f = a77Var;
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
        gk3 gk3Var = ((qj3) this.c).a;
        int i9 = 0;
        if (tL_error == null) {
            TLRPC.User X1 = gk3Var.getMessagesController().X1(Long.valueOf(gk3Var.getUserConfig().e()));
            if (X1 == null) {
                X1 = gk3Var.getUserConfig().f();
                if (X1 != null) {
                    gk3Var.getMessagesController().i4(X1, false, false);
                } else {
                    return;
                }
            } else {
                gk3Var.getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = zc4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = zc4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = zc4.y(1000, tL_photos_photo.photo.video_sizes);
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
            if (x != null && gk3Var.i4 != null) {
                i6 = ((e) gk3Var).currentAccount;
                zc4.H(i6);
                File K = zc4.K(x, null, true, true);
                i7 = ((e) gk3Var).currentAccount;
                zc4.H(i7);
                zc4.K(gk3Var.i4, null, true, true).renameTo(K);
                StringBuilder sb = new StringBuilder();
                sb.append(gk3Var.i4.volume_id);
                sb.append("_");
                String k = jl9.k(sb, gk3Var.i4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                String k2 = jl9.k(sb2, x.location.local_id, "@50_50");
                lp5 z = lp5.z();
                i8 = ((e) gk3Var).currentAccount;
                z.O(k, k2, mp5.m(i8, 1, X1));
            }
            if (y != null && str != null) {
                i5 = ((e) gk3Var).currentAccount;
                zc4.H(i5);
                new File(str).renameTo(zc4.K(y, "mp4", true, true));
            } else if (x2 != null && gk3Var.j4 != null) {
                i3 = ((e) gk3Var).currentAccount;
                zc4.H(i3);
                File K2 = zc4.K(x2, null, true, true);
                i4 = ((e) gk3Var).currentAccount;
                zc4.H(i4);
                zc4.K(gk3Var.j4, null, true, true).renameTo(K2);
            }
            gk3Var.getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            i9 = 0;
            gk3Var.getMessagesStorage().n1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = gk3Var.getMessagesController().Y1(gk3Var.getUserConfig().e());
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                gk3Var.getMessagesStorage().l2(Y1, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        gk3Var.i4 = fileLocation;
        gk3Var.j4 = fileLocation;
        lq7 notificationCenter = gk3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i9] = Integer.valueOf(ef7.s5);
        notificationCenter.k(2, objArr);
        gk3Var.getNotificationCenter().k(lq7.j0, new Object[i9]);
        gk3Var.getUserConfig().u(true);
        i = ((e) gk3Var).currentAccount;
        ef7.s1(i).v4(0L, "USERPIC_SETUP");
        gk3Var.p5();
        w21 w21Var = gk3Var.k4;
        if (w21Var != null) {
            n21 n21Var = (n21) w21Var.e;
            in inVar = n21Var.d;
            if (this.b) {
                i2 = 2131742343;
            } else {
                i2 = 2131742345;
            }
            inVar.c(xd6.M0(i2, null), true, true);
            n21Var.setProgress(1.0f);
            q11 button = n21Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            tn8.t(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), v43.h, 360L);
            w21 w21Var2 = gk3Var.k4;
            w21Var2.j = 5000;
            w21Var2.i(false);
            gk3Var.k4.i(true);
        }
    }

    private final void b() {
        i24 i24Var = (i24) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        i24Var.a.remove(str2);
        a34 a34Var = i24Var.b;
        f24 f24Var = a34Var.k0;
        HashMap hashMap = a34Var.m0;
        boolean z = f24Var.w;
        boolean z2 = this.b;
        if (z && f24Var.x.equals(str)) {
            a34Var.k0.E(str, "", false, true, z2, str2, tLObject);
        } else if (z2 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
            i24Var.a(str, false);
        } else if ((tLObject instanceof TLRPC.messages_BotResults) && !hashMap.containsKey(str2)) {
            hashMap.put(str2, (TLRPC.messages_BotResults) tLObject);
        }
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd7.c():void");
    }

    private final void d() {
        ((p) this.c).x0(this.b, (String) this.d, (String) this.e, (TL_account.updatePasswordSettings) this.f);
    }

    private final void e() {
        ((p) this.c).w0((TLRPC.TL_error) this.d, this.b, (TLObject) this.e, (String) this.f);
    }

    private final void f() {
        rm9.f((e) this.e, (Context) this.c, (trb) this.d, (bm9) this.f, this.b);
    }

    private final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd7.g():void");
    }

    private final void h() {
        kba kbaVar = (kba) this.c;
        TLObject tLObject = (TLObject) this.e;
        vaa vaaVar = (vaa) this.f;
        kbaVar.h0(((TLRPC.Message) this.d).id, this.b);
        if (tLObject instanceof TLRPC.TL_messages_addPollAnswer) {
            TLRPC.PollAnswer pollAnswer = ((TLRPC.TL_messages_addPollAnswer) tLObject).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = vaaVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = vaaVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = vaaVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = vaaVar.t;
            }
        } else if (tLObject instanceof TL_ephemeral.TL_sendMessage) {
            TLObject tLObject2 = vaaVar.c;
            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = vaaVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = vaaVar.t;
                }
            }
            TL_ephemeral.TL_sendMessage tL_sendMessage = (TL_ephemeral.TL_sendMessage) tLObject;
            TLRPC.InputMedia inputMedia4 = tL_sendMessage.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_sendMessage.media = vaaVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                tL_sendMessage.media = vaaVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_editMessage) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) tLObject;
            TLRPC.InputMedia inputMedia5 = tL_messages_editMessage.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_editMessage.media = vaaVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_editMessage.media = vaaVar.t;
            }
        }
        vaaVar.p = true;
        kbaVar.L(vaaVar, -1);
    }

    private final void i() {
        TLRPC.Message message;
        kba kbaVar = (kba) this.c;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
        a77 a77Var = (a77) this.f;
        int sendRequest = kbaVar.getConnectionsManager().sendRequest(tL_messages_editMessage, new qg2(kbaVar, this.b, a77Var, tL_messages_editMessage, (e) this.e, (byte) 4));
        if (a77Var != null && (message = a77Var.k) != null) {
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
        cv1 cv1Var = (cv1) this.f;
        File w = zbb.w(eVar.getCurrentAccount(), "webp");
        int o = qia.o();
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
            ed4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        uq6 uq6Var = new uq6(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(uq6Var);
        lic licVar = new lic();
        licVar.a = (byte) 0;
        licVar.C = tL_messages_stickerSet;
        zc4.H(wec.t0);
        licVar.j = zc4.K(document2, null, true, true).getAbsolutePath();
        licVar.c = 0.0f;
        licVar.d = 0.0f;
        licVar.f = 1.0f;
        licVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        licVar.q = floor;
        licVar.r = floor;
        licVar.v = 2.0f;
        licVar.B = document2;
        if (a77.K2(document2, true) || a77.N4(document2)) {
            boolean K2 = a77.K2(document2, true);
            byte b2 = licVar.b;
            if (K2) {
                b = 1;
            } else {
                b = 4;
            }
            licVar.b = (byte) (b2 | b);
        }
        ArrayList arrayList2 = new ArrayList();
        uq6Var.p = arrayList2;
        arrayList2.add(licVar);
        uq6Var.t = 3000L;
        if (a77.K2(document2, true)) {
            zc4.H(wec.t0);
            File K = zc4.K(document2, null, true, true);
            if (K != null) {
                try {
                    RLottieNative a = RLottieNative.a(K.getAbsolutePath(), null, null, null, 0, null);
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
                    uq6Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
        } else if (a77.N4(document2)) {
            uq6Var.t = (long) (a77.H0(document2) * 1000.0d);
        }
        PhotoViewer.r0().T1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.r0().o1(arrayList, 0, 11, false, new Object(), cv1Var);
        PhotoViewer r0 = PhotoViewer.r0();
        boolean z = this.b;
        if (z) {
            document = document2;
        } else {
            document = null;
        }
        r0.U(document2, document, true, null);
        cx2 e2 = cx2.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void k() {
        int i;
        qfb qfbVar = (qfb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        zbb zbbVar = (zbb) this.f;
        try {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            if (this.b) {
                i = 95;
            } else {
                i = 99;
            }
            bitmap.compress(compressFormat, i, new FileOutputStream(file));
        } catch (Exception e) {
            ed4.g(e, true);
        }
        hl.d3(new lwa(qfbVar, zbbVar, file, (byte) 21));
    }

    private final void l() {
        ((nbc) this.c).z0((TLObject) this.d, this.b, (String) this.e, (TL_account.passwordInputSettings) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd7.run():void");
    }

    public fd7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public fd7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public fd7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public fd7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public fd7(TLRPC.payments_GiveawayInfo payments_giveawayinfo, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = payments_giveawayinfo;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public fd7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
