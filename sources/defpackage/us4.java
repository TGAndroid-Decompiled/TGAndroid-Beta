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
public final class us4 implements cv4, n42, a26, q9b, h95, hwd, yg9, xj6, hx9, ple, ie9 {
    public final byte a;
    public Object b;
    public Object c;

    public us4(byte b) {
        this.a = b;
        switch (b) {
            case 11:
                return;
            case 14:
                this.b = new sl2((byte) 22);
                return;
            default:
                this.b = new HashMap();
                return;
        }
    }

    @Override
    public final void A() {
        ((hs9) this.b).g((is9) this.c);
    }

    public final void B(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.B(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            zwd.f();
        }
    }

    public final void D(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.D(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            zwd.f();
        }
    }

    public final void E(yx4 yx4Var, boolean z) {
        bz4 bz4Var = (bz4) this.b;
        Context context = bz4Var.w.b;
        yx4 yx4Var2 = bz4Var.y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.E(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            zwd.f();
        }
    }

    @Override
    public final EGLSurface F(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return ylf.i(eGLContext, eGLDisplay);
    }

    @Override
    public final void F0(zg9 zg9Var) {
        an.F2(zg9Var);
        ((Runnable) this.c).run();
    }

    @Override
    public final void G(ix9 ix9Var, int i, int i2) {
        qpd F0;
        nw9 nw9Var = (nw9) this.b;
        if (!((ow9) this.c).d && i != i2 && (F0 = nw9Var.F0()) != null) {
            if (!F0.w() || F0.W != nw9Var.Y0()) {
                ix9Var.post(new b21(this, ix9Var, i2, F0, nw9Var, i, (byte) 3));
            }
        }
    }

    @Override
    public final void H(EGLDisplay eGLDisplay) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            ylf.k(eGLContext, eGLDisplay);
        }
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void I1(ix9 ix9Var) {
        ((nw9) this.b).s();
    }

    public final void J(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.J(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            zwd.f();
        }
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        t42 t42Var = (t42) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = t42Var.s1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                t17 t17Var = (t17) selectedPhotos.values().iterator().next();
                String str = t17Var.h;
                if (str == null) {
                    str = t17Var.I;
                }
                rb6 rb6Var = (rb6) this.c;
                rb6Var.U(rb6Var.X(str, true));
                t42Var.dismiss();
            }
        } catch (Throwable th) {
            mk4.g(th, true);
        }
    }

    public final void K(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.K(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            zwd.f();
        }
    }

    @Override
    public final boolean K0() {
        System.currentTimeMillis();
        return true;
    }

    public final void L(yx4 yx4Var, Bundle bundle, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.L(yx4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            zwd.f();
        }
    }

    @Override
    public final boolean M(ix9 ix9Var) {
        return false;
    }

    public final void O(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.O(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            zwd.f();
        }
    }

    public final void P(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.P(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            zwd.f();
        }
    }

    public final void Q(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.Q(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            zwd.f();
        }
    }

    @Override
    public final boolean Q1(boolean z) {
        return false;
    }

    public final void R(String str, PrintWriter printWriter) {
        boolean z;
        un6 un6Var = (un6) this.c;
        if (un6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                o7b o7bVar = un6Var.b;
                if (i < o7bVar.c) {
                    tn6 tn6Var = (tn6) o7bVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(un6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(tn6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(tn6Var.l);
                    zff zffVar = tn6Var.l;
                    String concat2 = concat.concat("  ");
                    zffVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(zffVar.a);
                    if (zffVar.b || zffVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(zffVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(zffVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (zffVar.c || zffVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(zffVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(zffVar.d);
                    }
                    if (zffVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(zffVar.g);
                        printWriter.print(" waiting=");
                        zffVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (zffVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(zffVar.h);
                        printWriter.print(" waiting=");
                        zffVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (tn6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(tn6Var.n);
                        h61 h61Var = tn6Var.n;
                        String concat3 = concat.concat("  ");
                        h61Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(h61Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    zff zffVar2 = tn6Var.l;
                    Object obj2 = tn6Var.e;
                    if (obj2 != lx7.k) {
                        obj = obj2;
                    }
                    zffVar2.getClass();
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
                    if (tn6Var.c > 0) {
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

    public final void T(int[] iArr, int i) {
        int i2;
        e45 e45Var = (e45) this.b;
        if (i > 0) {
            int length = iArr.length - i;
            if (length > 0) {
                int length2 = iArr.length;
                short s = e45Var.e;
                short s2 = e45Var.e;
                if (length2 < s) {
                    for (int i3 = 0; i3 < length; i3++) {
                        int i4 = iArr[i3];
                        if (i4 < 0 || i4 >= s2) {
                            bt7.i(iArr[i3], "Invalid data value: ");
                            return;
                        }
                    }
                    ArrayList arrayList = (ArrayList) this.c;
                    if (i >= arrayList.size()) {
                        f45 f45Var = (f45) w50.g(1, arrayList);
                        int i5 = (e45Var.g ? 1 : 0) % (s2 - 1);
                        for (int size = arrayList.size(); size <= i; size++) {
                            int i6 = (size - 1) + i5;
                            int[] iArr2 = e45Var.a;
                            if (i6 >= 0 && i6 < iArr2.length) {
                                i2 = iArr2[i6];
                            } else {
                                int i7 = s2 - 1;
                                int i8 = i6 % i7;
                                if (i8 < 0) {
                                    i8 += i7;
                                }
                                i2 = iArr2[i8];
                            }
                            f45Var = f45Var.f(new f45(e45Var, new int[]{1, i2}));
                            arrayList.add(f45Var);
                        }
                    }
                    f45 f45Var2 = (f45) arrayList.get(i);
                    int[] iArr3 = new int[length];
                    System.arraycopy(iArr, 0, iArr3, 0, length);
                    if (length != 0) {
                        if (length > 1 && iArr3[0] == 0) {
                            int i9 = 1;
                            while (i9 < length && iArr3[i9] == 0) {
                                i9++;
                            }
                            if (i9 == length) {
                                iArr3 = new int[]{0};
                            } else {
                                int i10 = length - i9;
                                int[] iArr4 = new int[i10];
                                System.arraycopy(iArr3, i9, iArr4, 0, i10);
                                iArr3 = iArr4;
                            }
                        }
                        if (i >= 0) {
                            int d = e45Var.d(1);
                            int length3 = iArr3.length;
                            int[] iArr5 = new int[length3 + i];
                            for (int i11 = 0; i11 < length3; i11++) {
                                iArr5[i11] = e45Var.f(iArr3[i11], d);
                            }
                            f45 f45Var3 = new f45(e45Var, iArr5);
                            if (e45Var.equals(f45Var2.a)) {
                                if (!f45Var2.d()) {
                                    f45 f45Var4 = e45Var.c;
                                    int c = e45Var.c(f45Var2.b(f45Var2.c()));
                                    while (f45Var3.c() >= f45Var2.c() && !f45Var3.d()) {
                                        int c2 = f45Var3.c() - f45Var2.c();
                                        int e = e45Var.e(f45Var3.b(f45Var3.c()), c);
                                        f45 g = f45Var2.g(c2, e);
                                        f45Var4 = f45Var4.a(e45Var.a(c2, e));
                                        f45Var3 = f45Var3.a(g);
                                    }
                                    int[] iArr6 = new f45[]{f45Var4, f45Var3}[1].b;
                                    int length4 = i - iArr6.length;
                                    for (int i12 = 0; i12 < length4; i12++) {
                                        iArr[length + i12] = 0;
                                    }
                                    System.arraycopy(iArr6, 0, iArr, length + length4, iArr6.length);
                                    return;
                                }
                                po6.j("Divide by 0");
                                return;
                            }
                            po6.j("GenericGFPolys do not have same GenericGF field");
                            return;
                        }
                        lf8.d();
                        return;
                    }
                    lf8.d();
                    return;
                }
                po6.j("Block length exceeds field size");
                return;
            }
            po6.j("No data bytes provided");
            return;
        }
        po6.j("No error correction bytes");
    }

    public final com.google.android.datatransport.cct.CctBackendFactory U(java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us4.U(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    public final synchronized Map V() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    public final boolean W(wb7 wb7Var, String str) {
        int i = wb7Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, wb7Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, wb7Var.c) == 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void X(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        rh8 rh8Var = ((ch8) this.c).a;
        if (equals) {
            rh8Var.Z1(true, str2, (s28) this.b, this, rh8Var.F1);
        } else {
            rh8Var.Y1(true, false);
        }
    }

    @Override
    public final void Y(boolean z, float f) {
        vp8 vp8Var = (vp8) this.b;
        fu8 fu8Var = (fu8) this.c;
        rle rleVar = fu8Var.d;
        if (rleVar != null) {
            long U = rleVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            fu8Var.e = j;
            fu8Var.d.p0(j, !z);
            if (!z) {
                an.r(vp8Var);
                an.i3(vp8Var, 120L);
            }
        }
    }

    public final void Z(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        an8 an8Var = (an8) this.c;
        ewb ewbVar = an8Var.e;
        ewb.E1 = f;
        dwb dwbVar = ewbVar.D0;
        if (dwbVar != null) {
            dwbVar.setSpeed(f);
        }
        fn8 fn8Var = an8Var.x;
        int i = fn8.I3;
        fn8Var.a1(z);
        if (z2 && actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
        }
    }

    @Override
    public final void a() {
        ((hs9) this.b).a();
    }

    public final void a0(int i) {
        try {
            whg whgVar = (whg) this.b;
            Parcel R = whgVar.R();
            R.writeInt(i);
            whgVar.V(R, 16);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    @Override
    public final void a1(CharSequence charSequence) {
        ((nw9) this.b).N0(charSequence);
    }

    @Override
    public final EGLContext b(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext == null) {
            EGLContext b = ((sl2) this.b).b(eGLDisplay, i, iArr);
            this.c = b;
            return b;
        }
        return eGLContext;
    }

    @Override
    public final void c(String str) {
        ((qhe) this.b).a(str);
    }

    public final void d(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(qz6.p(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    @Override
    public final void e(ix9 ix9Var) {
        ((nw9) this.b).e(ix9Var);
    }

    @Override
    public final java.lang.Object f(defpackage.dv4 r10, defpackage.p13 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us4.f(dv4, p13):java.lang.Object");
    }

    @Override
    public final Object mo11get() {
        return new rta((qua) ((ie9) this.b).mo11get(), (qua) ((ie9) this.c).mo11get());
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final boolean i(float f) {
        return false;
    }

    @Override
    public final EGLSurface j(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        return ((sl2) this.b).j(eGLDisplay, obj, i, z);
    }

    public final lz l(l14 l14Var, Looper looper, kz kzVar, jz jzVar) {
        switch (this.a) {
            case 6:
                return new jy5((Context) this.b, l14Var, kzVar, (gc3) this.c, jzVar.b);
            default:
                if (l14.d(l14Var.a)) {
                    return new mqa((oqa) this.c, l14Var.d);
                }
                gf3 gf3Var = (gf3) this.b;
                l67 l67Var = l14Var.a;
                Context context = gf3Var.a;
                String a = x9h.a(context, l67Var);
                if (a != null && vt7.k(a)) {
                    g67 g67Var = l67Var.b;
                    g67Var.getClass();
                    if (g67Var.h != -9223372036854775807L) {
                        us4 us4Var = gf3Var.e;
                        if (us4Var == null) {
                            us4Var = new us4(context, gf3Var.c, (byte) 6);
                            gf3Var.e = us4Var;
                        }
                        return us4Var.l(l14Var, looper, kzVar, jzVar);
                    }
                }
                fd4 fd4Var = gf3Var.f;
                if (fd4Var == null) {
                    fd4Var = new fd4(context, gf3Var.b, gf3Var.d);
                    gf3Var.f = fd4Var;
                }
                Context context2 = fd4Var.a;
                l14Var.getClass();
                qg3 qg3Var = new qg3();
                synchronized (qg3Var) {
                }
                qg3Var.b();
                vh3 vh3Var = new vh3(context2, qg3Var);
                vh3Var.d = true;
                om0 om0Var = fd4Var.b;
                int i = jzVar.a;
                ri3 ri3Var = fd4Var.c;
                LogSessionId logSessionId = fd4Var.d;
                qh3 qh3Var = (qh3) fd4Var.e.get();
                ?? obj = new Object();
                obj.c = context2;
                obj.d = l14Var;
                ta7 ta7Var = new ta7(om0Var, (byte) 15);
                obj.e = ta7Var;
                obj.g = vh3Var;
                wi3 wi3Var = ri3Var.a;
                bj3 bj3Var = new bj3(context2);
                bj3Var.m(wi3Var);
                dd4 dd4Var = new dd4(context2, new hd4(l14Var, ta7Var, i, kzVar, logSessionId));
                i4h.q(!dd4Var.A);
                dd4Var.d = new th3(vh3Var, (byte) 2);
                dd4Var.d(bj3Var);
                dd4Var.c(qh3Var);
                i4h.q(!dd4Var.A);
                looper.getClass();
                dd4Var.i = looper;
                i4h.q(!dd4Var.A);
                dd4Var.v = Integer.MAX_VALUE;
                i4h.q(!dd4Var.A);
                dd4Var.w = Integer.MAX_VALUE;
                i4h.q(!dd4Var.A);
                dd4Var.x = Integer.MAX_VALUE;
                i4h.q(!dd4Var.A);
                dd4Var.z = false;
                dd4Var.b();
                td4 a2 = dd4Var.a();
                obj.f = a2;
                a2.m.a(new gd4(obj, kzVar, (byte) 0));
                obj.a = (byte) 0;
                obj.b = -9223372036854775807L;
                return obj;
        }
    }

    @Override
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        q9b[] q9bVarArr = (q9b[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            q9b q9bVar = q9bVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = q9bVar.o(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((sr5) this.c).o(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    @Override
    public final void onError(rle rleVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.d0;
        if (i > 0) {
            secretMediaViewer.d0 = i - 1;
            an.i3(new wy9(this, (File) this.b, (byte) 27), 100L);
            return;
        }
        mk4.g(exc, true);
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
        ufa ufaVar = secretMediaViewer.k1;
        if (secretMediaViewer.H != null && secretMediaViewer.j0 != null) {
            an.r(ufaVar);
            an.h3(ufaVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    mk4.g(e2, true);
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
        gz gzVar = ((SecretMediaViewer) this.c).x;
        if (gzVar != null) {
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = (i * f) / i2;
            }
            gzVar.a(f2, 0);
        }
    }

    @Override
    public final boolean p() {
        return ((nw9) this.b).d1();
    }

    public final void q(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.q(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            zwd.f();
        }
    }

    public final void r(yx4 yx4Var, boolean z) {
        bz4 bz4Var = (bz4) this.b;
        Context context = bz4Var.w.b;
        yx4 yx4Var2 = bz4Var.y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.r(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            zwd.f();
        }
    }

    @Override
    public final void s(o1 o1Var) {
        o1Var.run();
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((fg6) this.b).getClass();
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
    public final o95 u(int i, int i2, int i3) {
        return ((sl2) this.b).u(i, i2, i3);
    }

    @Override
    public final void v(int i, int i2) {
        ((nw9) this.b).n1(i, i2);
    }

    public final void w(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.w(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            zwd.f();
        }
    }

    @Override
    public final boolean w0(ix9 ix9Var) {
        return false;
    }

    public final void x(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.x(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            zwd.f();
        }
    }

    @Override
    public final z16 y(ti4 ti4Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) ti4Var.b;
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
        return new yy6(ti4Var, (ArrayList) this.b, arrayList);
    }

    @Override
    public final void z1(Editable editable) {
        ((ow9) this.c).i();
        ((nw9) this.b).C1();
    }

    @Override
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    @Override
    public final void N() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void T1() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void D1(float f) {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void H0(float f) {
    }

    @Override
    public final void R1(float f) {
    }

    @Override
    public final void X0(long j) {
    }

    @Override
    public final void Z1(float f) {
    }

    @Override
    public final void c0(float f) {
    }

    @Override
    public final void e1(boolean z) {
    }

    @Override
    public final void g(boolean z) {
    }

    @Override
    public final void g2(long j) {
    }

    @Override
    public final void m(int i) {
    }

    @Override
    public final void onSeekFinished(nl nlVar) {
    }

    @Override
    public final void onSeekStarted(nl nlVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void s0(boolean z) {
    }

    @Override
    public final void t(float f) {
    }

    @Override
    public final void t1(float f) {
    }

    @Override
    public final void z(float f) {
    }

    @Override
    public final void z0(Object obj) {
    }

    public us4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public us4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public us4(Object obj) {
        this.a = (byte) 16;
        this.c = obj;
        this.b = new ArrayList();
    }

    public us4(whg whgVar) {
        this.a = (byte) 4;
        g4h.h(whgVar);
        this.b = whgVar;
    }

    @Override
    public final void C(long j, boolean z) {
    }

    @Override
    public final void C0(float f, int i) {
    }

    @Override
    public final void G1(float f, int i) {
    }

    @Override
    public final void b2(int i, long j) {
    }

    @Override
    public final void q1(float f, int i) {
    }

    public us4(bz4 bz4Var) {
        this.a = (byte) 3;
        this.b = bz4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public us4(q9b[] q9bVarArr) {
        this.a = (byte) 13;
        this.b = q9bVarArr;
        this.c = new Object();
    }

    public us4(e45 e45Var) {
        this.a = (byte) 23;
        this.b = e45Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new f45(e45Var, new int[]{1}));
    }

    public us4(fg6 fg6Var, coe coeVar) {
        this.a = (byte) 8;
        this.b = fg6Var;
        this.c = (un6) new qs8(coeVar, un6.d).V0(un6.class);
    }

    public us4(fu8 fu8Var) {
        this.a = (byte) 20;
        this.c = fu8Var;
        this.b = new vp8(this, (byte) 13);
    }

    public us4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public us4(Context context) {
        this.a = (byte) 12;
        this.c = null;
        this.b = context;
    }

    public us4(tq9 tq9Var, int[] iArr) {
        this.a = (byte) 15;
        this.b = t06.q(tq9Var);
        this.c = iArr;
    }

    @Override
    public final void A0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
