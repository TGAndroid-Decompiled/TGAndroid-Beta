package defpackage;

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class li7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public li7(oha ohaVar, xzd xzdVar, dc7 dc7Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = ohaVar;
        this.d = xzdVar;
        this.f = dc7Var;
        this.e = eVar;
        this.b = z;
    }

    private final void a() {
        TLRPC.FileLocation fileLocation;
        int i;
        int i2;
        TLRPC.VideoSize z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        an3 an3Var = ((lm3) this.c).a;
        int i9 = 0;
        if (tL_error == null) {
            k2d b2 = an3Var.getMessagesController().b2(Long.valueOf(an3Var.getUserConfig().e()));
            if (b2 == null) {
                b2 = an3Var.getUserConfig().f();
                if (b2 != null) {
                    an3Var.getMessagesController().n4(b2, false, false);
                } else {
                    return;
                }
            } else {
                an3Var.getUserConfig().v(b2);
            }
            pjd pjdVar = (pjd) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = pjdVar.photo.sizes;
            TLRPC.PhotoSize y = pg4.y(arrayList, 150, false, null, false);
            TLRPC.PhotoSize y2 = pg4.y(arrayList, 800, false, null, false);
            if (pjdVar.photo.video_sizes.isEmpty()) {
                z = null;
            } else {
                z = pg4.z(1000, pjdVar.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            b2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = pjdVar.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && an3Var.l4 != null) {
                i6 = ((e) an3Var).currentAccount;
                pg4.I(i6);
                File M = pg4.M(y, null, true, true);
                i7 = ((e) an3Var).currentAccount;
                pg4.I(i7);
                pg4.M(an3Var.l4, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(an3Var.l4.volume_id);
                sb.append("_");
                String k = mob.k(sb, an3Var.l4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                String k2 = mob.k(sb2, y.location.local_id, "@50_50");
                zt5 z2 = zt5.z();
                i8 = ((e) an3Var).currentAccount;
                z2.P(k, k2, au5.m(i8, 1, b2));
            }
            if (z != null && str != null) {
                i5 = ((e) an3Var).currentAccount;
                pg4.I(i5);
                new File(str).renameTo(pg4.M(z, "mp4", true, true));
            } else if (y2 != null && an3Var.m4 != null) {
                i3 = ((e) an3Var).currentAccount;
                pg4.I(i3);
                File M2 = pg4.M(y2, null, true, true);
                i4 = ((e) an3Var).currentAccount;
                pg4.I(i4);
                pg4.M(an3Var.m4, null, true, true).renameTo(M2);
            }
            an3Var.getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            i9 = 0;
            an3Var.getMessagesStorage().s1(arrayList2, null, false, true);
            l2d c2 = an3Var.getMessagesController().c2(an3Var.getUserConfig().e());
            if (c2 != null) {
                c2.profile_photo = pjdVar.photo;
                an3Var.getMessagesStorage().r2(c2, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        an3Var.l4 = fileLocation;
        an3Var.m4 = fileLocation;
        ex7 notificationCenter = an3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i9] = Integer.valueOf(mk7.A5);
        notificationCenter.k(2, objArr);
        an3Var.getNotificationCenter().k(ex7.l0, new Object[i9]);
        an3Var.getUserConfig().u(true);
        i = ((e) an3Var).currentAccount;
        mk7.w1(i).A4(0L, "USERPIC_SETUP");
        an3Var.y5();
        o41 o41Var = an3Var.n4;
        if (o41Var != null) {
            f41 f41Var = (f41) o41Var.e;
            vo voVar = f41Var.d;
            if (this.b) {
                i2 = 2131742104;
            } else {
                i2 = 2131742106;
            }
            voVar.c(fj6.M0(i2, null), true, true);
            f41Var.setProgress(1.0f);
            j31 button = f41Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            nu8.u(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), i63.h, 360L);
            o41 o41Var2 = an3Var.n4;
            o41Var2.j = 5000;
            o41Var2.i(false);
            an3Var.n4.i(true);
        }
    }

    private final void b() {
        d54 d54Var = (d54) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        d54Var.a.remove(str2);
        u54 u54Var = d54Var.b;
        a54 a54Var = u54Var.n0;
        HashMap hashMap = u54Var.p0;
        boolean z = a54Var.w;
        boolean z2 = this.b;
        if (z && a54Var.x.equals(str)) {
            u54Var.n0.E(str, "", false, true, z2, str2, tLObject);
        } else if (z2 && (!(tLObject instanceof edd) || ((edd) tLObject).results.isEmpty())) {
            d54Var.a(str, false);
        } else if ((tLObject instanceof edd) && !hashMap.containsKey(str2)) {
            hashMap.put(str2, (edd) tLObject);
        }
    }

    private final void c() {
        boolean isEmpty;
        int i;
        int i2;
        jc4 jc4Var = (jc4) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        boolean z = this.b;
        ze zeVar = (ze) this.f;
        if (tLObject instanceof y1d) {
            Utilities.d.b(new c04(jc4Var, tLObject, (byte) 13));
            e T = LaunchActivity.T();
            if (T != null && ((isEmpty = TextUtils.isEmpty(tL_textWithEntities.text)) || !z)) {
                v41 b0 = v41.b0(T);
                if (isEmpty) {
                    i = 2131624068;
                    i2 = 2131750776;
                } else {
                    i = 2131623990;
                    i2 = 2131750774;
                }
                eu2.v(null, i2, b0, i, 36);
            }
        }
        zeVar.dismiss();
    }

    private final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li7.d():void");
    }

    private final void e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li7.e():void");
    }

    private final void f() {
        oha ohaVar = (oha) this.c;
        TLMethod tLMethod = (TLMethod) this.e;
        aha ahaVar = (aha) this.f;
        ohaVar.h0(((TLRPC.Message) this.d).id, this.b);
        if (tLMethod instanceof jyd) {
            TLRPC.PollAnswer pollAnswer = ((jyd) tLMethod).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = ahaVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = ahaVar.t;
            }
        } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = ahaVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = ahaVar.t;
            }
        } else if (tLMethod instanceof wwd) {
            TLMethod tLMethod2 = ahaVar.c;
            if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = ahaVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = ahaVar.t;
                }
            }
            wwd wwdVar = (wwd) tLMethod;
            TLRPC.InputMedia inputMedia4 = wwdVar.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                wwdVar.media = ahaVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                wwdVar.media = ahaVar.t;
            }
        } else if (tLMethod instanceof xzd) {
            xzd xzdVar = (xzd) tLMethod;
            TLRPC.InputMedia inputMedia5 = xzdVar.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                xzdVar.media = ahaVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                xzdVar.media = ahaVar.t;
            }
        }
        ahaVar.p = true;
        ohaVar.L(ahaVar, -1);
    }

    private final void g() {
        TLRPC.Message message;
        oha ohaVar = (oha) this.c;
        xzd xzdVar = (xzd) this.d;
        dc7 dc7Var = (dc7) this.f;
        int sendRequest = ohaVar.getConnectionsManager().sendRequest(xzdVar, new ci2(ohaVar, this.b, dc7Var, xzdVar, (e) this.e, (byte) 4));
        if (dc7Var != null && (message = dc7Var.k) != null) {
            message.reqId = sendRequest;
        }
    }

    private final void h() {
        String str;
        yua yuaVar = (yua) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        tua tuaVar = (tua) this.f;
        yuaVar.H = false;
        boolean z = this.b;
        if (z) {
            yuaVar.b = false;
        }
        if (tLObject instanceof y1d) {
            yuaVar.b((y1d) tLObject, "get");
            return;
        }
        StringBuilder sb = new StringBuilder("getSimBindState error ");
        if (tL_error != null) {
            str = tL_error.text;
        } else {
            str = null;
        }
        sb.append(str);
        yuaVar.v(sb.toString());
        if (z) {
            tuaVar.run();
        }
    }

    private final void i() {
        int i;
        byte b;
        TLRPC.Document document;
        double d;
        double d2;
        e eVar = (e) this.e;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.c;
        TLRPC.Document document2 = (TLRPC.Document) this.d;
        yv1 yv1Var = (yv1) this.f;
        File w = fib.w(eVar.getCurrentAccount(), "webp");
        int o = apa.o();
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
            ug4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        bw6 bw6Var = new bw6(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(bw6Var);
        wdf wdfVar = new wdf();
        wdfVar.a = (byte) 0;
        wdfVar.C = tL_messages_stickerSet;
        pg4.I(t9f.w0);
        wdfVar.j = pg4.M(document2, null, true, true).getAbsolutePath();
        wdfVar.c = 0.0f;
        wdfVar.d = 0.0f;
        wdfVar.f = 1.0f;
        wdfVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        wdfVar.q = floor;
        wdfVar.r = floor;
        wdfVar.v = 2.0f;
        wdfVar.B = document2;
        if (dc7.W2(document2, true) || dc7.c5(document2)) {
            boolean W2 = dc7.W2(document2, true);
            byte b2 = wdfVar.b;
            if (W2) {
                b = 1;
            } else {
                b = 4;
            }
            wdfVar.b = (byte) (b2 | b);
        }
        ArrayList arrayList2 = new ArrayList();
        bw6Var.p = arrayList2;
        arrayList2.add(wdfVar);
        bw6Var.t = 3000L;
        if (dc7.W2(document2, true)) {
            pg4.I(t9f.w0);
            File M = pg4.M(document2, null, true, true);
            if (M != null) {
                try {
                    RLottieNative a = RLottieNative.a(M.getAbsolutePath(), null, null, null, 0, null);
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
                    bw6Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        } else if (dc7.c5(document2)) {
            bw6Var.t = (long) (dc7.K0(document2) * 1000.0d);
        }
        PhotoViewer.s0().U1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.s0().p1(arrayList, 0, 11, false, new Object(), yv1Var);
        PhotoViewer s0 = PhotoViewer.s0();
        boolean z = this.b;
        if (z) {
            document = document2;
        } else {
            document = null;
        }
        s0.U(document2, document, true, null);
        oy2 e2 = oy2.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void j() {
        int i;
        rlb rlbVar = (rlb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        fib fibVar = (fib) this.f;
        try {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            if (this.b) {
                i = 95;
            } else {
                i = 99;
            }
            bitmap.compress(compressFormat, i, new FileOutputStream(file));
        } catch (Exception e) {
            ug4.g(e, true);
        }
        nm.h3(new bfb(rlbVar, fibVar, file, (byte) 7));
    }

    private final void k() {
        ((i6f) this.c).C0((TLMethod) this.d, this.b, (String) this.e, (k6d) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li7.run():void");
    }

    public li7(yua yuaVar, boolean z, TLObject tLObject, TLRPC.TL_error tL_error, tua tuaVar) {
        this.a = (byte) 21;
        this.c = yuaVar;
        this.b = z;
        this.e = tLObject;
        this.d = tL_error;
        this.f = tuaVar;
    }

    public li7(phd phdVar, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = phdVar;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public li7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public li7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public li7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public li7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public li7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
