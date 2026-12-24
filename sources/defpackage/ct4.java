package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.metrics.LogSessionId;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SecretMediaViewer;
public final class ct4 implements iv4, u42, i26, x9b, n95, ddc, dh9, dk6, ox9, k2d, le9 {
    public final byte a;
    public Object b;
    public Object c;

    public ct4(byte b) {
        this.a = b;
        switch (b) {
            case 11:
                return;
            case 14:
                this.b = new bm2((byte) 22);
                return;
            default:
                this.b = new HashMap();
                return;
        }
    }

    public final void A(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.A(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            w5c.o();
        }
    }

    @Override
    public final u95 B(int i, int i2, int i3) {
        return ((bm2) this.b).B(i, i2, i3);
    }

    @Override
    public final void C(eh9 eh9Var) {
        cn.F2(eh9Var);
        ((Runnable) this.c).run();
    }

    @Override
    public final EGLSurface D(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return q2e.i(eGLContext, eGLDisplay);
    }

    public final void E(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.E(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            w5c.o();
        }
    }

    public final void F(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.F(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            w5c.o();
        }
    }

    @Override
    public final void F1(px9 px9Var) {
        ((uw9) this.b).p();
    }

    @Override
    public final void H(boolean z, float f) {
        aq8 aq8Var = (aq8) this.b;
        ju8 ju8Var = (ju8) this.c;
        m2d m2dVar = ju8Var.d;
        if (m2dVar != null) {
            long U = m2dVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            ju8Var.e = j;
            ju8Var.d.p0(j, !z);
            if (!z) {
                cn.r(aq8Var);
                cn.h3(aq8Var, 120L);
            }
        }
    }

    @Override
    public final void I() {
        ((ns9) this.b).e((os9) this.c);
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        a52 a52Var = (a52) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = a52Var.s1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                a27 a27Var = (a27) selectedPhotos.values().iterator().next();
                String str = a27Var.h;
                if (str == null) {
                    str = a27Var.I;
                }
                zb6 zb6Var = (zb6) this.c;
                zb6Var.U(zb6Var.X(str, true));
                a52Var.dismiss();
            }
        } catch (Throwable th) {
            tk4.g(th, true);
        }
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean L(px9 px9Var) {
        return false;
    }

    public final void M(ey4 ey4Var, boolean z) {
        hz4 hz4Var = (hz4) this.b;
        Context context = hz4Var.w.b;
        ey4 ey4Var2 = hz4Var.y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.M(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            w5c.o();
        }
    }

    @Override
    public final void N(EGLDisplay eGLDisplay) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            q2e.k(eGLContext, eGLDisplay);
        }
    }

    @Override
    public final boolean N0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final boolean N1(boolean z) {
        return false;
    }

    public final void Q(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.Q(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            w5c.o();
        }
    }

    public final void R(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.R(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            w5c.o();
        }
    }

    public final void T(ey4 ey4Var, Bundle bundle, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.T(ey4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            w5c.o();
        }
    }

    public final void U(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.U(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            w5c.o();
        }
    }

    public final void V(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.V(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            w5c.o();
        }
    }

    public final void W(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.W(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            w5c.o();
        }
    }

    public final void X(String str, PrintWriter printWriter) {
        boolean z;
        bo6 bo6Var = (bo6) this.c;
        if (bo6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                v7b v7bVar = bo6Var.b;
                if (i < v7bVar.c) {
                    ao6 ao6Var = (ao6) v7bVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(bo6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(ao6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(ao6Var.l);
                    swd swdVar = ao6Var.l;
                    String concat2 = concat.concat("  ");
                    swdVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(swdVar.a);
                    if (swdVar.b || swdVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(swdVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(swdVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (swdVar.c || swdVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(swdVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(swdVar.d);
                    }
                    if (swdVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(swdVar.g);
                        printWriter.print(" waiting=");
                        swdVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (swdVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(swdVar.h);
                        printWriter.print(" waiting=");
                        swdVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (ao6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(ao6Var.n);
                        n61 n61Var = ao6Var.n;
                        String concat3 = concat.concat("  ");
                        n61Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(n61Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    swd swdVar2 = ao6Var.l;
                    Object obj2 = ao6Var.e;
                    if (obj2 != px7.k) {
                        obj = obj2;
                    }
                    swdVar2.getClass();
                    StringBuilder sb = new StringBuilder(64);
                    if (obj == null) {
                        sb.append("null");
                    } else {
                        Class<?> cls = obj.getClass();
                        sb.append(cls.getSimpleName());
                        sb.append("{");
                        sb.append(Integer.toHexString(System.identityHashCode(cls)));
                        sb.append("}");
                    }
                    printWriter.println(sb.toString());
                    printWriter.print(concat);
                    printWriter.print("mStarted=");
                    if (ao6Var.c > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    printWriter.println(z);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void Y(int[] iArr, int i) {
        j45 j45Var = (j45) this.b;
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                ArrayList arrayList = (ArrayList) this.c;
                if (i >= arrayList.size()) {
                    k45 k45Var = (k45) y50.g(1, arrayList);
                    for (int size = arrayList.size(); size <= i; size++) {
                        k45Var = k45Var.g(new k45(j45Var, new int[]{1, j45Var.a[(size - 1) + (j45Var.g ? 1 : 0)]}));
                        arrayList.add(k45Var);
                    }
                }
                k45 k45Var2 = (k45) arrayList.get(i);
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                if (length != 0) {
                    if (length > 1 && iArr2[0] == 0) {
                        int i2 = 1;
                        while (i2 < length && iArr2[i2] == 0) {
                            i2++;
                        }
                        if (i2 == length) {
                            iArr2 = new int[]{0};
                        } else {
                            int i3 = length - i2;
                            int[] iArr3 = new int[i3];
                            System.arraycopy(iArr2, i2, iArr3, 0, i3);
                            iArr2 = iArr3;
                        }
                    }
                    if (i >= 0) {
                        int length2 = iArr2.length;
                        int[] iArr4 = new int[length2 + i];
                        for (int i4 = 0; i4 < length2; i4++) {
                            iArr4[i4] = j45Var.c(iArr2[i4], 1);
                        }
                        k45 k45Var3 = new k45(j45Var, iArr4);
                        if (j45Var.equals(k45Var2.a)) {
                            if (!k45Var2.e()) {
                                k45 k45Var4 = j45Var.c;
                                int b = j45Var.b(k45Var2.c(k45Var2.d()));
                                while (k45Var3.d() >= k45Var2.d() && !k45Var3.e()) {
                                    int d = k45Var3.d() - k45Var2.d();
                                    int c = j45Var.c(k45Var3.c(k45Var3.d()), b);
                                    k45 h = k45Var2.h(d, c);
                                    k45Var4 = k45Var4.a(j45Var.a(d, c));
                                    k45Var3 = k45Var3.a(h);
                                }
                                int[] iArr5 = new k45[]{k45Var4, k45Var3}[1].b;
                                int length3 = i - iArr5.length;
                                for (int i5 = 0; i5 < length3; i5++) {
                                    iArr[length + i5] = 0;
                                }
                                System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
                                return;
                            }
                            wo6.j("Divide by 0");
                            return;
                        }
                        wo6.j("GenericGFPolys do not have same GenericGF field");
                        return;
                    }
                    qf8.d();
                    return;
                }
                qf8.d();
                return;
            }
            wo6.j("No data bytes provided");
            return;
        }
        wo6.j("No error correction bytes");
    }

    @Override
    public final void Y0(CharSequence charSequence) {
        ((uw9) this.b).N0(charSequence);
    }

    @Override
    public final void a(px9 px9Var) {
        ((uw9) this.b).a(px9Var);
    }

    public final void b(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(yz6.o(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    public final com.google.android.datatransport.cct.CctBackendFactory b0(java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct4.b0(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    @Override
    public final void c() {
        ((ns9) this.b).c();
    }

    @Override
    public final h26 d(aj4 aj4Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) aj4Var.b;
        if (arrayList2 != null) {
            i = arrayList2.size();
        } else {
            i = 0;
        }
        if (i > 0) {
            ArrayList arrayList3 = new ArrayList(arrayList.size() + i);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            arrayList = arrayList3;
        }
        return new fz6(aj4Var, (ArrayList) this.b, arrayList);
    }

    public final synchronized Map d0() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    @Override
    public final java.lang.Object e(defpackage.jv4 r10, defpackage.x13 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct4.e(jv4, x13):java.lang.Object");
    }

    @Override
    public final void f(String str) {
        ((kyc) this.b).a(str);
    }

    public final boolean f0(ec7 ec7Var, String str) {
        int i = ec7Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, ec7Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, ec7Var.c) == 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final boolean g() {
        return ((uw9) this.b).b1();
    }

    public final void g0(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        wh8 wh8Var = ((hh8) this.c).a;
        if (equals) {
            wh8Var.Z1(true, str2, (x28) this.b, this, wh8Var.F1);
        } else {
            wh8Var.Y1(true, false);
        }
    }

    @Override
    public final Object mo24get() {
        return new yta((yua) ((le9) this.b).mo24get(), (yua) ((le9) this.c).mo24get());
    }

    @Override
    public final StackTraceElement[] h(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        x9b[] x9bVarArr = (x9b[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            x9b x9bVar = x9bVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = x9bVar.h(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((bs5) this.c).h(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    @Override
    public final boolean j() {
        return false;
    }

    public final void j0(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        en8 en8Var = (en8) this.c;
        lwb lwbVar = en8Var.e;
        lwb.E1 = f;
        kwb kwbVar = lwbVar.D0;
        if (kwbVar != null) {
            kwbVar.setSpeed(f);
        }
        jn8 jn8Var = en8Var.x;
        int i = jn8.I3;
        jn8Var.a1(z);
        if (z2 && actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
        }
    }

    @Override
    public final boolean k(float f) {
        return false;
    }

    public final void l0(int i) {
        try {
            qye qyeVar = (qye) this.b;
            Parcel R = qyeVar.R();
            R.writeInt(i);
            qyeVar.V(R, 16);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    @Override
    public final EGLContext n(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext == null) {
            EGLContext n = ((bm2) this.b).n(eGLDisplay, i, iArr);
            this.c = n;
            return n;
        }
        return eGLContext;
    }

    @Override
    public final void onError(m2d m2dVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.d0;
        if (i > 0) {
            secretMediaViewer.d0 = i - 1;
            cn.h3(new hw9(this, (File) this.b, (byte) 29), 100L);
            return;
        }
        tk4.g(exc, true);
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
        cga cgaVar = secretMediaViewer.k1;
        if (secretMediaViewer.H != null && secretMediaViewer.j0 != null) {
            cn.r(cgaVar);
            cn.g3(cgaVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    tk4.g(e2, true);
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
        iz izVar = ((SecretMediaViewer) this.c).x;
        if (izVar != null) {
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = (i * f) / i2;
            }
            izVar.a(f2, 0);
        }
    }

    public final nz q(q14 q14Var, Looper looper, mz mzVar, lz lzVar) {
        switch (this.a) {
            case 6:
                return new sy5((Context) this.b, q14Var, mzVar, (oc3) this.c, lzVar.b);
            default:
                if (q14.d(q14Var.a)) {
                    return new uqa((wqa) this.c, q14Var.d);
                }
                of3 of3Var = (of3) this.b;
                s67 s67Var = q14Var.a;
                Context context = of3Var.a;
                String a = kqf.a(context, s67Var);
                if (a != null && zt7.k(a)) {
                    n67 n67Var = s67Var.b;
                    n67Var.getClass();
                    if (n67Var.h != -9223372036854775807L) {
                        ct4 ct4Var = of3Var.e;
                        if (ct4Var == null) {
                            ct4Var = new ct4(context, of3Var.c, (byte) 6);
                            of3Var.e = ct4Var;
                        }
                        return ct4Var.q(q14Var, looper, mzVar, lzVar);
                    }
                }
                md4 md4Var = of3Var.f;
                if (md4Var == null) {
                    md4Var = new md4(context, of3Var.b, of3Var.d);
                    of3Var.f = md4Var;
                }
                Context context2 = md4Var.a;
                q14Var.getClass();
                yg3 yg3Var = new yg3();
                synchronized (yg3Var) {
                }
                yg3Var.b();
                di3 di3Var = new di3(context2, yg3Var);
                di3Var.d = true;
                j73 j73Var = md4Var.b;
                int i = lzVar.a;
                aj3 aj3Var = md4Var.c;
                LogSessionId logSessionId = md4Var.d;
                yh3 yh3Var = (yh3) md4Var.e.get();
                ?? obj = new Object();
                obj.c = context2;
                obj.d = q14Var;
                bb7 bb7Var = new bb7(j73Var, (byte) 15);
                obj.e = bb7Var;
                obj.g = di3Var;
                fj3 fj3Var = aj3Var.a;
                kj3 kj3Var = new kj3(context2);
                kj3Var.m(fj3Var);
                kd4 kd4Var = new kd4(context2, new od4(q14Var, bb7Var, i, mzVar, logSessionId));
                alf.q(!kd4Var.A);
                kd4Var.d = new bi3(di3Var, (byte) 2);
                kd4Var.d(kj3Var);
                kd4Var.c(yh3Var);
                alf.q(!kd4Var.A);
                looper.getClass();
                kd4Var.i = looper;
                alf.q(!kd4Var.A);
                kd4Var.v = Integer.MAX_VALUE;
                alf.q(!kd4Var.A);
                kd4Var.w = Integer.MAX_VALUE;
                alf.q(!kd4Var.A);
                kd4Var.x = Integer.MAX_VALUE;
                alf.q(!kd4Var.A);
                kd4Var.z = false;
                kd4Var.b();
                ae4 a2 = kd4Var.a();
                obj.f = a2;
                a2.m.a(new nd4(obj, mzVar, (byte) 0));
                obj.a = (byte) 0;
                obj.b = -9223372036854775807L;
                return obj;
        }
    }

    public final void r(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.r(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            w5c.o();
        }
    }

    @Override
    public final EGLSurface s(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        return ((bm2) this.b).s(eGLDisplay, obj, i, z);
    }

    @Override
    public final void t(int i, int i2) {
        ((uw9) this.b).k1(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((ng6) this.b).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            case 16:
                StringBuilder sb2 = new StringBuilder(100);
                sb2.append(this.c.getClass().getSimpleName());
                sb2.append('{');
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb2.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb2.append(", ");
                    }
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final boolean v0(px9 px9Var) {
        return false;
    }

    @Override
    public final void v1(Editable editable) {
        ((vw9) this.c).i();
        ((uw9) this.b).z1();
    }

    public final void w(ey4 ey4Var, boolean z) {
        hz4 hz4Var = (hz4) this.b;
        Context context = hz4Var.w.b;
        ey4 ey4Var2 = hz4Var.y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.w(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            w5c.o();
        }
    }

    @Override
    public final void x(px9 px9Var, int i, int i2) {
        m6c E0;
        uw9 uw9Var = (uw9) this.b;
        if (!((vw9) this.c).d && i != i2 && (E0 = uw9Var.E0()) != null) {
            if (!E0.w() || E0.W != uw9Var.W0()) {
                px9Var.post(new h21(this, px9Var, i2, E0, uw9Var, i, (byte) 3));
            }
        }
    }

    public final void z(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.z(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            w5c.o();
        }
    }

    @Override
    public final void onRenderedFirstFrame(pl plVar) {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void k0() {
    }

    @Override
    public final void o() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void w0() {
    }

    @Override
    public final void A0(long j) {
    }

    @Override
    public final void B0(TLRPC.User user) {
    }

    @Override
    public final void J(float f) {
    }

    @Override
    public final void O(boolean z) {
    }

    @Override
    public final void S(float f) {
    }

    @Override
    public final void Z(long j) {
    }

    @Override
    public final void a0(boolean z) {
    }

    @Override
    public final void e0(float f) {
    }

    @Override
    public final void i(boolean z) {
    }

    @Override
    public final void i0(float f) {
    }

    @Override
    public final void m(int i) {
    }

    @Override
    public final void onSeekFinished(pl plVar) {
    }

    @Override
    public final void onSeekStarted(pl plVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void p(float f) {
    }

    @Override
    public final void q0(float f) {
    }

    @Override
    public final void t0(float f) {
    }

    @Override
    public final void v(float f) {
    }

    @Override
    public final void y0(Object obj) {
    }

    public ct4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ct4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ct4(Object obj) {
        this.a = (byte) 16;
        this.c = obj;
        this.b = new ArrayList();
    }

    public ct4(qye qyeVar) {
        this.a = (byte) 4;
        zkf.h(qyeVar);
        this.b = qyeVar;
    }

    @Override
    public final void P(float f, int i) {
    }

    @Override
    public final void c0(float f, int i) {
    }

    @Override
    public final void p0(float f, int i) {
    }

    @Override
    public final void x0(int i, long j) {
    }

    @Override
    public final void y(long j, boolean z) {
    }

    public ct4(hz4 hz4Var) {
        this.a = (byte) 3;
        this.b = hz4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public ct4(x9b[] x9bVarArr) {
        this.a = (byte) 13;
        this.b = x9bVarArr;
        this.c = new Object();
    }

    public ct4(j45 j45Var) {
        this.a = (byte) 23;
        this.b = j45Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new k45(j45Var, new int[]{1}));
    }

    public ct4(ng6 ng6Var, w4d w4dVar) {
        this.a = (byte) 8;
        this.b = ng6Var;
        this.c = (bo6) new r39(w4dVar, bo6.d).x(bo6.class);
    }

    public ct4(ju8 ju8Var) {
        this.a = (byte) 20;
        this.c = ju8Var;
        this.b = new aq8(this, (byte) 13);
    }

    public ct4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ct4(Context context) {
        this.a = (byte) 12;
        this.c = null;
        this.b = context;
    }

    public ct4(zq9 zq9Var, int[] iArr) {
        this.a = (byte) 15;
        this.b = b16.q(zq9Var);
        this.c = iArr;
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
