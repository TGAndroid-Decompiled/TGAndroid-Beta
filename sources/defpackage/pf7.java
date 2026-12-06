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
public final class pf7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public pf7(vea veaVar, TLRPC.TL_messages_editMessage tL_messages_editMessage, k97 k97Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = veaVar;
        this.d = tL_messages_editMessage;
        this.f = k97Var;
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
        xl3 xl3Var = ((il3) this.c).a;
        int i9 = 0;
        if (tL_error == null) {
            TLRPC.User X1 = xl3Var.getMessagesController().X1(Long.valueOf(xl3Var.getUserConfig().e()));
            if (X1 == null) {
                X1 = xl3Var.getUserConfig().f();
                if (X1 != null) {
                    xl3Var.getMessagesController().j4(X1, false, false);
                } else {
                    return;
                }
            } else {
                xl3Var.getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = df4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = df4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = df4.y(1000, tL_photos_photo.photo.video_sizes);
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
            if (x != null && xl3Var.i4 != null) {
                i6 = ((e) xl3Var).currentAccount;
                df4.H(i6);
                File L = df4.L(x, null, true, true);
                i7 = ((e) xl3Var).currentAccount;
                df4.H(i7);
                df4.L(xl3Var.i4, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(xl3Var.i4.volume_id);
                sb.append("_");
                String l = to9.l(sb, xl3Var.i4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                String l2 = to9.l(sb2, x.location.local_id, "@50_50");
                rr5 z = rr5.z();
                i8 = ((e) xl3Var).currentAccount;
                z.P(l, l2, sr5.m(i8, 1, X1));
            }
            if (y != null && str != null) {
                i5 = ((e) xl3Var).currentAccount;
                df4.H(i5);
                new File(str).renameTo(df4.L(y, "mp4", true, true));
            } else if (x2 != null && xl3Var.j4 != null) {
                i3 = ((e) xl3Var).currentAccount;
                df4.H(i3);
                File L2 = df4.L(x2, null, true, true);
                i4 = ((e) xl3Var).currentAccount;
                df4.H(i4);
                df4.L(xl3Var.j4, null, true, true).renameTo(L2);
            }
            xl3Var.getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            i9 = 0;
            xl3Var.getMessagesStorage().o1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = xl3Var.getMessagesController().Y1(xl3Var.getUserConfig().e());
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                xl3Var.getMessagesStorage().m2(Y1, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        xl3Var.i4 = fileLocation;
        xl3Var.j4 = fileLocation;
        yt7 notificationCenter = xl3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i9] = Integer.valueOf(qh7.w5);
        notificationCenter.k(2, objArr);
        xl3Var.getNotificationCenter().k(yt7.l0, new Object[i9]);
        xl3Var.getUserConfig().u(true);
        i = ((e) xl3Var).currentAccount;
        qh7.s1(i).w4(0L, "USERPIC_SETUP");
        xl3Var.q5();
        z31 z31Var = xl3Var.k4;
        if (z31Var != null) {
            q31 q31Var = (q31) z31Var.e;
            ao aoVar = q31Var.d;
            if (this.b) {
                i2 = 2131742293;
            } else {
                i2 = 2131742295;
            }
            aoVar.c(fg6.M0(i2, null), true, true);
            q31Var.setProgress(1.0f);
            t21 button = q31Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            er8.t(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), n63.h, 360L);
            z31 z31Var2 = xl3Var.k4;
            z31Var2.j = 5000;
            z31Var2.i(false);
            xl3Var.k4.i(true);
        }
    }

    private final void b() {
        e44 e44Var = (e44) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        e44Var.a.remove(str2);
        w44 w44Var = e44Var.b;
        b44 b44Var = w44Var.k0;
        HashMap hashMap = w44Var.m0;
        boolean z = b44Var.w;
        boolean z2 = this.b;
        if (z && b44Var.x.equals(str)) {
            w44Var.k0.E(str, "", false, true, z2, str2, tLObject);
        } else if (z2 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
            e44Var.a(str, false);
        } else if ((tLObject instanceof TLRPC.messages_BotResults) && !hashMap.containsKey(str2)) {
            hashMap.put(str2, (TLRPC.messages_BotResults) tLObject);
        }
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pf7.c():void");
    }

    private final void d() {
        ((p) this.c).y0(this.b, (String) this.d, (String) this.e, (TL_account.updatePasswordSettings) this.f);
    }

    private final void e() {
        ((p) this.c).x0((TLRPC.TL_error) this.d, this.b, (TLObject) this.e, (String) this.f);
    }

    private final void f() {
        bq9.f((e) this.e, (Context) this.c, (nvb) this.d, (lp9) this.f, this.b);
    }

    private final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pf7.g():void");
    }

    private final void h() {
        vea veaVar = (vea) this.c;
        TLObject tLObject = (TLObject) this.e;
        hea heaVar = (hea) this.f;
        veaVar.h0(((TLRPC.Message) this.d).id, this.b);
        if (tLObject instanceof TLRPC.TL_messages_addPollAnswer) {
            TLRPC.PollAnswer pollAnswer = ((TLRPC.TL_messages_addPollAnswer) tLObject).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = heaVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = heaVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = heaVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = heaVar.t;
            }
        } else if (tLObject instanceof TL_ephemeral.TL_sendMessage) {
            TLObject tLObject2 = heaVar.c;
            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = heaVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = heaVar.t;
                }
            }
            TL_ephemeral.TL_sendMessage tL_sendMessage = (TL_ephemeral.TL_sendMessage) tLObject;
            TLRPC.InputMedia inputMedia4 = tL_sendMessage.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_sendMessage.media = heaVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                tL_sendMessage.media = heaVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_editMessage) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) tLObject;
            TLRPC.InputMedia inputMedia5 = tL_messages_editMessage.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_editMessage.media = heaVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_editMessage.media = heaVar.t;
            }
        }
        heaVar.p = true;
        veaVar.L(heaVar, -1);
    }

    private final void i() {
        TLRPC.Message message;
        vea veaVar = (vea) this.c;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
        k97 k97Var = (k97) this.f;
        int sendRequest = veaVar.getConnectionsManager().sendRequest(tL_messages_editMessage, new bi2(veaVar, this.b, k97Var, tL_messages_editMessage, (e) this.e, (byte) 4));
        if (k97Var != null && (message = k97Var.k) != null) {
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
        gw1 gw1Var = (gw1) this.f;
        File w = ufb.w(eVar.getCurrentAccount(), "webp");
        int o = fma.o();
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
            if4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        ct6 ct6Var = new ct6(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(ct6Var);
        jmc jmcVar = new jmc();
        jmcVar.a = (byte) 0;
        jmcVar.C = tL_messages_stickerSet;
        df4.H(uic.t0);
        jmcVar.j = df4.L(document2, null, true, true).getAbsolutePath();
        jmcVar.c = 0.0f;
        jmcVar.d = 0.0f;
        jmcVar.f = 1.0f;
        jmcVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        jmcVar.q = floor;
        jmcVar.r = floor;
        jmcVar.v = 2.0f;
        jmcVar.B = document2;
        if (k97.L2(document2, true) || k97.O4(document2)) {
            boolean L2 = k97.L2(document2, true);
            byte b2 = jmcVar.b;
            if (L2) {
                b = 1;
            } else {
                b = 4;
            }
            jmcVar.b = (byte) (b2 | b);
        }
        ArrayList arrayList2 = new ArrayList();
        ct6Var.p = arrayList2;
        arrayList2.add(jmcVar);
        ct6Var.t = 3000L;
        if (k97.L2(document2, true)) {
            df4.H(uic.t0);
            File L = df4.L(document2, null, true, true);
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
                    ct6Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
        } else if (k97.O4(document2)) {
            ct6Var.t = (long) (k97.H0(document2) * 1000.0d);
        }
        PhotoViewer.r0().T1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.r0().o1(arrayList, 0, 11, false, new Object(), gw1Var);
        PhotoViewer r0 = PhotoViewer.r0();
        boolean z = this.b;
        if (z) {
            document = document2;
        } else {
            document = null;
        }
        r0.V(document2, document, true, null);
        ty2 e2 = ty2.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void k() {
        int i;
        kjb kjbVar = (kjb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        ufb ufbVar = (ufb) this.f;
        try {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            if (this.b) {
                i = 95;
            } else {
                i = 99;
            }
            bitmap.compress(compressFormat, i, new FileOutputStream(file));
        } catch (Exception e) {
            if4.g(e, true);
        }
        ul.e3(new vza(kjbVar, ufbVar, file, (byte) 23));
    }

    private final void l() {
        ((lfc) this.c).A0((TLObject) this.d, this.b, (String) this.e, (TL_account.passwordInputSettings) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pf7.run():void");
    }

    public pf7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public pf7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public pf7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public pf7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public pf7(TLRPC.payments_GiveawayInfo payments_giveawayinfo, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = payments_giveawayinfo;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public pf7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
