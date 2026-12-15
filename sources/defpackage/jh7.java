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
public final class jh7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public jh7(rga rgaVar, TLRPC.TL_messages_editMessage tL_messages_editMessage, bb7 bb7Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = rgaVar;
        this.d = tL_messages_editMessage;
        this.f = bb7Var;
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
        om3 om3Var = ((zl3) this.c).a;
        int i9 = 0;
        if (tL_error == null) {
            TLRPC.User X1 = om3Var.getMessagesController().X1(Long.valueOf(om3Var.getUserConfig().e()));
            if (X1 == null) {
                X1 = om3Var.getUserConfig().f();
                if (X1 != null) {
                    om3Var.getMessagesController().j4(X1, false, false);
                } else {
                    return;
                }
            } else {
                om3Var.getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = xf4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = xf4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = xf4.y(1000, tL_photos_photo.photo.video_sizes);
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
            if (x != null && om3Var.i4 != null) {
                i6 = ((e) om3Var).currentAccount;
                xf4.H(i6);
                File L = xf4.L(x, null, true, true);
                i7 = ((e) om3Var).currentAccount;
                xf4.H(i7);
                xf4.L(om3Var.i4, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(om3Var.i4.volume_id);
                sb.append("_");
                String k = qs9.k(sb, om3Var.i4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                String k2 = qs9.k(sb2, x.location.local_id, "@50_50");
                st5 z = st5.z();
                i8 = ((e) om3Var).currentAccount;
                z.P(k, k2, tt5.m(i8, 1, X1));
            }
            if (y != null && str != null) {
                i5 = ((e) om3Var).currentAccount;
                xf4.H(i5);
                new File(str).renameTo(xf4.L(y, "mp4", true, true));
            } else if (x2 != null && om3Var.j4 != null) {
                i3 = ((e) om3Var).currentAccount;
                xf4.H(i3);
                File L2 = xf4.L(x2, null, true, true);
                i4 = ((e) om3Var).currentAccount;
                xf4.H(i4);
                xf4.L(om3Var.j4, null, true, true).renameTo(L2);
            }
            om3Var.getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            i9 = 0;
            om3Var.getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = om3Var.getMessagesController().Y1(om3Var.getUserConfig().e());
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                om3Var.getMessagesStorage().p2(Y1, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        om3Var.i4 = fileLocation;
        om3Var.j4 = fileLocation;
        sv7 notificationCenter = om3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i9] = Integer.valueOf(mj7.w5);
        notificationCenter.k(2, objArr);
        om3Var.getNotificationCenter().k(sv7.l0, new Object[i9]);
        om3Var.getUserConfig().u(true);
        i = ((e) om3Var).currentAccount;
        mj7.s1(i).w4(0L, "USERPIC_SETUP");
        om3Var.r5();
        e41 e41Var = om3Var.k4;
        if (e41Var != null) {
            v31 v31Var = (v31) e41Var.e;
            jo joVar = v31Var.d;
            if (this.b) {
                i2 = 2131742250;
            } else {
                i2 = 2131742252;
            }
            joVar.c(ii6.M0(i2, null), true, true);
            v31Var.setProgress(1.0f);
            y21 button = v31Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            dt8.u(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), f73.h, 360L);
            e41 e41Var2 = om3Var.k4;
            e41Var2.j = 5000;
            e41Var2.i(false);
            om3Var.k4.i(true);
        }
    }

    private final void b() {
        x44 x44Var = (x44) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        x44Var.a.remove(str2);
        p54 p54Var = x44Var.b;
        u44 u44Var = p54Var.k0;
        HashMap hashMap = p54Var.m0;
        boolean z = u44Var.w;
        boolean z2 = this.b;
        if (z && u44Var.x.equals(str)) {
            p54Var.k0.E(str, "", false, true, z2, str2, tLObject);
        } else if (z2 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
            x44Var.a(str, false);
        } else if ((tLObject instanceof TLRPC.messages_BotResults) && !hashMap.containsKey(str2)) {
            hashMap.put(str2, (TLRPC.messages_BotResults) tLObject);
        }
    }

    private final void c() {
        boolean isEmpty;
        int i;
        int i2;
        ob4 ob4Var = (ob4) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        boolean z = this.b;
        de deVar = (de) this.f;
        if (tLObject instanceof TLRPC.Updates) {
            Utilities.d.b(new a34(ob4Var, tLObject, (byte) 10));
            e S = LaunchActivity.S();
            if (S != null && ((isEmpty = TextUtils.isEmpty(tL_textWithEntities.text)) || !z)) {
                m41 b0 = m41.b0(S);
                if (isEmpty) {
                    i = 2131624053;
                    i2 = 2131750812;
                } else {
                    i = 2131623990;
                    i2 = 2131750810;
                }
                zu2.u(null, i2, b0, i, 36);
            }
        }
        deVar.dismiss();
    }

    private final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh7.d():void");
    }

    private final void e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh7.e():void");
    }

    private final void f() {
        rga rgaVar = (rga) this.c;
        TLObject tLObject = (TLObject) this.e;
        dga dgaVar = (dga) this.f;
        rgaVar.h0(((TLRPC.Message) this.d).id, this.b);
        if (tLObject instanceof TLRPC.TL_messages_addPollAnswer) {
            TLRPC.PollAnswer pollAnswer = ((TLRPC.TL_messages_addPollAnswer) tLObject).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = dgaVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = dgaVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = dgaVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = dgaVar.t;
            }
        } else if (tLObject instanceof TL_ephemeral.TL_sendMessage) {
            TLObject tLObject2 = dgaVar.c;
            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = dgaVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = dgaVar.t;
                }
            }
            TL_ephemeral.TL_sendMessage tL_sendMessage = (TL_ephemeral.TL_sendMessage) tLObject;
            TLRPC.InputMedia inputMedia4 = tL_sendMessage.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_sendMessage.media = dgaVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                tL_sendMessage.media = dgaVar.t;
            }
        } else if (tLObject instanceof TLRPC.TL_messages_editMessage) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) tLObject;
            TLRPC.InputMedia inputMedia5 = tL_messages_editMessage.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_editMessage.media = dgaVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_editMessage.media = dgaVar.t;
            }
        }
        dgaVar.p = true;
        rgaVar.L(dgaVar, -1);
    }

    private final void g() {
        TLRPC.Message message;
        rga rgaVar = (rga) this.c;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
        bb7 bb7Var = (bb7) this.f;
        int sendRequest = rgaVar.getConnectionsManager().sendRequest(tL_messages_editMessage, new qi2(rgaVar, this.b, bb7Var, tL_messages_editMessage, (e) this.e, (byte) 4));
        if (bb7Var != null && (message = bb7Var.k) != null) {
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
        gw1 gw1Var = (gw1) this.f;
        File w = gib.w(eVar.getCurrentAccount(), "webp");
        int o = hoa.o();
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
            cg4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        uu6 uu6Var = new uu6(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(uu6Var);
        xoc xocVar = new xoc();
        xocVar.a = (byte) 0;
        xocVar.C = tL_messages_stickerSet;
        xf4.H(glc.t0);
        xocVar.j = xf4.L(document2, null, true, true).getAbsolutePath();
        xocVar.c = 0.0f;
        xocVar.d = 0.0f;
        xocVar.f = 1.0f;
        xocVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        xocVar.q = floor;
        xocVar.r = floor;
        xocVar.v = 2.0f;
        xocVar.B = document2;
        if (bb7.M2(document2, true) || bb7.Q4(document2)) {
            boolean M2 = bb7.M2(document2, true);
            byte b2 = xocVar.b;
            if (M2) {
                b = 1;
            } else {
                b = 4;
            }
            xocVar.b = (byte) (b2 | b);
        }
        ArrayList arrayList2 = new ArrayList();
        uu6Var.p = arrayList2;
        arrayList2.add(xocVar);
        uu6Var.t = 3000L;
        if (bb7.M2(document2, true)) {
            xf4.H(glc.t0);
            File L = xf4.L(document2, null, true, true);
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
                    uu6Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
        } else if (bb7.Q4(document2)) {
            uu6Var.t = (long) (bb7.H0(document2) * 1000.0d);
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
        iz2 e2 = iz2.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void i() {
        int i;
        xlb xlbVar = (xlb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        gib gibVar = (gib) this.f;
        try {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            if (this.b) {
                i = 95;
            } else {
                i = 99;
            }
            bitmap.compress(compressFormat, i, new FileOutputStream(file));
        } catch (Exception e) {
            cg4.g(e, true);
        }
        bm.f3(new kza(xlbVar, gibVar, file, (byte) 26));
    }

    private final void j() {
        ((vhc) this.c).v0((TLObject) this.d, this.b, (String) this.e, (TL_account.passwordInputSettings) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh7.run():void");
    }

    public jh7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public jh7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public jh7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public jh7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public jh7(TLRPC.payments_GiveawayInfo payments_giveawayinfo, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = payments_giveawayinfo;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public jh7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
