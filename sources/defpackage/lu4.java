package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import j$.util.DesugarCollections;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class lu4 implements du4, x32, b16, a8b, e85, zac, t95, jk0, og9, tc9, uc9 {
    public final byte a;
    public Object b;
    public Object c;

    public lu4(byte b) {
        this.a = b;
        switch (b) {
            case 11:
                return;
            case 14:
                this.b = new o97((byte) 21);
                return;
            case 26:
                this.c = new HashMap();
                return;
            default:
                this.b = new HashMap();
                return;
        }
    }

    @Override
    public final void A(EGLDisplay eGLDisplay) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            c0e.k(eGLContext, eGLDisplay);
        }
    }

    public final void B(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.B(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nhc.g();
        }
    }

    public final void C(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.C(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nhc.g();
        }
    }

    public final void D(ax4 ax4Var, Bundle bundle, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.D(ax4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nhc.g();
        }
    }

    public final void E(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.E(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nhc.g();
        }
    }

    @Override
    public final boolean F() {
        return false;
    }

    public final void G(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.G(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nhc.g();
        }
    }

    @Override
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        d42 d42Var = (d42) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = d42Var.s1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                p07 p07Var = (p07) selectedPhotos.values().iterator().next();
                String str = p07Var.h;
                if (str == null) {
                    str = p07Var.I;
                }
                ra6 ra6Var = (ra6) this.c;
                ra6Var.U(ra6Var.X(str, true));
                d42Var.dismiss();
            }
        } catch (Throwable th) {
            pj4.g(th, true);
        }
    }

    @Override
    public final void I(boolean z, float f) {
        pr8 pr8Var = (pr8) this.b;
        ws8 ws8Var = (ws8) this.c;
        b0d b0dVar = ws8Var.d;
        if (b0dVar != null) {
            long U = b0dVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            ws8Var.e = j;
            ws8Var.d.p0(j, !z);
            if (!z) {
                cm.r(pr8Var);
                cm.g3(pr8Var, 120L);
            }
        }
    }

    public final void J(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.J(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nhc.g();
        }
    }

    @Override
    public final boolean J0() {
        System.currentTimeMillis();
        return true;
    }

    public final void K(String str, PrintWriter printWriter) {
        boolean z;
        sm6 sm6Var = (sm6) this.c;
        if (sm6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                z5b z5bVar = sm6Var.b;
                if (i < z5bVar.c) {
                    rm6 rm6Var = (rm6) z5bVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(sm6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(rm6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(rm6Var.l);
                    fud fudVar = rm6Var.l;
                    String concat2 = concat.concat("  ");
                    fudVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(fudVar.a);
                    if (fudVar.b || fudVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(fudVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(fudVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (fudVar.c || fudVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(fudVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(fudVar.d);
                    }
                    if (fudVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(fudVar.g);
                        printWriter.print(" waiting=");
                        fudVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (fudVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(fudVar.h);
                        printWriter.print(" waiting=");
                        fudVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (rm6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(rm6Var.n);
                        n51 n51Var = rm6Var.n;
                        String concat3 = concat.concat("  ");
                        n51Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(n51Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    fud fudVar2 = rm6Var.l;
                    Object obj2 = rm6Var.e;
                    if (obj2 != ew7.k) {
                        obj = obj2;
                    }
                    fudVar2.getClass();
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
                    if (rm6Var.c > 0) {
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

    public final com.google.android.datatransport.cct.CctBackendFactory L(java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lu4.L(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    public final synchronized Map N() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    public final boolean O(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            oo9 oo9Var = (oo9) ((HashMap) this.c).get(l);
            if (oo9Var != null && !oo9Var.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final boolean P(ra7 ra7Var, String str) {
        int i = ra7Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, ra7Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, ra7Var.c) == 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void S(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        lg8 lg8Var = ((vf8) this.c).a;
        if (equals) {
            lg8Var.Z1(true, str2, (p88) this.b, this, lg8Var.F1);
        } else {
            lg8Var.Y1(true, false);
        }
    }

    public final void T(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        sl8 sl8Var = (sl8) this.c;
        kub kubVar = sl8Var.e;
        kub.E1 = f;
        jub jubVar = kubVar.D0;
        if (jubVar != null) {
            jubVar.setSpeed(f);
        }
        xl8 xl8Var = sl8Var.x;
        int i = xl8.I3;
        xl8Var.a1(z);
        if (z2 && actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
        }
    }

    public final void U(int i) {
        try {
            cwe cweVar = (cwe) this.b;
            Parcel R = cweVar.R();
            R.writeInt(i);
            cweVar.V(R, 16);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    @Override
    public final void a(ng9 ng9Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            ng9Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            ng9Var.close();
        }
    }

    @Override
    public final EGLContext b(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext == null) {
            EGLContext b = ((o97) this.b).b(eGLDisplay, i, iArr);
            this.c = b;
            return b;
        }
        return eGLContext;
    }

    @Override
    public final ik0 c(tf3 tf3Var, long j) {
        long j2 = tf3Var.d;
        int min = (int) Math.min(20000L, tf3Var.c - j2);
        jd8 jd8Var = (jd8) this.c;
        jd8Var.K(min);
        tf3Var.l(jd8Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (jd8Var.a() >= 4) {
            if (tr4.b(jd8Var.b, jd8Var.a) != 442) {
                jd8Var.O(1);
            } else {
                jd8Var.O(4);
                long c = pd9.c(jd8Var);
                if (c != -9223372036854775807L) {
                    long b = ((pbc) this.b).b(c);
                    if (b > j) {
                        if (j3 == -9223372036854775807L) {
                            return new ik0(b, -1, j2);
                        }
                        return new ik0(-9223372036854775807L, 0, j2 + i2);
                    }
                    int i3 = ((b + 100000) > j ? 1 : ((b + 100000) == j ? 0 : -1));
                    int i4 = jd8Var.b;
                    if (i3 > 0) {
                        return new ik0(-9223372036854775807L, 0, j2 + i4);
                    }
                    i2 = i4;
                    j3 = b;
                }
                int i5 = jd8Var.c;
                if (jd8Var.a() < 10) {
                    jd8Var.N(i5);
                } else {
                    jd8Var.O(9);
                    int A = jd8Var.A() & 7;
                    if (jd8Var.a() < A) {
                        jd8Var.N(i5);
                    } else {
                        jd8Var.O(A);
                        if (jd8Var.a() < 4) {
                            jd8Var.N(i5);
                        } else {
                            if (tr4.b(jd8Var.b, jd8Var.a) == 443) {
                                jd8Var.O(4);
                                int H = jd8Var.H();
                                if (jd8Var.a() < H) {
                                    jd8Var.N(i5);
                                } else {
                                    jd8Var.O(H);
                                }
                            }
                            while (true) {
                                if (jd8Var.a() < 4) {
                                    break;
                                }
                                int b2 = tr4.b(jd8Var.b, jd8Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                jd8Var.O(4);
                                if (jd8Var.a() < 2) {
                                    jd8Var.N(i5);
                                    break;
                                }
                                jd8Var.N(Math.min(jd8Var.c, jd8Var.b + jd8Var.H()));
                            }
                        }
                    }
                }
                i = jd8Var.b;
            }
        }
        if (j3 != -9223372036854775807L) {
            return new ik0(j3, -2, j2 + i);
        }
        return ik0.d;
    }

    @Override
    public final java.lang.Object d(defpackage.eu4 r10, defpackage.v03 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lu4.d(eu4, v03):java.lang.Object");
    }

    @Override
    public final void e() {
        byte[] bArr = ovc.b;
        ((jd8) this.c).L(bArr.length, bArr);
    }

    public final void f(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(ny6.o(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    @Override
    public final StackTraceElement[] g(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        a8b[] a8bVarArr = (a8b[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            a8b a8bVar = a8bVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = a8bVar.g(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((uq5) this.c).g(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    @Override
    public final Object mo4get() {
        switch (this.a) {
            case 27:
                return new aq9((ss) ((tc9) this.b).mo4get(), (i13) ((x16) this.c).a);
            default:
                ?? obj = new Object();
                ipf ipfVar = new ipf((byte) 29);
                xaa xaaVar = (xaa) ((pf9) this.b).mo4get();
                return new p8a(obj, ipfVar, mb0.f, xaaVar, (uc9) this.c);
        }
    }

    @Override
    public final EGLSurface h(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        return ((o97) this.b).h(eGLDisplay, obj, i, z);
    }

    public final void i(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.i(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nhc.g();
        }
    }

    public final void j(ax4 ax4Var, boolean z) {
        dy4 dy4Var = (dy4) this.b;
        Context context = dy4Var.w.b;
        ax4 ax4Var2 = dy4Var.y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.j(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nhc.g();
        }
    }

    public final void k(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.k(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nhc.g();
        }
    }

    @Override
    public final a16 l(bb4 bb4Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) bb4Var.b;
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
        return new vx6(bb4Var, (ArrayList) this.b, arrayList);
    }

    public final void n(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.n(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nhc.g();
        }
    }

    public final void q(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.q(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nhc.g();
        }
    }

    public final void r(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.r(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nhc.g();
        }
    }

    @Override
    public final void t(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        q89 q89Var = (q89) this.c;
        if (q89Var.l != null) {
            f5 = q89Var.o;
        } else {
            f5 = 0.0f;
        }
        int i = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        if (i < 0) {
            ((o89) this.b).t(f, f2, f3, f4, canvas);
        }
        if (f5 > 0.0f) {
            if (i < 0) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            q89Var.l.t(f, f2, f3, f4, canvas);
            if (i < 0) {
                canvas.restore();
            }
        }
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((ef6) this.b).getClass();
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
    public final l85 w(int i, int i2, int i3) {
        return ((o97) this.b).w(i, i2, i3);
    }

    public final void x(ax4 ax4Var, boolean z) {
        dy4 dy4Var = (dy4) this.b;
        Context context = dy4Var.w.b;
        ax4 ax4Var2 = dy4Var.y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.x(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nhc.g();
        }
    }

    @Override
    public final EGLSurface z(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return c0e.i(eGLContext, eGLDisplay);
    }

    @Override
    public final void H() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void u0() {
    }

    @Override
    public final void C0(TLRPC.User user) {
    }

    @Override
    public final void D0(long j) {
    }

    @Override
    public final void M(float f) {
    }

    @Override
    public final void Q(boolean z) {
    }

    @Override
    public final void W(float f) {
    }

    @Override
    public final void d0(long j) {
    }

    @Override
    public final void e0(boolean z) {
    }

    @Override
    public final void i0(float f) {
    }

    @Override
    public final void m(int i) {
    }

    @Override
    public final void o0(float f) {
    }

    @Override
    public final void p(float f) {
    }

    @Override
    public final void t0(float f) {
    }

    @Override
    public final void v(float f) {
    }

    @Override
    public final void w0(Object obj) {
    }

    @Override
    public final void y0(float f) {
    }

    @Override
    public final void B0(int i, long j) {
    }

    @Override
    public final void R(float f, int i) {
    }

    @Override
    public final void f0(float f, int i) {
    }

    @Override
    public final void r0(float f, int i) {
    }

    @Override
    public final void y(long j, boolean z) {
    }

    public lu4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public lu4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public lu4(Object obj) {
        this.a = (byte) 16;
        this.c = obj;
        this.b = new ArrayList();
    }

    public lu4(cwe cweVar) {
        this.a = (byte) 3;
        mif.h(cweVar);
        this.b = cweVar;
    }

    public lu4(dy4 dy4Var) {
        this.a = (byte) 2;
        this.b = dy4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public lu4(a8b[] a8bVarArr) {
        this.a = (byte) 13;
        this.b = a8bVarArr;
        this.c = new Object();
    }

    public lu4(ExecutorService executorService) {
        this.a = (byte) 28;
        this.c = new j3b(0);
        this.b = executorService;
    }

    public lu4(ef6 ef6Var, m2d m2dVar) {
        this.a = (byte) 8;
        this.b = ef6Var;
        this.c = (sm6) new d99(m2dVar, sm6.d).t(sm6.class);
    }

    public lu4(pbc pbcVar) {
        this.a = (byte) 23;
        this.b = pbcVar;
        this.c = new jd8();
    }

    public lu4(ws8 ws8Var) {
        this.a = (byte) 20;
        this.c = ws8Var;
        this.b = new pr8(this, (byte) 7);
    }

    public lu4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public lu4(Context context) {
        this.a = (byte) 12;
        this.c = null;
        this.b = context;
    }

    public lu4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 4;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public lu4(int i, int i2) {
        this.a = (byte) 4;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public lu4(int i, int i2, int i3) {
        this.a = (byte) 4;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public lu4(hp9 hp9Var, int[] iArr) {
        this.a = (byte) 15;
        this.b = uz5.q(hp9Var);
        this.c = iArr;
    }

    @Override
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
