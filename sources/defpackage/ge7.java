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
public final class ge7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ge7(kca kcaVar, TLRPC.TL_messages_editMessage tL_messages_editMessage, z77 z77Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = kcaVar;
        this.d = tL_messages_editMessage;
        this.f = z77Var;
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
        yk3 yk3Var = ((jk3) this.c).a;
        int i9 = 0;
        if (tL_error == null) {
            TLRPC.User X1 = yk3Var.getMessagesController().X1(Long.valueOf(yk3Var.getUserConfig().e()));
            if (X1 == null) {
                X1 = yk3Var.getUserConfig().f();
                if (X1 != null) {
                    yk3Var.getMessagesController().i4(X1, false, false);
                } else {
                    return;
                }
            } else {
                yk3Var.getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = ud4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = ud4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = ud4.y(1000, tL_photos_photo.photo.video_sizes);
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
            if (x != null && yk3Var.i4 != null) {
                i6 = ((e) yk3Var).currentAccount;
                ud4.H(i6);
                File L = ud4.L(x, null, true, true);
                i7 = ((e) yk3Var).currentAccount;
                ud4.H(i7);
                ud4.L(yk3Var.i4, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(yk3Var.i4.volume_id);
                sb.append("_");
                String k = jm9.k(sb, yk3Var.i4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                String k2 = jm9.k(sb2, x.location.local_id, "@50_50");
                hq5 z = hq5.z();
                i8 = ((e) yk3Var).currentAccount;
                z.O(k, k2, iq5.m(i8, 1, X1));
            }
            if (y != null && str != null) {
                i5 = ((e) yk3Var).currentAccount;
                ud4.H(i5);
                new File(str).renameTo(ud4.L(y, "mp4", true, true));
            } else if (x2 != null && yk3Var.j4 != null) {
                i3 = ((e) yk3Var).currentAccount;
                ud4.H(i3);
                File L2 = ud4.L(x2, null, true, true);
                i4 = ((e) yk3Var).currentAccount;
                ud4.H(i4);
                ud4.L(yk3Var.j4, null, true, true).renameTo(L2);
            }
            yk3Var.getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            i9 = 0;
            yk3Var.getMessagesStorage().n1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = yk3Var.getMessagesController().Y1(yk3Var.getUserConfig().e());
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                yk3Var.getMessagesStorage().l2(Y1, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        yk3Var.i4 = fileLocation;
        yk3Var.j4 = fileLocation;
        kr7 notificationCenter = yk3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i9] = Integer.valueOf(fg7.s5);
        notificationCenter.k(2, objArr);
        yk3Var.getNotificationCenter().k(kr7.j0, new Object[i9]);
        yk3Var.getUserConfig().u(true);
        i = ((e) yk3Var).currentAccount;
        fg7.s1(i).v4(0L, "USERPIC_SETUP");
        yk3Var.p5();
        h31 h31Var = yk3Var.k4;
        if (h31Var != null) {
            y21 y21Var = (y21) h31Var.e;
            hn hnVar = y21Var.d;
            if (this.b) {
                i2 = 2131742343;
            } else {
                i2 = 2131742345;
            }
            hnVar.c(ue6.M0(i2, null), true, true);
            y21Var.setProgress(1.0f);
            b21 button = y21Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            vo8.t(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), q53.h, 360L);
            h31 h31Var2 = yk3Var.k4;
            h31Var2.j = 5000;
            h31Var2.i(false);
            yk3Var.k4.i(true);
        }
    }

    private final void b() {
        e34 e34Var = (e34) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        e34Var.a.remove(str2);
        w34 w34Var = e34Var.b;
        b34 b34Var = w34Var.k0;
        HashMap hashMap = w34Var.m0;
        boolean z = b34Var.w;
        boolean z2 = this.b;
        if (z && b34Var.x.equals(str)) {
            w34Var.k0.E(str, "", false, true, z2, str2, tLObject);
        } else if (z2 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
            e34Var.a(str, false);
        } else if ((tLObject instanceof TLRPC.messages_BotResults) && !hashMap.containsKey(str2)) {
            hashMap.put(str2, (TLRPC.messages_BotResults) tLObject);
        }
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge7.c():void");
    }

    private final void d() {
        ((p) this.c).x0(this.b, (String) this.d, (String) this.e, (TL_account.updatePasswordSettings) this.f);
    }

    private final void e() {
        ((p) this.c).w0((TLRPC.TL_error) this.d, this.b, (TLObject) this.e, (String) this.f);
    }

    private final void f() {
        rn9.f((e) this.e, (Context) this.c, (vsb) this.d, (bn9) this.f, this.b);
    }

    private final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge7.g():void");
    }

    private final void h() {
        kca kcaVar = (kca) this.c;
        TLObject tLObject = (TLObject) this.e;
        vba vbaVar = (vba) this.f;
        kcaVar.h0(((TLRPC.Message) this.d).id, this.b);
        if (tLObject instanceof TLRPC.TL_messages_addPollAnswer) {
            TLRPC.PollAnswer pollAnswer = ((TLRPC.TL_messages_addPollAnswer) tLObject).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = vbaVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = vbaVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = vbaVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = vbaVar.t;
            }
        } else if (tLObject instanceof TL_ephemeral.TL_sendMessage) {
            TLObject tLObject2 = vbaVar.c;
            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = vbaVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = vbaVar.t;
                }
            }
            TL_ephemeral.TL_sendMessage tL_sendMessage = (TL_ephemeral.TL_sendMessage) tLObject;
            TLRPC.InputMedia inputMedia4 = tL_sendMessage.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_sendMessage.media = vbaVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                tL_sendMessage.media = vbaVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_editMessage) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) tLObject;
            TLRPC.InputMedia inputMedia5 = tL_messages_editMessage.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_editMessage.media = vbaVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_editMessage.media = vbaVar.t;
            }
        }
        vbaVar.p = true;
        kcaVar.L(vbaVar, -1);
    }

    private final void i() {
        TLRPC.Message message;
        kca kcaVar = (kca) this.c;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
        z77 z77Var = (z77) this.f;
        int sendRequest = kcaVar.getConnectionsManager().sendRequest(tL_messages_editMessage, new jh2(kcaVar, this.b, z77Var, tL_messages_editMessage, (e) this.e, (byte) 4));
        if (z77Var != null && (message = z77Var.k) != null) {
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
        ov1 ov1Var = (ov1) this.f;
        File w = zcb.w(eVar.getCurrentAccount(), "webp");
        int o = sja.o();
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
            zd4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        rr6 rr6Var = new rr6(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(rr6Var);
        njc njcVar = new njc();
        njcVar.a = (byte) 0;
        njcVar.C = tL_messages_stickerSet;
        ud4.H(yfc.t0);
        njcVar.j = ud4.L(document2, null, true, true).getAbsolutePath();
        njcVar.c = 0.0f;
        njcVar.d = 0.0f;
        njcVar.f = 1.0f;
        njcVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        njcVar.q = floor;
        njcVar.r = floor;
        njcVar.v = 2.0f;
        njcVar.B = document2;
        if (z77.K2(document2, true) || z77.N4(document2)) {
            boolean K2 = z77.K2(document2, true);
            byte b2 = njcVar.b;
            if (K2) {
                b = 1;
            } else {
                b = 4;
            }
            njcVar.b = (byte) (b2 | b);
        }
        ArrayList arrayList2 = new ArrayList();
        rr6Var.p = arrayList2;
        arrayList2.add(njcVar);
        rr6Var.t = 3000L;
        if (z77.K2(document2, true)) {
            ud4.H(yfc.t0);
            File L = ud4.L(document2, null, true, true);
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
                    rr6Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
        } else if (z77.N4(document2)) {
            rr6Var.t = (long) (z77.H0(document2) * 1000.0d);
        }
        PhotoViewer.r0().T1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.r0().o1(arrayList, 0, 11, false, new Object(), ov1Var);
        PhotoViewer r0 = PhotoViewer.r0();
        boolean z = this.b;
        if (z) {
            document = document2;
        } else {
            document = null;
        }
        r0.V(document2, document, true, null);
        vx2 e2 = vx2.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void k() {
        int i;
        rgb rgbVar = (rgb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        zcb zcbVar = (zcb) this.f;
        try {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            if (this.b) {
                i = 95;
            } else {
                i = 99;
            }
            bitmap.compress(compressFormat, i, new FileOutputStream(file));
        } catch (Exception e) {
            zd4.g(e, true);
        }
        gl.d3(new mxa(rgbVar, zcbVar, file, (byte) 20));
    }

    private final void l() {
        ((pcc) this.c).z0((TLObject) this.d, this.b, (String) this.e, (TL_account.passwordInputSettings) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge7.run():void");
    }

    public ge7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public ge7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public ge7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public ge7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public ge7(TLRPC.payments_GiveawayInfo payments_giveawayinfo, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = payments_giveawayinfo;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public ge7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
