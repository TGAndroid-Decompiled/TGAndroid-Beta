package defpackage;

import android.content.SharedPreferences;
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
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class e29 implements zh9, jk2, pn4, iz8, kc6, gvb, m1a, vc2, b47, jy9, m2d, p9d, y9d, kc9, hhd, x96 {
    public final byte a;
    public Object b;

    public e29(a54 a54Var) {
        this.a = (byte) 1;
        this.b = (end) a54Var.b;
    }

    @Override
    public final boolean A1(hn hnVar) {
        return false;
    }

    @Override
    public final boolean B(d47 d47Var, MenuItem menuItem) {
        return false;
    }

    @Override
    public final void B1() {
        cl9 cl9Var = ((pi9) this.b).T;
        if (cl9Var != null) {
            hl9 hl9Var = cl9Var.a;
            uj9 uj9Var = hl9Var.R3;
            if (uj9Var != null) {
                uj9Var.g();
            }
            hl9Var.p3.onContentChanged();
        }
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final zj6 D0() {
        return null;
    }

    @Override
    public final void D1(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final boolean E(bd2 bd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final cpb E0() {
        cl9 cl9Var = ((pi9) this.b).T;
        if (cl9Var == null) {
            return null;
        }
        return cl9Var.a.getTextSelectionHelper();
    }

    @Override
    public final boolean G0(bd2 bd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void H(bd2 bd2Var, int i, float f, float f2, boolean z) {
        vtb vtbVar = (vtb) this.b;
        bab babVar = vtbVar.E;
        if (vtbVar.a()) {
            vtbVar.y = 0;
            bd2Var.invalidate();
            hm.r(babVar);
            hm.d3(babVar, 5000L);
        }
    }

    @Override
    public final void H1() {
        r9d r9dVar = (r9d) this.b;
        Iterator it = ((kt) r9dVar.f.values()).iterator();
        while (it.hasNext()) {
            ((w15) it.next()).c();
        }
        r9dVar.o.G = Collections.EMPTY_SET;
    }

    @Override
    public final void I(float f, float f2) {
        zn9 zn9Var;
        vc2 vc2Var;
        switch (this.a) {
            case 6:
                xm9 xm9Var = (xm9) this.b;
                wm9 wm9Var = xm9Var.b0;
                if (wm9Var != null && (vc2Var = (zn9Var = xm9Var.a).F) != null) {
                    vc2Var.I0(zn9Var.E, wm9Var.c);
                    return;
                }
                return;
            default:
                Runnable runnable = ((hdc) this.b).j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final og8 J1() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void L0(CharSequence charSequence) {
        cl9 cl9Var = ((pi9) this.b).T;
        if (cl9Var != null && charSequence != null && charSequence.length() > 0) {
            cl9Var.a.w4(charSequence.toString());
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
    public final String M0(bd2 bd2Var) {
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
    public final int P(bd2 bd2Var) {
        return 0;
    }

    @Override
    public final boolean P0(bd2 bd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final void Q1(d47 d47Var) {
        Toolbar toolbar = (Toolbar) this.b;
        b9 b9Var = toolbar.a.K;
        if (b9Var != null && b9Var.g()) {
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
        while (it.hasNext()) {
            ((fr4) it.next()).a.t();
        }
    }

    @Override
    public final void R(Object obj) {
        w96 w96Var;
        j25 j25Var = (j25) obj;
        ry ryVar = ((dud) this.b).b;
        synchronized (ryVar) {
            ryVar.b = false;
            w96Var = ((y96) ryVar.c).b;
        }
        if (w96Var != null) {
            ((tb4) ryVar.d).c(w96Var, 2441);
        }
    }

    @Override
    public final void R0(nc6 nc6Var, long j, long j2, int i) {
        switch (this.a) {
            case 12:
                return;
            default:
                s08 s08Var = (s08) nc6Var;
                g5b g5bVar = (g5b) this.b;
                if (g5bVar.j) {
                    ic6 a = g5b.a(s08Var, j, j2);
                    kq kqVar = g5bVar.f;
                    kqVar.getClass();
                    kqVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean R1(s67 s67Var) {
        return true;
    }

    @Override
    public final iw1 S() {
        return null;
    }

    @Override
    public final bpb S0() {
        return (pi9) this.b;
    }

    @Override
    public final boolean V0(float f, float f2) {
        switch (this.a) {
            case 6:
                xm9 xm9Var = (xm9) this.b;
                wm9 h0 = xm9Var.h0(f, f2);
                h0 = (h0 == null || h0.b) ? null : null;
                xm9Var.b0 = h0;
                if (h0 != null) {
                    return true;
                }
                return false;
            default:
                int L = hm.L(9.0f);
                RectF rectF = ((hdc) this.b).g;
                float f3 = -L;
                rectF.inset(f3, f3);
                boolean contains = rectF.contains(f, f2);
                float f4 = L;
                rectF.inset(f4, f4);
                return contains;
        }
    }

    @Override
    public final boolean V1(bd2 bd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W0(View view, float f, float f2) {
        switch (this.a) {
            case 6:
                xm9 xm9Var = (xm9) this.b;
                if (xm9Var.b0 == null) {
                    return false;
                }
                wm9 h0 = xm9Var.h0(f, f2);
                wm9 wm9Var = xm9Var.b0;
                if (h0 != wm9Var) {
                    return false;
                }
                zn9 zn9Var = xm9Var.a;
                vc2 vc2Var = zn9Var.F;
                if (vc2Var != null) {
                    vc2Var.l0(zn9Var.E, wm9Var.c);
                }
                return true;
            default:
                return false;
        }
    }

    @Override
    public final boolean W1(bd2 bd2Var) {
        return false;
    }

    @Override
    public final void X(boolean z, float f) {
        ((jbb) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override
    public final ml0 Y0() {
        return ((pi9) this.b).a;
    }

    @Override
    public final boolean Y1() {
        switch (this.a) {
            case 6:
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
    public final void a() {
        r9d r9dVar = (r9d) this.b;
        ReentrantLock reentrantLock = r9dVar.a;
        reentrantLock.lock();
        try {
            r9dVar.m = new j9d(r9dVar, r9dVar.j, r9dVar.k, r9dVar.d, r9dVar.l, reentrantLock, r9dVar.c);
            r9dVar.m.H1();
            r9dVar.b.signalAll();
        } finally {
            r9dVar.a.unlock();
        }
    }

    @Override
    public final CharacterStyle a0(bd2 bd2Var) {
        return null;
    }

    @Override
    public final zj6 a1() {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 26:
                d48 d48Var = (d48) obj3;
                wdd wddVar = (wdd) obj;
                Bundle B = wddVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                ndd nddVar = new ndd((TaskCompletionSource) obj2, (byte) 0);
                try {
                    vkf vkfVar = (vkf) wddVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = apd.a;
                    obtain.writeInt(1);
                    d48Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(nddVar);
                    vkfVar.a.transact(19, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    nddVar.R(Status.h, null);
                    return;
                }
            default:
                zaf zafVar = (zaf) ((rvd) obj).k();
                hsd hsdVar = new hsd((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = zafVar.R();
                int i2 = rod.a;
                R.writeInt(1);
                ((mf6) obj3).writeToParcel(R, 0);
                rod.c(R, hsdVar);
                R.writeString(null);
                zafVar.V(R, 63);
                return;
        }
    }

    @Override
    public final boolean b() {
        return ((vtb) this.b).a();
    }

    @Override
    public final void b0(java.lang.String r13, long r14, int r16, defpackage.tgd r17, long r18, long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e29.b0(java.lang.String, long, int, tgd, long, long):void");
    }

    @Override
    public final kh0 c(kh0 kh0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override
    public final boolean c0() {
        return ((vtb) this.b).a();
    }

    @Override
    public final lc6 c2(nc6 nc6Var, long j, long j2, IOException iOException, int i) {
        int i2;
        long j3;
        switch (this.a) {
            case 12:
                ((n73) this.b).a.y(iOException);
                return oz6.y;
            default:
                s08 s08Var = (s08) nc6Var;
                lc6 lc6Var = oz6.y;
                g5b g5bVar = (g5b) this.b;
                if (g5bVar.j) {
                    if (iOException instanceof hk5) {
                        i2 = ((hk5) iOException).c;
                    } else {
                        i2 = Integer.MAX_VALUE;
                    }
                    boolean z = false;
                    if (i2 == 410) {
                        oz6 oz6Var = g5bVar.i;
                        oz6Var.getClass();
                        oz6Var.c0(null);
                        xjb xjbVar = g5bVar.h;
                        xjbVar.getClass();
                        xjbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) s08Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    rid.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            d5b d5bVar = g5bVar.g;
                            if (d5bVar != null) {
                                long j4 = d5bVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    if (j3 != -9223372036854775807L) {
                        xjb xjbVar2 = g5bVar.h;
                        xjbVar2.getClass();
                        xjbVar2.a.postDelayed(new f5b(g5bVar, (byte) 1), j3);
                    } else {
                        z = true;
                    }
                    g5bVar.c.e(new z58(this, iOException, z));
                    ic6 a = g5b.a(s08Var, j, j2);
                    kq kqVar = g5bVar.f;
                    kqVar.getClass();
                    kqVar.s(a, 8, iOException, z);
                }
                return lc6Var;
        }
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) pz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override
    public final boolean d1() {
        cl9 cl9Var = ((pi9) this.b).T;
        if (cl9Var != null && cl9Var.a.X4()) {
            return true;
        }
        return false;
    }

    @Override
    public final void e(vi9 vi9Var) {
        cl9 cl9Var = ((pi9) this.b).T;
        if (cl9Var != null) {
            hl9 hl9Var = cl9Var.a;
            hl9Var.k4(vi9Var);
            hl9Var.p3.k(vi9Var, true);
        }
    }

    @Override
    public final boolean e0() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void f0(nc6 nc6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 12:
                n73 n73Var = (n73) this.b;
                synchronized (bld.b) {
                    z = bld.c;
                }
                if (!z) {
                    n73Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
                n73Var.a();
                return;
            default:
                s08 s08Var = (s08) nc6Var;
                if (((g5b) this.b).j) {
                    d5b d5bVar = (d5b) s08Var.f;
                    d5bVar.getClass();
                    g5b g5bVar = (g5b) this.b;
                    g5bVar.g = d5bVar;
                    g5bVar.c.e(new e5b(this, d5bVar, (byte) 0));
                    g5b g5bVar2 = (g5b) this.b;
                    Uri uri = g5bVar2.d;
                    uri.getClass();
                    Uri uri2 = d5bVar.c;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        if (uri3 != null && n5f.a(uri3)[0] != -1) {
                            uri = uri2;
                        } else {
                            uri = n5f.d(uri.toString(), uri2.toString());
                        }
                    }
                    g5bVar2.d = uri;
                    long j3 = d5bVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    xjb xjbVar = ((g5b) this.b).h;
                    xjbVar.getClass();
                    xjbVar.a.postDelayed(new f5b((g5b) this.b, (byte) 0), j3);
                    ic6 a = g5b.a(s08Var, j, j2);
                    kq kqVar = ((g5b) this.b).f;
                    kqVar.getClass();
                    kqVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void f2() {
        cl9 cl9Var = ((pi9) this.b).T;
        if (cl9Var != null) {
            cl9Var.a.Y3();
        }
    }

    @Override
    public final void g(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void g1(Bundle bundle) {
        kbd kbdVar = (kbd) this.b;
        ReentrantLock reentrantLock = kbdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = kbdVar.k;
            if (bundle2 == null) {
                kbdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            kbdVar.l = cu2.f;
            kbdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final Object mo4get() {
        return new ica((sca) ((iz8) this.b).mo4get());
    }

    @Override
    public final CharSequence getContentDescription() {
        nrb nrbVar = (nrb) this.b;
        return String.valueOf(Math.round((nrbVar.a.getProgress() * nrbVar.b) + 0.0f));
    }

    @Override
    public final long getLongPressDuration() {
        byte b = this.a;
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) pz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final int i0() {
        return ((nrb) this.b).b;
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
    public final java.lang.Object j(defpackage.qn4 r5, defpackage.fy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e29.j(qn4, fy2):java.lang.Object");
    }

    @Override
    public final boolean j1(s67 s67Var) {
        return bq1.a(s67Var);
    }

    @Override
    public final boolean j2(bd2 bd2Var, s67 s67Var) {
        return false;
    }

    @Override
    public final boolean k0(bd2 bd2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(bd2 bd2Var, int i) {
        if (i == ((vtb) this.b).y) {
            return true;
        }
        return false;
    }

    @Override
    public final void l(float f, float f2) {
        switch (this.a) {
            case 6:
                xm9 xm9Var = (xm9) this.b;
                wm9 h0 = xm9Var.h0(f, f2);
                wm9 wm9Var = xm9Var.b0;
                if (h0 != wm9Var) {
                    wm9Var = null;
                }
                xm9Var.k0(wm9Var);
                return;
            default:
                return;
        }
    }

    @Override
    public final dpb l2() {
        return null;
    }

    @Override
    public final boolean m1() {
        return true;
    }

    @Override
    public final void n() {
        pi9 pi9Var = (pi9) this.b;
        cl9 cl9Var = pi9Var.T;
        if (cl9Var != null) {
            cl9Var.a.V3(pi9Var.a);
        }
    }

    public final int n2(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        int i4;
        dw4 dw4Var = (dw4) this.b;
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
                int i8 = dw4Var.a[(dw4Var.g ? 1 : 0) + i7];
                if (i8 == 0) {
                    i4 = iArr2[iArr2.length - 1];
                } else {
                    if (i8 == 1) {
                        i3 = 0;
                        for (int i9 : iArr2) {
                            dw4 dw4Var2 = dw4.h;
                            i3 ^= i9;
                        }
                    } else {
                        i3 = iArr2[0];
                        int length2 = iArr2.length;
                        for (int i10 = 1; i10 < length2; i10++) {
                            i3 = dw4Var.c(i8, i3) ^ iArr2[i10];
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
            ew4 ew4Var = new ew4(dw4Var, iArr5);
            ew4 a = dw4Var.a(i, 1);
            ew4 ew4Var2 = dw4Var.c;
            if (a.d() >= ew4Var.d()) {
                a = ew4Var;
                ew4Var = a;
            }
            ew4 ew4Var3 = dw4Var.d;
            ew4 ew4Var4 = a;
            ew4 ew4Var5 = ew4Var;
            ew4 ew4Var6 = ew4Var4;
            ew4 ew4Var7 = ew4Var2;
            while ((ew4Var6.d() << 1) >= i) {
                if (!ew4Var6.e()) {
                    int b = dw4Var.b(ew4Var6.c(ew4Var6.d()));
                    ew4 ew4Var8 = ew4Var2;
                    while (ew4Var5.d() >= ew4Var6.d() && !ew4Var5.e()) {
                        int d = ew4Var5.d() - ew4Var6.d();
                        int c = dw4Var.c(ew4Var5.c(ew4Var5.d()), b);
                        ew4Var8 = ew4Var8.a(dw4Var.a(d, c));
                        ew4Var5 = ew4Var5.a(ew4Var6.h(d, c));
                    }
                    ew4 a2 = ew4Var8.g(ew4Var3).a(ew4Var7);
                    if (ew4Var5.d() < ew4Var6.d()) {
                        ew4 ew4Var9 = ew4Var5;
                        ew4Var5 = ew4Var6;
                        ew4Var6 = ew4Var9;
                        ew4Var7 = ew4Var3;
                        ew4Var3 = a2;
                    } else {
                        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + ew4Var5 + ", rLast: " + ew4Var6);
                    }
                } else {
                    throw new Exception("r_{i-1} was zero");
                }
            }
            int c2 = ew4Var3.c(0);
            if (c2 != 0) {
                int b2 = dw4Var.b(c2);
                ew4[] ew4VarArr = {ew4Var3.f(b2), ew4Var6.f(b2)};
                ew4 ew4Var10 = ew4VarArr[0];
                ew4 ew4Var11 = ew4VarArr[1];
                int d2 = ew4Var10.d();
                if (d2 == 1) {
                    iArr3 = new int[]{ew4Var10.c(1)};
                } else {
                    int[] iArr6 = new int[d2];
                    int i11 = 0;
                    for (int i12 = 1; i12 < dw4Var.e && i11 < d2; i12++) {
                        if (ew4Var10.b(i12) == 0) {
                            iArr6[i11] = dw4Var.b(i12);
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
                    int b3 = dw4Var.b(iArr3[i13]);
                    int i14 = 1;
                    for (int i15 = 0; i15 < length3; i15++) {
                        if (i13 != i15) {
                            int c3 = dw4Var.c(iArr3[i15], b3);
                            if ((c3 & 1) == 0) {
                                i2 = c3 | 1;
                            } else {
                                i2 = c3 & (-2);
                            }
                            i14 = dw4Var.c(i14, i2);
                        }
                    }
                    int c4 = dw4Var.c(ew4Var11.b(b3), dw4Var.b(i14));
                    iArr7[i13] = c4;
                    if (dw4Var.g) {
                        iArr7[i13] = dw4Var.c(c4, b3);
                    }
                }
                for (int i16 = 0; i16 < iArr3.length; i16++) {
                    int length4 = iArr.length - 1;
                    int i17 = iArr3[i16];
                    if (i17 != 0) {
                        int i18 = length4 - dw4Var.b[i17];
                        if (i18 >= 0) {
                            iArr[i18] = iArr[i18] ^ iArr7[i16];
                        } else {
                            throw new Exception("Bad error location");
                        }
                    } else {
                        vr8.c();
                        return 0;
                    }
                }
                return iArr3.length;
            }
            throw new Exception("sigmaTilde(0) was zero");
        }
        vr8.c();
        return 0;
    }

    @Override
    public final void o(boolean z, float f) {
        nrb nrbVar = (nrb) this.b;
        nrbVar.e.C0(Math.round((nrbVar.b * f) + 0.0f), false);
    }

    @Override
    public final boolean o0(bd2 bd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void o1(int i, int i2) {
        uj9 uj9Var;
        cl9 cl9Var = ((pi9) this.b).T;
        if (cl9Var != null && (uj9Var = cl9Var.a.R3) != null) {
            uj9Var.f(i, i2);
        }
    }

    public final void o2(ha haVar) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        byte b = haVar.a;
        if (b != 1) {
            if (b != 2) {
                if (b != 4) {
                    if (b != 8) {
                        return;
                    }
                    recyclerView.y.W(recyclerView, haVar.b, haVar.d);
                    return;
                }
                recyclerView.y.Z(recyclerView, haVar.b, haVar.d, haVar.c);
                return;
            }
            recyclerView.y.X(recyclerView, haVar.b, haVar.d);
            return;
        }
        recyclerView.y.U(recyclerView, haVar.b, haVar.d);
    }

    @Override
    public final void p(int i) {
        rxc rxcVar = (rxc) this.b;
        if (!rxcVar.r && i == rxcVar.K) {
            rxcVar.j0(rxcVar.O.getText().toString().trim());
        }
    }

    @Override
    public final void p0() {
        switch (this.a) {
            case 6:
                xm9 xm9Var = (xm9) this.b;
                xm9Var.k0(xm9Var.b0);
                return;
            default:
                ((hdc) this.b).h.c(true);
                return;
        }
    }

    public final void p2(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int S = recyclerView.e.S();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < S; i6++) {
            View R = recyclerView.e.R(i6);
            xa9 V = RecyclerView.V(R);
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
                ((ja9) R.getLayoutParams()).c = true;
            }
        }
        vi2 vi2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) vi2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            xa9 xa9Var = (xa9) arrayList2.get(size);
            if (xa9Var != null && (i3 = xa9Var.c) >= i && i3 < i5) {
                xa9Var.a(2);
                vi2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    @Override
    public final void q1(bd2 bd2Var, int i) {
        vtb vtbVar = (vtb) this.b;
        bab babVar = vtbVar.E;
        if (vtbVar.a()) {
            vtbVar.y = 2;
            bd2Var.invalidate();
            hm.r(babVar);
            hm.d3(babVar, 5000L);
        }
    }

    public final void q2(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int S = recyclerView.e.S();
        for (int i3 = 0; i3 < S; i3++) {
            xa9 V = RecyclerView.V(recyclerView.e.R(i3));
            if (V != null && !V.r() && V.c >= i) {
                V.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            xa9 xa9Var = (xa9) arrayList.get(i4);
            if (xa9Var != null && xa9Var.c >= i) {
                xa9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override
    public final void r(View view, float f, float f2) {
        byte b = this.a;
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
        int S = recyclerView.e.S();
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
        for (int i11 = 0; i11 < S; i11++) {
            xa9 V = RecyclerView.V(recyclerView.e.R(i11));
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
            xa9 xa9Var = (xa9) arrayList.get(i12);
            if (xa9Var != null && (i8 = xa9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    xa9Var.n(i2 - i, false);
                } else {
                    xa9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override
    public final boolean s0(bd2 bd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final void t0(String str, long j, long j2, long j3) {
        old oldVar = (old) this.b;
        try {
            oldVar.a(new xkd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            hg6 hg6Var = nc9.k;
            Log.e(hg6Var.a, hg6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = oldVar.q.i.iterator();
        while (it.hasNext()) {
            ((mc9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override
    public final void t1(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
        vtb vtbVar = (vtb) this.b;
        bab babVar = vtbVar.E;
        if (vtbVar.a()) {
            vtbVar.y = 2;
            hm.r(babVar);
            hm.d3(babVar, 5000L);
        }
    }

    public final void t2(int i) {
        boolean z;
        TLRPC.TL_exportedNoPaidMessagesToken c;
        m29 m29Var = ((i29) this.b).e;
        if (m29Var != null && m29Var.d != i) {
            boolean z2 = true;
            byte b = i;
            b = i;
            if (m29Var.c.d && i == 2) {
                b = 1;
            }
            m29Var.d = b;
            SharedPreferences.Editor edit = m29Var.f().edit();
            if (m29Var.d == 2) {
                z = true;
            } else {
                z = false;
            }
            edit.putBoolean("qrNoPaidPermanent", z).apply();
            byte b2 = m29Var.d;
            if (b2 == 0) {
                if (m29Var.n != 0) {
                    ConnectionsManager.getInstance(m29Var.a).cancelRequest(m29Var.n, true);
                    m29Var.n = 0;
                    return;
                }
                return;
            }
            if (b2 == 2 && (c = m29Var.c()) != null) {
                m29Var.f = c;
                m29Var.b.setFreeLink(m29Var.d(c));
            }
            if (m29Var.d != 1) {
                z2 = false;
            }
            m29Var.n(false, z2);
        }
    }

    @Override
    public final void u1(bd2 bd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m11.u(bd2Var.getContext(), str);
    }

    @Override
    public final void v(cu2 cu2Var) {
        kbd kbdVar = (kbd) this.b;
        ReentrantLock reentrantLock = kbdVar.o;
        reentrantLock.lock();
        try {
            kbdVar.l = cu2Var;
            kbdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void w(nc6 nc6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 12:
                return;
            default:
                s08 s08Var = (s08) nc6Var;
                g5b g5bVar = (g5b) this.b;
                if (g5bVar.j) {
                    ic6 a = g5b.a(s08Var, j, j2);
                    kq kqVar = g5bVar.f;
                    kqVar.getClass();
                    kqVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean w0(bd2 bd2Var) {
        return false;
    }

    @Override
    public final boolean w1() {
        return false;
    }

    @Override
    public final void x0() {
        switch (this.a) {
            case 6:
                xm9 xm9Var = (xm9) this.b;
                xm9Var.k0(null);
                xm9Var.b0 = null;
                return;
            default:
                ((hdc) this.b).h.c(false);
                return;
        }
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final void z0(int i) {
        cu2 cu2Var;
        kbd kbdVar = (kbd) this.b;
        ReentrantLock reentrantLock = kbdVar.o;
        reentrantLock.lock();
        try {
            if (!kbdVar.n && (cu2Var = kbdVar.m) != null && cu2Var.c()) {
                kbdVar.n = true;
                kbdVar.e.onConnectionSuspended(i);
            } else {
                kbdVar.n = false;
                kbdVar.b.z0(i);
                kbdVar.m = null;
                kbdVar.l = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public e29(byte b) {
        this.a = b;
    }

    public e29(Object obj, byte b) {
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
    public final void q() {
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
    public final void A(bd2 bd2Var) {
    }

    @Override
    public final void C0(bd2 bd2Var) {
    }

    @Override
    public final void E1(float f) {
    }

    @Override
    public final void F0(int i) {
    }

    @Override
    public final void G(bd2 bd2Var) {
    }

    @Override
    public final void G1(bd2 bd2Var) {
    }

    @Override
    public final void H0(float f) {
    }

    @Override
    public final void I1(bd2 bd2Var) {
    }

    @Override
    public final void J(Bundle bundle) {
    }

    @Override
    public final void J0(bd2 bd2Var) {
    }

    @Override
    public final void N0(bd2 bd2Var) {
    }

    @Override
    public final void N1(bd2 bd2Var) {
    }

    @Override
    public final void O(bd2 bd2Var) {
    }

    @Override
    public final void P1(float f) {
    }

    @Override
    public final void Q(bd2 bd2Var) {
    }

    @Override
    public final void T(s67 s67Var) {
    }

    @Override
    public final void T0(bd2 bd2Var) {
    }

    @Override
    public final void X0(bd2 bd2Var) {
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Z0(bd2 bd2Var) {
    }

    @Override
    public final void Z1(float f) {
    }

    @Override
    public final void c1(long j) {
    }

    @Override
    public final void d0(s67 s67Var) {
    }

    @Override
    public final void e1(boolean z) {
    }

    @Override
    public final void e2(bd2 bd2Var) {
    }

    @Override
    public final void f(int i) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void g2(long j) {
    }

    @Override
    public final void h1(bd2 bd2Var) {
    }

    @Override
    public final void j0(bd2 bd2Var) {
    }

    @Override
    public final void k(bd2 bd2Var) {
    }

    @Override
    public final void m0(float f) {
    }

    @Override
    public final void m2(bd2 bd2Var) {
    }

    @Override
    public final void n1(p67 p67Var) {
    }

    @Override
    public final void s(float f) {
    }

    @Override
    public final void s1(float f) {
    }

    @Override
    public final void v0(boolean z) {
    }

    @Override
    public final void v1(bd2 bd2Var) {
    }

    @Override
    public final void y(float f) {
    }

    private final void s2(float f, float f2) {
    }

    @Override
    public final void A0(bd2 bd2Var, boolean z) {
    }

    @Override
    public final void B0(float f, int i) {
    }

    @Override
    public final void C(long j, boolean z) {
    }

    @Override
    public final void I0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(bd2 bd2Var, z58 z58Var) {
    }

    @Override
    public final void O1(float f, int i) {
    }

    @Override
    public final void U(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void b2(int i, long j) {
    }

    @Override
    public final void h0(bd2 bd2Var, int i) {
    }

    @Override
    public final void l0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(bd2 bd2Var, boolean z) {
    }

    @Override
    public final void p1(float f, int i) {
    }

    @Override
    public final void u0(bd2 bd2Var, long j) {
    }

    @Override
    public final void y1(bd2 bd2Var, ir0 ir0Var) {
    }

    private final void A2(View view, float f, float f2) {
    }

    private final void B2(View view, float f, float f2) {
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
    public final void F(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(bd2 bd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(bd2 bd2Var, float f, float f2) {
    }

    @Override
    public final void L(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a2(bd2 bd2Var, float f, float f2) {
    }

    @Override
    public final void f1(bd2 bd2Var, float f, float f2) {
    }

    @Override
    public final void h2(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(bd2 bd2Var, int i, int i2) {
    }

    @Override
    public final void r1(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void u(bd2 bd2Var, float f, float f2) {
    }

    @Override
    public final void x1(cu2 cu2Var, ap apVar, boolean z) {
    }

    private final void u2(nc6 nc6Var, long j, long j2, boolean z) {
    }

    private final void v2(nc6 nc6Var, long j, long j2, int i) {
    }

    @Override
    public final void W(bd2 bd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void m(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(bd2 bd2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void z(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void U0(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void b1(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void T1(bd2 bd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
