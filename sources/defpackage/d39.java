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
public final class d39 implements yi9, lj2, on4, i09, tc6, bwb, l2a, zb2, j47, iz9, t3d, vad, ebd, hd9, nid, fa6 {
    public final byte a;
    public Object b;

    public d39(h44 h44Var) {
        this.a = (byte) 1;
        this.b = (kod) h44Var.b;
    }

    @Override
    public final boolean A1(hm hmVar) {
        return false;
    }

    @Override
    public final boolean B(l47 l47Var, MenuItem menuItem) {
        return false;
    }

    @Override
    public final void B1() {
        zl9 zl9Var = ((nj9) this.b).T;
        if (zl9Var != null) {
            em9 em9Var = zl9Var.a;
            rk9 rk9Var = em9Var.R3;
            if (rk9Var != null) {
                rk9Var.g();
            }
            em9Var.p3.onContentChanged();
        }
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final ik6 D0() {
        return null;
    }

    @Override
    public final void D1(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final boolean E(fc2 fc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final ypb E0() {
        zl9 zl9Var = ((nj9) this.b).T;
        if (zl9Var == null) {
            return null;
        }
        return zl9Var.a.getTextSelectionHelper();
    }

    @Override
    public final boolean G0(fc2 fc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void H(fc2 fc2Var, int i, float f, float f2, boolean z) {
        qub qubVar = (qub) this.b;
        qbb qbbVar = qubVar.E;
        if (qubVar.a()) {
            qubVar.y = 0;
            fc2Var.invalidate();
            hl.r(qbbVar);
            hl.e3(qbbVar, 5000L);
        }
    }

    @Override
    public final void H1() {
        xad xadVar = (xad) this.b;
        Iterator it = ((js) xadVar.f.values()).iterator();
        while (it.hasNext()) {
            ((v15) it.next()).c();
        }
        xadVar.o.G = Collections.EMPTY_SET;
    }

    @Override
    public final void I(float f, float f2) {
        wo9 wo9Var;
        zb2 zb2Var;
        switch (this.a) {
            case 6:
                un9 un9Var = (un9) this.b;
                tn9 tn9Var = un9Var.d0;
                if (tn9Var != null && (zb2Var = (wo9Var = un9Var.a).F) != null) {
                    zb2Var.I0(wo9Var.E, tn9Var.c);
                    return;
                }
                return;
            default:
                Runnable runnable = ((dec) this.b).j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final nh8 J1() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void L0(CharSequence charSequence) {
        zl9 zl9Var = ((nj9) this.b).T;
        if (zl9Var != null && charSequence != null && charSequence.length() > 0) {
            zl9Var.a.x4(charSequence.toString());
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
    public final String M0(fc2 fc2Var) {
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
    public final int P(fc2 fc2Var) {
        return 0;
    }

    @Override
    public final boolean P0(fc2 fc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final void Q1(l47 l47Var) {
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
        ea6 ea6Var;
        i25 i25Var = (i25) obj;
        qx qxVar = ((kvd) this.b).b;
        synchronized (qxVar) {
            qxVar.b = false;
            ea6Var = ((ga6) qxVar.c).b;
        }
        if (ea6Var != null) {
            ((sb4) qxVar.d).c(ea6Var, 2441);
        }
    }

    @Override
    public final void R0(wc6 wc6Var, long j, long j2, int i) {
        switch (this.a) {
            case 12:
                return;
            default:
                n18 n18Var = (n18) wc6Var;
                f6b f6bVar = (f6b) this.b;
                if (f6bVar.j) {
                    rc6 a = f6b.a(n18Var, j, j2);
                    kp kpVar = f6bVar.f;
                    kpVar.getClass();
                    kpVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean R1(a77 a77Var) {
        return true;
    }

    @Override
    public final lv1 S() {
        return null;
    }

    @Override
    public final xpb S0() {
        return (nj9) this.b;
    }

    @Override
    public final boolean T0(float f, float f2) {
        switch (this.a) {
            case 6:
                un9 un9Var = (un9) this.b;
                tn9 j0 = un9Var.j0(f, f2);
                j0 = (j0 == null || j0.b) ? null : null;
                un9Var.d0 = j0;
                if (j0 != null) {
                    return true;
                }
                return false;
            default:
                int M = hl.M(9.0f);
                RectF rectF = ((dec) this.b).g;
                float f3 = -M;
                rectF.inset(f3, f3);
                boolean contains = rectF.contains(f, f2);
                float f4 = M;
                rectF.inset(f4, f4);
                return contains;
        }
    }

    @Override
    public final boolean V1(fc2 fc2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W0(View view, float f, float f2) {
        switch (this.a) {
            case 6:
                un9 un9Var = (un9) this.b;
                if (un9Var.d0 == null) {
                    return false;
                }
                tn9 j0 = un9Var.j0(f, f2);
                tn9 tn9Var = un9Var.d0;
                if (j0 != tn9Var) {
                    return false;
                }
                wo9 wo9Var = un9Var.a;
                zb2 zb2Var = wo9Var.F;
                if (zb2Var != null) {
                    zb2Var.l0(wo9Var.E, tn9Var.c);
                }
                return true;
            default:
                return false;
        }
    }

    @Override
    public final boolean W1(fc2 fc2Var) {
        return false;
    }

    @Override
    public final void X(boolean z, float f) {
        ((b8b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override
    public final mk0 X0() {
        return ((nj9) this.b).a;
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
    public final ik6 Z0() {
        return null;
    }

    @Override
    public final void a() {
        xad xadVar = (xad) this.b;
        ReentrantLock reentrantLock = xadVar.a;
        reentrantLock.lock();
        try {
            xadVar.m = new pad(xadVar, xadVar.j, xadVar.k, xadVar.d, xadVar.l, reentrantLock, xadVar.c);
            xadVar.m.H1();
            xadVar.b.signalAll();
        } finally {
            xadVar.a.unlock();
        }
    }

    @Override
    public final CharacterStyle a0(fc2 fc2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 26:
                a58 a58Var = (a58) obj3;
                cfd cfdVar = (cfd) obj;
                Bundle B = cfdVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                ted tedVar = new ted((TaskCompletionSource) obj2, (byte) 0);
                try {
                    bmf bmfVar = (bmf) cfdVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = gqd.a;
                    obtain.writeInt(1);
                    a58Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(tedVar);
                    bmfVar.a.transact(19, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    tedVar.R(Status.h, null);
                    return;
                }
            default:
                fcf fcfVar = (fcf) ((xwd) obj).k();
                ntd ntdVar = new ntd((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = fcfVar.R();
                int i2 = xpd.a;
                R.writeInt(1);
                ((wf6) obj3).writeToParcel(R, 0);
                xpd.c(R, ntdVar);
                R.writeString(null);
                fcfVar.V(R, 63);
                return;
        }
    }

    @Override
    public final boolean b() {
        return ((qub) this.b).a();
    }

    @Override
    public final void b0(java.lang.String r13, long r14, int r16, defpackage.zhd r17, long r18, long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d39.b0(java.lang.String, long, int, zhd, long, long):void");
    }

    @Override
    public final jg0 c(jg0 jg0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override
    public final boolean c0() {
        return ((qub) this.b).a();
    }

    @Override
    public final uc6 c2(wc6 wc6Var, long j, long j2, IOException iOException, int i) {
        int i2;
        long j3;
        switch (this.a) {
            case 12:
                ((r63) this.b).a.y(iOException);
                return wz6.y;
            default:
                n18 n18Var = (n18) wc6Var;
                uc6 uc6Var = wz6.y;
                f6b f6bVar = (f6b) this.b;
                if (f6bVar.j) {
                    if (iOException instanceof qk5) {
                        i2 = ((qk5) iOException).c;
                    } else {
                        i2 = Integer.MAX_VALUE;
                    }
                    boolean z = false;
                    if (i2 == 410) {
                        wz6 wz6Var = f6bVar.i;
                        wz6Var.getClass();
                        wz6Var.c0(null);
                        ukb ukbVar = f6bVar.h;
                        ukbVar.getClass();
                        ukbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) n18Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    xjd.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            d6b d6bVar = f6bVar.g;
                            if (d6bVar != null) {
                                long j4 = d6bVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    if (j3 != -9223372036854775807L) {
                        ukb ukbVar2 = f6bVar.h;
                        ukbVar2.getClass();
                        ukbVar2.a.postDelayed(new e6b(f6bVar, (byte) 1), j3);
                    } else {
                        z = true;
                    }
                    f6bVar.c.e(new x68(this, iOException, z));
                    rc6 a = f6b.a(n18Var, j, j2);
                    kp kpVar = f6bVar.f;
                    kpVar.getClass();
                    kpVar.s(a, 8, iOException, z);
                }
                return uc6Var;
        }
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) qy0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override
    public final boolean d1() {
        zl9 zl9Var = ((nj9) this.b).T;
        if (zl9Var != null && zl9Var.a.Y4()) {
            return true;
        }
        return false;
    }

    @Override
    public final void e(tj9 tj9Var) {
        zl9 zl9Var = ((nj9) this.b).T;
        if (zl9Var != null) {
            em9 em9Var = zl9Var.a;
            em9Var.l4(tj9Var);
            em9Var.p3.u(tj9Var, true);
        }
    }

    @Override
    public final boolean e0() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void f0(wc6 wc6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 12:
                r63 r63Var = (r63) this.b;
                synchronized (lmd.b) {
                    z = lmd.c;
                }
                if (!z) {
                    r63Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
                r63Var.a();
                return;
            default:
                n18 n18Var = (n18) wc6Var;
                if (((f6b) this.b).j) {
                    d6b d6bVar = (d6b) n18Var.f;
                    d6bVar.getClass();
                    f6b f6bVar = (f6b) this.b;
                    f6bVar.g = d6bVar;
                    f6bVar.c.e(new u0b(this, d6bVar, (byte) 3));
                    f6b f6bVar2 = (f6b) this.b;
                    Uri uri = f6bVar2.d;
                    uri.getClass();
                    Uri uri2 = d6bVar.c;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        if (uri3 != null && w6f.a(uri3)[0] != -1) {
                            uri = uri2;
                        } else {
                            uri = w6f.d(uri.toString(), uri2.toString());
                        }
                    }
                    f6bVar2.d = uri;
                    long j3 = d6bVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    ukb ukbVar = ((f6b) this.b).h;
                    ukbVar.getClass();
                    ukbVar.a.postDelayed(new e6b((f6b) this.b, (byte) 0), j3);
                    rc6 a = f6b.a(n18Var, j, j2);
                    kp kpVar = ((f6b) this.b).f;
                    kpVar.getClass();
                    kpVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void f2() {
        zl9 zl9Var = ((nj9) this.b).T;
        if (zl9Var != null) {
            zl9Var.a.Z3();
        }
    }

    @Override
    public final void g(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void g1(Bundle bundle) {
        qcd qcdVar = (qcd) this.b;
        ReentrantLock reentrantLock = qcdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = qcdVar.k;
            if (bundle2 == null) {
                qcdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            qcdVar.l = gt2.f;
            qcdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final Object mo8get() {
        return new ida((sda) ((i09) this.b).mo8get());
    }

    @Override
    public final CharSequence getContentDescription() {
        isb isbVar = (isb) this.b;
        return String.valueOf(Math.round((isbVar.a.getProgress() * isbVar.b) + 0.0f));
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
        return ((isb) this.b).b;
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
    public final java.lang.Object j(defpackage.pn4 r5, defpackage.kx2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d39.j(pn4, kx2):java.lang.Object");
    }

    @Override
    public final boolean j1(a77 a77Var) {
        return dp1.a(a77Var);
    }

    @Override
    public final boolean j2(fc2 fc2Var, a77 a77Var) {
        return false;
    }

    @Override
    public final boolean k0(fc2 fc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(fc2 fc2Var, int i) {
        if (i == ((qub) this.b).y) {
            return true;
        }
        return false;
    }

    @Override
    public final void l(float f, float f2) {
        switch (this.a) {
            case 6:
                un9 un9Var = (un9) this.b;
                tn9 j0 = un9Var.j0(f, f2);
                tn9 tn9Var = un9Var.d0;
                if (j0 != tn9Var) {
                    tn9Var = null;
                }
                un9Var.m0(tn9Var);
                return;
            default:
                return;
        }
    }

    @Override
    public final zpb l2() {
        return null;
    }

    @Override
    public final boolean m1() {
        return true;
    }

    @Override
    public final void n() {
        nj9 nj9Var = (nj9) this.b;
        zl9 zl9Var = nj9Var.T;
        if (zl9Var != null) {
            zl9Var.a.W3(nj9Var.a);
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
                        vd8.d();
                        return 0;
                    }
                }
                return iArr3.length;
            }
            throw new Exception("sigmaTilde(0) was zero");
        }
        vd8.d();
        return 0;
    }

    @Override
    public final void o(boolean z, float f) {
        isb isbVar = (isb) this.b;
        isbVar.e.B0(Math.round((isbVar.b * f) + 0.0f), false);
    }

    @Override
    public final boolean o0(fc2 fc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void o1(int i, int i2) {
        rk9 rk9Var;
        zl9 zl9Var = ((nj9) this.b).T;
        if (zl9Var != null && (rk9Var = zl9Var.a.R3) != null) {
            rk9Var.f(i, i2);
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
        syc sycVar = (syc) this.b;
        if (!sycVar.r && i == sycVar.K) {
            sycVar.i0(sycVar.O.getText().toString().trim());
        }
    }

    @Override
    public final void p0() {
        switch (this.a) {
            case 6:
                un9 un9Var = (un9) this.b;
                un9Var.m0(un9Var.d0);
                return;
            default:
                ((dec) this.b).h.c(true);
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
            ub9 V = RecyclerView.V(R);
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
                ((gb9) R.getLayoutParams()).c = true;
            }
        }
        xh2 xh2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) xh2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ub9 ub9Var = (ub9) arrayList2.get(size);
            if (ub9Var != null && (i3 = ub9Var.c) >= i && i3 < i5) {
                ub9Var.a(2);
                xh2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    @Override
    public final void q1(fc2 fc2Var, int i) {
        qub qubVar = (qub) this.b;
        qbb qbbVar = qubVar.E;
        if (qubVar.a()) {
            qubVar.y = 2;
            fc2Var.invalidate();
            hl.r(qbbVar);
            hl.e3(qbbVar, 5000L);
        }
    }

    public final void q2(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int S = recyclerView.e.S();
        for (int i3 = 0; i3 < S; i3++) {
            ub9 V = RecyclerView.V(recyclerView.e.R(i3));
            if (V != null && !V.r() && V.c >= i) {
                V.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ub9 ub9Var = (ub9) arrayList.get(i4);
            if (ub9Var != null && ub9Var.c >= i) {
                ub9Var.n(i2, true);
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
            ub9 V = RecyclerView.V(recyclerView.e.R(i11));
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
            ub9 ub9Var = (ub9) arrayList.get(i12);
            if (ub9Var != null && (i8 = ub9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    ub9Var.n(i2 - i, false);
                } else {
                    ub9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override
    public final boolean s0(fc2 fc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final void t0(String str, long j, long j2, long j3) {
        umd umdVar = (umd) this.b;
        try {
            umdVar.a(new dmd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            rg6 rg6Var = kd9.k;
            Log.e(rg6Var.a, rg6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = umdVar.q.i.iterator();
        while (it.hasNext()) {
            ((jd9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override
    public final void t1(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
        qub qubVar = (qub) this.b;
        qbb qbbVar = qubVar.E;
        if (qubVar.a()) {
            qubVar.y = 2;
            hl.r(qbbVar);
            hl.e3(qbbVar, 5000L);
        }
    }

    public final void t2(int i) {
        boolean z;
        TLRPC.TL_exportedNoPaidMessagesToken c;
        l39 l39Var = ((h39) this.b).e;
        if (l39Var != null && l39Var.d != i) {
            boolean z2 = true;
            byte b = i;
            b = i;
            if (l39Var.c.d && i == 2) {
                b = 1;
            }
            l39Var.d = b;
            SharedPreferences.Editor edit = l39Var.f().edit();
            if (l39Var.d == 2) {
                z = true;
            } else {
                z = false;
            }
            edit.putBoolean("qrNoPaidPermanent", z).apply();
            byte b2 = l39Var.d;
            if (b2 == 0) {
                if (l39Var.n != 0) {
                    ConnectionsManager.getInstance(l39Var.a).cancelRequest(l39Var.n, true);
                    l39Var.n = 0;
                    return;
                }
                return;
            }
            if (b2 == 2 && (c = l39Var.c()) != null) {
                l39Var.f = c;
                l39Var.b.setFreeLink(l39Var.d(c));
            }
            if (l39Var.d != 1) {
                z2 = false;
            }
            l39Var.n(false, z2);
        }
    }

    @Override
    public final void u1(fc2 fc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(fc2Var.getContext(), str);
    }

    @Override
    public final void v(gt2 gt2Var) {
        qcd qcdVar = (qcd) this.b;
        ReentrantLock reentrantLock = qcdVar.o;
        reentrantLock.lock();
        try {
            qcdVar.l = gt2Var;
            qcdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void w(wc6 wc6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 12:
                return;
            default:
                n18 n18Var = (n18) wc6Var;
                f6b f6bVar = (f6b) this.b;
                if (f6bVar.j) {
                    rc6 a = f6b.a(n18Var, j, j2);
                    kp kpVar = f6bVar.f;
                    kpVar.getClass();
                    kpVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean w0(fc2 fc2Var) {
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
                un9 un9Var = (un9) this.b;
                un9Var.m0(null);
                un9Var.d0 = null;
                return;
            default:
                ((dec) this.b).h.c(false);
                return;
        }
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final void z0(int i) {
        gt2 gt2Var;
        qcd qcdVar = (qcd) this.b;
        ReentrantLock reentrantLock = qcdVar.o;
        reentrantLock.lock();
        try {
            if (!qcdVar.n && (gt2Var = qcdVar.m) != null && gt2Var.c()) {
                qcdVar.n = true;
                qcdVar.e.onConnectionSuspended(i);
            } else {
                qcdVar.n = false;
                qcdVar.b.z0(i);
                qcdVar.m = null;
                qcdVar.l = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public d39(byte b) {
        this.a = b;
    }

    public d39(Object obj, byte b) {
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
    public final void A(fc2 fc2Var) {
    }

    @Override
    public final void C0(fc2 fc2Var) {
    }

    @Override
    public final void E1(float f) {
    }

    @Override
    public final void F0(int i) {
    }

    @Override
    public final void G(fc2 fc2Var) {
    }

    @Override
    public final void G1(fc2 fc2Var) {
    }

    @Override
    public final void H0(float f) {
    }

    @Override
    public final void I1(fc2 fc2Var) {
    }

    @Override
    public final void J(Bundle bundle) {
    }

    @Override
    public final void J0(fc2 fc2Var) {
    }

    @Override
    public final void N0(fc2 fc2Var) {
    }

    @Override
    public final void N1(fc2 fc2Var) {
    }

    @Override
    public final void O(fc2 fc2Var) {
    }

    @Override
    public final void P1(float f) {
    }

    @Override
    public final void Q(fc2 fc2Var) {
    }

    @Override
    public final void T(a77 a77Var) {
    }

    @Override
    public final void U0(fc2 fc2Var) {
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(fc2 fc2Var) {
    }

    @Override
    public final void Z1(float f) {
    }

    @Override
    public final void a1(fc2 fc2Var) {
    }

    @Override
    public final void b1(long j) {
    }

    @Override
    public final void d0(a77 a77Var) {
    }

    @Override
    public final void e1(boolean z) {
    }

    @Override
    public final void e2(fc2 fc2Var) {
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
    public final void h1(fc2 fc2Var) {
    }

    @Override
    public final void j0(fc2 fc2Var) {
    }

    @Override
    public final void k(fc2 fc2Var) {
    }

    @Override
    public final void m0(float f) {
    }

    @Override
    public final void m2(fc2 fc2Var) {
    }

    @Override
    public final void n1(x67 x67Var) {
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
    public final void v1(fc2 fc2Var) {
    }

    @Override
    public final void y(float f) {
    }

    private final void s2(float f, float f2) {
    }

    @Override
    public final void A0(fc2 fc2Var, boolean z) {
    }

    @Override
    public final void B0(float f, int i) {
    }

    @Override
    public final void C(long j, boolean z) {
    }

    @Override
    public final void I0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(fc2 fc2Var, x68 x68Var) {
    }

    @Override
    public final void O1(float f, int i) {
    }

    @Override
    public final void U(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void b2(int i, long j) {
    }

    @Override
    public final void h0(fc2 fc2Var, int i) {
    }

    @Override
    public final void l0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(fc2 fc2Var, boolean z) {
    }

    @Override
    public final void p1(float f, int i) {
    }

    @Override
    public final void u0(fc2 fc2Var, long j) {
    }

    @Override
    public final void y1(fc2 fc2Var, iq0 iq0Var) {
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
    public final void F(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(fc2 fc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(fc2 fc2Var, float f, float f2) {
    }

    @Override
    public final void L(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a2(fc2 fc2Var, float f, float f2) {
    }

    @Override
    public final void f1(fc2 fc2Var, float f, float f2) {
    }

    @Override
    public final void h2(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(fc2 fc2Var, int i, int i2) {
    }

    @Override
    public final void r1(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void u(fc2 fc2Var, float f, float f2) {
    }

    @Override
    public final void x1(gt2 gt2Var, zn znVar, boolean z) {
    }

    private final void u2(wc6 wc6Var, long j, long j2, boolean z) {
    }

    private final void v2(wc6 wc6Var, long j, long j2, int i) {
    }

    @Override
    public final void W(fc2 fc2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void m(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(fc2 fc2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void z(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void V0(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void c1(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void T1(fc2 fc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
