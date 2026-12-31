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
public final class sd7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public sd7(hba hbaVar, y8e y8eVar, z77 z77Var, e eVar, boolean z) {
        this.a = (byte) 20;
        this.c = hbaVar;
        this.d = y8eVar;
        this.f = z77Var;
        this.e = eVar;
        this.b = z;
    }

    private final void a() {
        TLRPC.FileLocation fileLocation;
        int i;
        int i2;
        dbd z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        jxb jxbVar = (jxb) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        jl3 jl3Var = ((vk3) this.c).a;
        int i9 = 0;
        if (jxbVar == null) {
            s8d b2 = jl3Var.getMessagesController().b2(Long.valueOf(jl3Var.getUserConfig().e()));
            if (b2 == null) {
                b2 = jl3Var.getUserConfig().f();
                if (b2 != null) {
                    jl3Var.getMessagesController().n4(b2, false, false);
                } else {
                    return;
                }
            } else {
                jl3Var.getUserConfig().v(b2);
            }
            jsd jsdVar = (jsd) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = jsdVar.photo.sizes;
            TLRPC.PhotoSize y = le4.y(arrayList, 150, false, null, false);
            TLRPC.PhotoSize y2 = le4.y(arrayList, 800, false, null, false);
            if (jsdVar.photo.video_sizes.isEmpty()) {
                z = null;
            } else {
                z = le4.z(1000, jsdVar.photo.video_sizes);
            }
            ?? tLObject2 = new TLObject();
            b2.photo = tLObject2;
            tLObject2.photo_id = jsdVar.photo.id;
            if (y != null) {
                tLObject2.photo_small = y.location;
            }
            if (y2 != null) {
                tLObject2.photo_big = y2.location;
            }
            if (y != null && jl3Var.l4 != null) {
                i6 = ((e) jl3Var).currentAccount;
                le4.I(i6);
                File M = le4.M(y, null, true, true);
                i7 = ((e) jl3Var).currentAccount;
                le4.I(i7);
                le4.M(jl3Var.l4, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(jl3Var.l4.volume_id);
                sb.append("_");
                String l = loa.l(sb, jl3Var.l4.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                String l2 = loa.l(sb2, y.location.local_id, "@50_50");
                sq5 z2 = sq5.z();
                i8 = ((e) jl3Var).currentAccount;
                z2.P(l, l2, tq5.m(i8, 1, b2));
            }
            if (z != null && str != null) {
                i5 = ((e) jl3Var).currentAccount;
                le4.I(i5);
                new File(str).renameTo(le4.M(z, "mp4", true, true));
            } else if (y2 != null && jl3Var.m4 != null) {
                i3 = ((e) jl3Var).currentAccount;
                le4.I(i3);
                File M2 = le4.M(y2, null, true, true);
                i4 = ((e) jl3Var).currentAccount;
                le4.I(i4);
                le4.M(jl3Var.m4, null, true, true).renameTo(M2);
            }
            jl3Var.getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            i9 = 0;
            jl3Var.getMessagesStorage().s1(arrayList2, null, false, true);
            t8d c2 = jl3Var.getMessagesController().c2(jl3Var.getUserConfig().e());
            if (c2 != null) {
                c2.profile_photo = jsdVar.photo;
                jl3Var.getMessagesStorage().r2(c2, false);
            }
            fileLocation = null;
        } else {
            fileLocation = null;
        }
        jl3Var.l4 = fileLocation;
        jl3Var.m4 = fileLocation;
        ws7 notificationCenter = jl3Var.getNotificationCenter();
        Object[] objArr = new Object[1];
        objArr[i9] = Integer.valueOf(gg7.A5);
        notificationCenter.k(2, objArr);
        jl3Var.getNotificationCenter().k(ws7.l0, new Object[i9]);
        jl3Var.getUserConfig().u(true);
        i = ((e) jl3Var).currentAccount;
        gg7.w1(i).A4(0L, "USERPIC_SETUP");
        jl3Var.A5();
        c41 c41Var = jl3Var.n4;
        if (c41Var != null) {
            t31 t31Var = (t31) c41Var.e;
            xo xoVar = t31Var.d;
            if (this.b) {
                i2 = 2131742102;
            } else {
                i2 = 2131742104;
            }
            xoVar.c(rf6.M0(i2, null), true, true);
            t31Var.setProgress(1.0f);
            x21 button = t31Var.getButton();
            button.setScaleX(0.6f);
            button.setScaleY(0.6f);
            button.setAlpha(0.0f);
            button.setVisibility(0);
            qp8.u(button.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), t43.h, 360L);
            c41 c41Var2 = jl3Var.n4;
            c41Var2.j = 5000;
            c41Var2.i(false);
            jl3Var.n4.i(true);
        }
    }

    private final void b() {
        oj3 oj3Var = (oj3) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        TLObject tLObject = (TLObject) this.f;
        ((ArrayList) oj3Var.b).remove(str2);
        w34 w34Var = (w34) oj3Var.c;
        e34 e34Var = w34Var.n0;
        HashMap hashMap = w34Var.p0;
        boolean z = e34Var.w;
        boolean z2 = this.b;
        if (z && e34Var.x.equals(str)) {
            w34Var.n0.E(str, "", false, true, z2, str2, tLObject);
        } else if (z2 && (!(tLObject instanceof kld) || ((kld) tLObject).results.isEmpty())) {
            oj3Var.s(str, false);
        } else if ((tLObject instanceof kld) && !hashMap.containsKey(str2)) {
            hashMap.put(str2, (kld) tLObject);
        }
    }

    private final void c() {
        boolean isEmpty;
        int i;
        int i2;
        ia4 ia4Var = (ia4) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        boolean z = this.b;
        bf bfVar = (bf) this.f;
        if (tLObject instanceof g8d) {
            Utilities.d.b(new ly3(ia4Var, tLObject, (byte) 13));
            e T = LaunchActivity.T();
            if (T != null && ((isEmpty = TextUtils.isEmpty(tL_textWithEntities.text)) || !z)) {
                j41 b0 = j41.b0(T);
                if (isEmpty) {
                    i = 2131624068;
                    i2 = 2131750776;
                } else {
                    i = 2131623990;
                    i2 = 2131750774;
                }
                os2.v(null, i2, b0, i, 36);
            }
        }
        bfVar.dismiss();
    }

    private final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd7.d():void");
    }

    private final void e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd7.e():void");
    }

    private final void f() {
        hba hbaVar = (hba) this.c;
        TLMethod tLMethod = (TLMethod) this.e;
        waa waaVar = (waa) this.f;
        hbaVar.h0(((fac) this.d).id, this.b);
        if (tLMethod instanceof k7e) {
            toc tocVar = ((k7e) tLMethod).answer;
            v2c v2cVar = tocVar.input_media;
            if (v2cVar instanceof f3c) {
                tocVar.input_media = waaVar.t;
            } else if (v2cVar instanceof y2c) {
                tocVar.input_media = waaVar.t;
            }
        } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
            v2c v2cVar2 = tL_messages_sendMedia.media;
            if (v2cVar2 instanceof f3c) {
                tL_messages_sendMedia.media = waaVar.t;
            } else if (v2cVar2 instanceof y2c) {
                tL_messages_sendMedia.media = waaVar.t;
            }
        } else if (tLMethod instanceof y5e) {
            TLMethod tLMethod2 = waaVar.c;
            if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                v2c v2cVar3 = tL_messages_sendMedia2.media;
                if (v2cVar3 instanceof f3c) {
                    tL_messages_sendMedia2.media = waaVar.t;
                } else if (v2cVar3 instanceof y2c) {
                    tL_messages_sendMedia2.media = waaVar.t;
                }
            }
            y5e y5eVar = (y5e) tLMethod;
            v2c v2cVar4 = y5eVar.media;
            if (v2cVar4 instanceof f3c) {
                y5eVar.media = waaVar.t;
            } else if (v2cVar4 instanceof y2c) {
                y5eVar.media = waaVar.t;
            }
        } else if (tLMethod instanceof y8e) {
            y8e y8eVar = (y8e) tLMethod;
            v2c v2cVar5 = y8eVar.media;
            if (v2cVar5 instanceof f3c) {
                y8eVar.media = waaVar.t;
            } else if (v2cVar5 instanceof y2c) {
                y8eVar.media = waaVar.t;
            }
        }
        waaVar.p = true;
        hbaVar.L(waaVar, -1);
    }

    private final void g() {
        fac facVar;
        hba hbaVar = (hba) this.c;
        y8e y8eVar = (y8e) this.d;
        z77 z77Var = (z77) this.f;
        int sendRequest = hbaVar.getConnectionsManager().sendRequest(y8eVar, new pg2(hbaVar, this.b, z77Var, y8eVar, (e) this.e, (byte) 4));
        if (z77Var != null && (facVar = z77Var.k) != null) {
            facVar.reqId = sendRequest;
        }
    }

    private final void h() {
        String str;
        hoa hoaVar = (hoa) this.c;
        TLObject tLObject = (TLObject) this.e;
        jxb jxbVar = (jxb) this.d;
        coa coaVar = (coa) this.f;
        hoaVar.H = false;
        boolean z = this.b;
        if (z) {
            hoaVar.b = false;
        }
        if (tLObject instanceof g8d) {
            hoaVar.b((g8d) tLObject, "get");
            return;
        }
        StringBuilder sb = new StringBuilder("getSimBindState error ");
        if (jxbVar != null) {
            str = jxbVar.text;
        } else {
            str = null;
        }
        sb.append(str);
        hoaVar.v(sb.toString());
        if (z) {
            coaVar.run();
        }
    }

    private final void i() {
        int i;
        byte b;
        TLRPC.Document document;
        double d;
        double d2;
        e eVar = (e) this.e;
        dpd dpdVar = (dpd) this.c;
        TLRPC.Document document2 = (TLRPC.Document) this.d;
        wu1 wu1Var = (wu1) this.f;
        File w = bbb.w(eVar.getCurrentAccount(), "webp");
        int o = oia.o();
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
            qe4.g(th, true);
        }
        createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        ds6 ds6Var = new ds6(0, w.getAbsolutePath(), 0, false, 0, 0);
        arrayList.add(ds6Var);
        zlf zlfVar = new zlf();
        zlfVar.a = (byte) 0;
        zlfVar.C = dpdVar;
        le4.I(zhf.w0);
        zlfVar.j = le4.M(document2, null, true, true).getAbsolutePath();
        zlfVar.c = 0.0f;
        zlfVar.d = 0.0f;
        zlfVar.f = 1.0f;
        zlfVar.g = 1.0f;
        int floor = (int) Math.floor(f2 * 0.5d);
        zlfVar.q = floor;
        zlfVar.r = floor;
        zlfVar.v = 2.0f;
        zlfVar.B = document2;
        if (z77.W2(document2, true) || z77.c5(document2)) {
            boolean W2 = z77.W2(document2, true);
            byte b2 = zlfVar.b;
            if (W2) {
                b = 1;
            } else {
                b = 4;
            }
            zlfVar.b = (byte) (b2 | b);
        }
        ArrayList arrayList2 = new ArrayList();
        ds6Var.p = arrayList2;
        arrayList2.add(zlfVar);
        ds6Var.t = 3000L;
        if (z77.W2(document2, true)) {
            le4.I(zhf.w0);
            File M = le4.M(document2, null, true, true);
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
                    ds6Var.t = (long) (d2 * d);
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        } else if (z77.c5(document2)) {
            ds6Var.t = (long) (z77.K0(document2) * 1000.0d);
        }
        PhotoViewer.q0().U1(eVar.getParentActivity(), null, eVar.getResourceProvider());
        PhotoViewer.q0().p1(arrayList, 0, 11, false, new Object(), wu1Var);
        PhotoViewer q0 = PhotoViewer.q0();
        boolean z = this.b;
        if (z) {
            document = document2;
        } else {
            document = null;
        }
        q0.U(document2, document, true, null);
        zw2 e2 = zw2.e();
        if (!z) {
            dpdVar = null;
        }
        e2.T = dpdVar;
    }

    private final void j() {
        int i;
        neb nebVar = (neb) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        File file = (File) this.e;
        bbb bbbVar = (bbb) this.f;
        try {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            if (this.b) {
                i = 95;
            } else {
                i = 99;
            }
            bitmap.compress(compressFormat, i, new FileOutputStream(file));
        } catch (Exception e) {
            qe4.g(e, true);
        }
        pm.h3(new w7b(nebVar, bbbVar, file, (byte) 7));
    }

    private final void k() {
        ((nef) this.c).B0((TLMethod) this.d, this.b, (String) this.e, (med) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd7.run():void");
    }

    public sd7(hoa hoaVar, boolean z, TLObject tLObject, jxb jxbVar, coa coaVar) {
        this.a = (byte) 21;
        this.c = hoaVar;
        this.b = z;
        this.e = tLObject;
        this.d = jxbVar;
        this.f = coaVar;
    }

    public sd7(eqd eqdVar, boolean z, String str, long j, agc agcVar, e eVar) {
        this.a = (byte) 3;
        this.c = eqdVar;
        this.b = z;
        this.d = str;
        this.f = agcVar;
        this.e = eVar;
    }

    public sd7(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public sd7(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
    }

    public sd7(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    public sd7(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public sd7(e eVar, Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.e = eVar;
        this.c = obj;
        this.d = obj2;
        this.f = obj3;
        this.b = z;
    }
}
