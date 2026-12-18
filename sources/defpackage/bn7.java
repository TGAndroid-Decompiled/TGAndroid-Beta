package defpackage;

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class bn7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public bn7(noa noaVar, TLRPC.TL_messages_editMessage tL_messages_editMessage, ug7 ug7Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = noaVar;
        this.d = tL_messages_editMessage;
        this.f = ug7Var;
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
        bp3 bp3Var = ((mo3) this.c).a;
        int i9 = 0;
        if (tL_error == null) {
            TLRPC.User X1 = bp3Var.getMessagesController().X1(Long.valueOf(bp3Var.getUserConfig().e()));
            if (X1 == null) {
                X1 = bp3Var.getUserConfig().f();
                if (X1 != null) {
                    bp3Var.getMessagesController().j4(X1, false, false);
                } else {
                    return;
                }
            } else {
                bp3Var.getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = kj4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = kj4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = kj4.y(1000, tL_photos_photo.photo.video_sizes);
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
            if (x != null && bp3Var.l4 != null) {
                i6 = ((e) bp3Var).currentAccount;
                kj4.H(i6);
                File L = kj4.L(x, null, true, true);
                i7 = ((e) bp3Var).currentAccount;
                kj4.H(i7);
                kj4.L(bp3Var.l4, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(bp3Var.l4.volume_id);
                sb.append("_");
                String h = cyb.h(sb, bp3Var.l4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                String h2 = cyb.h(sb2, x.location.local_id, "@50_50");
                py5 z = py5.z();
                i8 = ((e) bp3Var).currentAccount;
                z.P(h, h2, qy5.m(i8, 1, X1));
            }
            if (y != null && str != null) {
                i5 = ((e) bp3Var).currentAccount;
                kj4.H(i5);
                new File(str).renameTo(kj4.L(y, "mp4", true, true));
            } else if (x2 != null && bp3Var.m4 != null) {
                i3 = ((e) bp3Var).currentAccount;
                kj4.H(i3);
                File L2 = kj4.L(x2, null, true, true);
                i4 = ((e) bp3Var).currentAccount;
                kj4.H(i4);
                kj4.L(bp3Var.m4, null, true, true).renameTo(L2);
            }
            bp3Var.getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            i9 = 0;
            bp3Var.getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = bp3Var.getMessagesController().Y1(bp3Var.getUserConfig().e());
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                bp3Var.getMessagesStorage().p2(Y1, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        bp3Var.l4 = fileLocation;
        bp3Var.m4 = fileLocation;
        v18 notificationCenter = bp3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i9] = Integer.valueOf(ep7.z5);
        notificationCenter.k(2, objArr);
        bp3Var.getNotificationCenter().k(v18.l0, new Object[i9]);
        bp3Var.getUserConfig().u(true);
        i = ((e) bp3Var).currentAccount;
        ep7.s1(i).w4(0L, "USERPIC_SETUP");
        bp3Var.z5();
        w41 w41Var = bp3Var.n4;
        if (w41Var != null) {
            n41 n41Var = (n41) w41Var.e;
            ko koVar = n41Var.d;
            if (this.b) {
                i2 = 2131742212;
            } else {
                i2 = 2131742214;
            }
            koVar.c(on6.M0(i2, null), true, true);
            n41Var.setProgress(1.0f);
            q31 button = n41Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            wz8.u(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), i83.h, 360L);
            w41 w41Var2 = bp3Var.n4;
            w41Var2.j = 5000;
            w41Var2.i(false);
            bp3Var.n4.i(true);
        }
    }

    private final void b() {
        q74 q74Var = (q74) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        q74Var.a.remove(str2);
        i84 i84Var = q74Var.b;
        n74 n74Var = i84Var.n0;
        HashMap hashMap = i84Var.p0;
        boolean z = n74Var.w;
        boolean z2 = this.b;
        if (z && n74Var.x.equals(str)) {
            i84Var.n0.E(str, "", false, true, z2, str2, tLObject);
        } else if (z2 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
            q74Var.a(str, false);
        } else if ((tLObject instanceof TLRPC.messages_BotResults) && !hashMap.containsKey(str2)) {
            hashMap.put(str2, (TLRPC.messages_BotResults) tLObject);
        }
    }

    private final void c() {
        boolean isEmpty;
        int i;
        int i2;
        bf4 bf4Var = (bf4) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        boolean z = this.b;
        ee eeVar = (ee) this.f;
        if (tLObject instanceof TLRPC.Updates) {
            Utilities.d.b(new s34(bf4Var, tLObject, (byte) 12));
            e S = LaunchActivity.S();
            if (S != null && ((isEmpty = TextUtils.isEmpty(tL_textWithEntities.text)) || !z)) {
                d51 b0 = d51.b0(S);
                if (isEmpty) {
                    i = 2131624067;
                    i2 = 2131750812;
                } else {
                    i = 2131623990;
                    i2 = 2131750810;
                }
                xv2.v(null, i2, b0, i, 36);
            }
        }
        eeVar.dismiss();
    }

    private final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn7.d():void");
    }

    private final void e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn7.e():void");
    }

    private final void f() {
        noa noaVar = (noa) this.c;
        TLObject tLObject = (TLObject) this.e;
        zna znaVar = (zna) this.f;
        noaVar.h0(((TLRPC.Message) this.d).id, this.b);
        if (tLObject instanceof TLRPC.TL_messages_addPollAnswer) {
            TLRPC.PollAnswer pollAnswer = ((TLRPC.TL_messages_addPollAnswer) tLObject).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = znaVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = znaVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = znaVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = znaVar.t;
            }
        } else if (tLObject instanceof TL_ephemeral.TL_sendMessage) {
            TLObject tLObject2 = znaVar.c;
            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = znaVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = znaVar.t;
                }
            }
            TL_ephemeral.TL_sendMessage tL_sendMessage = (TL_ephemeral.TL_sendMessage) tLObject;
            TLRPC.InputMedia inputMedia4 = tL_sendMessage.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_sendMessage.media = znaVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                tL_sendMessage.media = znaVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_editMessage) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) tLObject;
            TLRPC.InputMedia inputMedia5 = tL_messages_editMessage.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_editMessage.media = znaVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_editMessage.media = znaVar.t;
            }
        }
        znaVar.p = true;
        noaVar.L(znaVar, -1);
    }

    private final void g() {
        TLRPC.Message message;
        noa noaVar = (noa) this.c;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
        ug7 ug7Var = (ug7) this.f;
        int sendRequest = noaVar.getConnectionsManager().sendRequest(tL_messages_editMessage, new tj2(noaVar, this.b, ug7Var, tL_messages_editMessage, (e) this.e, (byte) 4));
        if (ug7Var != null && (message = ug7Var.k) != null) {
            message.reqId = sendRequest;
        }
    }

    private final void h() {
        int i;
        byte b;
        TLRPC.Document document;
        double d;
        double d2;
        e eVar = (e) this.e;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.c;
        TLRPC.Document document2 = (TLRPC.Document) this.d;
        zw1 zw1Var = (zw1) this.f;
        File w = aqb.w(eVar.getCurrentAccount(), "webp");
        int o = hwa.o();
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
            pj4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        p07 p07Var = new p07(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(p07Var);
        zxc zxcVar = new zxc();
        zxcVar.a = (byte) 0;
        zxcVar.C = tL_messages_stickerSet;
        kj4.H(ztc.w0);
        zxcVar.j = kj4.L(document2, null, true, true).getAbsolutePath();
        zxcVar.c = 0.0f;
        zxcVar.d = 0.0f;
        zxcVar.f = 1.0f;
        zxcVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        zxcVar.q = floor;
        zxcVar.r = floor;
        zxcVar.v = 2.0f;
        zxcVar.B = document2;
        if (ug7.P2(document2, true) || ug7.T4(document2)) {
            boolean P2 = ug7.P2(document2, true);
            byte b2 = zxcVar.b;
            if (P2) {
                b = 1;
            } else {
                b = 4;
            }
            zxcVar.b = (byte) (b2 | b);
        }
        ArrayList arrayList2 = new ArrayList();
        p07Var.p = arrayList2;
        arrayList2.add(zxcVar);
        p07Var.t = 3000L;
        if (ug7.P2(document2, true)) {
            kj4.H(ztc.w0);
            File L = kj4.L(document2, null, true, true);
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
                    p07Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        } else if (ug7.T4(document2)) {
            p07Var.t = (long) (ug7.H0(document2) * 1000.0d);
        }
        PhotoViewer.q0().T1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.q0().o1(arrayList, 0, 11, false, new Object(), zw1Var);
        PhotoViewer q0 = PhotoViewer.q0();
        boolean z = this.b;
        if (z) {
            document = document2;
        } else {
            document = null;
        }
        q0.U(document2, document, true, null);
        n03 e2 = n03.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void i() {
        int i;
        qtb qtbVar = (qtb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        aqb aqbVar = (aqb) this.f;
        try {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            if (this.b) {
                i = 95;
            } else {
                i = 99;
            }
            bitmap.compress(compressFormat, i, new FileOutputStream(file));
        } catch (Exception e) {
            pj4.g(e, true);
        }
        cm.f3(new eza(qtbVar, aqbVar, file, (byte) 29));
    }

    private final void j() {
        ((mqc) this.c).C0((TLObject) this.d, this.b, (String) this.e, (TL_account.passwordInputSettings) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn7.run():void");
    }

    public bn7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public bn7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public bn7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public bn7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public bn7(TLRPC.payments_GiveawayInfo payments_giveawayinfo, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = payments_giveawayinfo;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public bn7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
