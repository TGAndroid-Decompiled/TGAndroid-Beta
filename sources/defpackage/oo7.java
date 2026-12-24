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
import org.telegram.tlgen.TLMethod_ephemeral_sendMessage;
import org.telegram.tlgen.TLMethod_messages_addPollAnswer;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class oo7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public oo7(eqa eqaVar, TLMethod_messages_editMessage tLMethod_messages_editMessage, fi7 fi7Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = eqaVar;
        this.d = tLMethod_messages_editMessage;
        this.f = fi7Var;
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
        gq3 gq3Var = ((rp3) this.c).a;
        int i9 = 0;
        if (tL_error == null) {
            TLRPC.User a2 = gq3Var.getMessagesController().a2(Long.valueOf(gq3Var.getUserConfig().e()));
            if (a2 == null) {
                a2 = gq3Var.getUserConfig().f();
                if (a2 != null) {
                    gq3Var.getMessagesController().n4(a2, false, false);
                } else {
                    return;
                }
            } else {
                gq3Var.getUserConfig().v(a2);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize y = ok4.y(arrayList, 150, false, null, false);
            TLRPC.PhotoSize y2 = ok4.y(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                z = null;
            } else {
                z = ok4.z(1000, tL_photos_photo.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            a2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && gq3Var.l4 != null) {
                i6 = ((e) gq3Var).currentAccount;
                ok4.I(i6);
                File M = ok4.M(y, null, true, true);
                i7 = ((e) gq3Var).currentAccount;
                ok4.I(i7);
                ok4.M(gq3Var.l4, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(gq3Var.l4.volume_id);
                sb.append("_");
                String i10 = xyb.i(sb, gq3Var.l4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                String i11 = xyb.i(sb2, y.location.local_id, "@50_50");
                wz5 z2 = wz5.z();
                i8 = ((e) gq3Var).currentAccount;
                z2.P(i10, i11, xz5.m(i8, 1, a2));
            }
            if (z != null && str != null) {
                i5 = ((e) gq3Var).currentAccount;
                ok4.I(i5);
                new File(str).renameTo(ok4.M(z, "mp4", true, true));
            } else if (y2 != null && gq3Var.m4 != null) {
                i3 = ((e) gq3Var).currentAccount;
                ok4.I(i3);
                File M2 = ok4.M(y2, null, true, true);
                i4 = ((e) gq3Var).currentAccount;
                ok4.I(i4);
                ok4.M(gq3Var.m4, null, true, true).renameTo(M2);
            }
            gq3Var.getMessagesController().V0(a2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(a2);
            i9 = 0;
            gq3Var.getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull b2 = gq3Var.getMessagesController().b2(gq3Var.getUserConfig().e());
            if (b2 != null) {
                b2.profile_photo = tL_photos_photo.photo;
                gq3Var.getMessagesStorage().p2(b2, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        gq3Var.l4 = fileLocation;
        gq3Var.m4 = fileLocation;
        j38 notificationCenter = gq3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i9] = Integer.valueOf(pq7.A5);
        notificationCenter.k(2, objArr);
        gq3Var.getNotificationCenter().k(j38.l0, new Object[i9]);
        gq3Var.getUserConfig().u(true);
        i = ((e) gq3Var).currentAccount;
        pq7.v1(i).A4(0L, "USERPIC_SETUP");
        gq3Var.y5();
        w51 w51Var = gq3Var.n4;
        if (w51Var != null) {
            n51 n51Var = (n51) w51Var.e;
            kp kpVar = n51Var.d;
            if (this.b) {
                i2 = 2131742136;
            } else {
                i2 = 2131742138;
            }
            kpVar.c(xo6.M0(i2, null), true, true);
            n51Var.setProgress(1.0f);
            q41 button = n51Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            j19.u(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), m93.h, 360L);
            w51 w51Var2 = gq3Var.n4;
            w51Var2.j = 5000;
            w51Var2.i(false);
            gq3Var.n4.i(true);
        }
    }

    private final void b() {
        x84 x84Var = (x84) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        x84Var.a.remove(str2);
        p94 p94Var = x84Var.b;
        u84 u84Var = p94Var.n0;
        HashMap hashMap = p94Var.p0;
        boolean z = u84Var.w;
        boolean z2 = this.b;
        if (z && u84Var.x.equals(str)) {
            p94Var.n0.E(str, "", false, true, z2, str2, tLObject);
        } else if (z2 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
            x84Var.a(str, false);
        } else if ((tLObject instanceof TLRPC.messages_BotResults) && !hashMap.containsKey(str2)) {
            hashMap.put(str2, (TLRPC.messages_BotResults) tLObject);
        }
    }

    private final void c() {
        boolean isEmpty;
        int i;
        int i2;
        fg4 fg4Var = (fg4) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        boolean z = this.b;
        ef efVar = (ef) this.f;
        if (tLObject instanceof TLRPC.Updates) {
            Utilities.d.b(new j34(fg4Var, tLObject, (byte) 13));
            e T = LaunchActivity.T();
            if (T != null && ((isEmpty = TextUtils.isEmpty(tL_textWithEntities.text)) || !z)) {
                d61 b0 = d61.b0(T);
                if (isEmpty) {
                    i = 2131624068;
                    i2 = 2131750776;
                } else {
                    i = 2131623990;
                    i2 = 2131750774;
                }
                ax2.v(null, i2, b0, i, 36);
            }
        }
        efVar.dismiss();
    }

    private final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oo7.d():void");
    }

    private final void e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oo7.e():void");
    }

    private final void f() {
        eqa eqaVar = (eqa) this.c;
        TLMethod tLMethod = (TLMethod) this.e;
        qpa qpaVar = (qpa) this.f;
        eqaVar.h0(((TLRPC.Message) this.d).id, this.b);
        if (tLMethod instanceof TLMethod_messages_addPollAnswer) {
            TLRPC.PollAnswer pollAnswer = ((TLMethod_messages_addPollAnswer) tLMethod).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = qpaVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = qpaVar.t;
            }
        } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = qpaVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = qpaVar.t;
            }
        } else if (tLMethod instanceof TLMethod_ephemeral_sendMessage) {
            TLMethod tLMethod2 = qpaVar.c;
            if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = qpaVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = qpaVar.t;
                }
            }
            TLMethod_ephemeral_sendMessage tLMethod_ephemeral_sendMessage = (TLMethod_ephemeral_sendMessage) tLMethod;
            TLRPC.InputMedia inputMedia4 = tLMethod_ephemeral_sendMessage.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                tLMethod_ephemeral_sendMessage.media = qpaVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                tLMethod_ephemeral_sendMessage.media = qpaVar.t;
            }
        } else if (tLMethod instanceof TLMethod_messages_editMessage) {
            TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) tLMethod;
            TLRPC.InputMedia inputMedia5 = tLMethod_messages_editMessage.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                tLMethod_messages_editMessage.media = qpaVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                tLMethod_messages_editMessage.media = qpaVar.t;
            }
        }
        qpaVar.p = true;
        eqaVar.L(qpaVar, -1);
    }

    private final void g() {
        TLRPC.Message message;
        eqa eqaVar = (eqa) this.c;
        TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) this.d;
        fi7 fi7Var = (fi7) this.f;
        int sendRequest = eqaVar.getConnectionsManager().sendRequest(tLMethod_messages_editMessage, new xk2(eqaVar, this.b, fi7Var, tLMethod_messages_editMessage, (e) this.e, (byte) 4));
        if (fi7Var != null && (message = fi7Var.k) != null) {
            message.reqId = sendRequest;
        }
    }

    private final void h() {
        String str;
        k4b k4bVar = (k4b) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        g4b g4bVar = (g4b) this.f;
        k4bVar.H = false;
        boolean z = this.b;
        if (z) {
            k4bVar.b = false;
        }
        if (tLObject instanceof TLRPC.Updates) {
            k4bVar.b((TLRPC.Updates) tLObject, "get");
            return;
        }
        StringBuilder sb = new StringBuilder("getSimBindState error ");
        if (tL_error != null) {
            str = tL_error.text;
        } else {
            str = null;
        }
        sb.append(str);
        k4bVar.v(sb.toString());
        if (z) {
            g4bVar.run();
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
        yx1 yx1Var = (yx1) this.f;
        File w = bsb.w(eVar.getCurrentAccount(), "webp");
        int o = yxa.o();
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
            tk4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        a27 a27Var = new a27(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(a27Var);
        l0d l0dVar = new l0d();
        l0dVar.a = (byte) 0;
        l0dVar.C = tL_messages_stickerSet;
        ok4.I(hwc.w0);
        l0dVar.j = ok4.M(document2, null, true, true).getAbsolutePath();
        l0dVar.c = 0.0f;
        l0dVar.d = 0.0f;
        l0dVar.f = 1.0f;
        l0dVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        l0dVar.q = floor;
        l0dVar.r = floor;
        l0dVar.v = 2.0f;
        l0dVar.B = document2;
        if (fi7.U2(document2, true) || fi7.a5(document2)) {
            boolean U2 = fi7.U2(document2, true);
            byte b2 = l0dVar.b;
            if (U2) {
                b = 1;
            } else {
                b = 4;
            }
            l0dVar.b = (byte) (b2 | b);
        }
        ArrayList arrayList2 = new ArrayList();
        a27Var.p = arrayList2;
        arrayList2.add(l0dVar);
        a27Var.t = 3000L;
        if (fi7.U2(document2, true)) {
            ok4.I(hwc.w0);
            File M = ok4.M(document2, null, true, true);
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
                    a27Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        } else if (fi7.a5(document2)) {
            a27Var.t = (long) (fi7.K0(document2) * 1000.0d);
        }
        PhotoViewer.r0().U1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.r0().p1(arrayList, 0, 11, false, new Object(), yx1Var);
        PhotoViewer r0 = PhotoViewer.r0();
        boolean z = this.b;
        if (z) {
            document = document2;
        } else {
            document = null;
        }
        r0.V(document2, document, true, null);
        p13 e2 = p13.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void j() {
        int i;
        svb svbVar = (svb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        bsb bsbVar = (bsb) this.f;
        try {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            if (this.b) {
                i = 95;
            } else {
                i = 99;
            }
            bitmap.compress(compressFormat, i, new FileOutputStream(file));
        } catch (Exception e) {
            tk4.g(e, true);
        }
        cn.g3(new fpb(svbVar, bsbVar, file, (byte) 6));
    }

    private final void k() {
        ((usc) this.c).C0((TLMethod) this.d, this.b, (String) this.e, (TL_account.passwordInputSettings) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oo7.run():void");
    }

    public oo7(k4b k4bVar, boolean z, TLObject tLObject, TLRPC.TL_error tL_error, g4b g4bVar) {
        this.a = (byte) 21;
        this.c = k4bVar;
        this.b = z;
        this.e = tLObject;
        this.d = tL_error;
        this.f = g4bVar;
    }

    public oo7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public oo7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public oo7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public oo7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public oo7(TLRPC.payments_GiveawayInfo payments_giveawayinfo, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = payments_giveawayinfo;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public oo7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
