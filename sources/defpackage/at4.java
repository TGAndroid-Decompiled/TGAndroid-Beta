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
public final class at4 implements gv4, s42, e26, y8b, l95, sbc, cg9, bk6, ow9, y0d, md9 {
    public final byte a;
    public Object b;
    public Object c;

    public at4(byte b) {
        this.a = b;
        switch (b) {
            case 11:
                return;
            case 14:
                this.b = new zl2((byte) 22);
                return;
            default:
                this.b = new HashMap();
                return;
        }
    }

    public final void A(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.A(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qac.n();
        }
    }

    @Override
    public final s95 B(int i, int i2, int i3) {
        return ((zl2) this.b).B(i, i2, i3);
    }

    @Override
    public final void C(dg9 dg9Var) {
        cn.F2(dg9Var);
        ((Runnable) this.c).run();
    }

    @Override
    public final EGLSurface D(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return i1e.i(eGLContext, eGLDisplay);
    }

    public final void E(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.E(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qac.n();
        }
    }

    @Override
    public final void E1(pw9 pw9Var) {
        ((uv9) this.b).p();
    }

    public final void F(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.F(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qac.n();
        }
    }

    @Override
    public final void H(boolean z, float f) {
        uo8 uo8Var = (uo8) this.b;
        jt8 jt8Var = (jt8) this.c;
        a1d a1dVar = jt8Var.d;
        if (a1dVar != null) {
            long U = a1dVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            jt8Var.e = j;
            jt8Var.d.p0(j, !z);
            if (!z) {
                cn.r(uo8Var);
                cn.h3(uo8Var, 120L);
            }
        }
    }

    @Override
    public final void I() {
        ((nr9) this.b).e((or9) this.c);
    }

    @Override
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        y42 y42Var = (y42) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = y42Var.s1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                l17 l17Var = (l17) selectedPhotos.values().iterator().next();
                String str = l17Var.h;
                if (str == null) {
                    str = l17Var.I;
                }
                wb6 wb6Var = (wb6) this.c;
                wb6Var.U(wb6Var.X(str, true));
                y42Var.dismiss();
            }
        } catch (Throwable th) {
            rk4.g(th, true);
        }
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean L(pw9 pw9Var) {
        return false;
    }

    public final void M(cy4 cy4Var, boolean z) {
        fz4 fz4Var = (fz4) this.b;
        Context context = fz4Var.w.b;
        cy4 cy4Var2 = fz4Var.y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.M(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qac.n();
        }
    }

    @Override
    public final boolean M0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void N(EGLDisplay eGLDisplay) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            i1e.k(eGLContext, eGLDisplay);
        }
    }

    @Override
    public final boolean N1(boolean z) {
        return false;
    }

    public final void Q(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.Q(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qac.n();
        }
    }

    public final void R(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.R(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qac.n();
        }
    }

    public final void T(cy4 cy4Var, Bundle bundle, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.T(cy4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qac.n();
        }
    }

    public final void U(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.U(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qac.n();
        }
    }

    public final void V(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.V(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qac.n();
        }
    }

    public final void W(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.W(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qac.n();
        }
    }

    public final void X(String str, PrintWriter printWriter) {
        boolean z;
        yn6 yn6Var = (yn6) this.c;
        if (yn6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                w6b w6bVar = yn6Var.b;
                if (i < w6bVar.c) {
                    xn6 xn6Var = (xn6) w6bVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(yn6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(xn6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(xn6Var.l);
                    jvd jvdVar = xn6Var.l;
                    String concat2 = concat.concat("  ");
                    jvdVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(jvdVar.a);
                    if (jvdVar.b || jvdVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(jvdVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(jvdVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (jvdVar.c || jvdVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(jvdVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(jvdVar.d);
                    }
                    if (jvdVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(jvdVar.g);
                        printWriter.print(" waiting=");
                        jvdVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (jvdVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(jvdVar.h);
                        printWriter.print(" waiting=");
                        jvdVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (xn6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(xn6Var.n);
                        l61 l61Var = xn6Var.n;
                        String concat3 = concat.concat("  ");
                        l61Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(l61Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    jvd jvdVar2 = xn6Var.l;
                    Object obj2 = xn6Var.e;
                    if (obj2 != bx7.k) {
                        obj = obj2;
                    }
                    jvdVar2.getClass();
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
                    if (xn6Var.c > 0) {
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

    @Override
    public final void X0(CharSequence charSequence) {
        ((uv9) this.b).M0(charSequence);
    }

    public final void Y(int[] iArr, int i) {
        h45 h45Var = (h45) this.b;
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                ArrayList arrayList = (ArrayList) this.c;
                if (i >= arrayList.size()) {
                    i45 i45Var = (i45) y50.g(1, arrayList);
                    for (int size = arrayList.size(); size <= i; size++) {
                        i45Var = i45Var.g(new i45(h45Var, new int[]{1, h45Var.a[(size - 1) + (h45Var.g ? 1 : 0)]}));
                        arrayList.add(i45Var);
                    }
                }
                i45 i45Var2 = (i45) arrayList.get(i);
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
                            iArr4[i4] = h45Var.c(iArr2[i4], 1);
                        }
                        i45 i45Var3 = new i45(h45Var, iArr4);
                        if (h45Var.equals(i45Var2.a)) {
                            if (!i45Var2.e()) {
                                i45 i45Var4 = h45Var.c;
                                int b = h45Var.b(i45Var2.c(i45Var2.d()));
                                while (i45Var3.d() >= i45Var2.d() && !i45Var3.e()) {
                                    int d = i45Var3.d() - i45Var2.d();
                                    int c = h45Var.c(i45Var3.c(i45Var3.d()), b);
                                    i45 h = i45Var2.h(d, c);
                                    i45Var4 = i45Var4.a(h45Var.a(d, c));
                                    i45Var3 = i45Var3.a(h);
                                }
                                int[] iArr5 = new i45[]{i45Var4, i45Var3}[1].b;
                                int length3 = i - iArr5.length;
                                for (int i5 = 0; i5 < length3; i5++) {
                                    iArr[length + i5] = 0;
                                }
                                System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
                                return;
                            }
                            to6.k("Divide by 0");
                            return;
                        }
                        to6.k("GenericGFPolys do not have same GenericGF field");
                        return;
                    }
                    qe8.d();
                    return;
                }
                qe8.d();
                return;
            }
            to6.k("No data bytes provided");
            return;
        }
        to6.k("No error correction bytes");
    }

    @Override
    public final void a(pw9 pw9Var) {
        ((uv9) this.b).a(pw9Var);
    }

    public final void b(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(jz6.p(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    public final com.google.android.datatransport.cct.CctBackendFactory b0(java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at4.b0(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    @Override
    public final void c() {
        ((nr9) this.b).c();
    }

    @Override
    public final d26 d(yi4 yi4Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) yi4Var.b;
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
        return new qy6(yi4Var, (ArrayList) this.b, arrayList);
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
    public final java.lang.Object e(defpackage.hv4 r10, defpackage.v13 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at4.e(hv4, v13):java.lang.Object");
    }

    public final boolean e0(pb7 pb7Var, String str) {
        int i = pb7Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, pb7Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, pb7Var.c) == 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void f(String str) {
        ((cxc) this.b).a(str);
    }

    @Override
    public final boolean g() {
        return ((uv9) this.b).a1();
    }

    @Override
    public final Object mo24get() {
        return new ysa((yta) ((md9) this.b).mo24get(), (yta) ((md9) this.c).mo24get());
    }

    @Override
    public final StackTraceElement[] h(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        y8b[] y8bVarArr = (y8b[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            y8b y8bVar = y8bVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = y8bVar.h(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((xr5) this.c).h(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    public final void h0(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        wg8 wg8Var = ((hg8) this.c).a;
        if (equals) {
            wg8Var.Z1(true, str2, (p18) this.b, this, wg8Var.F1);
        } else {
            wg8Var.Y1(true, false);
        }
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(float f) {
        return false;
    }

    public final void k0(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        em8 em8Var = (em8) this.c;
        nvb nvbVar = em8Var.e;
        nvb.E1 = f;
        mvb mvbVar = nvbVar.D0;
        if (mvbVar != null) {
            mvbVar.setSpeed(f);
        }
        jm8 jm8Var = em8Var.x;
        int i = jm8.I3;
        jm8Var.a1(z);
        if (z2 && actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
        }
    }

    public final void l0(int i) {
        try {
            hxe hxeVar = (hxe) this.b;
            Parcel R = hxeVar.R();
            R.writeInt(i);
            hxeVar.V(R, 16);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    @Override
    public final EGLContext n(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext == null) {
            EGLContext n = ((zl2) this.b).n(eGLDisplay, i, iArr);
            this.c = n;
            return n;
        }
        return eGLContext;
    }

    @Override
    public final void onError(a1d a1dVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.d0;
        if (i > 0) {
            secretMediaViewer.d0 = i - 1;
            cn.h3(new qy9(this, (File) this.b, (byte) 25), 100L);
            return;
        }
        rk4.g(exc, true);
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
        cfa cfaVar = secretMediaViewer.k1;
        if (secretMediaViewer.H != null && secretMediaViewer.j0 != null) {
            cn.r(cfaVar);
            cn.g3(cfaVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    rk4.g(e2, true);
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

    public final nz q(o14 o14Var, Looper looper, mz mzVar, lz lzVar) {
        switch (this.a) {
            case 6:
                return new oy5((Context) this.b, o14Var, mzVar, (mc3) this.c, lzVar.b);
            default:
                if (o14.d(o14Var.a)) {
                    return new upa((wpa) this.c, o14Var.d);
                }
                mf3 mf3Var = (mf3) this.b;
                d67 d67Var = o14Var.a;
                Context context = mf3Var.a;
                String a = cpf.a(context, d67Var);
                if (a != null && lt7.k(a)) {
                    y57 y57Var = d67Var.b;
                    y57Var.getClass();
                    if (y57Var.h != -9223372036854775807L) {
                        at4 at4Var = mf3Var.e;
                        if (at4Var == null) {
                            at4Var = new at4(context, mf3Var.c, (byte) 6);
                            mf3Var.e = at4Var;
                        }
                        return at4Var.q(o14Var, looper, mzVar, lzVar);
                    }
                }
                kd4 kd4Var = mf3Var.f;
                if (kd4Var == null) {
                    kd4Var = new kd4(context, mf3Var.b, mf3Var.d);
                    mf3Var.f = kd4Var;
                }
                Context context2 = kd4Var.a;
                o14Var.getClass();
                wg3 wg3Var = new wg3();
                synchronized (wg3Var) {
                }
                wg3Var.b();
                bi3 bi3Var = new bi3(context2, wg3Var);
                bi3Var.d = true;
                h73 h73Var = kd4Var.b;
                int i = lzVar.a;
                yi3 yi3Var = kd4Var.c;
                LogSessionId logSessionId = kd4Var.d;
                wh3 wh3Var = (wh3) kd4Var.e.get();
                ?? obj = new Object();
                obj.c = context2;
                obj.d = o14Var;
                ma7 ma7Var = new ma7(h73Var, (byte) 15);
                obj.e = ma7Var;
                obj.g = bi3Var;
                dj3 dj3Var = yi3Var.a;
                ij3 ij3Var = new ij3(context2);
                ij3Var.m(dj3Var);
                id4 id4Var = new id4(context2, new md4(o14Var, ma7Var, i, mzVar, logSessionId));
                tjf.q(!id4Var.A);
                id4Var.d = new zh3(bi3Var, (byte) 2);
                id4Var.d(ij3Var);
                id4Var.c(wh3Var);
                tjf.q(!id4Var.A);
                looper.getClass();
                id4Var.i = looper;
                tjf.q(!id4Var.A);
                id4Var.v = Integer.MAX_VALUE;
                tjf.q(!id4Var.A);
                id4Var.w = Integer.MAX_VALUE;
                tjf.q(!id4Var.A);
                id4Var.x = Integer.MAX_VALUE;
                tjf.q(!id4Var.A);
                id4Var.z = false;
                id4Var.b();
                yd4 a2 = id4Var.a();
                obj.f = a2;
                a2.m.a(new ld4(obj, mzVar, (byte) 0));
                obj.a = (byte) 0;
                obj.b = -9223372036854775807L;
                return obj;
        }
    }

    public final void r(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.r(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qac.n();
        }
    }

    @Override
    public final EGLSurface s(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        return ((zl2) this.b).s(eGLDisplay, obj, i, z);
    }

    @Override
    public final void t(int i, int i2) {
        ((uv9) this.b).j1(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((kg6) this.b).getClass();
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
    public final boolean u0(pw9 pw9Var) {
        return false;
    }

    @Override
    public final void u1(Editable editable) {
        ((vv9) this.c).i();
        ((uv9) this.b).y1();
    }

    public final void w(cy4 cy4Var, boolean z) {
        fz4 fz4Var = (fz4) this.b;
        Context context = fz4Var.w.b;
        cy4 cy4Var2 = fz4Var.y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.w(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qac.n();
        }
    }

    @Override
    public final void x(pw9 pw9Var, int i, int i2) {
        f5c D0;
        uv9 uv9Var = (uv9) this.b;
        if (!((vv9) this.c).d && i != i2 && (D0 = uv9Var.D0()) != null) {
            if (!D0.w() || D0.W != uv9Var.V0()) {
                pw9Var.post(new f21(this, pw9Var, i2, D0, uv9Var, i, (byte) 3));
            }
        }
    }

    public final void z(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.z(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            qac.n();
        }
    }

    @Override
    public final void onRenderedFirstFrame(pl plVar) {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void g0() {
    }

    @Override
    public final void j0() {
    }

    @Override
    public final void o() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void v0() {
    }

    @Override
    public final void A0(TLRPC.User user) {
    }

    @Override
    public final void D0(long j) {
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
    public final void f0(float f) {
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
    public final void v(float f) {
    }

    @Override
    public final void w0(float f) {
    }

    @Override
    public final void x0(Object obj) {
    }

    public at4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public at4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public at4(Object obj) {
        this.a = (byte) 16;
        this.c = obj;
        this.b = new ArrayList();
    }

    public at4(hxe hxeVar) {
        this.a = (byte) 4;
        rjf.h(hxeVar);
        this.b = hxeVar;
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
    public final void y(long j, boolean z) {
    }

    @Override
    public final void z0(int i, long j) {
    }

    public at4(fz4 fz4Var) {
        this.a = (byte) 3;
        this.b = fz4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public at4(y8b[] y8bVarArr) {
        this.a = (byte) 13;
        this.b = y8bVarArr;
        this.c = new Object();
    }

    public at4(h45 h45Var) {
        this.a = (byte) 23;
        this.b = h45Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new i45(h45Var, new int[]{1}));
    }

    public at4(kg6 kg6Var, l3d l3dVar) {
        this.a = (byte) 8;
        this.b = kg6Var;
        this.c = (yn6) new r29(l3dVar, yn6.d).x(yn6.class);
    }

    public at4(jt8 jt8Var) {
        this.a = (byte) 20;
        this.c = jt8Var;
        this.b = new uo8(this, (byte) 15);
    }

    public at4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public at4(Context context) {
        this.a = (byte) 12;
        this.c = null;
        this.b = context;
    }

    public at4(zp9 zp9Var, int[] iArr) {
        this.a = (byte) 15;
        this.b = x06.q(zp9Var);
        this.c = iArr;
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
