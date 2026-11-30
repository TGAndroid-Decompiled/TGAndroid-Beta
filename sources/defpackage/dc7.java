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
public final class dc7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public dc7(eaa eaaVar, TLRPC.TL_messages_editMessage tL_messages_editMessage, y57 y57Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = eaaVar;
        this.d = tL_messages_editMessage;
        this.f = y57Var;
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
        dk3 dk3Var = ((oj3) this.c).a;
        int i9 = 0;
        if (tL_error == null) {
            TLRPC.User X1 = dk3Var.getMessagesController().X1(Long.valueOf(dk3Var.getUserConfig().e()));
            if (X1 == null) {
                X1 = dk3Var.getUserConfig().f();
                if (X1 != null) {
                    dk3Var.getMessagesController().i4(X1, false, false);
                } else {
                    return;
                }
            } else {
                dk3Var.getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = tc4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = tc4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = tc4.y(1000, tL_photos_photo.photo.video_sizes);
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
            if (x != null && dk3Var.i4 != null) {
                i6 = ((e) dk3Var).currentAccount;
                tc4.H(i6);
                File K = tc4.K(x, null, true, true);
                i7 = ((e) dk3Var).currentAccount;
                tc4.H(i7);
                tc4.K(dk3Var.i4, null, true, true).renameTo(K);
                StringBuilder sb = new StringBuilder();
                sb.append(dk3Var.i4.volume_id);
                sb.append("_");
                String l = ck9.l(sb, dk3Var.i4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                String l2 = ck9.l(sb2, x.location.local_id, "@50_50");
                ho5 z = ho5.z();
                i8 = ((e) dk3Var).currentAccount;
                z.O(l, l2, io5.m(i8, 1, X1));
            }
            if (y != null && str != null) {
                i5 = ((e) dk3Var).currentAccount;
                tc4.H(i5);
                new File(str).renameTo(tc4.K(y, "mp4", true, true));
            } else if (x2 != null && dk3Var.j4 != null) {
                i3 = ((e) dk3Var).currentAccount;
                tc4.H(i3);
                File K2 = tc4.K(x2, null, true, true);
                i4 = ((e) dk3Var).currentAccount;
                tc4.H(i4);
                tc4.K(dk3Var.j4, null, true, true).renameTo(K2);
            }
            dk3Var.getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            i9 = 0;
            dk3Var.getMessagesStorage().n1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = dk3Var.getMessagesController().Y1(dk3Var.getUserConfig().e());
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                dk3Var.getMessagesStorage().l2(Y1, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        dk3Var.i4 = fileLocation;
        dk3Var.j4 = fileLocation;
        ep7 notificationCenter = dk3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i9] = Integer.valueOf(ce7.s5);
        notificationCenter.k(2, objArr);
        dk3Var.getNotificationCenter().k(ep7.j0, new Object[i9]);
        dk3Var.getUserConfig().u(true);
        i = ((e) dk3Var).currentAccount;
        ce7.s1(i).v4(0L, "USERPIC_SETUP");
        dk3Var.p5();
        w21 w21Var = dk3Var.k4;
        if (w21Var != null) {
            n21 n21Var = (n21) w21Var.e;
            hn hnVar = n21Var.d;
            if (this.b) {
                i2 = 2131742416;
            } else {
                i2 = 2131742418;
            }
            hnVar.c(sc6.M0(i2, null), true, true);
            n21Var.setProgress(1.0f);
            q11 button = n21Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            km8.t(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), t43.h, 360L);
            w21 w21Var2 = dk3Var.k4;
            w21Var2.j = 5000;
            w21Var2.i(false);
            dk3Var.k4.i(true);
        }
    }

    private final void b() {
        f24 f24Var = (f24) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        f24Var.a.remove(str2);
        x24 x24Var = f24Var.b;
        c24 c24Var = x24Var.k0;
        HashMap hashMap = x24Var.m0;
        boolean z = c24Var.w;
        boolean z2 = this.b;
        if (z && c24Var.x.equals(str)) {
            x24Var.k0.E(str, "", false, true, z2, str2, tLObject);
        } else if (z2 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
            f24Var.a(str, false);
        } else if ((tLObject instanceof TLRPC.messages_BotResults) && !hashMap.containsKey(str2)) {
            hashMap.put(str2, (TLRPC.messages_BotResults) tLObject);
        }
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.c():void");
    }

    private final void d() {
        ((p) this.c).x0(this.b, (String) this.d, (String) this.e, (TL_account.updatePasswordSettings) this.f);
    }

    private final void e() {
        ((p) this.c).w0((TLRPC.TL_error) this.d, this.b, (TLObject) this.e, (String) this.f);
    }

    private final void f() {
        kl9.f((e) this.e, (Context) this.c, (kqb) this.d, (uk9) this.f, this.b);
    }

    private final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.g():void");
    }

    private final void h() {
        eaa eaaVar = (eaa) this.c;
        TLObject tLObject = (TLObject) this.e;
        p9a p9aVar = (p9a) this.f;
        eaaVar.h0(((TLRPC.Message) this.d).id, this.b);
        if (tLObject instanceof TLRPC.TL_messages_addPollAnswer) {
            TLRPC.PollAnswer pollAnswer = ((TLRPC.TL_messages_addPollAnswer) tLObject).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = p9aVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = p9aVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = p9aVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = p9aVar.t;
            }
        } else if (tLObject instanceof TL_ephemeral.TL_sendMessage) {
            TLObject tLObject2 = p9aVar.c;
            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = p9aVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = p9aVar.t;
                }
            }
            TL_ephemeral.TL_sendMessage tL_sendMessage = (TL_ephemeral.TL_sendMessage) tLObject;
            TLRPC.InputMedia inputMedia4 = tL_sendMessage.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_sendMessage.media = p9aVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                tL_sendMessage.media = p9aVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_editMessage) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) tLObject;
            TLRPC.InputMedia inputMedia5 = tL_messages_editMessage.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_editMessage.media = p9aVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_editMessage.media = p9aVar.t;
            }
        }
        p9aVar.p = true;
        eaaVar.L(p9aVar, -1);
    }

    private final void i() {
        TLRPC.Message message;
        eaa eaaVar = (eaa) this.c;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
        y57 y57Var = (y57) this.f;
        int sendRequest = eaaVar.getConnectionsManager().sendRequest(tL_messages_editMessage, new pg2(eaaVar, this.b, y57Var, tL_messages_editMessage, (e) this.e, (byte) 4));
        if (y57Var != null && (message = y57Var.k) != null) {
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
        File w = rab.w(eVar.getCurrentAccount(), "webp");
        int o = kha.o();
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
            yc4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        rp6 rp6Var = new rp6(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(rp6Var);
        dhc dhcVar = new dhc();
        dhcVar.a = (byte) 0;
        dhcVar.C = tL_messages_stickerSet;
        tc4.H(pdc.t0);
        dhcVar.j = tc4.K(document2, null, true, true).getAbsolutePath();
        dhcVar.c = 0.0f;
        dhcVar.d = 0.0f;
        dhcVar.f = 1.0f;
        dhcVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        dhcVar.q = floor;
        dhcVar.r = floor;
        dhcVar.v = 2.0f;
        dhcVar.B = document2;
        if (y57.K2(document2, true) || y57.N4(document2)) {
            boolean K2 = y57.K2(document2, true);
            byte b2 = dhcVar.b;
            if (K2) {
                b = 1;
            } else {
                b = 4;
            }
            dhcVar.b = (byte) (b2 | b);
        }
        ArrayList arrayList2 = new ArrayList();
        rp6Var.p = arrayList2;
        arrayList2.add(dhcVar);
        rp6Var.t = 3000L;
        if (y57.K2(document2, true)) {
            tc4.H(pdc.t0);
            File K = tc4.K(document2, null, true, true);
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
                    rp6Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
        } else if (y57.N4(document2)) {
            rp6Var.t = (long) (y57.H0(document2) * 1000.0d);
        }
        PhotoViewer.q0().T1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.q0().o1(arrayList, 0, 11, false, new Object(), cv1Var);
        PhotoViewer q0 = PhotoViewer.q0();
        boolean z = this.b;
        if (z) {
            document = document2;
        } else {
            document = null;
        }
        q0.U(document2, document, true, null);
        ax2 e2 = ax2.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void k() {
        int i;
        jeb jebVar = (jeb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        rab rabVar = (rab) this.f;
        try {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            if (this.b) {
                i = 95;
            } else {
                i = 99;
            }
            bitmap.compress(compressFormat, i, new FileOutputStream(file));
        } catch (Exception e) {
            yc4.g(e, true);
        }
        gl.d3(new dva(jebVar, rabVar, file, (byte) 21));
    }

    private final void l() {
        ((gac) this.c).z0((TLObject) this.d, this.b, (String) this.e, (TL_account.passwordInputSettings) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.run():void");
    }

    public dc7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public dc7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public dc7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public dc7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public dc7(TLRPC.payments_GiveawayInfo payments_giveawayinfo, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = payments_giveawayinfo;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public dc7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
