package defpackage;

import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class t29 implements rh9, kj2, jn4, zy8, pb6, uub, e1a, yb2, h37, by9, c2d, d9d, m9d, ac9, vgd, c96, OnCompleteListener {
    public final byte a;
    public Object b;

    public t29(r29 r29Var) {
        this.a = (byte) 0;
        this.b = (smd) r29Var.b;
    }

    @Override
    public final boolean A1(gm gmVar) {
        return false;
    }

    @Override
    public final boolean B(j37 j37Var, MenuItem menuItem) {
        return false;
    }

    @Override
    public final void B1() {
        sk9 sk9Var = ((gi9) this.b).T;
        if (sk9Var != null) {
            xk9 xk9Var = sk9Var.a;
            kj9 kj9Var = xk9Var.R3;
            if (kj9Var != null) {
                kj9Var.g();
            }
            xk9Var.p3.onContentChanged();
        }
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final ej6 D0() {
        return null;
    }

    @Override
    public final void D1(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final boolean E(ec2 ec2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final qob E0() {
        sk9 sk9Var = ((gi9) this.b).T;
        if (sk9Var == null) {
            return null;
        }
        return sk9Var.a.getTextSelectionHelper();
    }

    @Override
    public final boolean G0(ec2 ec2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void H(ec2 ec2Var, int i, float f, float f2, boolean z) {
        itb itbVar = (itb) this.b;
        ibb ibbVar = itbVar.E;
        if (itbVar.a()) {
            itbVar.y = 0;
            ec2Var.invalidate();
            gl.r(ibbVar);
            gl.e3(ibbVar, 5000L);
        }
    }

    @Override
    public final void H1() {
        f9d f9dVar = (f9d) this.b;
        Iterator it = ((js) f9dVar.f.values()).iterator();
        while (it.hasNext()) {
            ((a15) it.next()).c();
        }
        f9dVar.o.G = Collections.EMPTY_SET;
    }

    @Override
    public final void I(float f, float f2) {
        pn9 pn9Var;
        yb2 yb2Var;
        switch (this.a) {
            case 5:
                nm9 nm9Var = (nm9) this.b;
                mm9 mm9Var = nm9Var.b0;
                if (mm9Var != null && (yb2Var = (pn9Var = nm9Var.a).F) != null) {
                    yb2Var.I0(pn9Var.E, mm9Var.c);
                    return;
                }
                return;
            default:
                Runnable runnable = ((wcc) this.b).j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final fg8 J1() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void L0(CharSequence charSequence) {
        sk9 sk9Var = ((gi9) this.b).T;
        if (sk9Var != null && charSequence != null && charSequence.length() > 0) {
            sk9Var.a.x4(charSequence.toString());
        }
    }

    @Override
    public final boolean L1(long j) {
        return false;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final String M0(ec2 ec2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String[] O0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override
    public final int P(ec2 ec2Var) {
        return 0;
    }

    @Override
    public final boolean P0(ec2 ec2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final void Q1(j37 j37Var) {
        Toolbar toolbar = (Toolbar) this.b;
        b9 b9Var = toolbar.a.K;
        if (b9Var != null && b9Var.g()) {
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
        while (it.hasNext()) {
            ((ar4) it.next()).a.t();
        }
    }

    @Override
    public final void R(Object obj) {
        b96 b96Var;
        o15 o15Var = (o15) obj;
        qx qxVar = ((rtd) this.b).b;
        synchronized (qxVar) {
            qxVar.b = false;
            b96Var = ((d96) qxVar.c).b;
        }
        if (b96Var != null) {
            ((mb4) qxVar.d).c(b96Var, 2441);
        }
    }

    @Override
    public final void R0(sb6 sb6Var, long j, long j2, int i) {
        switch (this.a) {
            case 11:
                return;
            default:
                g08 g08Var = (g08) sb6Var;
                z4b z4bVar = (z4b) this.b;
                if (z4bVar.j) {
                    nb6 a = z4b.a(g08Var, j, j2);
                    kp kpVar = z4bVar.f;
                    kpVar.getClass();
                    kpVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean R1(y57 y57Var) {
        return true;
    }

    @Override
    public final lv1 S() {
        return null;
    }

    @Override
    public final pob S0() {
        return (gi9) this.b;
    }

    @Override
    public final boolean T0(float f, float f2) {
        switch (this.a) {
            case 5:
                nm9 nm9Var = (nm9) this.b;
                mm9 h0 = nm9Var.h0(f, f2);
                h0 = (h0 == null || h0.b) ? null : null;
                nm9Var.b0 = h0;
                if (h0 != null) {
                    return true;
                }
                return false;
            default:
                int M = gl.M(9.0f);
                RectF rectF = ((wcc) this.b).g;
                float f3 = -M;
                rectF.inset(f3, f3);
                boolean contains = rectF.contains(f, f2);
                float f4 = M;
                rectF.inset(f4, f4);
                return contains;
        }
    }

    @Override
    public final boolean V1(ec2 ec2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W0(View view, float f, float f2) {
        switch (this.a) {
            case 5:
                nm9 nm9Var = (nm9) this.b;
                if (nm9Var.b0 == null) {
                    return false;
                }
                mm9 h0 = nm9Var.h0(f, f2);
                mm9 mm9Var = nm9Var.b0;
                if (h0 != mm9Var) {
                    return false;
                }
                pn9 pn9Var = nm9Var.a;
                yb2 yb2Var = pn9Var.F;
                if (yb2Var != null) {
                    yb2Var.l0(pn9Var.E, mm9Var.c);
                }
                return true;
            default:
                return false;
        }
    }

    @Override
    public final boolean W1(ec2 ec2Var) {
        return false;
    }

    @Override
    public final void X(boolean z, float f) {
        ((bbb) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override
    public final mk0 X0() {
        return ((gi9) this.b).a;
    }

    @Override
    public final boolean Y1() {
        switch (this.a) {
            case 5:
                return true;
            default:
                return false;
        }
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final ej6 Z0() {
        return null;
    }

    @Override
    public final void a() {
        f9d f9dVar = (f9d) this.b;
        ReentrantLock reentrantLock = f9dVar.a;
        reentrantLock.lock();
        try {
            f9dVar.m = new x8d(f9dVar, f9dVar.j, f9dVar.k, f9dVar.d, f9dVar.l, reentrantLock, f9dVar.c);
            f9dVar.m.H1();
            f9dVar.b.signalAll();
        } finally {
            f9dVar.a.unlock();
        }
    }

    @Override
    public final CharacterStyle a0(ec2 ec2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 25:
                t38 t38Var = (t38) obj3;
                kdd kddVar = (kdd) obj;
                Bundle B = kddVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                bdd bddVar = new bdd((TaskCompletionSource) obj2, (byte) 0);
                try {
                    jkf jkfVar = (jkf) kddVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = ood.a;
                    obtain.writeInt(1);
                    t38Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(bddVar);
                    jkfVar.a.transact(19, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    bddVar.R(Status.h, null);
                    return;
                }
            default:
                naf nafVar = (naf) ((evd) obj).k();
                vrd vrdVar = new vrd((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = nafVar.R();
                int i2 = fod.a;
                R.writeInt(1);
                ((re6) obj3).writeToParcel(R, 0);
                fod.c(R, vrdVar);
                R.writeString(null);
                nafVar.V(R, 63);
                return;
        }
    }

    @Override
    public final boolean b() {
        return ((itb) this.b).a();
    }

    @Override
    public final void b0(java.lang.String r13, long r14, int r16, defpackage.hgd r17, long r18, long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t29.b0(java.lang.String, long, int, hgd, long, long):void");
    }

    @Override
    public final jg0 c(jg0 jg0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override
    public final boolean c0() {
        return ((itb) this.b).a();
    }

    @Override
    public final qb6 c2(sb6 sb6Var, long j, long j2, IOException iOException, int i) {
        int i2;
        long j3;
        switch (this.a) {
            case 11:
                ((o63) this.b).a.y(iOException);
                return vy6.y;
            default:
                g08 g08Var = (g08) sb6Var;
                qb6 qb6Var = vy6.y;
                z4b z4bVar = (z4b) this.b;
                if (z4bVar.j) {
                    if (iOException instanceof mj5) {
                        i2 = ((mj5) iOException).c;
                    } else {
                        i2 = Integer.MAX_VALUE;
                    }
                    boolean z = false;
                    if (i2 == 410) {
                        vy6 vy6Var = z4bVar.i;
                        vy6Var.getClass();
                        vy6Var.g0(null);
                        njb njbVar = z4bVar.h;
                        njbVar.getClass();
                        njbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) g08Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    bid.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            x4b x4bVar = z4bVar.g;
                            if (x4bVar != null) {
                                long j4 = x4bVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    if (j3 != -9223372036854775807L) {
                        njb njbVar2 = z4bVar.h;
                        njbVar2.getClass();
                        njbVar2.a.postDelayed(new y4b(z4bVar, (byte) 1), j3);
                    } else {
                        z = true;
                    }
                    z4bVar.c.e(new q58(this, iOException, z));
                    nb6 a = z4b.a(g08Var, j, j2);
                    kp kpVar = z4bVar.f;
                    kpVar.getClass();
                    kpVar.s(a, 8, iOException, z);
                }
                return qb6Var;
        }
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) qy0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override
    public final boolean d1() {
        sk9 sk9Var = ((gi9) this.b).T;
        if (sk9Var != null && sk9Var.a.Y4()) {
            return true;
        }
        return false;
    }

    @Override
    public final void e(mi9 mi9Var) {
        sk9 sk9Var = ((gi9) this.b).T;
        if (sk9Var != null) {
            xk9 xk9Var = sk9Var.a;
            xk9Var.l4(mi9Var);
            xk9Var.p3.j(mi9Var, true);
        }
    }

    @Override
    public final boolean e0() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void f(sb6 sb6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 11:
                return;
            default:
                g08 g08Var = (g08) sb6Var;
                z4b z4bVar = (z4b) this.b;
                if (z4bVar.j) {
                    nb6 a = z4b.a(g08Var, j, j2);
                    kp kpVar = z4bVar.f;
                    kpVar.getClass();
                    kpVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void f0(sb6 sb6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 11:
                o63 o63Var = (o63) this.b;
                synchronized (okd.b) {
                    z = okd.c;
                }
                if (!z) {
                    o63Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
                o63Var.a();
                return;
            default:
                g08 g08Var = (g08) sb6Var;
                if (((z4b) this.b).j) {
                    x4b x4bVar = (x4b) g08Var.f;
                    x4bVar.getClass();
                    z4b z4bVar = (z4b) this.b;
                    z4bVar.g = x4bVar;
                    z4bVar.c.e(new h0b(this, x4bVar, (byte) 2));
                    z4b z4bVar2 = (z4b) this.b;
                    Uri uri = z4bVar2.d;
                    uri.getClass();
                    Uri uri2 = x4bVar.c;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        if (uri3 != null && b5f.a(uri3)[0] != -1) {
                            uri = uri2;
                        } else {
                            uri = b5f.d(uri.toString(), uri2.toString());
                        }
                    }
                    z4bVar2.d = uri;
                    long j3 = x4bVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    njb njbVar = ((z4b) this.b).h;
                    njbVar.getClass();
                    njbVar.a.postDelayed(new y4b((z4b) this.b, (byte) 0), j3);
                    nb6 a = z4b.a(g08Var, j, j2);
                    kp kpVar = ((z4b) this.b).f;
                    kpVar.getClass();
                    kpVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void f2() {
        sk9 sk9Var = ((gi9) this.b).T;
        if (sk9Var != null) {
            sk9Var.a.Z3();
        }
    }

    @Override
    public final void g1(Bundle bundle) {
        yad yadVar = (yad) this.b;
        ReentrantLock reentrantLock = yadVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = yadVar.k;
            if (bundle2 == null) {
                yadVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            yadVar.l = ft2.f;
            yadVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final Object mo24get() {
        return new cca((mca) ((zy8) this.b).mo24get());
    }

    @Override
    public final CharSequence getContentDescription() {
        arb arbVar = (arb) this.b;
        return String.valueOf(Math.round((arbVar.a.getProgress() * arbVar.b) + 0.0f));
    }

    @Override
    public final long getLongPressDuration() {
        byte b = this.a;
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) qy0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final int i0() {
        return ((arb) this.b).b;
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final void j(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final boolean j1(y57 y57Var) {
        return dp1.a(y57Var);
    }

    @Override
    public final boolean j2(ec2 ec2Var, y57 y57Var) {
        return false;
    }

    @Override
    public final java.lang.Object k(defpackage.kn4 r5, defpackage.ix2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t29.k(kn4, ix2):java.lang.Object");
    }

    @Override
    public final boolean k0(ec2 ec2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(ec2 ec2Var, int i) {
        if (i == ((itb) this.b).y) {
            return true;
        }
        return false;
    }

    @Override
    public final rob l2() {
        return null;
    }

    @Override
    public final boolean m1() {
        return true;
    }

    @Override
    public final void n(float f, float f2) {
        switch (this.a) {
            case 5:
                nm9 nm9Var = (nm9) this.b;
                mm9 h0 = nm9Var.h0(f, f2);
                mm9 mm9Var = nm9Var.b0;
                if (h0 != mm9Var) {
                    mm9Var = null;
                }
                nm9Var.k0(mm9Var);
                return;
            default:
                return;
        }
    }

    public final int n2(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        int i4;
        iv4 iv4Var = (iv4) this.b;
        if (iArr.length != 0) {
            int length = iArr.length;
            if (length > 1 && iArr[0] == 0) {
                int i5 = 1;
                while (i5 < length && iArr[i5] == 0) {
                    i5++;
                }
                if (i5 == length) {
                    iArr2 = new int[]{0};
                } else {
                    int i6 = length - i5;
                    int[] iArr4 = new int[i6];
                    System.arraycopy(iArr, i5, iArr4, 0, i6);
                    iArr2 = iArr4;
                }
            } else {
                iArr2 = iArr;
            }
            int[] iArr5 = new int[i];
            int i7 = 0;
            boolean z = true;
            while (i7 < i) {
                int i8 = iv4Var.a[(iv4Var.g ? 1 : 0) + i7];
                if (i8 == 0) {
                    i4 = iArr2[iArr2.length - 1];
                } else {
                    if (i8 == 1) {
                        i3 = 0;
                        for (int i9 : iArr2) {
                            iv4 iv4Var2 = iv4.h;
                            i3 ^= i9;
                        }
                    } else {
                        i3 = iArr2[0];
                        int length2 = iArr2.length;
                        for (int i10 = 1; i10 < length2; i10++) {
                            i3 = iv4Var.c(i8, i3) ^ iArr2[i10];
                        }
                    }
                    i4 = i3;
                }
                iArr5[(i - 1) - i7] = i4;
                if (i4 != 0) {
                    z = false;
                }
                i7++;
                z = z;
            }
            if (z) {
                return 0;
            }
            jv4 jv4Var = new jv4(iv4Var, iArr5);
            jv4 a = iv4Var.a(i, 1);
            jv4 jv4Var2 = iv4Var.c;
            if (a.d() >= jv4Var.d()) {
                a = jv4Var;
                jv4Var = a;
            }
            jv4 jv4Var3 = iv4Var.d;
            jv4 jv4Var4 = a;
            jv4 jv4Var5 = jv4Var;
            jv4 jv4Var6 = jv4Var4;
            jv4 jv4Var7 = jv4Var2;
            while ((jv4Var6.d() << 1) >= i) {
                if (!jv4Var6.e()) {
                    int b = iv4Var.b(jv4Var6.c(jv4Var6.d()));
                    jv4 jv4Var8 = jv4Var2;
                    while (jv4Var5.d() >= jv4Var6.d() && !jv4Var5.e()) {
                        int d = jv4Var5.d() - jv4Var6.d();
                        int c = iv4Var.c(jv4Var5.c(jv4Var5.d()), b);
                        jv4Var8 = jv4Var8.a(iv4Var.a(d, c));
                        jv4Var5 = jv4Var5.a(jv4Var6.h(d, c));
                    }
                    jv4 a2 = jv4Var8.g(jv4Var3).a(jv4Var7);
                    if (jv4Var5.d() < jv4Var6.d()) {
                        jv4 jv4Var9 = jv4Var5;
                        jv4Var5 = jv4Var6;
                        jv4Var6 = jv4Var9;
                        jv4Var7 = jv4Var3;
                        jv4Var3 = a2;
                    } else {
                        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + jv4Var5 + ", rLast: " + jv4Var6);
                    }
                } else {
                    throw new Exception("r_{i-1} was zero");
                }
            }
            int c2 = jv4Var3.c(0);
            if (c2 != 0) {
                int b2 = iv4Var.b(c2);
                jv4[] jv4VarArr = {jv4Var3.f(b2), jv4Var6.f(b2)};
                jv4 jv4Var10 = jv4VarArr[0];
                jv4 jv4Var11 = jv4VarArr[1];
                int d2 = jv4Var10.d();
                if (d2 == 1) {
                    iArr3 = new int[]{jv4Var10.c(1)};
                } else {
                    int[] iArr6 = new int[d2];
                    int i11 = 0;
                    for (int i12 = 1; i12 < iv4Var.e && i11 < d2; i12++) {
                        if (jv4Var10.b(i12) == 0) {
                            iArr6[i11] = iv4Var.b(i12);
                            i11++;
                        }
                    }
                    if (i11 == d2) {
                        iArr3 = iArr6;
                    } else {
                        throw new Exception("Error locator degree does not match number of roots");
                    }
                }
                int length3 = iArr3.length;
                int[] iArr7 = new int[length3];
                for (int i13 = 0; i13 < length3; i13++) {
                    int b3 = iv4Var.b(iArr3[i13]);
                    int i14 = 1;
                    for (int i15 = 0; i15 < length3; i15++) {
                        if (i13 != i15) {
                            int c3 = iv4Var.c(iArr3[i15], b3);
                            if ((c3 & 1) == 0) {
                                i2 = c3 | 1;
                            } else {
                                i2 = c3 & (-2);
                            }
                            i14 = iv4Var.c(i14, i2);
                        }
                    }
                    int c4 = iv4Var.c(jv4Var11.b(b3), iv4Var.b(i14));
                    iArr7[i13] = c4;
                    if (iv4Var.g) {
                        iArr7[i13] = iv4Var.c(c4, b3);
                    }
                }
                for (int i16 = 0; i16 < iArr3.length; i16++) {
                    int length4 = iArr.length - 1;
                    int i17 = iArr3[i16];
                    if (i17 != 0) {
                        int i18 = length4 - iv4Var.b[i17];
                        if (i18 >= 0) {
                            iArr[i18] = iArr[i18] ^ iArr7[i16];
                        } else {
                            throw new Exception("Bad error location");
                        }
                    } else {
                        q09.c();
                        return 0;
                    }
                }
                return iArr3.length;
            }
            throw new Exception("sigmaTilde(0) was zero");
        }
        q09.c();
        return 0;
    }

    @Override
    public final void o(boolean z, float f) {
        arb arbVar = (arb) this.b;
        arbVar.e.B0(Math.round((arbVar.b * f) + 0.0f), false);
    }

    @Override
    public final boolean o0(ec2 ec2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void o1(int i, int i2) {
        kj9 kj9Var;
        sk9 sk9Var = ((gi9) this.b).T;
        if (sk9Var != null && (kj9Var = sk9Var.a.R3) != null) {
            kj9Var.f(i, i2);
        }
    }

    public final void o2(ga gaVar) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        byte b = gaVar.a;
        if (b != 1) {
            if (b != 2) {
                if (b != 4) {
                    if (b != 8) {
                        return;
                    }
                    recyclerView.y.W(recyclerView, gaVar.b, gaVar.d);
                    return;
                }
                recyclerView.y.Z(recyclerView, gaVar.b, gaVar.d, gaVar.c);
                return;
            }
            recyclerView.y.X(recyclerView, gaVar.b, gaVar.d);
            return;
        }
        recyclerView.y.U(recyclerView, gaVar.b, gaVar.d);
    }

    @Override
    public final void onComplete(Task task) {
        ((CountDownLatch) this.b).countDown();
    }

    @Override
    public final void p(int i) {
        hxc hxcVar = (hxc) this.b;
        if (!hxcVar.r && i == hxcVar.K) {
            hxcVar.h0(hxcVar.O.getText().toString().trim());
        }
    }

    @Override
    public final void p0() {
        switch (this.a) {
            case 5:
                nm9 nm9Var = (nm9) this.b;
                nm9Var.k0(nm9Var.b0);
                return;
            default:
                ((wcc) this.b).h.c(true);
                return;
        }
    }

    public final void p2(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int T = recyclerView.e.T();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < T; i6++) {
            View S = recyclerView.e.S(i6);
            na9 V = RecyclerView.V(S);
            if (V != null && !V.r() && (i4 = V.c) >= i && i4 < i5) {
                V.a(2);
                if (obj == null) {
                    V.a(1024);
                } else if ((V.l & 1024) == 0) {
                    if (V.m == null) {
                        ArrayList arrayList = new ArrayList();
                        V.m = arrayList;
                        V.n = DesugarCollections.unmodifiableList(arrayList);
                    }
                    V.m.add(obj);
                }
                ((z99) S.getLayoutParams()).c = true;
            }
        }
        wh2 wh2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) wh2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            na9 na9Var = (na9) arrayList2.get(size);
            if (na9Var != null && (i3 = na9Var.c) >= i && i3 < i5) {
                na9Var.a(2);
                wh2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    @Override
    public final void q() {
        gi9 gi9Var = (gi9) this.b;
        sk9 sk9Var = gi9Var.T;
        if (sk9Var != null) {
            sk9Var.a.W3(gi9Var.a);
        }
    }

    @Override
    public final void q1(ec2 ec2Var, int i) {
        itb itbVar = (itb) this.b;
        ibb ibbVar = itbVar.E;
        if (itbVar.a()) {
            itbVar.y = 2;
            ec2Var.invalidate();
            gl.r(ibbVar);
            gl.e3(ibbVar, 5000L);
        }
    }

    public final void q2(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int T = recyclerView.e.T();
        for (int i3 = 0; i3 < T; i3++) {
            na9 V = RecyclerView.V(recyclerView.e.S(i3));
            if (V != null && !V.r() && V.c >= i) {
                V.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            na9 na9Var = (na9) arrayList.get(i4);
            if (na9Var != null && na9Var.c >= i) {
                na9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    public final void r2(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int T = recyclerView.e.T();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < T; i11++) {
            na9 V = RecyclerView.V(recyclerView.e.S(i11));
            if (V != null && (i9 = V.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    V.n(i2 - i, false);
                } else {
                    V.n(i5, false);
                }
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            na9 na9Var = (na9) arrayList.get(i12);
            if (na9Var != null && (i8 = na9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    na9Var.n(i2 - i, false);
                } else {
                    na9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override
    public final void s(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final boolean s0(ec2 ec2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void t0(String str, long j, long j2, long j3) {
        cld cldVar = (cld) this.b;
        try {
            cldVar.a(new lkd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            mf6 mf6Var = dc9.k;
            Log.e(mf6Var.a, mf6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = cldVar.q.i.iterator();
        while (it.hasNext()) {
            ((cc9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override
    public final void t1(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
        itb itbVar = (itb) this.b;
        ibb ibbVar = itbVar.E;
        if (itbVar.a()) {
            itbVar.y = 2;
            gl.r(ibbVar);
            gl.e3(ibbVar, 5000L);
        }
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final void u1(ec2 ec2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(ec2Var.getContext(), str);
    }

    @Override
    public final void w(ft2 ft2Var) {
        yad yadVar = (yad) this.b;
        ReentrantLock reentrantLock = yadVar.o;
        reentrantLock.lock();
        try {
            yadVar.l = ft2Var;
            yadVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean w0(ec2 ec2Var) {
        return false;
    }

    @Override
    public final boolean w1() {
        return false;
    }

    @Override
    public final void x0() {
        switch (this.a) {
            case 5:
                nm9 nm9Var = (nm9) this.b;
                nm9Var.k0(null);
                nm9Var.b0 = null;
                return;
            default:
                ((wcc) this.b).h.c(false);
                return;
        }
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final void z0(int i) {
        ft2 ft2Var;
        yad yadVar = (yad) this.b;
        ReentrantLock reentrantLock = yadVar.o;
        reentrantLock.lock();
        try {
            if (!yadVar.n && (ft2Var = yadVar.m) != null && ft2Var.c()) {
                yadVar.n = true;
                yadVar.e.onConnectionSuspended(i);
            } else {
                yadVar.n = false;
                yadVar.b.z0(i);
                yadVar.m = null;
                yadVar.l = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public t29(byte b) {
        this.a = b;
    }

    public t29(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void S1() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(ec2 ec2Var) {
    }

    @Override
    public final void C0(ec2 ec2Var) {
    }

    @Override
    public final void E1(float f) {
    }

    @Override
    public final void F0(int i) {
    }

    @Override
    public final void G(ec2 ec2Var) {
    }

    @Override
    public final void G1(ec2 ec2Var) {
    }

    @Override
    public final void H0(float f) {
    }

    @Override
    public final void I1(ec2 ec2Var) {
    }

    @Override
    public final void J(Bundle bundle) {
    }

    @Override
    public final void J0(ec2 ec2Var) {
    }

    @Override
    public final void N0(ec2 ec2Var) {
    }

    @Override
    public final void N1(ec2 ec2Var) {
    }

    @Override
    public final void O(ec2 ec2Var) {
    }

    @Override
    public final void P1(float f) {
    }

    @Override
    public final void Q(ec2 ec2Var) {
    }

    @Override
    public final void T(y57 y57Var) {
    }

    @Override
    public final void U0(ec2 ec2Var) {
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(ec2 ec2Var) {
    }

    @Override
    public final void Z1(float f) {
    }

    @Override
    public final void a1(ec2 ec2Var) {
    }

    @Override
    public final void b1(long j) {
    }

    @Override
    public final void d0(y57 y57Var) {
    }

    @Override
    public final void e1(boolean z) {
    }

    @Override
    public final void e2(ec2 ec2Var) {
    }

    @Override
    public final void g(int i) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void g2(long j) {
    }

    @Override
    public final void h1(ec2 ec2Var) {
    }

    @Override
    public final void j0(ec2 ec2Var) {
    }

    @Override
    public final void l(ec2 ec2Var) {
    }

    @Override
    public final void m0(float f) {
    }

    @Override
    public final void m2(ec2 ec2Var) {
    }

    @Override
    public final void n1(v57 v57Var) {
    }

    @Override
    public final void s1(float f) {
    }

    @Override
    public final void t(float f) {
    }

    @Override
    public final void v0(boolean z) {
    }

    @Override
    public final void v1(ec2 ec2Var) {
    }

    @Override
    public final void y(float f) {
    }

    private final void s2(float f, float f2) {
    }

    @Override
    public final void A0(ec2 ec2Var, boolean z) {
    }

    @Override
    public final void B0(float f, int i) {
    }

    @Override
    public final void C(long j, boolean z) {
    }

    @Override
    public final void I0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(ec2 ec2Var, q58 q58Var) {
    }

    @Override
    public final void O1(float f, int i) {
    }

    @Override
    public final void U(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void b2(int i, long j) {
    }

    @Override
    public final void h0(ec2 ec2Var, int i) {
    }

    @Override
    public final void l0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(ec2 ec2Var, boolean z) {
    }

    @Override
    public final void p1(float f, int i) {
    }

    @Override
    public final void u0(ec2 ec2Var, long j) {
    }

    @Override
    public final void y1(ec2 ec2Var, iq0 iq0Var) {
    }

    private final void A2(View view, float f, float f2) {
    }

    private final void v2(View view, float f, float f2) {
    }

    private final void w2(View view, float f, float f2) {
    }

    private final void x2(View view, float f, float f2) {
    }

    private final void y2(View view, float f, float f2) {
    }

    private final void z2(View view, float f, float f2) {
    }

    @Override
    public final void F(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(ec2 ec2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(ec2 ec2Var, float f, float f2) {
    }

    @Override
    public final void L(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a2(ec2 ec2Var, float f, float f2) {
    }

    @Override
    public final void f1(ec2 ec2Var, float f, float f2) {
    }

    @Override
    public final void h2(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(ec2 ec2Var, int i, int i2) {
    }

    @Override
    public final void r1(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(ec2 ec2Var, float f, float f2) {
    }

    @Override
    public final void x1(ft2 ft2Var, yn ynVar, boolean z) {
    }

    private final void t2(sb6 sb6Var, long j, long j2, boolean z) {
    }

    private final void u2(sb6 sb6Var, long j, long j2, int i) {
    }

    @Override
    public final void W(ec2 ec2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void m(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(ec2 ec2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void z(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void V0(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void c1(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void T1(ec2 ec2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
