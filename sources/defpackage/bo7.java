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
public final class bo7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public bo7(epa epaVar, TLMethod_messages_editMessage tLMethod_messages_editMessage, qh7 qh7Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = epaVar;
        this.d = tLMethod_messages_editMessage;
        this.f = qh7Var;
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
        eq3 eq3Var = ((pp3) this.c).a;
        int i9 = 0;
        if (tL_error == null) {
            TLRPC.User b2 = eq3Var.getMessagesController().b2(Long.valueOf(eq3Var.getUserConfig().e()));
            if (b2 == null) {
                b2 = eq3Var.getUserConfig().f();
                if (b2 != null) {
                    eq3Var.getMessagesController().o4(b2, false, false);
                } else {
                    return;
                }
            } else {
                eq3Var.getUserConfig().v(b2);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize y = mk4.y(arrayList, 150, false, null, false);
            TLRPC.PhotoSize y2 = mk4.y(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                z = null;
            } else {
                z = mk4.z(1000, tL_photos_photo.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            b2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && eq3Var.l4 != null) {
                i6 = ((e) eq3Var).currentAccount;
                mk4.I(i6);
                File M = mk4.M(y, null, true, true);
                i7 = ((e) eq3Var).currentAccount;
                mk4.I(i7);
                mk4.M(eq3Var.l4, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(eq3Var.l4.volume_id);
                sb.append("_");
                String j = bxb.j(sb, eq3Var.l4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                String j2 = bxb.j(sb2, y.location.local_id, "@50_50");
                sz5 z2 = sz5.z();
                i8 = ((e) eq3Var).currentAccount;
                z2.P(j, j2, tz5.m(i8, 1, b2));
            }
            if (z != null && str != null) {
                i5 = ((e) eq3Var).currentAccount;
                mk4.I(i5);
                new File(str).renameTo(mk4.M(z, "mp4", true, true));
            } else if (y2 != null && eq3Var.m4 != null) {
                i3 = ((e) eq3Var).currentAccount;
                mk4.I(i3);
                File M2 = mk4.M(y2, null, true, true);
                i4 = ((e) eq3Var).currentAccount;
                mk4.I(i4);
                mk4.M(eq3Var.m4, null, true, true).renameTo(M2);
            }
            eq3Var.getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            i9 = 0;
            eq3Var.getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull c2 = eq3Var.getMessagesController().c2(eq3Var.getUserConfig().e());
            if (c2 != null) {
                c2.profile_photo = tL_photos_photo.photo;
                eq3Var.getMessagesStorage().p2(c2, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        eq3Var.l4 = fileLocation;
        eq3Var.m4 = fileLocation;
        v28 notificationCenter = eq3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i9] = Integer.valueOf(cq7.A5);
        notificationCenter.k(2, objArr);
        eq3Var.getNotificationCenter().k(v28.l0, new Object[i9]);
        eq3Var.getUserConfig().u(true);
        i = ((e) eq3Var).currentAccount;
        cq7.w1(i).B4(0L, "USERPIC_SETUP");
        eq3Var.y5();
        u51 u51Var = eq3Var.n4;
        if (u51Var != null) {
            l51 l51Var = (l51) u51Var.e;
            kp kpVar = l51Var.d;
            if (this.b) {
                i2 = 2131742139;
            } else {
                i2 = 2131742141;
            }
            kpVar.c(uo6.M0(i2, null), true, true);
            l51Var.setProgress(1.0f);
            o41 button = l51Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            k09.u(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), k93.h, 360L);
            u51 u51Var2 = eq3Var.n4;
            u51Var2.j = 5000;
            u51Var2.i(false);
            eq3Var.n4.i(true);
        }
    }

    private final void b() {
        v84 v84Var = (v84) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        v84Var.a.remove(str2);
        n94 n94Var = v84Var.b;
        s84 s84Var = n94Var.n0;
        HashMap hashMap = n94Var.p0;
        boolean z = s84Var.w;
        boolean z2 = this.b;
        if (z && s84Var.x.equals(str)) {
            n94Var.n0.E(str, "", false, true, z2, str2, tLObject);
        } else if (z2 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
            v84Var.a(str, false);
        } else if ((tLObject instanceof TLRPC.messages_BotResults) && !hashMap.containsKey(str2)) {
            hashMap.put(str2, (TLRPC.messages_BotResults) tLObject);
        }
    }

    private final void c() {
        boolean isEmpty;
        int i;
        int i2;
        dg4 dg4Var = (dg4) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        boolean z = this.b;
        ef efVar = (ef) this.f;
        if (tLObject instanceof TLRPC.Updates) {
            Utilities.d.b(new h34(dg4Var, tLObject, (byte) 13));
            e T = LaunchActivity.T();
            if (T != null && ((isEmpty = TextUtils.isEmpty(tL_textWithEntities.text)) || !z)) {
                b61 b0 = b61.b0(T);
                if (isEmpty) {
                    i = 2131624068;
                    i2 = 2131750776;
                } else {
                    i = 2131623990;
                    i2 = 2131750774;
                }
                yw2.v(null, i2, b0, i, 36);
            }
        }
        efVar.dismiss();
    }

    private final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bo7.d():void");
    }

    private final void e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bo7.e():void");
    }

    private final void f() {
        epa epaVar = (epa) this.c;
        TLMethod tLMethod = (TLMethod) this.e;
        qoa qoaVar = (qoa) this.f;
        epaVar.h0(((TLRPC.Message) this.d).id, this.b);
        if (tLMethod instanceof TLMethod_messages_addPollAnswer) {
            TLRPC.PollAnswer pollAnswer = ((TLMethod_messages_addPollAnswer) tLMethod).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = qoaVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = qoaVar.t;
            }
        } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = qoaVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = qoaVar.t;
            }
        } else if (tLMethod instanceof TLMethod_ephemeral_sendMessage) {
            TLMethod tLMethod2 = qoaVar.c;
            if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = qoaVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = qoaVar.t;
                }
            }
            TLMethod_ephemeral_sendMessage tLMethod_ephemeral_sendMessage = (TLMethod_ephemeral_sendMessage) tLMethod;
            TLRPC.InputMedia inputMedia4 = tLMethod_ephemeral_sendMessage.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                tLMethod_ephemeral_sendMessage.media = qoaVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                tLMethod_ephemeral_sendMessage.media = qoaVar.t;
            }
        } else if (tLMethod instanceof TLMethod_messages_editMessage) {
            TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) tLMethod;
            TLRPC.InputMedia inputMedia5 = tLMethod_messages_editMessage.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                tLMethod_messages_editMessage.media = qoaVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                tLMethod_messages_editMessage.media = qoaVar.t;
            }
        }
        qoaVar.p = true;
        epaVar.L(qoaVar, -1);
    }

    private final void g() {
        TLRPC.Message message;
        epa epaVar = (epa) this.c;
        TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) this.d;
        qh7 qh7Var = (qh7) this.f;
        int sendRequest = epaVar.getConnectionsManager().sendRequest(tLMethod_messages_editMessage, new vk2(epaVar, this.b, qh7Var, tLMethod_messages_editMessage, (e) this.e, (byte) 4));
        if (qh7Var != null && (message = qh7Var.k) != null) {
            message.reqId = sendRequest;
        }
    }

    private final void h() {
        String str;
        k3b k3bVar = (k3b) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        f3b f3bVar = (f3b) this.f;
        k3bVar.H = false;
        boolean z = this.b;
        if (z) {
            k3bVar.b = false;
        }
        if (tLObject instanceof TLRPC.Updates) {
            k3bVar.b((TLRPC.Updates) tLObject, "get");
            return;
        }
        StringBuilder sb = new StringBuilder("getSimBindState error ");
        if (tL_error != null) {
            str = tL_error.text;
        } else {
            str = null;
        }
        sb.append(str);
        k3bVar.v(sb.toString());
        if (z) {
            f3bVar.run();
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
        wx1 wx1Var = (wx1) this.f;
        File w = crb.w(eVar.getCurrentAccount(), "webp");
        int o = xwa.o();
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
            rk4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        l17 l17Var = new l17(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(l17Var);
        zyc zycVar = new zyc();
        zycVar.a = (byte) 0;
        zycVar.C = tL_messages_stickerSet;
        mk4.I(yuc.w0);
        zycVar.j = mk4.M(document2, null, true, true).getAbsolutePath();
        zycVar.c = 0.0f;
        zycVar.d = 0.0f;
        zycVar.f = 1.0f;
        zycVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        zycVar.q = floor;
        zycVar.r = floor;
        zycVar.v = 2.0f;
        zycVar.B = document2;
        if (qh7.U2(document2, true) || qh7.a5(document2)) {
            boolean U2 = qh7.U2(document2, true);
            byte b2 = zycVar.b;
            if (U2) {
                b = 1;
            } else {
                b = 4;
            }
            zycVar.b = (byte) (b2 | b);
        }
        ArrayList arrayList2 = new ArrayList();
        l17Var.p = arrayList2;
        arrayList2.add(zycVar);
        l17Var.t = 3000L;
        if (qh7.U2(document2, true)) {
            mk4.I(yuc.w0);
            File M = mk4.M(document2, null, true, true);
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
                    l17Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
        } else if (qh7.a5(document2)) {
            l17Var.t = (long) (qh7.K0(document2) * 1000.0d);
        }
        PhotoViewer.r0().U1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.r0().p1(arrayList, 0, 11, false, new Object(), wx1Var);
        PhotoViewer r0 = PhotoViewer.r0();
        boolean z = this.b;
        if (z) {
            document = document2;
        } else {
            document = null;
        }
        r0.V(document2, document, true, null);
        n13 e2 = n13.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void j() {
        int i;
        uub uubVar = (uub) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        crb crbVar = (crb) this.f;
        try {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            if (this.b) {
                i = 95;
            } else {
                i = 99;
            }
            bitmap.compress(compressFormat, i, new FileOutputStream(file));
        } catch (Exception e) {
            rk4.g(e, true);
        }
        cn.g3(new gob(uubVar, crbVar, file, (byte) 5));
    }

    private final void k() {
        ((lrc) this.c).C0((TLMethod) this.d, this.b, (String) this.e, (TL_account.passwordInputSettings) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bo7.run():void");
    }

    public bo7(k3b k3bVar, boolean z, TLObject tLObject, TLRPC.TL_error tL_error, f3b f3bVar) {
        this.a = (byte) 21;
        this.c = k3bVar;
        this.b = z;
        this.e = tLObject;
        this.d = tL_error;
        this.f = f3bVar;
    }

    public bo7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public bo7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public bo7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public bo7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public bo7(TLRPC.payments_GiveawayInfo payments_giveawayinfo, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = payments_giveawayinfo;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public bo7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
