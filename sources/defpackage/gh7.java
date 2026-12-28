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
public final class gh7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public gh7(vfa vfaVar, cxd cxdVar, xa7 xa7Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = vfaVar;
        this.d = cxdVar;
        this.f = xa7Var;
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
        zm3 zm3Var = ((km3) this.c).a;
        int i9 = 0;
        if (tL_error == null) {
            qzc b2 = zm3Var.getMessagesController().b2(Long.valueOf(zm3Var.getUserConfig().e()));
            if (b2 == null) {
                b2 = zm3Var.getUserConfig().f();
                if (b2 != null) {
                    zm3Var.getMessagesController().p4(b2, false, false);
                } else {
                    return;
                }
            } else {
                zm3Var.getUserConfig().v(b2);
            }
            vgd vgdVar = (vgd) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = vgdVar.photo.sizes;
            TLRPC.PhotoSize y = og4.y(arrayList, 150, false, null, false);
            TLRPC.PhotoSize y2 = og4.y(arrayList, 800, false, null, false);
            if (vgdVar.photo.video_sizes.isEmpty()) {
                z = null;
            } else {
                z = og4.z(1000, vgdVar.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            b2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = vgdVar.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && zm3Var.l4 != null) {
                i6 = ((e) zm3Var).currentAccount;
                og4.I(i6);
                File M = og4.M(y, null, true, true);
                i7 = ((e) zm3Var).currentAccount;
                og4.I(i7);
                og4.M(zm3Var.l4, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(zm3Var.l4.volume_id);
                sb.append("_");
                String k = emb.k(sb, zm3Var.l4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                String k2 = emb.k(sb2, y.location.local_id, "@50_50");
                xt5 z2 = xt5.z();
                i8 = ((e) zm3Var).currentAccount;
                z2.P(k, k2, yt5.m(i8, 1, b2));
            }
            if (z != null && str != null) {
                i5 = ((e) zm3Var).currentAccount;
                og4.I(i5);
                new File(str).renameTo(og4.M(z, "mp4", true, true));
            } else if (y2 != null && zm3Var.m4 != null) {
                i3 = ((e) zm3Var).currentAccount;
                og4.I(i3);
                File M2 = og4.M(y2, null, true, true);
                i4 = ((e) zm3Var).currentAccount;
                og4.I(i4);
                og4.M(zm3Var.m4, null, true, true).renameTo(M2);
            }
            zm3Var.getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            i9 = 0;
            zm3Var.getMessagesStorage().r1(arrayList2, null, false, true);
            rzc c2 = zm3Var.getMessagesController().c2(zm3Var.getUserConfig().e());
            if (c2 != null) {
                c2.profile_photo = vgdVar.photo;
                zm3Var.getMessagesStorage().q2(c2, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        zm3Var.l4 = fileLocation;
        zm3Var.m4 = fileLocation;
        yv7 notificationCenter = zm3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i9] = Integer.valueOf(gj7.A5);
        notificationCenter.k(2, objArr);
        zm3Var.getNotificationCenter().k(yv7.l0, new Object[i9]);
        zm3Var.getUserConfig().u(true);
        i = ((e) zm3Var).currentAccount;
        gj7.w1(i).C4(0L, "USERPIC_SETUP");
        zm3Var.y5();
        n41 n41Var = zm3Var.n4;
        if (n41Var != null) {
            e41 e41Var = (e41) n41Var.e;
            vo voVar = e41Var.d;
            if (this.b) {
                i2 = 2131742139;
            } else {
                i2 = 2131742141;
            }
            voVar.c(ki6.M0(i2, null), true, true);
            e41Var.setProgress(1.0f);
            i31 button = e41Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            vs8.u(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), h63.h, 360L);
            n41 n41Var2 = zm3Var.n4;
            n41Var2.j = 5000;
            n41Var2.i(false);
            zm3Var.n4.i(true);
        }
    }

    private final void b() {
        c54 c54Var = (c54) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        c54Var.a.remove(str2);
        t54 t54Var = c54Var.b;
        z44 z44Var = t54Var.n0;
        HashMap hashMap = t54Var.p0;
        boolean z = z44Var.w;
        boolean z2 = this.b;
        if (z && z44Var.x.equals(str)) {
            t54Var.n0.E(str, "", false, true, z2, str2, tLObject);
        } else if (z2 && (!(tLObject instanceof kad) || ((kad) tLObject).results.isEmpty())) {
            c54Var.a(str, false);
        } else if ((tLObject instanceof kad) && !hashMap.containsKey(str2)) {
            hashMap.put(str2, (kad) tLObject);
        }
    }

    private final void c() {
        boolean isEmpty;
        int i;
        int i2;
        ic4 ic4Var = (ic4) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        boolean z = this.b;
        ze zeVar = (ze) this.f;
        if (tLObject instanceof ezc) {
            Utilities.d.b(new b04(ic4Var, tLObject, (byte) 13));
            e T = LaunchActivity.T();
            if (T != null && ((isEmpty = TextUtils.isEmpty(tL_textWithEntities.text)) || !z)) {
                u41 b0 = u41.b0(T);
                if (isEmpty) {
                    i = 2131624068;
                    i2 = 2131750776;
                } else {
                    i = 2131623990;
                    i2 = 2131750774;
                }
                du2.v(null, i2, b0, i, 36);
            }
        }
        zeVar.dismiss();
    }

    private final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gh7.d():void");
    }

    private final void e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gh7.e():void");
    }

    private final void f() {
        vfa vfaVar = (vfa) this.c;
        TLMethod tLMethod = (TLMethod) this.e;
        hfa hfaVar = (hfa) this.f;
        vfaVar.h0(((TLRPC.Message) this.d).id, this.b);
        if (tLMethod instanceof ovd) {
            TLRPC.PollAnswer pollAnswer = ((ovd) tLMethod).answer;
            TLRPC.InputMedia inputMedia = pollAnswer.input_media;
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                pollAnswer.input_media = hfaVar.t;
            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                pollAnswer.input_media = hfaVar.t;
            }
        } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
            TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
            if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                tL_messages_sendMedia.media = hfaVar.t;
            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                tL_messages_sendMedia.media = hfaVar.t;
            }
        } else if (tLMethod instanceof bud) {
            TLMethod tLMethod2 = hfaVar.c;
            if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    tL_messages_sendMedia2.media = hfaVar.t;
                } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                    tL_messages_sendMedia2.media = hfaVar.t;
                }
            }
            bud budVar = (bud) tLMethod;
            TLRPC.InputMedia inputMedia4 = budVar.media;
            if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                budVar.media = hfaVar.t;
            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                budVar.media = hfaVar.t;
            }
        } else if (tLMethod instanceof cxd) {
            cxd cxdVar = (cxd) tLMethod;
            TLRPC.InputMedia inputMedia5 = cxdVar.media;
            if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                cxdVar.media = hfaVar.t;
            } else if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                cxdVar.media = hfaVar.t;
            }
        }
        hfaVar.p = true;
        vfaVar.L(hfaVar, -1);
    }

    private final void g() {
        TLRPC.Message message;
        vfa vfaVar = (vfa) this.c;
        cxd cxdVar = (cxd) this.d;
        xa7 xa7Var = (xa7) this.f;
        int sendRequest = vfaVar.getConnectionsManager().sendRequest(cxdVar, new bi2(vfaVar, this.b, xa7Var, cxdVar, (e) this.e, (byte) 4));
        if (xa7Var != null && (message = xa7Var.k) != null) {
            message.reqId = sendRequest;
        }
    }

    private final void h() {
        String str;
        eta etaVar = (eta) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        zsa zsaVar = (zsa) this.f;
        etaVar.H = false;
        boolean z = this.b;
        if (z) {
            etaVar.b = false;
        }
        if (tLObject instanceof ezc) {
            etaVar.b((ezc) tLObject, "get");
            return;
        }
        StringBuilder sb = new StringBuilder("getSimBindState error ");
        if (tL_error != null) {
            str = tL_error.text;
        } else {
            str = null;
        }
        sb.append(str);
        etaVar.v(sb.toString());
        if (z) {
            zsaVar.run();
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
        File w = kgb.w(eVar.getCurrentAccount(), "webp");
        int o = fna.o();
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
            tg4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        uu6 uu6Var = new uu6(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(uu6Var);
        baf bafVar = new baf();
        bafVar.a = (byte) 0;
        bafVar.C = tL_messages_stickerSet;
        og4.I(b6f.w0);
        bafVar.j = og4.M(document2, null, true, true).getAbsolutePath();
        bafVar.c = 0.0f;
        bafVar.d = 0.0f;
        bafVar.f = 1.0f;
        bafVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        bafVar.q = floor;
        bafVar.r = floor;
        bafVar.v = 2.0f;
        bafVar.B = document2;
        if (xa7.V2(document2, true) || xa7.b5(document2)) {
            boolean V2 = xa7.V2(document2, true);
            byte b2 = bafVar.b;
            if (V2) {
                b = 1;
            } else {
                b = 4;
            }
            bafVar.b = (byte) (b2 | b);
        }
        ArrayList arrayList2 = new ArrayList();
        uu6Var.p = arrayList2;
        arrayList2.add(bafVar);
        uu6Var.t = 3000L;
        if (xa7.V2(document2, true)) {
            og4.I(b6f.w0);
            File M = og4.M(document2, null, true, true);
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
                    uu6Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        } else if (xa7.b5(document2)) {
            uu6Var.t = (long) (xa7.K0(document2) * 1000.0d);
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
        my2 e2 = my2.e();
        if (!z) {
            tL_messages_stickerSet = null;
        }
        e2.T = tL_messages_stickerSet;
    }

    private final void j() {
        int i;
        xjb xjbVar = (xjb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        kgb kgbVar = (kgb) this.f;
        try {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            if (this.b) {
                i = 95;
            } else {
                i = 99;
            }
            bitmap.compress(compressFormat, i, new FileOutputStream(file));
        } catch (Exception e) {
            tg4.g(e, true);
        }
        nm.h3(new pdb(xjbVar, kgbVar, file, (byte) 5));
    }

    private final void k() {
        ((q2f) this.c).C0((TLMethod) this.d, this.b, (String) this.e, (q3d) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gh7.run():void");
    }

    public gh7(eta etaVar, boolean z, TLObject tLObject, TLRPC.TL_error tL_error, zsa zsaVar) {
        this.a = (byte) 21;
        this.c = etaVar;
        this.b = z;
        this.e = tLObject;
        this.d = tL_error;
        this.f = zsaVar;
    }

    public gh7(ved vedVar, boolean z, String str, long j, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, e eVar) {
        this.a = (byte) 3;
        this.c = vedVar;
        this.b = z;
        this.d = str;
        this.f = tL_messageMediaGiveaway;
        this.e = eVar;
    }

    public gh7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public gh7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public gh7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public gh7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public gh7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
