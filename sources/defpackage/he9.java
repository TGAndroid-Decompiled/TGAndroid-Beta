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
public final class he9 implements jm9, wk2, qp4, g9a, t39, bf6, yzb, w5a, kd2, s67, t2a, s7d, sed, bfd, rg9, lmd, nc6, OnCompleteListener {
    public final byte a;
    public Object b;

    public he9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean B(u67 u67Var, MenuItem menuItem) {
        return false;
    }

    @Override
    public final qm6 C0() {
        return null;
    }

    @Override
    public final boolean C1(um umVar) {
        return false;
    }

    @Override
    public final ttb D0() {
        jp9 jp9Var = ((ym9) this.b).T;
        if (jp9Var == null) {
            return null;
        }
        return jp9Var.a.getTextSelectionHelper();
    }

    @Override
    public final boolean E(qd2 qd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean F0(qd2 qd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void G1() {
        ued uedVar = (ued) this.b;
        Iterator it = ((bt) uedVar.f.values()).iterator();
        while (it.hasNext()) {
            ((c45) it.next()).c();
        }
        uedVar.o.G = Collections.EMPTY_SET;
    }

    @Override
    public final void H(qd2 qd2Var, int i, float f, float f2, boolean z) {
        myb mybVar = (myb) this.b;
        wub wubVar = mybVar.E;
        if (mybVar.a()) {
            mybVar.y = 0;
            qd2Var.invalidate();
            ul.r(wubVar);
            ul.f3(wubVar, 5000L);
        }
    }

    @Override
    public final void I(float f, float f2) {
        gs9 gs9Var;
        kd2 kd2Var;
        switch (this.a) {
            case 4:
                er9 er9Var = (er9) this.b;
                dr9 dr9Var = er9Var.d0;
                if (dr9Var != null && (kd2Var = (gs9Var = er9Var.a).F) != null) {
                    kd2Var.H0(gs9Var.E, dr9Var.c);
                    return;
                }
                return;
            default:
                Runnable runnable = ((bic) this.b).j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final void I0(CharSequence charSequence) {
        jp9 jp9Var = ((ym9) this.b).T;
        if (jp9Var != null && charSequence != null && charSequence.length() > 0) {
            jp9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final xk8 I1() {
        return null;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void K0(ef6 ef6Var, long j, long j2, int i) {
        switch (this.a) {
            case 11:
                return;
            default:
                w48 w48Var = (w48) ef6Var;
                aab aabVar = (aab) this.b;
                if (aabVar.j) {
                    ze6 a = aab.a(w48Var, j, j2);
                    cq cqVar = aabVar.f;
                    cqVar.getClass();
                    cqVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean K1(long j) {
        return false;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final stb L0() {
        return (ym9) this.b;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final String N0(qd2 qd2Var) {
        return null;
    }

    @Override
    public final int O(qd2 qd2Var) {
        return 0;
    }

    @Override
    public final String[] P0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override
    public final void P1(u67 u67Var) {
        Toolbar toolbar = (Toolbar) this.b;
        d9 d9Var = toolbar.a.K;
        if (d9Var != null && d9Var.g()) {
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
        while (it.hasNext()) {
            ((ht4) it.next()).a.t();
        }
    }

    @Override
    public final void Q(Object obj) {
        mc6 mc6Var;
        q45 q45Var = (q45) obj;
        jy jyVar = ((hzd) this.b).b;
        synchronized (jyVar) {
            jyVar.b = false;
            mc6Var = ((oc6) jyVar.c).b;
        }
        if (mc6Var != null) {
            ((wd4) jyVar.d).c(mc6Var, 2441);
        }
    }

    @Override
    public final boolean Q0(float f, float f2) {
        switch (this.a) {
            case 4:
                er9 er9Var = (er9) this.b;
                dr9 j0 = er9Var.j0(f, f2);
                j0 = (j0 == null || j0.b) ? null : null;
                er9Var.d0 = j0;
                if (j0 != null) {
                    return true;
                }
                return false;
            default:
                int M = ul.M(9.0f);
                RectF rectF = ((bic) this.b).g;
                float f3 = -M;
                rectF.inset(f3, f3);
                boolean contains = rectF.contains(f, f2);
                float f4 = M;
                rectF.inset(f4, f4);
                return contains;
        }
    }

    @Override
    public final boolean Q1(k97 k97Var) {
        return true;
    }

    @Override
    public final pw1 R() {
        return null;
    }

    @Override
    public final boolean R0(qd2 qd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean T0(View view, float f, float f2) {
        switch (this.a) {
            case 4:
                er9 er9Var = (er9) this.b;
                if (er9Var.d0 == null) {
                    return false;
                }
                dr9 j0 = er9Var.j0(f, f2);
                dr9 dr9Var = er9Var.d0;
                if (j0 != dr9Var) {
                    return false;
                }
                gs9 gs9Var = er9Var.a;
                kd2 kd2Var = gs9Var.F;
                if (kd2Var != null) {
                    kd2Var.k0(gs9Var.E, dr9Var.c);
                }
                return true;
            default:
                return false;
        }
    }

    @Override
    public final ql0 U0() {
        return ((ym9) this.b).a;
    }

    @Override
    public final boolean U1(qd2 qd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final qm6 V0() {
        return null;
    }

    @Override
    public final boolean V1(qd2 qd2Var) {
        return false;
    }

    @Override
    public final void W(boolean z, float f) {
        ((x6b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override
    public final boolean X1() {
        switch (this.a) {
            case 4:
                return true;
            default:
                return false;
        }
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(qd2 qd2Var) {
        return null;
    }

    @Override
    public final boolean Z0() {
        jp9 jp9Var = ((ym9) this.b).T;
        if (jp9Var != null && jp9Var.a.c5()) {
            return true;
        }
        return false;
    }

    @Override
    public final void a() {
        ued uedVar = (ued) this.b;
        ReentrantLock reentrantLock = uedVar.a;
        reentrantLock.lock();
        try {
            uedVar.m = new med(uedVar, uedVar.j, uedVar.k, uedVar.d, uedVar.l, reentrantLock, uedVar.c);
            uedVar.m.G1();
            uedVar.b.signalAll();
        } finally {
            uedVar.a.unlock();
        }
    }

    @Override
    public final void a0(java.lang.String r13, long r14, int r16, defpackage.wld r17, long r18, long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he9.a0(java.lang.String, long, int, wld, long, long):void");
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 25:
                l88 l88Var = (l88) obj3;
                zid zidVar = (zid) obj;
                Bundle B = zidVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                qid qidVar = new qid((TaskCompletionSource) obj2, (byte) 0);
                try {
                    ypf ypfVar = (ypf) zidVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = eud.a;
                    obtain.writeInt(1);
                    l88Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(qidVar);
                    ypfVar.a.transact(19, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    qidVar.R(Status.h, null);
                    return;
                }
            default:
                cgf cgfVar = (cgf) ((u0e) obj).k();
                lxd lxdVar = new lxd((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = cgfVar.R();
                int i2 = vtd.a;
                R.writeInt(1);
                ((ei6) obj3).writeToParcel(R, 0);
                vtd.c(R, lxdVar);
                R.writeString(null);
                cgfVar.V(R, 63);
                return;
        }
    }

    @Override
    public final boolean b() {
        return ((myb) this.b).a();
    }

    @Override
    public final boolean b0() {
        return ((myb) this.b).a();
    }

    @Override
    public final cf6 b2(ef6 ef6Var, long j, long j2, IOException iOException, int i) {
        int i2;
        long j3;
        switch (this.a) {
            case 11:
                ((j83) this.b).a.y(iOException);
                return f27.y;
            default:
                w48 w48Var = (w48) ef6Var;
                cf6 cf6Var = f27.y;
                aab aabVar = (aab) this.b;
                if (aabVar.j) {
                    if (iOException instanceof wm5) {
                        i2 = ((wm5) iOException).c;
                    } else {
                        i2 = Integer.MAX_VALUE;
                    }
                    boolean z = false;
                    if (i2 == 410) {
                        f27 f27Var = aabVar.i;
                        f27Var.getClass();
                        f27Var.f0(null);
                        oob oobVar = aabVar.h;
                        oobVar.getClass();
                        oobVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) w48Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    vnd.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            y9b y9bVar = aabVar.g;
                            if (y9bVar != null) {
                                long j4 = y9bVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    if (j3 != -9223372036854775807L) {
                        oob oobVar2 = aabVar.h;
                        oobVar2.getClass();
                        oobVar2.a.postDelayed(new z9b(aabVar, (byte) 1), j3);
                    } else {
                        z = true;
                    }
                    aabVar.c.e(new ga8(this, iOException, z));
                    ze6 a = aab.a(w48Var, j, j2);
                    cq cqVar = aabVar.f;
                    cqVar.getClass();
                    cqVar.t(a, 8, iOException, z);
                }
                return cf6Var;
        }
    }

    @Override
    public final mh0 c(mh0 mh0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) tz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override
    public final void d(en9 en9Var) {
        jp9 jp9Var = ((ym9) this.b).T;
        if (jp9Var != null) {
            op9 op9Var = jp9Var.a;
            op9Var.p4(en9Var);
            op9Var.q3.k(en9Var, true);
        }
    }

    @Override
    public final boolean d0() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void d1(Bundle bundle) {
        ngd ngdVar = (ngd) this.b;
        ReentrantLock reentrantLock = ngdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = ngdVar.k;
            if (bundle2 == null) {
                ngdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            ngdVar.l = wu2.f;
            ngdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void e0(ef6 ef6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 11:
                j83 j83Var = (j83) this.b;
                synchronized (jqd.b) {
                    z = jqd.c;
                }
                if (!z) {
                    j83Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
                j83Var.a();
                return;
            default:
                w48 w48Var = (w48) ef6Var;
                if (((aab) this.b).j) {
                    y9b y9bVar = (y9b) w48Var.f;
                    y9bVar.getClass();
                    aab aabVar = (aab) this.b;
                    aabVar.g = y9bVar;
                    aabVar.c.e(new yza(this, y9bVar, (byte) 15));
                    aab aabVar2 = (aab) this.b;
                    Uri uri = aabVar2.d;
                    uri.getClass();
                    Uri uri2 = y9bVar.c;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        if (uri3 != null && yaf.a(uri3)[0] != -1) {
                            uri = uri2;
                        } else {
                            uri = yaf.d(uri.toString(), uri2.toString());
                        }
                    }
                    aabVar2.d = uri;
                    long j3 = y9bVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    oob oobVar = ((aab) this.b).h;
                    oobVar.getClass();
                    oobVar.a.postDelayed(new z9b((aab) this.b, (byte) 0), j3);
                    ze6 a = aab.a(w48Var, j, j2);
                    cq cqVar = ((aab) this.b).f;
                    cqVar.getClass();
                    cqVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void e2() {
        jp9 jp9Var = ((ym9) this.b).T;
        if (jp9Var != null) {
            jp9Var.a.d4();
        }
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean f1() {
        return true;
    }

    @Override
    public final void g1(int i, int i2) {
        co9 co9Var;
        jp9 jp9Var = ((ym9) this.b).T;
        if (jp9Var != null && (co9Var = jp9Var.a.S3) != null) {
            co9Var.f(i, i2);
        }
    }

    @Override
    public final Object mo0get() {
        return new uga((eha) ((t39) this.b).mo0get());
    }

    @Override
    public final CharSequence getContentDescription() {
        dwb dwbVar = (dwb) this.b;
        return String.valueOf(Math.round((dwbVar.a.getProgress() * dwbVar.b) + 0.0f));
    }

    @Override
    public final long getLongPressDuration() {
        byte b = this.a;
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) tz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override
    public final int h0() {
        return ((dwb) this.b).b;
    }

    @Override
    public final boolean h2(int i) {
        return false;
    }

    @Override
    public final void i(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final boolean i2(qd2 qd2Var, k97 k97Var) {
        return false;
    }

    @Override
    public final java.lang.Object j(defpackage.rp4 r5, defpackage.bz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he9.j(rp4, bz2):java.lang.Object");
    }

    @Override
    public final boolean j0(qd2 qd2Var, boolean z) {
        return false;
    }

    @Override
    public final utb k2() {
        return null;
    }

    @Override
    public final void l(float f, float f2) {
        switch (this.a) {
            case 4:
                er9 er9Var = (er9) this.b;
                dr9 j0 = er9Var.j0(f, f2);
                dr9 dr9Var = er9Var.d0;
                if (j0 != dr9Var) {
                    dr9Var = null;
                }
                er9Var.m0(dr9Var);
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean l1() {
        return false;
    }

    @Override
    public final boolean m1(k97 k97Var) {
        return iq1.a(k97Var);
    }

    public final int m2(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        int i4;
        jy4 jy4Var = (jy4) this.b;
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
                int i8 = jy4Var.a[(jy4Var.g ? 1 : 0) + i7];
                if (i8 == 0) {
                    i4 = iArr2[iArr2.length - 1];
                } else {
                    if (i8 == 1) {
                        i3 = 0;
                        for (int i9 : iArr2) {
                            jy4 jy4Var2 = jy4.h;
                            i3 ^= i9;
                        }
                    } else {
                        i3 = iArr2[0];
                        int length2 = iArr2.length;
                        for (int i10 = 1; i10 < length2; i10++) {
                            i3 = jy4Var.c(i8, i3) ^ iArr2[i10];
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
            ky4 ky4Var = new ky4(jy4Var, iArr5);
            ky4 a = jy4Var.a(i, 1);
            ky4 ky4Var2 = jy4Var.c;
            if (a.d() >= ky4Var.d()) {
                a = ky4Var;
                ky4Var = a;
            }
            ky4 ky4Var3 = jy4Var.d;
            ky4 ky4Var4 = a;
            ky4 ky4Var5 = ky4Var;
            ky4 ky4Var6 = ky4Var4;
            ky4 ky4Var7 = ky4Var2;
            while ((ky4Var6.d() << 1) >= i) {
                if (!ky4Var6.e()) {
                    int b = jy4Var.b(ky4Var6.c(ky4Var6.d()));
                    ky4 ky4Var8 = ky4Var2;
                    while (ky4Var5.d() >= ky4Var6.d() && !ky4Var5.e()) {
                        int d = ky4Var5.d() - ky4Var6.d();
                        int c = jy4Var.c(ky4Var5.c(ky4Var5.d()), b);
                        ky4Var8 = ky4Var8.a(jy4Var.a(d, c));
                        ky4Var5 = ky4Var5.a(ky4Var6.h(d, c));
                    }
                    ky4 a2 = ky4Var8.g(ky4Var3).a(ky4Var7);
                    if (ky4Var5.d() < ky4Var6.d()) {
                        ky4 ky4Var9 = ky4Var5;
                        ky4Var5 = ky4Var6;
                        ky4Var6 = ky4Var9;
                        ky4Var7 = ky4Var3;
                        ky4Var3 = a2;
                    } else {
                        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + ky4Var5 + ", rLast: " + ky4Var6);
                    }
                } else {
                    throw new Exception("r_{i-1} was zero");
                }
            }
            int c2 = ky4Var3.c(0);
            if (c2 != 0) {
                int b2 = jy4Var.b(c2);
                ky4[] ky4VarArr = {ky4Var3.f(b2), ky4Var6.f(b2)};
                ky4 ky4Var10 = ky4VarArr[0];
                ky4 ky4Var11 = ky4VarArr[1];
                int d2 = ky4Var10.d();
                if (d2 == 1) {
                    iArr3 = new int[]{ky4Var10.c(1)};
                } else {
                    int[] iArr6 = new int[d2];
                    int i11 = 0;
                    for (int i12 = 1; i12 < jy4Var.e && i11 < d2; i12++) {
                        if (ky4Var10.b(i12) == 0) {
                            iArr6[i11] = jy4Var.b(i12);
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
                    int b3 = jy4Var.b(iArr3[i13]);
                    int i14 = 1;
                    for (int i15 = 0; i15 < length3; i15++) {
                        if (i13 != i15) {
                            int c3 = jy4Var.c(iArr3[i15], b3);
                            if ((c3 & 1) == 0) {
                                i2 = c3 | 1;
                            } else {
                                i2 = c3 & (-2);
                            }
                            i14 = jy4Var.c(i14, i2);
                        }
                    }
                    int c4 = jy4Var.c(ky4Var11.b(b3), jy4Var.b(i14));
                    iArr7[i13] = c4;
                    if (jy4Var.g) {
                        iArr7[i13] = jy4Var.c(c4, b3);
                    }
                }
                for (int i16 = 0; i16 < iArr3.length; i16++) {
                    int length4 = iArr.length - 1;
                    int i17 = iArr3[i16];
                    if (i17 != 0) {
                        int i18 = length4 - jy4Var.b[i17];
                        if (i18 >= 0) {
                            iArr[i18] = iArr[i18] ^ iArr7[i16];
                        } else {
                            throw new Exception("Bad error location");
                        }
                    } else {
                        hb8.i();
                        return 0;
                    }
                }
                return iArr3.length;
            }
            throw new Exception("sigmaTilde(0) was zero");
        }
        hb8.i();
        return 0;
    }

    @Override
    public final void n(boolean z, float f) {
        dwb dwbVar = (dwb) this.b;
        dwbVar.e.C0(Math.round((dwbVar.b * f) + 0.0f), false);
    }

    @Override
    public final boolean n0(qd2 qd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean n1(qd2 qd2Var, int i) {
        if (i == ((myb) this.b).y) {
            return true;
        }
        return false;
    }

    public final void n2(ja jaVar) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        byte b = jaVar.a;
        if (b != 1) {
            if (b != 2) {
                if (b != 4) {
                    if (b != 8) {
                        return;
                    }
                    recyclerView.y.W(recyclerView, jaVar.b, jaVar.d);
                    return;
                }
                recyclerView.y.Z(recyclerView, jaVar.b, jaVar.d, jaVar.c);
                return;
            }
            recyclerView.y.X(recyclerView, jaVar.b, jaVar.d);
            return;
        }
        recyclerView.y.U(recyclerView, jaVar.b, jaVar.d);
    }

    @Override
    public final void o() {
        ym9 ym9Var = (ym9) this.b;
        jp9 jp9Var = ym9Var.T;
        if (jp9Var != null) {
            jp9Var.a.a4(ym9Var.a);
        }
    }

    @Override
    public final void o0() {
        switch (this.a) {
            case 4:
                er9 er9Var = (er9) this.b;
                er9Var.m0(er9Var.d0);
                return;
            default:
                ((bic) this.b).h.c(true);
                return;
        }
    }

    public final void o2(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int U = recyclerView.e.U();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < U; i6++) {
            View T = recyclerView.e.T(i6);
            ef9 V = RecyclerView.V(T);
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
                ((qe9) T.getLayoutParams()).c = true;
            }
        }
        ij2 ij2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) ij2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ef9 ef9Var = (ef9) arrayList2.get(size);
            if (ef9Var != null && (i3 = ef9Var.c) >= i && i3 < i5) {
                ef9Var.a(2);
                ij2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    @Override
    public final void onComplete(Task task) {
        ((CountDownLatch) this.b).countDown();
    }

    @Override
    public final void p(int i) {
        m2d m2dVar = (m2d) this.b;
        if (!m2dVar.r && i == m2dVar.K) {
            m2dVar.j0(m2dVar.O.getText().toString().trim());
        }
    }

    public final void p2(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int U = recyclerView.e.U();
        for (int i3 = 0; i3 < U; i3++) {
            ef9 V = RecyclerView.V(recyclerView.e.T(i3));
            if (V != null && !V.r() && V.c >= i) {
                V.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ef9 ef9Var = (ef9) arrayList.get(i4);
            if (ef9Var != null && ef9Var.c >= i) {
                ef9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    public final void q2(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int U = recyclerView.e.U();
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
        for (int i11 = 0; i11 < U; i11++) {
            ef9 V = RecyclerView.V(recyclerView.e.T(i11));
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
            ef9 ef9Var = (ef9) arrayList.get(i12);
            if (ef9Var != null && (i8 = ef9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    ef9Var.n(i2 - i, false);
                } else {
                    ef9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final boolean r0(qd2 qd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void r1() {
        jp9 jp9Var = ((ym9) this.b).T;
        if (jp9Var != null) {
            op9 op9Var = jp9Var.a;
            co9 co9Var = op9Var.S3;
            if (co9Var != null) {
                co9Var.g();
            }
            op9Var.q3.onContentChanged();
        }
    }

    @Override
    public final void s0(String str, long j, long j2, long j3) {
        sqd sqdVar = (sqd) this.b;
        try {
            sqdVar.a(new bqd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            zi6 zi6Var = vg9.k;
            Log.e(zi6Var.a, zi6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = sqdVar.q.i.iterator();
        while (it.hasNext()) {
            ((ug9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override
    public final boolean s1(int i) {
        return true;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final void t1(qd2 qd2Var, int i) {
        myb mybVar = (myb) this.b;
        wub wubVar = mybVar.E;
        if (mybVar.a()) {
            mybVar.y = 2;
            qd2Var.invalidate();
            ul.r(wubVar);
            ul.f3(wubVar, 5000L);
        }
    }

    @Override
    public final void v(wu2 wu2Var) {
        ngd ngdVar = (ngd) this.b;
        ReentrantLock reentrantLock = ngdVar.o;
        reentrantLock.lock();
        try {
            ngdVar.l = wu2Var;
            ngdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean v0(qd2 qd2Var) {
        return false;
    }

    @Override
    public final void v1(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
        myb mybVar = (myb) this.b;
        wub wubVar = mybVar.E;
        if (mybVar.a()) {
            mybVar.y = 2;
            ul.r(wubVar);
            ul.f3(wubVar, 5000L);
        }
    }

    @Override
    public final void w(ef6 ef6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 11:
                return;
            default:
                w48 w48Var = (w48) ef6Var;
                aab aabVar = (aab) this.b;
                if (aabVar.j) {
                    ze6 a = aab.a(w48Var, j, j2);
                    cq cqVar = aabVar.f;
                    cqVar.getClass();
                    cqVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void w0() {
        switch (this.a) {
            case 4:
                er9 er9Var = (er9) this.b;
                er9Var.m0(null);
                er9Var.d0 = null;
                return;
            default:
                ((bic) this.b).h.c(false);
                return;
        }
    }

    @Override
    public final void w1(qd2 qd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        q11.u(qd2Var.getContext(), str);
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final void y0(int i) {
        wu2 wu2Var;
        ngd ngdVar = (ngd) this.b;
        ReentrantLock reentrantLock = ngdVar.o;
        reentrantLock.lock();
        try {
            if (!ngdVar.n && (wu2Var = ngdVar.m) != null && wu2Var.c()) {
                ngdVar.n = true;
                ngdVar.e.onConnectionSuspended(i);
            } else {
                ngdVar.n = false;
                ngdVar.b.y0(i);
                ngdVar.m = null;
                ngdVar.l = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final void z1(View view, float f, float f2) {
        byte b = this.a;
    }

    public he9(byte b) {
        this.a = b;
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void R1() {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void c2() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void j2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void A(qd2 qd2Var) {
    }

    @Override
    public final void B0(qd2 qd2Var) {
    }

    @Override
    public final void D1(float f) {
    }

    @Override
    public final void E0(int i) {
    }

    @Override
    public final void F1(qd2 qd2Var) {
    }

    @Override
    public final void G(qd2 qd2Var) {
    }

    @Override
    public final void G0(float f) {
    }

    @Override
    public final void H1(qd2 qd2Var) {
    }

    @Override
    public final void J0(qd2 qd2Var) {
    }

    @Override
    public final void M1(qd2 qd2Var) {
    }

    @Override
    public final void N(qd2 qd2Var) {
    }

    @Override
    public final void O0(qd2 qd2Var) {
    }

    @Override
    public final void O1(float f) {
    }

    @Override
    public final void P(qd2 qd2Var) {
    }

    @Override
    public final void S(k97 k97Var) {
    }

    @Override
    public final void W0(qd2 qd2Var) {
    }

    @Override
    public final void W1(ArrayList arrayList) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void Y0(long j) {
    }

    @Override
    public final void Y1(float f) {
    }

    @Override
    public final void a1(qd2 qd2Var) {
    }

    @Override
    public final void b1(boolean z) {
    }

    @Override
    public final void c0(k97 k97Var) {
    }

    @Override
    public final void c1(qd2 qd2Var) {
    }

    @Override
    public final void d2(qd2 qd2Var) {
    }

    @Override
    public final void e(int i) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void f2(long j) {
    }

    @Override
    public final void h(Bundle bundle) {
    }

    @Override
    public final void i0(qd2 qd2Var) {
    }

    @Override
    public final void j1(qd2 qd2Var) {
    }

    @Override
    public final void k(qd2 qd2Var) {
    }

    @Override
    public final void k1(float f) {
    }

    @Override
    public final void l0(float f) {
    }

    @Override
    public final void l2(qd2 qd2Var) {
    }

    @Override
    public final void p1(h97 h97Var) {
    }

    @Override
    public final void s(float f) {
    }

    @Override
    public final void u0(boolean z) {
    }

    @Override
    public final void x1(qd2 qd2Var) {
    }

    @Override
    public final void y(float f) {
    }

    private final void r2(float f, float f2) {
    }

    @Override
    public final void A0(float f, int i) {
    }

    @Override
    public final void A1(qd2 qd2Var, lr0 lr0Var) {
    }

    @Override
    public final void C(long j, boolean z) {
    }

    @Override
    public final void H0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void J1(String str, String str2) {
    }

    @Override
    public final void L1(qd2 qd2Var, ga8 ga8Var) {
    }

    @Override
    public final void N1(float f, int i) {
    }

    @Override
    public final void T(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void T1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void a2(int i, long j) {
    }

    @Override
    public final void g0(qd2 qd2Var, int i) {
    }

    @Override
    public final void h1(float f, int i) {
    }

    @Override
    public final void k0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(qd2 qd2Var, boolean z) {
    }

    @Override
    public final void t0(qd2 qd2Var, long j) {
    }

    @Override
    public final void z0(qd2 qd2Var, boolean z) {
    }

    private final void u2(View view, float f, float f2) {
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
    public final void E1(qd2 qd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void F(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void K(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(qd2 qd2Var, float f, float f2) {
    }

    @Override
    public final void Z1(qd2 qd2Var, float f, float f2) {
    }

    @Override
    public final void g2(qd2 qd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void i1(qd2 qd2Var, float f, float f2) {
    }

    @Override
    public final void m0(qd2 qd2Var, int i, int i2) {
    }

    @Override
    public final void q1(wu2 wu2Var, so soVar, boolean z) {
    }

    @Override
    public final void u(qd2 qd2Var, float f, float f2) {
    }

    @Override
    public final void u1(qd2 qd2Var, boolean z, boolean z2) {
    }

    private final void s2(ef6 ef6Var, long j, long j2, boolean z) {
    }

    private final void t2(ef6 ef6Var, long j, long j2, int i) {
    }

    @Override
    public final void V(qd2 qd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void m(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void p0(qd2 qd2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void z(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void X0(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void e1(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void S1(qd2 qd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
