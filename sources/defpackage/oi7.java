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
public final class oi7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public oi7(pia piaVar, TLMethod_messages_editMessage tLMethod_messages_editMessage, fc7 fc7Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = piaVar;
        this.d = tLMethod_messages_editMessage;
        this.f = fc7Var;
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
        om3 om3Var = ((yl3) this.c).a;
        int i9 = 0;
        if (tL_error == null) {
            TLRPC.User Z1 = om3Var.getMessagesController().Z1(Long.valueOf(om3Var.getUserConfig().e()));
            if (Z1 == null) {
                Z1 = om3Var.getUserConfig().f();
                if (Z1 != null) {
                    om3Var.getMessagesController().l4(Z1, false, false);
                } else {
                    return;
                }
            } else {
                om3Var.getUserConfig().v(Z1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize y = uf4.y(arrayList, 150, false, null, false);
            TLRPC.PhotoSize y2 = uf4.y(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                z = null;
            } else {
                z = uf4.z(1000, tL_photos_photo.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            Z1.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && om3Var.i4 != null) {
                i6 = ((e) om3Var).currentAccount;
                uf4.I(i6);
                File M = uf4.M(y, null, true, true);
                i7 = ((e) om3Var).currentAccount;
                uf4.I(i7);
                uf4.M(om3Var.i4, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(om3Var.i4.volume_id);
                sb.append("_");
                String l = nu9.l(sb, om3Var.i4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                String l2 = nu9.l(sb2, y.location.local_id, "@50_50");
                fu5 z2 = fu5.z();
                i8 = ((e) om3Var).currentAccount;
                z2.P(l, l2, gu5.m(i8, 1, Z1));
            }
            if (z != null && str != null) {
                i5 = ((e) om3Var).currentAccount;
                uf4.I(i5);
                new File(str).renameTo(uf4.M(z, "mp4", true, true));
            } else if (y2 != null && om3Var.j4 != null) {
                i3 = ((e) om3Var).currentAccount;
                uf4.I(i3);
                File M2 = uf4.M(y2, null, true, true);
                i4 = ((e) om3Var).currentAccount;
                uf4.I(i4);
                uf4.M(om3Var.j4, null, true, true).renameTo(M2);
            }
            om3Var.getMessagesController().U0(Z1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Z1);
            i9 = 0;
            om3Var.getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull a2 = om3Var.getMessagesController().a2(om3Var.getUserConfig().e());
            if (a2 != null) {
                a2.profile_photo = tL_photos_photo.photo;
                om3Var.getMessagesStorage().p2(a2, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        om3Var.i4 = fileLocation;
        om3Var.j4 = fileLocation;
        xw7 notificationCenter = om3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i9] = Integer.valueOf(pk7.w5);
        notificationCenter.k(2, objArr);
        om3Var.getNotificationCenter().k(xw7.l0, new Object[i9]);
        om3Var.getUserConfig().u(true);
        i = ((e) om3Var).currentAccount;
        pk7.u1(i).y4(0L, "USERPIC_SETUP");
        om3Var.r5();
        b41 b41Var = om3Var.k4;
        if (b41Var != null) {
            s31 s31Var = (s31) b41Var.e;
            jo joVar = s31Var.d;
            if (this.b) {
                i2 = 2131742167;
            } else {
                i2 = 2131742169;
            }
            joVar.c(wi6.M0(i2, null), true, true);
            s31Var.setProgress(1.0f);
            v21 button = s31Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            vu8.u(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), a73.h, 360L);
            b41 b41Var2 = om3Var.k4;
            b41Var2.j = 5000;
            b41Var2.i(false);
            om3Var.k4.i(true);
        }
    }

    private final void b() {
        v44 v44Var = (v44) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        v44Var.a.remove(str2);
        n54 n54Var = v44Var.b;
        s44 s44Var = n54Var.k0;
        HashMap hashMap = n54Var.m0;
        boolean z = s44Var.w;
        boolean z2 = this.b;
        if (z && s44Var.x.equals(str)) {
            n54Var.k0.E(str, "", false, true, z2, str2, tLObject);
        } else if (z2 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
            v44Var.a(str, false);
        } else if ((tLObject instanceof TLRPC.messages_BotResults) && !hashMap.containsKey(str2)) {
            hashMap.put(str2, (TLRPC.messages_BotResults) tLObject);
        }
    }

    private final void c() {
        boolean isEmpty;
        int i;
        int i2;
        lb4 lb4Var = (lb4) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        boolean z = this.b;
        de deVar = (de) this.f;
        if (tLObject instanceof TLRPC.Updates) {
            Utilities.d.b(new z24(lb4Var, tLObject, (byte) 10));
            e T = LaunchActivity.T();
            if (T != null && ((isEmpty = TextUtils.isEmpty(tL_textWithEntities.text)) || !z)) {
                j41 b0 = j41.b0(T);
                if (isEmpty) {
                    i = 2131624054;
                    i2 = 2131750809;
                } else {
                    i = 2131623990;
                    i2 = 2131750807;
                }
                xu2.u(null, i2, b0, i, 36);
            }
        }
        deVar.dismiss();
    }

    private final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi7.d():void");
    }

    private final void e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi7.e():void");
    }

    private final void f() {
        pia piaVar = (pia) this.c;
        TLMethod tLMethod = (TLMethod) this.e;
        bia biaVar = (bia) this.f;
        piaVar.h0(((TLRPC.Message) this.d).id, this.b);
        if (tLMethod instanceof TLMethod_messages_addPollAnswer) {
            TLRPC.PollAnswer pollAnswer = ((TLMethod_messages_addPollAnswer) tLMethod).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = biaVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = biaVar.t;
            }
        } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = biaVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = biaVar.t;
            }
        } else if (tLMethod instanceof TLMethod_ephemeral_sendMessage) {
            TLMethod tLMethod2 = biaVar.c;
            if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = biaVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = biaVar.t;
                }
            }
            TLMethod_ephemeral_sendMessage tLMethod_ephemeral_sendMessage = (TLMethod_ephemeral_sendMessage) tLMethod;
            TLRPC.InputMedia inputMedia4 = tLMethod_ephemeral_sendMessage.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                tLMethod_ephemeral_sendMessage.media = biaVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                tLMethod_ephemeral_sendMessage.media = biaVar.t;
            }
        } else if (tLMethod instanceof TLMethod_messages_editMessage) {
            TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) tLMethod;
            TLRPC.InputMedia inputMedia5 = tLMethod_messages_editMessage.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                tLMethod_messages_editMessage.media = biaVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                tLMethod_messages_editMessage.media = biaVar.t;
            }
        }
        biaVar.p = true;
        piaVar.L(biaVar, -1);
    }

    private final void g() {
        TLRPC.Message message;
        pia piaVar = (pia) this.c;
        TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) this.d;
        fc7 fc7Var = (fc7) this.f;
        int sendRequest = piaVar.getConnectionsManager().sendRequest(tLMethod_messages_editMessage, new qi2(piaVar, this.b, fc7Var, tLMethod_messages_editMessage, (e) this.e, (byte) 4));
        if (fc7Var != null && (message = fc7Var.k) != null) {
            message.reqId = sendRequest;
        }
    }

    private final void h() {
        String str;
        swa swaVar = (swa) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        owa owaVar = (owa) this.f;
        swaVar.E = false;
        boolean z = this.b;
        if (z) {
            swaVar.b = false;
        }
        if (tLObject instanceof TLRPC.Updates) {
            swaVar.b((TLRPC.Updates) tLObject, "get");
            return;
        }
        StringBuilder sb = new StringBuilder("getSimBindState error ");
        if (tL_error != null) {
            str = tL_error.text;
        } else {
            str = null;
        }
        sb.append(str);
        swaVar.v(sb.toString());
        if (z) {
            owaVar.run();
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
        zv1 zv1Var = (zv1) this.f;
        File w = hkb.w(eVar.getCurrentAccount(), "webp");
        int o = hqa.o();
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
            zf4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        xv6 xv6Var = new xv6(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(xv6Var);
        dsc dscVar = new dsc();
        dscVar.a = (byte) 0;
        dscVar.C = tL_messages_stickerSet;
        uf4.I(znc.t0);
        dscVar.j = uf4.M(document2, null, true, true).getAbsolutePath();
        dscVar.c = 0.0f;
        dscVar.d = 0.0f;
        dscVar.f = 1.0f;
        dscVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        dscVar.q = floor;
        dscVar.r = floor;
        dscVar.v = 2.0f;
        dscVar.B = document2;
        if (fc7.Q2(document2, true) || fc7.Y4(document2)) {
            boolean Q2 = fc7.Q2(document2, true);
            byte b2 = dscVar.b;
            if (Q2) {
                b = 1;
            } else {
                b = 4;
            }
            dscVar.b = (byte) (b2 | b);
        }
        ArrayList arrayList2 = new ArrayList();
        xv6Var.p = arrayList2;
        arrayList2.add(dscVar);
        xv6Var.t = 3000L;
        if (fc7.Q2(document2, true)) {
            uf4.I(znc.t0);
            File M = uf4.M(document2, null, true, true);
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
                    xv6Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        } else if (fc7.Y4(document2)) {
            xv6Var.t = (long) (fc7.K0(document2) * 1000.0d);
        }
        PhotoViewer.s0().U1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.s0().p1(arrayList, 0, 11, false, new Object(), zv1Var);
        PhotoViewer s0 = PhotoViewer.s0();
        boolean z = this.b;
        if (z) {
            document = document2;
        } else {
            document = null;
        }
        s0.V(document2, document, true, null);
        fz2 e2 = fz2.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void j() {
        int i;
        xnb xnbVar = (xnb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        hkb hkbVar = (hkb) this.f;
        try {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            if (this.b) {
                i = 95;
            } else {
                i = 99;
            }
            bitmap.compress(compressFormat, i, new FileOutputStream(file));
        } catch (Exception e) {
            zf4.g(e, true);
        }
        bm.g3(new djb(xnbVar, hkbVar, file, (byte) 4));
    }

    private final void k() {
        ((lkc) this.c).v0((TLMethod) this.d, this.b, (String) this.e, (TL_account.passwordInputSettings) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi7.run():void");
    }

    public oi7(swa swaVar, boolean z, TLObject tLObject, TLRPC.TL_error tL_error, owa owaVar) {
        this.a = (byte) 21;
        this.c = swaVar;
        this.b = z;
        this.e = tLObject;
        this.d = tL_error;
        this.f = owaVar;
    }

    public oi7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public oi7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public oi7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public oi7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public oi7(TLRPC.payments_GiveawayInfo payments_giveawayinfo, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = payments_giveawayinfo;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public oi7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
