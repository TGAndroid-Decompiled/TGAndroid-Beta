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
public final class cj9 implements sd6, co9, acf, l59, ul0, xfb, hd2, o6a, pr3, xmb, kc4, xh9, obg, OnCompleteListener, jlg, j7g {
    public final byte a;
    public Object b;
    public Object c;

    public cj9(byte b) {
        this.a = b;
        switch (b) {
            case 16:
                this.b = new z68();
                this.c = new dxf();
                return;
            case 18:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                return;
            case 21:
                return;
            default:
                this.b = new wta(0);
                this.c = new xo6();
                return;
        }
    }

    private final void j0(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj9.j0(java.lang.Object, java.lang.Object):void");
    }

    public final boolean A0() {
        cof cofVar = (cof) this.c;
        if (cofVar.U0 <= 0.0f && !cofVar.C0()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean A1(od2 od2Var, tub tubVar) {
        return false;
    }

    @Override
    public final String C() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override
    public final boolean C0(long j) {
        return ((tee) this.c).s;
    }

    @Override
    public final boolean C1(boolean z) {
        switch (this.a) {
            case 1:
                return false;
            default:
                return ((ut9) this.c).u((xt9) this.b, z);
        }
    }

    @Override
    public final void D(final do9 do9Var, final int i, final int i2) {
        che u0;
        up9 up9Var;
        final che textSelectionHelper;
        final int l;
        switch (this.a) {
            case 1:
                in9 in9Var = (in9) this.b;
                if (!((jn9) this.c).d && i != i2 && (u0 = in9Var.u0()) != null) {
                    if (!u0.w() || u0.W != in9Var.A0()) {
                        do9Var.post(new z01(this, do9Var, i2, u0, in9Var, i, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
            default:
                ut9 ut9Var = (ut9) this.c;
                if (!ut9Var.K && i != i2 && (up9Var = ut9Var.I) != null && (textSelectionHelper = up9Var.a.getTextSelectionHelper()) != null) {
                    if ((!textSelectionHelper.w() || textSelectionHelper.W != ut9Var) && (l = ut9Var.l(((xt9) this.b).b)) >= 0) {
                        ut9Var.post(new Runnable() {
                            @Override
                            public final void run() {
                                ut9 ut9Var2 = (ut9) cj9.this.c;
                                do9 do9Var2 = do9Var;
                                int length = do9Var2.length();
                                int i3 = i2;
                                if (length >= i3 && do9Var2.getSelectionStart() != do9Var2.getSelectionEnd() && textSelectionHelper.i0(ut9Var2, l, i, i3)) {
                                    ut9Var2.K = true;
                                    do9Var2.setSelection(i3);
                                    ut9Var2.K = false;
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
    public final boolean E1() {
        return false;
    }

    @Override
    public final void F0(CharSequence charSequence) {
        switch (this.a) {
            case 1:
                ((in9) this.b).z0(charSequence);
                return;
            default:
                up9 up9Var = ((ut9) this.c).I;
                if (up9Var != null && charSequence != null && charSequence.length() > 0) {
                    up9Var.a.D4(charSequence.toString());
                    return;
                }
                return;
        }
    }

    public final void F1(gkh gkhVar, mnh mnhVar) {
        try {
            mqh t = vqh.t();
            t.c(mnhVar);
            t.b();
            vqh.o((vqh) t.b, gkhVar);
            ((e51) this.c).u((vqh) t.a());
        } catch (Throwable th) {
            djg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        o0g o0gVar = (o0g) this.c;
        o0gVar.c.a(f);
        o0gVar.d.a(f);
        o0gVar.b.a(f);
        ((Runnable) this.b).run();
    }

    @Override
    public final void I(int i, String str) {
        ((ykf) this.c).o((qr3) this.b, str, i);
    }

    public final b99 I0(kg9 kg9Var, int i) {
        jef jefVar;
        b99 b99Var;
        bu buVar = (bu) this.b;
        int d = buVar.d(kg9Var);
        if (d >= 0 && (jefVar = (jef) buVar.i(d)) != null) {
            int i2 = jefVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                jefVar.a = i3;
                if (i == 4) {
                    b99Var = jefVar.b;
                } else if (i == 8) {
                    b99Var = jefVar.c;
                } else {
                    ji6.l("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    buVar.g(d);
                    jefVar.a = 0;
                    jefVar.b = null;
                    jefVar.c = null;
                    jef.d.T(jefVar);
                }
                return b99Var;
            }
        }
        return null;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void J0() {
        ((dj9) this.b).g((ej9) this.c);
    }

    @Override
    public final boolean J1(nn nnVar) {
        return false;
    }

    public final void K0(kg9 kg9Var) {
        jef jefVar = (jef) ((bu) this.b).get(kg9Var);
        if (jefVar == null) {
            return;
        }
        jefVar.a &= -2;
    }

    @Override
    public final boolean L() {
        return false;
    }

    public final void L0(kg9 kg9Var) {
        bu buVar = (bu) this.b;
        xo6 xo6Var = (xo6) this.c;
        int m = xo6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (kg9Var == xo6Var.n(m)) {
                Object[] objArr = xo6Var.c;
                Object obj = objArr[m];
                Object obj2 = ddg.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    xo6Var.a = true;
                }
            } else {
                m--;
            }
        }
        jef jefVar = (jef) buVar.get(kg9Var);
        if (jefVar != null) {
            buVar.remove(kg9Var);
            jefVar.a = 0;
            jefVar.b = null;
            jefVar.c = null;
            jef.d.T(jefVar);
        }
    }

    @Override
    public final boolean L1(od2 od2Var, qzc qzcVar) {
        return false;
    }

    @Override
    public final boolean M(do9 do9Var) {
        byte b = this.a;
        return false;
    }

    public final void M0(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new eoa(this, obj, SystemClock.elapsedRealtime(), (byte) 19));
        }
    }

    @Override
    public final int N() {
        return 0;
    }

    public final void N0(edf edfVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new g7f(this, edfVar, (byte) 14));
        }
    }

    public final int O0(Context context, p75 p75Var) {
        dvh.h(context);
        dvh.h(p75Var);
        int i = 0;
        if (!p75Var.v()) {
            return 0;
        }
        int i2 = p75Var.i();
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
                i = ((v75) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    @Override
    public final int P(od2 od2Var) {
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
    public final om8 Q1() {
        return null;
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
    public final boolean S(do9 do9Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean S1(long j) {
        return ((tee) this.c).r;
    }

    @Override
    public final void U(String str) {
        qr3 qr3Var = (qr3) this.b;
        ykf ykfVar = (ykf) this.c;
        if (qr3Var == ykfVar.f) {
            ykfVar.U(str);
        }
    }

    @Override
    public final boolean U0(od2 od2Var, nsc nscVar) {
        return false;
    }

    @Override
    public final void V(String str, long j, int i, czf czfVar, long j2, long j3) {
        ((hbg) this.c).g = null;
        obg obgVar = (obg) this.b;
        if (obgVar != null) {
            obgVar.V(str, j, i, czfVar, j2, j3);
        }
    }

    @Override
    public final se6 W(vz6 vz6Var) {
        se6 W = ((ne) this.b).W(vz6Var);
        if (W == null) {
            return null;
        }
        return e4.o(W, new dw4(this, (byte) 2));
    }

    @Override
    public final String W0(od2 od2Var) {
        return null;
    }

    public final void X0(gjh gjhVar) {
        try {
            v1(gjhVar, (mnh) this.b);
        } catch (Throwable th) {
            djg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean X1(xa7 xa7Var) {
        return true;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(od2 od2Var) {
        return null;
    }

    public final void Z0(gjh gjhVar, int i, long j) {
        try {
            bnh bnhVar = (bnh) ((mnh) this.b).g();
            bnhVar.b();
            mnh.p((mnh) bnhVar.b, i);
            mnh mnhVar = (mnh) bnhVar.a();
            this.b = mnhVar;
            if (j != 0) {
                bnh bnhVar2 = (bnh) mnhVar.g();
                bnhVar2.b();
                mnh.r((mnh) bnhVar2.b, j);
                mnhVar = (mnh) bnhVar2.a();
            }
            v1(gjhVar, mnhVar);
        } catch (Throwable th) {
            djg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean Z1(od2 od2Var) {
        return false;
    }

    @Override
    public final void a(do9 do9Var) {
        switch (this.a) {
            case 1:
                ((in9) this.b).a(do9Var);
                return;
            default:
                up9 up9Var = ((ut9) this.c).I;
                if (up9Var != null) {
                    mq9 mq9Var = up9Var.a;
                    mq9Var.r4(do9Var);
                    mq9Var.s3.L(do9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void a0(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj9.a0(float, int):void");
    }

    @Override
    public final boolean a1(od2 od2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 20:
                j5g j5gVar = new j5g((hf4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                a5g a5gVar = (a5g) ((z5g) obj).k();
                Parcel c = a5gVar.c();
                o4g.c(c, j5gVar);
                o4g.b(c, (rp) this.c);
                a5gVar.d(c, 1);
                return;
            case 23:
                j0(obj, obj2);
                return;
            default:
                ghg ghgVar = (ghg) this.b;
                String str = (String) this.c;
                lji ljiVar = (lji) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (ghgVar.G == 2) {
                    z = true;
                }
                dvh.j("Not connected to device", z);
                g9g g9gVar = (g9g) ljiVar.k();
                Parcel R = g9gVar.R();
                R.writeString(str);
                g9gVar.W(R, 5);
                synchronized (ghgVar.t) {
                    if (ghgVar.q != null) {
                        taskCompletionSource.setException(bpg.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        ghgVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final void b() {
        ((dj9) this.b).b();
    }

    @Override
    public final boolean b0() {
        return false;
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
    public final void e(z68 z68Var) {
        m1f m1fVar = (m1f) this.c;
        SparseArray sparseArray = m1fVar.h;
        of1 of1Var = (of1) this.b;
        if (z68Var.A() == 0 && (z68Var.A() & 128) != 0) {
            z68Var.O(6);
            int a = z68Var.a() / 4;
            for (int i = 0; i < a; i++) {
                z68Var.k(0, 4, of1Var.b);
                of1Var.l(0);
                int f = of1Var.f(16);
                of1Var.n(3);
                if (f == 0) {
                    of1Var.n(13);
                } else {
                    int f2 = of1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new p6a(new gxe(m1fVar, f2)));
                        m1fVar.n++;
                    }
                }
            }
            if (m1fVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void g(String str, String str2) {
        String str3;
        ykf ykfVar = (ykf) this.c;
        qr3 qr3Var = (qr3) this.b;
        if (qr3Var != null && qr3Var == ykfVar.K) {
            if (!str.isEmpty()) {
                ykfVar.w(qr3Var, str);
            }
            if (str2 != null) {
                str3 = " error=".concat(str2);
            } else {
                str3 = "";
            }
            tg4.b("VoiceLive: field: sent voice's last words in".concat(str3));
            ykfVar.e(false);
        } else if (!ykfVar.Q) {
            if (qr3Var == ykfVar.f) {
                ykfVar.g(str, str2);
            }
        } else if (qr3Var == ykfVar.b0) {
            ykfVar.b0 = null;
            if (!str.isEmpty()) {
                ykfVar.w(qr3Var, str);
            }
            ykfVar.c();
            tg4.b("VoiceLive: field: final words in (" + ykfVar.S.size() + " words)");
            ykfVar.p();
        } else if (qr3Var != ykfVar.f) {
        } else {
            tg4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                ykfVar.w(qr3Var, str);
            }
            ykfVar.f = null;
            if (i2i.a == ykfVar) {
                i2i.a = null;
            }
            ykfVar.d = null;
            ykfVar.e = null;
            ykfVar.c();
            ykfVar.p();
        }
    }

    @Override
    public final Closeable g0(MediaExtractor mediaExtractor) {
        yfb yfbVar = new yfb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(yfbVar);
        return yfbVar;
    }

    @Override
    public final boolean g2(int i) {
        return false;
    }

    @Override
    public final Object mo6get() {
        return new hja((gka) ((l59) this.b).mo6get(), (gka) ((l59) this.c).mo6get());
    }

    @Override
    public final boolean h() {
        switch (this.a) {
            case 1:
                return ((in9) this.b).X0();
            default:
                ut9 ut9Var = (ut9) this.c;
                up9 up9Var = ut9Var.I;
                if (up9Var != null && ut9Var.a != null) {
                    return up9Var.a.e5();
                }
                return false;
        }
    }

    @Override
    public final void h1(Editable editable) {
        switch (this.a) {
            case 1:
                ((jn9) this.c).i();
                ((in9) this.b).i1();
                return;
            default:
                ut9 ut9Var = (ut9) this.c;
                qhc qhcVar = ((xt9) this.b).b;
                if (qhcVar != null) {
                    hee.d(qhcVar, editable);
                }
                ut9Var.w.requestLayout();
                up9 up9Var = ut9Var.I;
                if (up9Var != null && ut9Var.a != null) {
                    up9Var.a();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean h2(od2 od2Var, xa7 xa7Var) {
        return false;
    }

    @Override
    public final void i(String[] strArr, float[] fArr, int i) {
        qr3 qr3Var = (qr3) this.b;
        ykf ykfVar = (ykf) this.c;
        if (qr3Var == ykfVar.f) {
            String[] d = mq3.d(strArr, fArr, i);
            ykfVar.P = d;
            blf blfVar = ykfVar.h;
            if (blfVar != null) {
                blfVar.setDetected(d);
            }
            nkf nkfVar = ykfVar.R;
            if (nkfVar != null) {
                nkfVar.setDetected(ykfVar.P);
            }
        }
    }

    @Override
    public final boolean i0(od2 od2Var, boolean z) {
        return false;
    }

    public final void i1(gjh gjhVar, long j, boolean z) {
        try {
            uih uihVar = (uih) gjhVar.g();
            gph gphVar = (gph) gjhVar.o().g();
            gphVar.b();
            gqh.n((gqh) gphVar.b, z);
            uihVar.b();
            gjh.r((gjh) uihVar.b, (gqh) gphVar.a());
            gjh gjhVar2 = (gjh) uihVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            mnh mnhVar = (mnh) this.b;
            if (i != 0) {
                bnh bnhVar = (bnh) mnhVar.g();
                bnhVar.b();
                mnh.r((mnh) bnhVar.b, j);
                mnhVar = (mnh) bnhVar.a();
            }
            v1(gjhVar2, mnhVar);
        } catch (Throwable th) {
            djg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final void k(float f) {
        qr3 qr3Var = (qr3) this.b;
        ykf ykfVar = (ykf) this.c;
        if (qr3Var == ykfVar.f) {
            ykfVar.k(f);
        }
    }

    @Override
    public final dhe k2() {
        return null;
    }

    @Override
    public final void l(Bitmap bitmap) {
        ck9 ck9Var = (ck9) this.b;
        ck9Var.c = bitmap;
        e7i e7iVar = (e7i) this.c;
        e7iVar.l = ck9Var;
        e7iVar.b();
    }

    @Override
    public final void l0(byte[] r19, int r20, int r21, defpackage.wmb r22, defpackage.nv2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj9.l0(byte[], int, int, wmb, nv2):void");
    }

    public final void l1(gjh gjhVar, int i, long j, boolean z) {
        try {
            bnh bnhVar = (bnh) ((mnh) this.b).g();
            bnhVar.b();
            mnh.p((mnh) bnhVar.b, i);
            this.b = (mnh) bnhVar.a();
            uih uihVar = (uih) gjhVar.g();
            gph gphVar = (gph) gjhVar.o().g();
            gphVar.b();
            gqh.n((gqh) gphVar.b, z);
            uihVar.b();
            gjh.r((gjh) uihVar.b, (gqh) gphVar.a());
            gjh gjhVar2 = (gjh) uihVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            mnh mnhVar = (mnh) this.b;
            if (i2 != 0) {
                bnh bnhVar2 = (bnh) mnhVar.g();
                bnhVar2.b();
                mnh.r((mnh) bnhVar2.b, j);
                mnhVar = (mnh) bnhVar2.a();
            }
            v1(gjhVar2, mnhVar);
        } catch (Throwable th) {
            djg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void m(String str) {
        ((ykf) this.c).o((qr3) this.b, str, -1);
    }

    @Override
    public final boolean m1(od2 od2Var, nsc nscVar, boolean z) {
        return false;
    }

    public final void n0(kg9 kg9Var, b99 b99Var) {
        bu buVar = (bu) this.b;
        jef jefVar = (jef) buVar.get(kg9Var);
        if (jefVar == null) {
            jefVar = jef.a();
            buVar.put(kg9Var, jefVar);
        }
        jefVar.c = b99Var;
        jefVar.a |= 8;
    }

    @Override
    public final boolean n1() {
        return false;
    }

    public final wy o0(jy3 jy3Var, Looper looper, vy vyVar, uy uyVar) {
        if (jy3.d(jy3Var.a)) {
            return new jga((lga) this.c, jy3Var.d);
        }
        jc3 jc3Var = (jc3) this.b;
        nz6 nz6Var = jy3Var.a;
        Context context = jc3Var.a;
        String a = t0i.a(context, nz6Var);
        if (a != null && sm7.k(a)) {
            iz6 iz6Var = nz6Var.b;
            iz6Var.getClass();
            if (iz6Var.h != -9223372036854775807L) {
                jf4 jf4Var = jc3Var.e;
                if (jf4Var == null) {
                    jf4Var = new jf4(context, jc3Var.c, (byte) 9);
                    jc3Var.e = jf4Var;
                }
                return new us5((Context) jf4Var.b, jy3Var, vyVar, (j93) jf4Var.c, uyVar.b);
            }
        }
        q94 q94Var = jc3Var.f;
        if (q94Var == null) {
            q94Var = new q94(context, jc3Var.b, jc3Var.d);
            jc3Var.f = q94Var;
        }
        Context context2 = q94Var.a;
        jy3Var.getClass();
        td3 td3Var = new td3();
        synchronized (td3Var) {
        }
        td3Var.b();
        af3 af3Var = new af3(context2, td3Var);
        af3Var.d = true;
        d43 d43Var = q94Var.b;
        int i = uyVar.a;
        wf3 wf3Var = q94Var.c;
        LogSessionId logSessionId = q94Var.d;
        ve3 ve3Var = (ve3) q94Var.e.get();
        ?? obj = new Object();
        obj.c = context2;
        obj.d = jy3Var;
        w37 w37Var = new w37(d43Var, (byte) 16);
        obj.e = w37Var;
        obj.g = af3Var;
        bg3 bg3Var = wf3Var.a;
        gg3 gg3Var = new gg3(context2);
        gg3Var.m(bg3Var);
        o94 o94Var = new o94(context2, new s94(jy3Var, w37Var, i, vyVar, logSessionId));
        evh.q(!o94Var.A);
        o94Var.d = new ye3(af3Var, (byte) 2);
        o94Var.d(gg3Var);
        o94Var.c(ve3Var);
        evh.q(!o94Var.A);
        looper.getClass();
        o94Var.i = looper;
        evh.q(!o94Var.A);
        o94Var.v = Integer.MAX_VALUE;
        evh.q(!o94Var.A);
        o94Var.w = Integer.MAX_VALUE;
        evh.q(!o94Var.A);
        o94Var.x = Integer.MAX_VALUE;
        evh.q(!o94Var.A);
        o94Var.z = false;
        o94Var.b();
        ea4 a2 = o94Var.a();
        obj.f = a2;
        a2.m.a(new r94(obj, vyVar, (byte) 0));
        obj.a = (byte) 0;
        obj.b = -9223372036854775807L;
        return obj;
    }

    @Override
    public final boolean o1(xa7 xa7Var) {
        return mq1.a(xa7Var);
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        bf1 bf1Var;
        boolean z3;
        String str;
        ueg uegVar = (ueg) this.b;
        bf1 bf1Var2 = (bf1) this.c;
        q27 q27Var = uegVar.b;
        el6 el6Var = ueg.i;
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
            el6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(el6Var.a, el6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(bf1Var2.y)));
                if (!z && bf1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (q27Var == null && (bf1Var = uegVar.c) != null) {
                    boolean z4 = bf1Var.w;
                    boolean z5 = bf1Var.s;
                    r27 r27Var = new r27();
                    if (Build.VERSION.SDK_INT >= 30) {
                        r27Var.b = z2;
                        r27Var.d = z4;
                        r27Var.c = z5;
                    }
                    q27.i(new s27(r27Var));
                    Log.i(el6Var.a, el6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(uegVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        dgg dggVar = uegVar.e;
                        dvh.h(dggVar);
                        deg degVar = new deg(dggVar);
                        q27.b();
                        q27.c().f = degVar;
                        k7i.a(m3i.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(el6Var.a, el6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(bf1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (q27Var == null) {
        }
    }

    @Override
    public final void onError(ccf ccfVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.d0;
        if (i > 0) {
            secretMediaViewer.d0 = i - 1;
            nm.i3(new or9(this, (File) this.b, (byte) 24), 100L);
            return;
        }
        tg4.g(exc, true);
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
        z5a z5aVar = secretMediaViewer.k1;
        if (secretMediaViewer.H != null && secretMediaViewer.j0 != null) {
            nm.r(z5aVar);
            nm.h3(z5aVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    tg4.g(e2, true);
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
    public final se6 p0(byte[] bArr) {
        return e4.o(((ne) this.b).p0(bArr), new dw4(this, (byte) 2));
    }

    @Override
    public final boolean p1(od2 od2Var, int i) {
        return false;
    }

    @Override
    public final nmb q(int i, int i2, byte[] bArr) {
        return emb.e(this, bArr, i2);
    }

    @Override
    public final void q0() {
        byte b = this.a;
    }

    public final void q1(wlh wlhVar) {
        try {
            mqh t = vqh.t();
            t.c((mnh) this.b);
            t.b();
            vqh.p((vqh) t.b, wlhVar);
            ((e51) this.c).u((vqh) t.a());
        } catch (Throwable th) {
            djg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final int r0() {
        return 1;
    }

    public final void r1(ash ashVar) {
        try {
            mqh t = vqh.t();
            t.c((mnh) this.b);
            t.b();
            vqh.r((vqh) t.b, ashVar);
            ((e51) this.c).u((vqh) t.a());
        } catch (Throwable th) {
            djg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean s() {
        return false;
    }

    public final void u0(tb3 tb3Var) {
        synchronized (tb3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new ncf(this, tb3Var, (byte) 1));
        }
    }

    public final void u1(psh pshVar) {
        if (pshVar == null) {
            return;
        }
        try {
            mqh t = vqh.t();
            t.c((mnh) this.b);
            t.b();
            vqh.s((vqh) t.b, pshVar);
            ((e51) this.c).u((vqh) t.a());
        } catch (Throwable th) {
            djg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void v(String str, long j, long j2, long j3) {
        obg obgVar = (obg) this.b;
        if (obgVar != null) {
            obgVar.v(str, j, j2, j3);
        }
    }

    @Override
    public final boolean v0(od2 od2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final void v1(gjh gjhVar, mnh mnhVar) {
        if (gjhVar == null) {
            return;
        }
        try {
            mqh t = vqh.t();
            t.c(mnhVar);
            t.b();
            vqh.n((vqh) t.b, gjhVar);
            ((e51) this.c).u((vqh) t.a());
        } catch (Throwable th) {
            djg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final String w(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (!((tee) this.c).r && TextUtils.isEmpty(trim)) {
            return null;
        }
        return trim;
    }

    @Override
    public final void w1(do9 do9Var) {
        switch (this.a) {
            case 1:
                ((in9) this.b).s();
                return;
            default:
                return;
        }
    }

    @Override
    public final void x(int i, int i2) {
        bp9 bp9Var;
        switch (this.a) {
            case 1:
                ((in9) this.b).Z0(i, i2);
                return;
            default:
                ut9 ut9Var = (ut9) this.c;
                up9 up9Var = ut9Var.I;
                if (up9Var != null && ut9Var.a != null && (bp9Var = up9Var.a.U3) != null) {
                    bp9Var.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean x0(od2 od2Var) {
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

    public final String z0(String str) {
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", (String) this.c);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    @Override
    public final void z1(od2 od2Var, j2d j2dVar, String str, boolean z) {
        e21.u(od2Var.getContext(), str);
    }

    @Override
    public final void onRenderedFirstFrame(al alVar) {
    }

    private final void B0() {
    }

    private final void D0() {
    }

    @Override
    public final void B() {
    }

    @Override
    public final void I1() {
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
    public final void t() {
    }

    @Override
    public final void t0() {
    }

    private final void E0(do9 do9Var) {
    }

    @Override
    public final void A(od2 od2Var) {
    }

    @Override
    public final void D1(od2 od2Var) {
    }

    @Override
    public final void F(od2 od2Var) {
    }

    @Override
    public final void H0(od2 od2Var) {
    }

    @Override
    public final void O(od2 od2Var) {
    }

    @Override
    public final void O1(od2 od2Var) {
    }

    @Override
    public final void P1(od2 od2Var) {
    }

    @Override
    public final void Q(od2 od2Var) {
    }

    @Override
    public final void S0(od2 od2Var) {
    }

    @Override
    public final void T(xa7 xa7Var) {
    }

    @Override
    public final void V1(od2 od2Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void Y0(od2 od2Var) {
    }

    @Override
    public final void c1(od2 od2Var) {
    }

    @Override
    public final void d0(xa7 xa7Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(od2 od2Var) {
    }

    @Override
    public final void e2(od2 od2Var) {
    }

    @Override
    public final void f1(od2 od2Var) {
    }

    @Override
    public final void h0(od2 od2Var) {
    }

    @Override
    public final void k1(od2 od2Var) {
    }

    @Override
    public final void l2(od2 od2Var) {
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
    public final void p(od2 od2Var) {
    }

    @Override
    public final void t1(ta7 ta7Var) {
    }

    @Override
    public final void G0(od2 od2Var, boolean z) {
    }

    @Override
    public final void G1(od2 od2Var, es0 es0Var) {
    }

    @Override
    public final void P0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void R1(String str, String str2) {
    }

    @Override
    public final void U1(od2 od2Var, dc8 dc8Var) {
    }

    @Override
    public final void Y1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void f0(od2 od2Var, int i) {
    }

    @Override
    public final void k0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void s1(od2 od2Var, boolean z) {
    }

    @Override
    public final void u(od2 od2Var, efc efcVar) {
    }

    @Override
    public final void w0(od2 od2Var, long j) {
    }

    @Override
    public final void x1(od2 od2Var, int i) {
    }

    public cj9(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public cj9(Context context) {
        this.a = (byte) 9;
        dvh.h(context);
        Resources resources = context.getResources();
        this.b = resources;
        this.c = resources.getResourcePackageName(2131689567);
    }

    public cj9(Context context, mnh mnhVar) {
        this.a = (byte) 26;
        e51 e51Var = new e51((byte) 17);
        try {
            p0f.b(context);
            e51Var.c = p0f.a().c(j71.e).a("PLAY_BILLING_LIBRARY", new v64("proto"), new Object());
        } catch (Throwable unused) {
            e51Var.b = true;
        }
        this.c = e51Var;
        this.b = mnhVar;
    }

    @Override
    public final void E(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void K(od2 od2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void N1(od2 od2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void T0(od2 od2Var, float f, float f2) {
    }

    @Override
    public final void b2(od2 od2Var, float f, float f2) {
    }

    @Override
    public final void f(aoe aoeVar, yb4 yb4Var, o1f o1fVar) {
    }

    @Override
    public final void f2(od2 od2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(od2 od2Var, float f, float f2) {
    }

    @Override
    public final void m0(od2 od2Var, int i, int i2) {
    }

    @Override
    public final void y1(od2 od2Var, boolean z, boolean z2) {
    }

    @Override
    public final void z(od2 od2Var, float f, float f2) {
    }

    public cj9(v75 v75Var) {
        this.a = (byte) 19;
        this.b = new SparseIntArray();
        dvh.h(v75Var);
        this.c = v75Var;
    }

    public cj9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public cj9(int i) {
        this.a = (byte) 7;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public cj9(Handler handler, pcf pcfVar) {
        this.a = (byte) 12;
        if (pcfVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = pcfVar;
    }

    public cj9(ykf ykfVar) {
        this.a = (byte) 14;
        this.c = ykfVar;
    }

    public cj9(m1f m1fVar) {
        this.a = (byte) 11;
        this.c = m1fVar;
        this.b = new of1(4, new byte[4]);
    }

    @Override
    public final void V0(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void W1(od2 od2Var, qzc qzcVar, float f, float f2) {
    }

    @Override
    public final void r(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void s0(od2 od2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void H(od2 od2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void d1(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void g1(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void c0(od2 od2Var, tub tubVar, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void B1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
