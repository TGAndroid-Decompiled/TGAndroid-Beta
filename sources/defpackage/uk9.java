package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.media.MediaExtractor;
import android.media.metrics.LogSessionId;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.SecretMediaViewer;
public final class uk9 implements wd6, vp9, wff, d79, ul0, rhb, id2, j8a, qr3, fpb, lc4, pj9, ifg, OnCompleteListener, dpg {
    public final byte a;
    public Object b;
    public Object c;

    public uk9(byte b) {
        this.a = b;
        switch (b) {
            case 16:
                this.b = new r88();
                this.c = new x0g();
                return;
            case 17:
            default:
                this.b = new qva(0);
                this.c = new sp6();
                return;
            case 18:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                return;
        }
    }

    private final void U(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk9.U(java.lang.Object, java.lang.Object):void");
    }

    @Override
    public final boolean A1(pd2 pd2Var, bxb bxbVar) {
        return false;
    }

    @Override
    public final void C(int i, String str) {
        ((sof) this.c).o((rr3) this.b, str, i);
    }

    @Override
    public final boolean C0(long j) {
        return ((phe) this.c).s;
    }

    @Override
    public final void C1(wp9 wp9Var) {
        switch (this.a) {
            case 1:
                ((bp9) this.b).s();
                return;
            default:
                return;
        }
    }

    @Override
    public final void D(final wp9 wp9Var, final int i, final int i2) {
        yje z0;
        nr9 nr9Var;
        final yje textSelectionHelper;
        final int l;
        switch (this.a) {
            case 1:
                bp9 bp9Var = (bp9) this.b;
                if (!((cp9) this.c).d && i != i2 && (z0 = bp9Var.z0()) != null) {
                    if (!z0.w() || z0.W != bp9Var.E0()) {
                        wp9Var.post(new a11(this, wp9Var, i2, z0, bp9Var, i, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
            default:
                ov9 ov9Var = (ov9) this.c;
                if (!ov9Var.K && i != i2 && (nr9Var = ov9Var.I) != null && (textSelectionHelper = nr9Var.a.getTextSelectionHelper()) != null) {
                    if ((!textSelectionHelper.w() || textSelectionHelper.W != ov9Var) && (l = ov9Var.l(((rv9) this.b).b)) >= 0) {
                        ov9Var.post(new Runnable() {
                            @Override
                            public final void run() {
                                ov9 ov9Var2 = (ov9) uk9.this.c;
                                wp9 wp9Var2 = wp9Var;
                                int length = wp9Var2.length();
                                int i3 = i2;
                                if (length >= i3 && wp9Var2.getSelectionStart() != wp9Var2.getSelectionEnd() && textSelectionHelper.i0(ov9Var2, l, i, i3)) {
                                    ov9Var2.K = true;
                                    wp9Var2.setSelection(i3);
                                    ov9Var2.K = false;
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final we6 D0(byte[] bArr) {
        return e4.o(((ne) this.b).D0(bArr), new ew4(this, (byte) 2));
    }

    @Override
    public final boolean E1() {
        return false;
    }

    public final ua9 F0(ci9 ci9Var, int i) {
        gif gifVar;
        ua9 ua9Var;
        bu buVar = (bu) this.b;
        int d = buVar.d(ci9Var);
        if (d >= 0 && (gifVar = (gif) buVar.i(d)) != null) {
            int i2 = gifVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                gifVar.a = i3;
                if (i == 4) {
                    ua9Var = gifVar.b;
                } else if (i == 8) {
                    ua9Var = gifVar.c;
                } else {
                    ej6.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    buVar.g(d);
                    gifVar.a = 0;
                    gifVar.b = null;
                    gifVar.c = null;
                    gif.d.S(gifVar);
                }
                return ua9Var;
            }
        }
        return null;
    }

    @Override
    public final boolean F1(boolean z) {
        switch (this.a) {
            case 1:
                return false;
            default:
                return ((ov9) this.c).u((rv9) this.b, z);
        }
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        j4g j4gVar = (j4g) this.c;
        j4gVar.c.a(f);
        j4gVar.d.a(f);
        j4gVar.b.a(f);
        ((Runnable) this.b).run();
    }

    @Override
    public final void I(String str) {
        rr3 rr3Var = (rr3) this.b;
        sof sofVar = (sof) this.c;
        if (rr3Var == sofVar.f) {
            sofVar.I(str);
        }
    }

    @Override
    public final void I0(CharSequence charSequence) {
        switch (this.a) {
            case 1:
                ((bp9) this.b).A0(charSequence);
                return;
            default:
                nr9 nr9Var = ((ov9) this.c).I;
                if (nr9Var != null && charSequence != null && charSequence.length() > 0) {
                    nr9Var.a.D4(charSequence.toString());
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean J() {
        return false;
    }

    public final void J0(ci9 ci9Var) {
        gif gifVar = (gif) ((bu) this.b).get(ci9Var);
        if (gifVar == null) {
            return;
        }
        gifVar.a &= -2;
    }

    @Override
    public final void K0() {
        ((vk9) this.b).g((wk9) this.c);
    }

    @Override
    public final boolean K1(nn nnVar) {
        return false;
    }

    @Override
    public final boolean L() {
        return false;
    }

    public final void L0(ci9 ci9Var) {
        bu buVar = (bu) this.b;
        sp6 sp6Var = (sp6) this.c;
        int m = sp6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (ci9Var == sp6Var.n(m)) {
                Object[] objArr = sp6Var.c;
                Object obj = objArr[m];
                Object obj2 = wgg.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    sp6Var.a = true;
                }
            } else {
                m--;
            }
        }
        gif gifVar = (gif) buVar.get(ci9Var);
        if (gifVar != null) {
            buVar.remove(ci9Var);
            gifVar.a = 0;
            gifVar.b = null;
            gifVar.c = null;
            gif.d.S(gifVar);
        }
    }

    @Override
    public final boolean M(wp9 wp9Var) {
        byte b = this.a;
        return false;
    }

    public final void M0(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new l3a(this, obj, SystemClock.elapsedRealtime(), (byte) 20));
        }
    }

    @Override
    public final boolean M1(pd2 pd2Var, k2d k2dVar) {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    public final void N0(ahf ahfVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new jaf(this, ahfVar, (byte) 21));
        }
    }

    public final int O0(Context context, q75 q75Var) {
        ryh.h(context);
        ryh.h(q75Var);
        int i = 0;
        if (!q75Var.v()) {
            return 0;
        }
        int i2 = q75Var.i();
        int Q0 = Q0(i2);
        if (Q0 != -1) {
            return Q0;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            int i3 = 0;
            while (true) {
                if (i3 < sparseIntArray.size()) {
                    int keyAt = sparseIntArray.keyAt(i3);
                    if (keyAt > i2 && sparseIntArray.get(keyAt) == 0) {
                        break;
                    }
                    i3++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i == -1) {
                i = ((w75) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    @Override
    public final int P(pd2 pd2Var) {
        return 0;
    }

    public final int Q0(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    @Override
    public final hw1 R() {
        return null;
    }

    public final void R0(Status status, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        Map map = (Map) this.b;
        synchronized (map) {
            hashMap = new HashMap(map);
        }
        Map map2 = (Map) this.c;
        synchronized (map2) {
            hashMap2 = new HashMap(map2);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).e(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new np(status));
            }
        }
    }

    @Override
    public final go8 R1() {
        return null;
    }

    @Override
    public final Closeable T(MediaExtractor mediaExtractor) {
        shb shbVar = new shb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(shbVar);
        return shbVar;
    }

    @Override
    public final boolean T1(long j) {
        return ((phe) this.c).r;
    }

    @Override
    public final boolean U0(pd2 pd2Var, gvc gvcVar) {
        return false;
    }

    @Override
    public final void V(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk9.V(float, int):void");
    }

    @Override
    public final String W0(pd2 pd2Var) {
        return null;
    }

    @Override
    public final boolean X() {
        return false;
    }

    public final void X0(anh anhVar) {
        try {
            v1(anhVar, (grh) this.b);
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean X1(dc7 dc7Var) {
        return true;
    }

    @Override
    public final CharacterStyle Y(pd2 pd2Var) {
        return null;
    }

    @Override
    public final we6 Z(c17 c17Var) {
        we6 Z = ((ne) this.b).Z(c17Var);
        if (Z == null) {
            return null;
        }
        return e4.o(Z, new ew4(this, (byte) 2));
    }

    public final void Z0(anh anhVar, int i, long j) {
        try {
            vqh vqhVar = (vqh) ((grh) this.b).g();
            vqhVar.b();
            grh.p((grh) vqhVar.b, i);
            grh grhVar = (grh) vqhVar.a();
            this.b = grhVar;
            if (j != 0) {
                vqh vqhVar2 = (vqh) grhVar.g();
                vqhVar2.b();
                grh.r((grh) vqhVar2.b, j);
                grhVar = (grh) vqhVar2.a();
            }
            v1(anhVar, grhVar);
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean Z1(pd2 pd2Var) {
        return false;
    }

    @Override
    public final void a(wp9 wp9Var) {
        switch (this.a) {
            case 1:
                ((bp9) this.b).a(wp9Var);
                return;
            default:
                nr9 nr9Var = ((ov9) this.c).I;
                if (nr9Var != null) {
                    fs9 fs9Var = nr9Var.a;
                    fs9Var.r4(wp9Var);
                    fs9Var.s3.L(wp9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final boolean a1(pd2 pd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 20:
                d9g d9gVar = new d9g((if4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                u8g u8gVar = (u8g) ((t9g) obj).k();
                Parcel c = u8gVar.c();
                i8g.c(c, d9gVar);
                i8g.b(c, (rp) this.c);
                u8gVar.d(c, 1);
                return;
            case 23:
                U(obj, obj2);
                return;
            default:
                alg algVar = (alg) this.b;
                String str = (String) this.c;
                fni fniVar = (fni) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (algVar.G == 2) {
                    z = true;
                }
                ryh.j("Not connected to device", z);
                adg adgVar = (adg) fniVar.k();
                Parcel R = adgVar.R();
                R.writeString(str);
                adgVar.W(R, 5);
                synchronized (algVar.t) {
                    if (algVar.q != null) {
                        taskCompletionSource.setException(rsg.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        algVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final void b() {
        ((vk9) this.b).b();
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void e(r88 r88Var) {
        e5f e5fVar = (e5f) this.c;
        SparseArray sparseArray = e5fVar.h;
        pf1 pf1Var = (pf1) this.b;
        if (r88Var.A() == 0 && (r88Var.A() & 128) != 0) {
            r88Var.O(6);
            int a = r88Var.a() / 4;
            for (int i = 0; i < a; i++) {
                r88Var.k(0, 4, pf1Var.b);
                pf1Var.l(0);
                int f = pf1Var.f(16);
                pf1Var.n(3);
                if (f == 0) {
                    pf1Var.n(13);
                } else {
                    int f2 = pf1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new k8a(new fs6(e5fVar, f2)));
                        e5fVar.n++;
                    }
                }
            }
            if (e5fVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    public final void f0(ci9 ci9Var, ua9 ua9Var) {
        bu buVar = (bu) this.b;
        gif gifVar = (gif) buVar.get(ci9Var);
        if (gifVar == null) {
            gifVar = gif.a();
            buVar.put(ci9Var, gifVar);
        }
        gifVar.c = ua9Var;
        gifVar.a |= 8;
    }

    @Override
    public final void g(String str, String str2) {
        String str3;
        sof sofVar = (sof) this.c;
        rr3 rr3Var = (rr3) this.b;
        if (rr3Var != null && rr3Var == sofVar.K) {
            if (!str.isEmpty()) {
                sofVar.w(rr3Var, str);
            }
            if (str2 != null) {
                str3 = " error=".concat(str2);
            } else {
                str3 = "";
            }
            ug4.b("VoiceLive: field: sent voice's last words in".concat(str3));
            sofVar.e(false);
        } else if (!sofVar.Q) {
            if (rr3Var == sofVar.f) {
                sofVar.g(str, str2);
            }
        } else if (rr3Var == sofVar.b0) {
            sofVar.b0 = null;
            if (!str.isEmpty()) {
                sofVar.w(rr3Var, str);
            }
            sofVar.c();
            ug4.b("VoiceLive: field: final words in (" + sofVar.S.size() + " words)");
            sofVar.p();
        } else if (rr3Var != sofVar.f) {
        } else {
            ug4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                sofVar.w(rr3Var, str);
            }
            sofVar.f = null;
            if (p5i.a == sofVar) {
                p5i.a = null;
            }
            sofVar.d = null;
            sofVar.e = null;
            sofVar.c();
            sofVar.p();
        }
    }

    @Override
    public final boolean g2(int i) {
        return false;
    }

    @Override
    public final Object mo6get() {
        return new cla((bma) ((d79) this.b).mo6get(), (bma) ((d79) this.c).mo6get());
    }

    @Override
    public final boolean h() {
        switch (this.a) {
            case 1:
                return ((bp9) this.b).Z0();
            default:
                ov9 ov9Var = (ov9) this.c;
                nr9 nr9Var = ov9Var.I;
                if (nr9Var != null && ov9Var.a != null) {
                    return nr9Var.a.e5();
                }
                return false;
        }
    }

    @Override
    public final boolean h0(pd2 pd2Var, boolean z) {
        return false;
    }

    public final void h1(anh anhVar, long j, boolean z) {
        try {
            omh omhVar = (omh) anhVar.g();
            ath athVar = (ath) anhVar.o().g();
            athVar.b();
            auh.n((auh) athVar.b, z);
            omhVar.b();
            anh.r((anh) omhVar.b, (auh) athVar.a());
            anh anhVar2 = (anh) omhVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            grh grhVar = (grh) this.b;
            if (i != 0) {
                vqh vqhVar = (vqh) grhVar.g();
                vqhVar.b();
                grh.r((grh) vqhVar.b, j);
                grhVar = (grh) vqhVar.a();
            }
            v1(anhVar2, grhVar);
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean h2(pd2 pd2Var, dc7 dc7Var) {
        return false;
    }

    @Override
    public final void i(String[] strArr, float[] fArr, int i) {
        rr3 rr3Var = (rr3) this.b;
        sof sofVar = (sof) this.c;
        if (rr3Var == sofVar.f) {
            String[] d = nq3.d(strArr, fArr, i);
            sofVar.P = d;
            vof vofVar = sofVar.h;
            if (vofVar != null) {
                vofVar.setDetected(d);
            }
            iof iofVar = sofVar.R;
            if (iofVar != null) {
                iofVar.setDetected(sofVar.P);
            }
        }
    }

    @Override
    public final void i0(String str, long j, int i, w2g w2gVar, long j2, long j3) {
        ((bfg) this.c).g = null;
        ifg ifgVar = (ifg) this.b;
        if (ifgVar != null) {
            ifgVar.i0(str, j, i, w2gVar, j2, j3);
        }
    }

    @Override
    public final void i1(Editable editable) {
        switch (this.a) {
            case 1:
                ((cp9) this.c).i();
                ((bp9) this.b).l1();
                return;
            default:
                ov9 ov9Var = (ov9) this.c;
                ikc ikcVar = ((rv9) this.b).b;
                if (ikcVar != null) {
                    dhe.d(ikcVar, editable);
                }
                ov9Var.w.requestLayout();
                nr9 nr9Var = ov9Var.I;
                if (nr9Var != null && ov9Var.a != null) {
                    nr9Var.a();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final void k(float f) {
        rr3 rr3Var = (rr3) this.b;
        sof sofVar = (sof) this.c;
        if (rr3Var == sofVar.f) {
            sofVar.k(f);
        }
    }

    @Override
    public final void k0(byte[] r19, int r20, int r21, defpackage.epb r22, defpackage.ov2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk9.k0(byte[], int, int, epb, ov2):void");
    }

    @Override
    public final zje k2() {
        return null;
    }

    @Override
    public final void l(String str) {
        ((sof) this.c).o((rr3) this.b, str, -1);
    }

    public final void l1(anh anhVar, int i, long j, boolean z) {
        try {
            vqh vqhVar = (vqh) ((grh) this.b).g();
            vqhVar.b();
            grh.p((grh) vqhVar.b, i);
            this.b = (grh) vqhVar.a();
            omh omhVar = (omh) anhVar.g();
            ath athVar = (ath) anhVar.o().g();
            athVar.b();
            auh.n((auh) athVar.b, z);
            omhVar.b();
            anh.r((anh) omhVar.b, (auh) athVar.a());
            anh anhVar2 = (anh) omhVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            grh grhVar = (grh) this.b;
            if (i2 != 0) {
                vqh vqhVar2 = (vqh) grhVar.g();
                vqhVar2.b();
                grh.r((grh) vqhVar2.b, j);
                grhVar = (grh) vqhVar2.a();
            }
            v1(anhVar2, grhVar);
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final String m() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override
    public final int m0() {
        return 1;
    }

    @Override
    public final boolean m1(pd2 pd2Var, gvc gvcVar, boolean z) {
        return false;
    }

    public final wy n0(ky3 ky3Var, Looper looper, vy vyVar, uy uyVar) {
        if (ky3.d(ky3Var.a)) {
            return new dia((fia) this.c, ky3Var.d);
        }
        kc3 kc3Var = (kc3) this.b;
        u07 u07Var = ky3Var.a;
        Context context = kc3Var.a;
        String a = l4i.a(context, u07Var);
        if (a != null && xn7.k(a)) {
            p07 p07Var = u07Var.b;
            p07Var.getClass();
            if (p07Var.h != -9223372036854775807L) {
                kf4 kf4Var = kc3Var.e;
                if (kf4Var == null) {
                    kf4Var = new kf4(context, kc3Var.c, (byte) 9);
                    kc3Var.e = kf4Var;
                }
                return new ws5((Context) kf4Var.b, ky3Var, vyVar, (k93) kf4Var.c, uyVar.b);
            }
        }
        r94 r94Var = kc3Var.f;
        if (r94Var == null) {
            r94Var = new r94(context, kc3Var.b, kc3Var.d);
            kc3Var.f = r94Var;
        }
        Context context2 = r94Var.a;
        ky3Var.getClass();
        ud3 ud3Var = new ud3();
        synchronized (ud3Var) {
        }
        ud3Var.b();
        bf3 bf3Var = new bf3(context2, ud3Var);
        bf3Var.d = true;
        e43 e43Var = r94Var.b;
        int i = uyVar.a;
        xf3 xf3Var = r94Var.c;
        LogSessionId logSessionId = r94Var.d;
        we3 we3Var = (we3) r94Var.e.get();
        ?? obj = new Object();
        obj.c = context2;
        obj.d = ky3Var;
        d57 d57Var = new d57(e43Var, (byte) 16);
        obj.e = d57Var;
        obj.g = bf3Var;
        cg3 cg3Var = xf3Var.a;
        hg3 hg3Var = new hg3(context2);
        hg3Var.m(cg3Var);
        p94 p94Var = new p94(context2, new t94(ky3Var, d57Var, i, vyVar, logSessionId));
        wyh.q(!p94Var.A);
        p94Var.d = new ze3(bf3Var, (byte) 2);
        p94Var.d(hg3Var);
        p94Var.c(we3Var);
        wyh.q(!p94Var.A);
        looper.getClass();
        p94Var.i = looper;
        wyh.q(!p94Var.A);
        p94Var.v = Integer.MAX_VALUE;
        wyh.q(!p94Var.A);
        p94Var.w = Integer.MAX_VALUE;
        wyh.q(!p94Var.A);
        p94Var.x = Integer.MAX_VALUE;
        wyh.q(!p94Var.A);
        p94Var.z = false;
        p94Var.b();
        fa4 a2 = p94Var.a();
        obj.f = a2;
        a2.m.a(new s94(obj, vyVar, (byte) 0));
        obj.a = (byte) 0;
        obj.b = -9223372036854775807L;
        return obj;
    }

    @Override
    public final boolean n1() {
        return false;
    }

    public final void o0(ub3 ub3Var) {
        synchronized (ub3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new kgf(this, ub3Var, (byte) 1));
        }
    }

    @Override
    public final boolean o1(dc7 dc7Var) {
        return oq1.a(dc7Var);
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        cf1 cf1Var;
        boolean z3;
        String str;
        oig oigVar = (oig) this.b;
        cf1 cf1Var2 = (cf1) this.c;
        x37 x37Var = oigVar.b;
        zl6 zl6Var = oig.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            if (bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED")) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (true != z3) {
                str = "not existed";
            } else {
                str = "existed";
            }
            zl6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(zl6Var.a, zl6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(cf1Var2.y)));
                if (!z && cf1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (x37Var == null && (cf1Var = oigVar.c) != null) {
                    boolean z4 = cf1Var.w;
                    boolean z5 = cf1Var.s;
                    y37 y37Var = new y37();
                    if (Build.VERSION.SDK_INT >= 30) {
                        y37Var.b = z2;
                        y37Var.d = z4;
                        y37Var.c = z5;
                    }
                    x37.i(new z37(y37Var));
                    Log.i(zl6Var.a, zl6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(oigVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        xjg xjgVar = oigVar.e;
                        ryh.h(xjgVar);
                        xhg xhgVar = new xhg(xjgVar);
                        x37.b();
                        x37.c().f = xhgVar;
                        dbi.a(f7i.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(zl6Var.a, zl6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(cf1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (x37Var == null) {
        }
    }

    @Override
    public final void onError(yff yffVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.d0;
        if (i > 0) {
            secretMediaViewer.d0 = i - 1;
            nm.i3(new po9(this, (File) this.b, (byte) 29), 100L);
            return;
        }
        ug4.g(exc, true);
    }

    @Override
    public final void onRenderedFirstFrame() {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        if (!secretMediaViewer.e0) {
            secretMediaViewer.e0 = true;
            secretMediaViewer.e.invalidate();
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        u7a u7aVar = secretMediaViewer.k1;
        if (secretMediaViewer.H != null && secretMediaViewer.j0 != null) {
            nm.r(u7aVar);
            nm.h3(u7aVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    ug4.g(e2, true);
                }
            }
            if (i == 3 && secretMediaViewer.x.getVisibility() != 0) {
                secretMediaViewer.x.setVisibility(0);
            }
            if (secretMediaViewer.H.c0() && i != 4) {
                if (!secretMediaViewer.I) {
                    secretMediaViewer.I = true;
                }
            } else if (secretMediaViewer.I) {
                secretMediaViewer.I = false;
                if (i == 4) {
                    secretMediaViewer.L = true;
                    if (secretMediaViewer.M) {
                        secretMediaViewer.c(true, !secretMediaViewer.s1);
                        return;
                    }
                    secretMediaViewer.H.p0(0L, false);
                    secretMediaViewer.H.g0();
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2;
        ry ryVar = ((SecretMediaViewer) this.c).x;
        if (ryVar != null) {
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = (i * f) / i2;
            }
            ryVar.a(f2, 0);
        }
    }

    @Override
    public final boolean p0(wp9 wp9Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean p1(pd2 pd2Var, int i) {
        return false;
    }

    @Override
    public final vob q(int i, int i2, byte[] bArr) {
        return mob.e(this, bArr, i2);
    }

    @Override
    public final void q0() {
        byte b = this.a;
    }

    public final void q1(qph qphVar) {
        try {
            guh t = puh.t();
            t.c((grh) this.b);
            t.b();
            puh.p((puh) t.b, qphVar);
            ((f51) this.c).u((puh) t.a());
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void r1(uvh uvhVar) {
        try {
            guh t = puh.t();
            t.c((grh) this.b);
            t.b();
            puh.r((puh) t.b, uvhVar);
            ((f51) this.c).u((puh) t.a());
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean s() {
        return false;
    }

    public final String t0(String str) {
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", (String) this.c);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public final void u1(jwh jwhVar) {
        if (jwhVar == null) {
            return;
        }
        try {
            guh t = puh.t();
            t.c((grh) this.b);
            t.b();
            puh.s((puh) t.b, jwhVar);
            ((f51) this.c).u((puh) t.a());
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void v(String str, long j, long j2, long j3) {
        ifg ifgVar = (ifg) this.b;
        if (ifgVar != null) {
            ifgVar.v(str, j, j2, j3);
        }
    }

    @Override
    public final boolean v0(pd2 pd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final void v1(anh anhVar, grh grhVar) {
        if (anhVar == null) {
            return;
        }
        try {
            guh t = puh.t();
            t.c(grhVar);
            t.b();
            puh.n((puh) t.b, anhVar);
            ((f51) this.c).u((puh) t.a());
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final String w(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (!((phe) this.c).r && TextUtils.isEmpty(trim)) {
            return null;
        }
        return trim;
    }

    public final void w1(aoh aohVar, grh grhVar) {
        try {
            guh t = puh.t();
            t.c(grhVar);
            t.b();
            puh.o((puh) t.b, aohVar);
            ((f51) this.c).u((puh) t.a());
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void x(int i, int i2) {
        uq9 uq9Var;
        switch (this.a) {
            case 1:
                ((bp9) this.b).h1(i, i2);
                return;
            default:
                ov9 ov9Var = (ov9) this.c;
                nr9 nr9Var = ov9Var.I;
                if (nr9Var != null && ov9Var.a != null && (uq9Var = nr9Var.a.U3) != null) {
                    uq9Var.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean x0(pd2 pd2Var) {
        return false;
    }

    @Override
    public final boolean y(float f) {
        return false;
    }

    @Override
    public final int y0() {
        return 0;
    }

    public final boolean z0() {
        wrf wrfVar = (wrf) this.c;
        if (wrfVar.U0 <= 0.0f && !wrfVar.C0()) {
            return false;
        }
        return true;
    }

    @Override
    public final void z1(pd2 pd2Var, d5d d5dVar, String str, boolean z) {
        f21.u(pd2Var.getContext(), str);
    }

    @Override
    public final void onRenderedFirstFrame(al alVar) {
    }

    private final void A0() {
    }

    private final void B0() {
    }

    @Override
    public final void B() {
    }

    @Override
    public final void J1() {
    }

    @Override
    public final void b1() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void t() {
    }

    private final void E0(wp9 wp9Var) {
    }

    @Override
    public final void A(pd2 pd2Var) {
    }

    @Override
    public final void D1(pd2 pd2Var) {
    }

    @Override
    public final void F(pd2 pd2Var) {
    }

    @Override
    public final void H0(pd2 pd2Var) {
    }

    @Override
    public final void O(pd2 pd2Var) {
    }

    @Override
    public final void P1(pd2 pd2Var) {
    }

    @Override
    public final void Q(pd2 pd2Var) {
    }

    @Override
    public final void Q1(pd2 pd2Var) {
    }

    @Override
    public final void S(dc7 dc7Var) {
    }

    @Override
    public final void S0(pd2 pd2Var) {
    }

    @Override
    public final void V1(pd2 pd2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void Y0(pd2 pd2Var) {
    }

    @Override
    public final void c0(dc7 dc7Var) {
    }

    @Override
    public final void c1(pd2 pd2Var) {
    }

    @Override
    public final void d0(String str) {
    }

    @Override
    public final void e1(pd2 pd2Var) {
    }

    @Override
    public final void e2(pd2 pd2Var) {
    }

    @Override
    public final void f1(pd2 pd2Var) {
    }

    @Override
    public final void g0(pd2 pd2Var) {
    }

    @Override
    public final void k1(pd2 pd2Var) {
    }

    @Override
    public final void l2(pd2 pd2Var) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void onSeekFinished(al alVar) {
    }

    @Override
    public final void onSeekStarted(al alVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void p(pd2 pd2Var) {
    }

    @Override
    public final void t1(zb7 zb7Var) {
    }

    @Override
    public final void G0(pd2 pd2Var, boolean z) {
    }

    @Override
    public final void G1(pd2 pd2Var, es0 es0Var) {
    }

    @Override
    public final void P0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void S1(String str, String str2) {
    }

    @Override
    public final void Y1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void e0(pd2 pd2Var, int i) {
    }

    @Override
    public final void j0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void s1(pd2 pd2Var, boolean z) {
    }

    @Override
    public final void u(pd2 pd2Var, whc whcVar) {
    }

    @Override
    public final void u0(pd2 pd2Var, f18 f18Var) {
    }

    @Override
    public final void w0(pd2 pd2Var, long j) {
    }

    @Override
    public final void x1(pd2 pd2Var, int i) {
    }

    public uk9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public uk9(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public uk9(Context context) {
        this.a = (byte) 9;
        ryh.h(context);
        Resources resources = context.getResources();
        this.b = resources;
        this.c = resources.getResourcePackageName(2131689567);
    }

    public uk9(Context context, grh grhVar) {
        this.a = (byte) 26;
        f51 f51Var = new f51((byte) 17);
        try {
            h4f.b(context);
            f51Var.c = h4f.a().c(k71.e).a("PLAY_BILLING_LIBRARY", new w64("proto"), new Object());
        } catch (Throwable unused) {
            f51Var.b = true;
        }
        this.c = f51Var;
        this.b = grhVar;
    }

    @Override
    public final void E(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void K(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void O1(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void T0(pd2 pd2Var, float f, float f2) {
    }

    @Override
    public final void b2(pd2 pd2Var, float f, float f2) {
    }

    @Override
    public final void f(bre breVar, zb4 zb4Var, g5f g5fVar) {
    }

    @Override
    public final void f2(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(pd2 pd2Var, float f, float f2) {
    }

    @Override
    public final void l0(pd2 pd2Var, int i, int i2) {
    }

    @Override
    public final void y1(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void z(pd2 pd2Var, float f, float f2) {
    }

    public uk9(w75 w75Var) {
        this.a = (byte) 19;
        this.b = new SparseIntArray();
        ryh.h(w75Var);
        this.c = w75Var;
    }

    public uk9(byte b, boolean z) {
        this.a = b;
    }

    public uk9(int i) {
        this.a = (byte) 7;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public uk9(Handler handler, lgf lgfVar) {
        this.a = (byte) 12;
        if (lgfVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = lgfVar;
    }

    public uk9(sof sofVar) {
        this.a = (byte) 14;
        this.c = sofVar;
    }

    public uk9(e5f e5fVar) {
        this.a = (byte) 11;
        this.c = e5fVar;
        this.b = new pf1(4, new byte[4]);
    }

    @Override
    public final void V0(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void W1(pd2 pd2Var, k2d k2dVar, float f, float f2) {
    }

    @Override
    public final void r(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void r0(pd2 pd2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void H(pd2 pd2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void d1(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void g1(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void b0(pd2 pd2Var, bxb bxbVar, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void B1(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
