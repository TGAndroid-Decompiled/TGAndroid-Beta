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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class io7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public io7(wpa wpaVar, a5d a5dVar, vh7 vh7Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = wpaVar;
        this.d = a5dVar;
        this.f = vh7Var;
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
        zp3 zp3Var = ((kp3) this.c).a;
        int i9 = 0;
        if (tL_error == null) {
            TLRPC.User b2 = zp3Var.getMessagesController().b2(Long.valueOf(zp3Var.getUserConfig().e()));
            if (b2 == null) {
                b2 = zp3Var.getUserConfig().f();
                if (b2 != null) {
                    zp3Var.getMessagesController().p4(b2, false, false);
                } else {
                    return;
                }
            } else {
                zp3Var.getUserConfig().v(b2);
            }
            lpc lpcVar = (lpc) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = lpcVar.photo.sizes;
            TLRPC.PhotoSize y = hk4.y(arrayList, 150, false, null, false);
            TLRPC.PhotoSize y2 = hk4.y(arrayList, 800, false, null, false);
            if (lpcVar.photo.video_sizes.isEmpty()) {
                z = null;
            } else {
                z = hk4.z(1000, lpcVar.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            b2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = lpcVar.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && zp3Var.l4 != null) {
                i6 = ((e) zp3Var).currentAccount;
                hk4.I(i6);
                File M = hk4.M(y, null, true, true);
                i7 = ((e) zp3Var).currentAccount;
                hk4.I(i7);
                hk4.M(zp3Var.l4, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(zp3Var.l4.volume_id);
                sb.append("_");
                String j = ayb.j(sb, zp3Var.l4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                String j2 = ayb.j(sb2, y.location.local_id, "@50_50");
                nz5 z2 = nz5.z();
                i8 = ((e) zp3Var).currentAccount;
                z2.P(j, j2, oz5.m(i8, 1, b2));
            }
            if (z != null && str != null) {
                i5 = ((e) zp3Var).currentAccount;
                hk4.I(i5);
                new File(str).renameTo(hk4.M(z, "mp4", true, true));
            } else if (y2 != null && zp3Var.m4 != null) {
                i3 = ((e) zp3Var).currentAccount;
                hk4.I(i3);
                File M2 = hk4.M(y2, null, true, true);
                i4 = ((e) zp3Var).currentAccount;
                hk4.I(i4);
                hk4.M(zp3Var.m4, null, true, true).renameTo(M2);
            }
            zp3Var.getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            i9 = 0;
            zp3Var.getMessagesStorage().r1(arrayList2, null, false, true);
            TLRPC.UserFull c2 = zp3Var.getMessagesController().c2(zp3Var.getUserConfig().e());
            if (c2 != null) {
                c2.profile_photo = lpcVar.photo;
                zp3Var.getMessagesStorage().q2(c2, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        zp3Var.l4 = fileLocation;
        zp3Var.m4 = fileLocation;
        e38 notificationCenter = zp3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i9] = Integer.valueOf(kq7.A5);
        notificationCenter.k(2, objArr);
        zp3Var.getNotificationCenter().k(e38.l0, new Object[i9]);
        zp3Var.getUserConfig().u(true);
        i = ((e) zp3Var).currentAccount;
        kq7.w1(i).C4(0L, "USERPIC_SETUP");
        zp3Var.y5();
        q51 q51Var = zp3Var.n4;
        if (q51Var != null) {
            h51 h51Var = (h51) q51Var.e;
            ip ipVar = h51Var.d;
            if (this.b) {
                i2 = 2131742139;
            } else {
                i2 = 2131742141;
            }
            ipVar.c(qo6.M0(i2, null), true, true);
            h51Var.setProgress(1.0f);
            k41 button = h51Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            g19.u(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), d93.h, 360L);
            q51 q51Var2 = zp3Var.n4;
            q51Var2.j = 5000;
            q51Var2.i(false);
            zp3Var.n4.i(true);
        }
    }

    private final void b() {
        r84 r84Var = (r84) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        r84Var.a.remove(str2);
        j94 j94Var = r84Var.b;
        o84 o84Var = j94Var.n0;
        HashMap hashMap = j94Var.p0;
        boolean z = o84Var.w;
        boolean z2 = this.b;
        if (z && o84Var.x.equals(str)) {
            j94Var.n0.E(str, "", false, true, z2, str2, tLObject);
        } else if (z2 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
            r84Var.a(str, false);
        } else if ((tLObject instanceof TLRPC.messages_BotResults) && !hashMap.containsKey(str2)) {
            hashMap.put(str2, (TLRPC.messages_BotResults) tLObject);
        }
    }

    private final void c() {
        boolean isEmpty;
        int i;
        int i2;
        yf4 yf4Var = (yf4) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        boolean z = this.b;
        df dfVar = (df) this.f;
        if (tLObject instanceof TLRPC.Updates) {
            Utilities.d.b(new e34(yf4Var, tLObject, (byte) 13));
            e T = LaunchActivity.T();
            if (T != null && ((isEmpty = TextUtils.isEmpty(tL_textWithEntities.text)) || !z)) {
                x51 b0 = x51.b0(T);
                if (isEmpty) {
                    i = 2131624068;
                    i2 = 2131750776;
                } else {
                    i = 2131623990;
                    i2 = 2131750774;
                }
                sw2.v(null, i2, b0, i, 36);
            }
        }
        dfVar.dismiss();
    }

    private final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io7.d():void");
    }

    private final void e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io7.e():void");
    }

    private final void f() {
        wpa wpaVar = (wpa) this.c;
        TLMethod tLMethod = (TLMethod) this.e;
        ipa ipaVar = (ipa) this.f;
        wpaVar.h0(((TLRPC.Message) this.d).id, this.b);
        if (tLMethod instanceof m3d) {
            TLRPC.PollAnswer pollAnswer = ((m3d) tLMethod).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = ipaVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = ipaVar.t;
            }
        } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = ipaVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = ipaVar.t;
            }
        } else if (tLMethod instanceof y1d) {
            TLMethod tLMethod2 = ipaVar.c;
            if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = ipaVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = ipaVar.t;
                }
            }
            y1d y1dVar = (y1d) tLMethod;
            TLRPC.InputMedia inputMedia4 = y1dVar.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                y1dVar.media = ipaVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                y1dVar.media = ipaVar.t;
            }
        } else if (tLMethod instanceof a5d) {
            a5d a5dVar = (a5d) tLMethod;
            TLRPC.InputMedia inputMedia5 = a5dVar.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                a5dVar.media = ipaVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                a5dVar.media = ipaVar.t;
            }
        }
        ipaVar.p = true;
        wpaVar.L(ipaVar, -1);
    }

    private final void g() {
        TLRPC.Message message;
        wpa wpaVar = (wpa) this.c;
        a5d a5dVar = (a5d) this.d;
        vh7 vh7Var = (vh7) this.f;
        int sendRequest = wpaVar.getConnectionsManager().sendRequest(a5dVar, new ok2(wpaVar, this.b, vh7Var, a5dVar, (e) this.e, (byte) 4));
        if (vh7Var != null && (message = vh7Var.k) != null) {
            message.reqId = sendRequest;
        }
    }

    private final void h() {
        String str;
        c4b c4bVar = (c4b) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        y3b y3bVar = (y3b) this.f;
        c4bVar.H = false;
        boolean z = this.b;
        if (z) {
            c4bVar.b = false;
        }
        if (tLObject instanceof TLRPC.Updates) {
            c4bVar.b((TLRPC.Updates) tLObject, "get");
            return;
        }
        StringBuilder sb = new StringBuilder("getSimBindState error ");
        if (tL_error != null) {
            str = tL_error.text;
        } else {
            str = null;
        }
        sb.append(str);
        c4bVar.v(sb.toString());
        if (z) {
            y3bVar.run();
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
        rx1 rx1Var = (rx1) this.f;
        File w = urb.w(eVar.getCurrentAccount(), "webp");
        int o = pxa.o();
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
            mk4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        t17 t17Var = new t17(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(t17Var);
        qje qjeVar = new qje();
        qjeVar.a = (byte) 0;
        qjeVar.C = tL_messages_stickerSet;
        hk4.I(mfe.w0);
        qjeVar.j = hk4.M(document2, null, true, true).getAbsolutePath();
        qjeVar.c = 0.0f;
        qjeVar.d = 0.0f;
        qjeVar.f = 1.0f;
        qjeVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        qjeVar.q = floor;
        qjeVar.r = floor;
        qjeVar.v = 2.0f;
        qjeVar.B = document2;
        if (vh7.U2(document2, true) || vh7.a5(document2)) {
            boolean U2 = vh7.U2(document2, true);
            byte b2 = qjeVar.b;
            if (U2) {
                b = 1;
            } else {
                b = 4;
            }
            qjeVar.b = (byte) (b2 | b);
        }
        ArrayList arrayList2 = new ArrayList();
        t17Var.p = arrayList2;
        arrayList2.add(qjeVar);
        t17Var.t = 3000L;
        if (vh7.U2(document2, true)) {
            hk4.I(mfe.w0);
            File M = hk4.M(document2, null, true, true);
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
                    t17Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        } else if (vh7.a5(document2)) {
            t17Var.t = (long) (vh7.K0(document2) * 1000.0d);
        }
        PhotoViewer.s0().U1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.s0().p1(arrayList, 0, 11, false, new Object(), rx1Var);
        PhotoViewer s0 = PhotoViewer.s0();
        boolean z = this.b;
        if (z) {
            document = document2;
        } else {
            document = null;
        }
        s0.V(document2, document, true, null);
        h13 e2 = h13.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void j() {
        int i;
        lvb lvbVar = (lvb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        urb urbVar = (urb) this.f;
        try {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            if (this.b) {
                i = 95;
            } else {
                i = 99;
            }
            bitmap.compress(compressFormat, i, new FileOutputStream(file));
        } catch (Exception e) {
            mk4.g(e, true);
        }
        an.h3(new yob(lvbVar, urbVar, file, (byte) 6));
    }

    private final void k() {
        ((ybe) this.c).C0((TLMethod) this.d, this.b, (String) this.e, (TL_account.passwordInputSettings) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io7.run():void");
    }

    public io7(c4b c4bVar, boolean z, TLObject tLObject, TLRPC.TL_error tL_error, y3b y3bVar) {
        this.a = (byte) 21;
        this.c = c4bVar;
        this.b = z;
        this.e = tLObject;
        this.d = tL_error;
        this.f = y3bVar;
    }

    public io7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public io7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public io7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public io7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public io7(TLRPC.payments_GiveawayInfo payments_giveawayinfo, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = payments_giveawayinfo;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public io7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
