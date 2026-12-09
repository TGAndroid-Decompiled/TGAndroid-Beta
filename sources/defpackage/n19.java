package defpackage;

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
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
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class n19 implements bt5, dn9, al2, wp4, baa, e59, gg6, s0c, q6a, pd2, w77, o3a, m8d, lfd, ufd, vh9, end {
    public final byte a;
    public Object b;

    public n19(wl8 wl8Var) {
        this.a = (byte) 2;
        this.b = (btd) wl8Var.b;
    }

    @Override
    public final boolean A(y77 y77Var, MenuItem menuItem) {
        return false;
    }

    @Override
    public final void A0(int i) {
        bv2 bv2Var;
        hhd hhdVar = (hhd) this.b;
        ReentrantLock reentrantLock = hhdVar.o;
        reentrantLock.lock();
        try {
            if (!hhdVar.n && (bv2Var = hhdVar.m) != null && bv2Var.c()) {
                hhdVar.n = true;
                hhdVar.e.onConnectionSuspended(i);
            } else {
                hhdVar.n = false;
                hhdVar.b.A0(i);
                hhdVar.m = null;
                hhdVar.l = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean C1(bn bnVar) {
        return false;
    }

    @Override
    public final boolean D(vd2 vd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean D1(int i) {
        return true;
    }

    @Override
    public final wn6 E0() {
        return null;
    }

    @Override
    public final void E1(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final pub F0() {
        eq9 eq9Var = ((sn9) this.b).T;
        if (eq9Var == null) {
            return null;
        }
        return eq9Var.a.getTextSelectionHelper();
    }

    @Override
    public final void G(vd2 vd2Var, int i, float f, float f2, boolean z) {
        gzb gzbVar = (gzb) this.b;
        psb psbVar = gzbVar.E;
        if (gzbVar.a()) {
            gzbVar.y = 0;
            vd2Var.invalidate();
            bm.r(psbVar);
            bm.g3(psbVar, 5000L);
        }
    }

    @Override
    public final void H(float f, float f2) {
        bt9 bt9Var;
        pd2 pd2Var;
        switch (this.a) {
            case 7:
                zr9 zr9Var = (zr9) this.b;
                yr9 yr9Var = zr9Var.d0;
                if (yr9Var != null && (pd2Var = (bt9Var = zr9Var.a).F) != null) {
                    pd2Var.J0(bt9Var.E, yr9Var.c);
                    return;
                }
                return;
            default:
                Runnable runnable = ((vic) this.b).j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean H0(vd2 vd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void I1() {
        nfd nfdVar = (nfd) this.b;
        Iterator it = ((ht) nfdVar.f.values()).iterator();
        while (it.hasNext()) {
            ((h55) it.next()).c();
        }
        nfdVar.o.G = Collections.EMPTY_SET;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
        k19 k19Var = ((o19) this.b).h.H0;
        if (k19Var != null) {
            k19Var.d();
        }
    }

    @Override
    public final em8 K1() {
        return null;
    }

    @Override
    public final void L0(CharSequence charSequence) {
        eq9 eq9Var = ((sn9) this.b).T;
        if (eq9Var != null && charSequence != null && charSequence.length() > 0) {
            eq9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final boolean M1(long j) {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String N0(vd2 vd2Var) {
        return null;
    }

    @Override
    public final int P(vd2 vd2Var) {
        return 0;
    }

    @Override
    public final String[] P0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override
    public final void Q0(jg6 jg6Var, long j, long j2, int i) {
        switch (this.a) {
            case 14:
                return;
            default:
                e68 e68Var = (e68) jg6Var;
                vab vabVar = (vab) this.b;
                if (vabVar.j) {
                    eg6 a = vab.a(e68Var, j, j2);
                    jq jqVar = vabVar.f;
                    jqVar.getClass();
                    jqVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    return;
                }
                return;
        }
    }

    @Override
    public final tw1 R() {
        return null;
    }

    @Override
    public final boolean R0(vd2 vd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final void R1(y77 y77Var) {
        Toolbar toolbar = (Toolbar) this.b;
        d9 d9Var = toolbar.a.K;
        if (d9Var != null && d9Var.g()) {
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
        while (it.hasNext()) {
            ((nt4) it.next()).a.t();
        }
    }

    @Override
    public final boolean S1(pa7 pa7Var) {
        return true;
    }

    @Override
    public final oub T0() {
        return (sn9) this.b;
    }

    @Override
    public final boolean U0(float f, float f2) {
        switch (this.a) {
            case 7:
                zr9 zr9Var = (zr9) this.b;
                yr9 j0 = zr9Var.j0(f, f2);
                j0 = (j0 == null || j0.b) ? null : null;
                zr9Var.d0 = j0;
                if (j0 != null) {
                    return true;
                }
                return false;
            default:
                int M = bm.M(9.0f);
                RectF rectF = ((vic) this.b).g;
                float f3 = -M;
                rectF.inset(f3, f3);
                boolean contains = rectF.contains(f, f2);
                float f4 = M;
                rectF.inset(f4, f4);
                return contains;
        }
    }

    @Override
    public final boolean V0(View view, float f, float f2) {
        switch (this.a) {
            case 7:
                zr9 zr9Var = (zr9) this.b;
                if (zr9Var.d0 == null) {
                    return false;
                }
                yr9 j0 = zr9Var.j0(f, f2);
                yr9 yr9Var = zr9Var.d0;
                if (j0 != yr9Var) {
                    return false;
                }
                bt9 bt9Var = zr9Var.a;
                pd2 pd2Var = bt9Var.F;
                if (pd2Var != null) {
                    pd2Var.l0(bt9Var.E, yr9Var.c);
                }
                return true;
            default:
                return false;
        }
    }

    @Override
    public final void W(boolean z, float f) {
        ((u7b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override
    public final boolean W1(vd2 vd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean X1(vd2 vd2Var) {
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final vl0 Y0() {
        return ((sn9) this.b).a;
    }

    @Override
    public final CharacterStyle Z(vd2 vd2Var) {
        return null;
    }

    @Override
    public final wn6 Z0() {
        return null;
    }

    @Override
    public final boolean Z1() {
        switch (this.a) {
            case 7:
                return true;
            default:
                return false;
        }
    }

    @Override
    public final void a() {
        nfd nfdVar = (nfd) this.b;
        ReentrantLock reentrantLock = nfdVar.a;
        reentrantLock.lock();
        try {
            nfdVar.m = new ffd(nfdVar, nfdVar.j, nfdVar.k, nfdVar.d, nfdVar.l, reentrantLock, nfdVar.c);
            nfdVar.m.I1();
            nfdVar.b.signalAll();
        } finally {
            nfdVar.a.unlock();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        q98 q98Var = (q98) this.b;
        sjd sjdVar = (sjd) obj;
        Bundle B = sjdVar.B();
        B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
        jjd jjdVar = new jjd((TaskCompletionSource) obj2, (byte) 0);
        try {
            rqf rqfVar = (rqf) sjdVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
            int i = wud.a;
            obtain.writeInt(1);
            q98Var.writeToParcel(obtain, 0);
            obtain.writeInt(1);
            B.writeToParcel(obtain, 0);
            obtain.writeStrongBinder(jjdVar);
            rqfVar.a.transact(19, obtain, null, 1);
            obtain.recycle();
        } catch (RemoteException e) {
            Log.e("WalletClientImpl", "RemoteException getting payment data", e);
            Bundle bundle = Bundle.EMPTY;
            jjdVar.R(Status.h, null);
        }
    }

    @Override
    public final boolean b() {
        return ((gzb) this.b).a();
    }

    @Override
    public final void b0(java.lang.String r13, long r14, int r16, defpackage.pmd r17, long r18, long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n19.b0(java.lang.String, long, int, pmd, long, long):void");
    }

    @Override
    public final sh0 c(sh0 sh0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override
    public final boolean c0() {
        return ((gzb) this.b).a();
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) yz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override
    public final void d(yn9 yn9Var) {
        eq9 eq9Var = ((sn9) this.b).T;
        if (eq9Var != null) {
            jq9 jq9Var = eq9Var.a;
            jq9Var.p4(yn9Var);
            jq9Var.q3.m(yn9Var, true);
        }
    }

    @Override
    public final boolean d1() {
        eq9 eq9Var = ((sn9) this.b).T;
        if (eq9Var != null && eq9Var.a.c5()) {
            return true;
        }
        return false;
    }

    @Override
    public final hg6 d2(jg6 jg6Var, long j, long j2, IOException iOException, int i) {
        int i2;
        long j3;
        switch (this.a) {
            case 14:
                ((o83) this.b).a.y(iOException);
                return j37.y;
            default:
                e68 e68Var = (e68) jg6Var;
                hg6 hg6Var = j37.y;
                vab vabVar = (vab) this.b;
                if (vabVar.j) {
                    if (iOException instanceof ao5) {
                        i2 = ((ao5) iOException).c;
                    } else {
                        i2 = Integer.MAX_VALUE;
                    }
                    boolean z = false;
                    if (i2 == 410) {
                        j37 j37Var = vabVar.i;
                        j37Var.getClass();
                        j37Var.h0(null);
                        kpb kpbVar = vabVar.h;
                        kpbVar.getClass();
                        kpbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) e68Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    ood.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            tab tabVar = vabVar.g;
                            if (tabVar != null) {
                                long j4 = tabVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    if (j3 != -9223372036854775807L) {
                        kpb kpbVar2 = vabVar.h;
                        kpbVar2.getClass();
                        kpbVar2.a.postDelayed(new uab(vabVar, (byte) 1), j3);
                    } else {
                        z = true;
                    }
                    vabVar.c.e(new lb8(this, iOException, z));
                    eg6 a = vab.a(e68Var, j, j2);
                    jq jqVar = vabVar.f;
                    jqVar.getClass();
                    jqVar.t(a, 8, iOException, z);
                }
                return hg6Var;
        }
    }

    @Override
    public final boolean e0() {
        byte b = this.a;
        return true;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final void f0(jg6 jg6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 14:
                o83 o83Var = (o83) this.b;
                synchronized (crd.b) {
                    z = crd.c;
                }
                if (!z) {
                    o83Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
                o83Var.a();
                return;
            default:
                e68 e68Var = (e68) jg6Var;
                if (((vab) this.b).j) {
                    tab tabVar = (tab) e68Var.f;
                    tabVar.getClass();
                    vab vabVar = (vab) this.b;
                    vabVar.g = tabVar;
                    vabVar.c.e(new fqa(this, tabVar, (byte) 25));
                    vab vabVar2 = (vab) this.b;
                    Uri uri = vabVar2.d;
                    uri.getClass();
                    Uri uri2 = tabVar.c;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        if (uri3 != null && tbf.a(uri3)[0] != -1) {
                            uri = uri2;
                        } else {
                            uri = tbf.d(uri.toString(), uri2.toString());
                        }
                    }
                    vabVar2.d = uri;
                    long j3 = tabVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    kpb kpbVar = ((vab) this.b).h;
                    kpbVar.getClass();
                    kpbVar.a.postDelayed(new uab((vab) this.b, (byte) 0), j3);
                    eg6 a = vab.a(e68Var, j, j2);
                    jq jqVar = ((vab) this.b).f;
                    jqVar.getClass();
                    jqVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void g1(Bundle bundle) {
        hhd hhdVar = (hhd) this.b;
        ReentrantLock reentrantLock = hhdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = hhdVar.k;
            if (bundle2 == null) {
                hhdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            hhdVar.l = bv2.f;
            hhdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void g2() {
        eq9 eq9Var = ((sn9) this.b).T;
        if (eq9Var != null) {
            eq9Var.a.d4();
        }
    }

    @Override
    public final Object mo9get() {
        return new pha((zha) ((e59) this.b).mo9get());
    }

    @Override
    public final CharSequence getContentDescription() {
        ywb ywbVar = (ywb) this.b;
        return String.valueOf(Math.round((ywbVar.a.getProgress() * ywbVar.b) + 0.0f));
    }

    @Override
    public final long getLongPressDuration() {
        byte b = this.a;
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) yz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override
    public final void h(jg6 jg6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 14:
                return;
            default:
                e68 e68Var = (e68) jg6Var;
                vab vabVar = (vab) this.b;
                if (vabVar.j) {
                    eg6 a = vab.a(e68Var, j, j2);
                    jq jqVar = vabVar.f;
                    jqVar.getClass();
                    jqVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean h1() {
        return true;
    }

    @Override
    public final java.lang.Object i(defpackage.xp4 r5, defpackage.gz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n19.i(xp4, gz2):java.lang.Object");
    }

    @Override
    public final int i0() {
        return ((ywb) this.b).b;
    }

    @Override
    public final void j(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final boolean j2(int i) {
        return false;
    }

    @Override
    public final boolean k0(vd2 vd2Var, boolean z) {
        return false;
    }

    @Override
    public final void k1(int i, int i2) {
        wo9 wo9Var;
        eq9 eq9Var = ((sn9) this.b).T;
        if (eq9Var != null && (wo9Var = eq9Var.a.S3) != null) {
            wo9Var.f(i, i2);
        }
    }

    @Override
    public final boolean k2(vd2 vd2Var, pa7 pa7Var) {
        return false;
    }

    @Override
    public final void l(float f, float f2) {
        switch (this.a) {
            case 7:
                zr9 zr9Var = (zr9) this.b;
                yr9 j0 = zr9Var.j0(f, f2);
                yr9 yr9Var = zr9Var.d0;
                if (j0 != yr9Var) {
                    yr9Var = null;
                }
                zr9Var.m0(yr9Var);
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
    public final boolean m1(pa7 pa7Var) {
        return nq1.a(pa7Var);
    }

    @Override
    public final qub m2() {
        return null;
    }

    @Override
    public final void n(boolean z, float f) {
        ywb ywbVar = (ywb) this.b;
        ywbVar.e.C0(Math.round((ywbVar.b * f) + 0.0f), false);
    }

    @Override
    public final boolean n1(vd2 vd2Var, int i) {
        if (i == ((gzb) this.b).y) {
            return true;
        }
        return false;
    }

    @Override
    public final void o() {
        sn9 sn9Var = (sn9) this.b;
        eq9 eq9Var = sn9Var.T;
        if (eq9Var != null) {
            eq9Var.a.a4(sn9Var.a);
        }
    }

    @Override
    public final boolean o0(vd2 vd2Var, TLRPC.Chat chat) {
        return false;
    }

    public final int o2(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        int i4;
        ny4 ny4Var = (ny4) this.b;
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
                int i8 = ny4Var.a[(ny4Var.g ? 1 : 0) + i7];
                if (i8 == 0) {
                    i4 = iArr2[iArr2.length - 1];
                } else {
                    if (i8 == 1) {
                        i3 = 0;
                        for (int i9 : iArr2) {
                            ny4 ny4Var2 = ny4.h;
                            i3 ^= i9;
                        }
                    } else {
                        i3 = iArr2[0];
                        int length2 = iArr2.length;
                        for (int i10 = 1; i10 < length2; i10++) {
                            i3 = ny4Var.c(i8, i3) ^ iArr2[i10];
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
            oy4 oy4Var = new oy4(ny4Var, iArr5);
            oy4 a = ny4Var.a(i, 1);
            oy4 oy4Var2 = ny4Var.c;
            if (a.d() >= oy4Var.d()) {
                a = oy4Var;
                oy4Var = a;
            }
            oy4 oy4Var3 = ny4Var.d;
            oy4 oy4Var4 = a;
            oy4 oy4Var5 = oy4Var;
            oy4 oy4Var6 = oy4Var4;
            oy4 oy4Var7 = oy4Var2;
            while ((oy4Var6.d() << 1) >= i) {
                if (!oy4Var6.e()) {
                    int b = ny4Var.b(oy4Var6.c(oy4Var6.d()));
                    oy4 oy4Var8 = oy4Var2;
                    while (oy4Var5.d() >= oy4Var6.d() && !oy4Var5.e()) {
                        int d = oy4Var5.d() - oy4Var6.d();
                        int c = ny4Var.c(oy4Var5.c(oy4Var5.d()), b);
                        oy4Var8 = oy4Var8.a(ny4Var.a(d, c));
                        oy4Var5 = oy4Var5.a(oy4Var6.h(d, c));
                    }
                    oy4 a2 = oy4Var8.g(oy4Var3).a(oy4Var7);
                    if (oy4Var5.d() < oy4Var6.d()) {
                        oy4 oy4Var9 = oy4Var5;
                        oy4Var5 = oy4Var6;
                        oy4Var6 = oy4Var9;
                        oy4Var7 = oy4Var3;
                        oy4Var3 = a2;
                    } else {
                        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + oy4Var5 + ", rLast: " + oy4Var6);
                    }
                } else {
                    throw new Exception("r_{i-1} was zero");
                }
            }
            int c2 = oy4Var3.c(0);
            if (c2 != 0) {
                int b2 = ny4Var.b(c2);
                oy4[] oy4VarArr = {oy4Var3.f(b2), oy4Var6.f(b2)};
                oy4 oy4Var10 = oy4VarArr[0];
                oy4 oy4Var11 = oy4VarArr[1];
                int d2 = oy4Var10.d();
                if (d2 == 1) {
                    iArr3 = new int[]{oy4Var10.c(1)};
                } else {
                    int[] iArr6 = new int[d2];
                    int i11 = 0;
                    for (int i12 = 1; i12 < ny4Var.e && i11 < d2; i12++) {
                        if (oy4Var10.b(i12) == 0) {
                            iArr6[i11] = ny4Var.b(i12);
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
                    int b3 = ny4Var.b(iArr3[i13]);
                    int i14 = 1;
                    for (int i15 = 0; i15 < length3; i15++) {
                        if (i13 != i15) {
                            int c3 = ny4Var.c(iArr3[i15], b3);
                            if ((c3 & 1) == 0) {
                                i2 = c3 | 1;
                            } else {
                                i2 = c3 & (-2);
                            }
                            i14 = ny4Var.c(i14, i2);
                        }
                    }
                    int c4 = ny4Var.c(oy4Var11.b(b3), ny4Var.b(i14));
                    iArr7[i13] = c4;
                    if (ny4Var.g) {
                        iArr7[i13] = ny4Var.c(c4, b3);
                    }
                }
                for (int i16 = 0; i16 < iArr3.length; i16++) {
                    int length4 = iArr.length - 1;
                    int i17 = iArr3[i16];
                    if (i17 != 0) {
                        int i18 = length4 - ny4Var.b[i17];
                        if (i18 >= 0) {
                            iArr[i18] = iArr[i18] ^ iArr7[i16];
                        } else {
                            throw new Exception("Bad error location");
                        }
                    } else {
                        mc8.i();
                        return 0;
                    }
                }
                return iArr3.length;
            }
            throw new Exception("sigmaTilde(0) was zero");
        }
        mc8.i();
        return 0;
    }

    @Override
    public final void p(int i) {
        i3d i3dVar = (i3d) this.b;
        if (!i3dVar.r && i == i3dVar.K) {
            i3dVar.j0(i3dVar.O.getText().toString().trim());
        }
    }

    @Override
    public final void p0() {
        switch (this.a) {
            case 7:
                zr9 zr9Var = (zr9) this.b;
                zr9Var.m0(zr9Var.d0);
                return;
            default:
                ((vic) this.b).h.c(true);
                return;
        }
    }

    public final void p2(ja jaVar) {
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

    public final void q2(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int W = recyclerView.e.W();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < W; i6++) {
            View V = recyclerView.e.V(i6);
            ig9 V2 = RecyclerView.V(V);
            if (V2 != null && !V2.r() && (i4 = V2.c) >= i && i4 < i5) {
                V2.a(2);
                if (obj == null) {
                    V2.a(1024);
                } else if ((V2.l & 1024) == 0) {
                    if (V2.m == null) {
                        ArrayList arrayList = new ArrayList();
                        V2.m = arrayList;
                        V2.n = DesugarCollections.unmodifiableList(arrayList);
                    }
                    V2.m.add(obj);
                }
                ((uf9) V.getLayoutParams()).c = true;
            }
        }
        mj2 mj2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) mj2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ig9 ig9Var = (ig9) arrayList2.get(size);
            if (ig9Var != null && (i3 = ig9Var.c) >= i && i3 < i5) {
                ig9Var.a(2);
                mj2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    @Override
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    public final void r2(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int W = recyclerView.e.W();
        for (int i3 = 0; i3 < W; i3++) {
            ig9 V = RecyclerView.V(recyclerView.e.V(i3));
            if (V != null && !V.r() && V.c >= i) {
                V.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ig9 ig9Var = (ig9) arrayList.get(i4);
            if (ig9Var != null && ig9Var.c >= i) {
                ig9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override
    public final boolean s0(vd2 vd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final void s2(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int W = recyclerView.e.W();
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
        for (int i11 = 0; i11 < W; i11++) {
            ig9 V = RecyclerView.V(recyclerView.e.V(i11));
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
            ig9 ig9Var = (ig9) arrayList.get(i12);
            if (ig9Var != null && (i8 = ig9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    ig9Var.n(i2 - i, false);
                } else {
                    ig9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final void t0(String str, long j, long j2, long j3) {
        lrd lrdVar = (lrd) this.b;
        try {
            lrdVar.a(new uqd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            ek6 ek6Var = yh9.k;
            Log.e(ek6Var.a, ek6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = lrdVar.q.i.iterator();
        while (it.hasNext()) {
            ((xh9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override
    public final void t1(vd2 vd2Var, int i) {
        gzb gzbVar = (gzb) this.b;
        psb psbVar = gzbVar.E;
        if (gzbVar.a()) {
            gzbVar.y = 2;
            vd2Var.invalidate();
            bm.r(psbVar);
            bm.g3(psbVar, 5000L);
        }
    }

    public final void u2(int i) {
        boolean z;
        TLRPC.TL_exportedNoPaidMessagesToken c;
        e89 e89Var = ((a89) this.b).e;
        if (e89Var != null && e89Var.d != i) {
            boolean z2 = true;
            byte b = i;
            b = i;
            if (e89Var.c.d && i == 2) {
                b = 1;
            }
            e89Var.d = b;
            SharedPreferences.Editor edit = e89Var.f().edit();
            if (e89Var.d == 2) {
                z = true;
            } else {
                z = false;
            }
            edit.putBoolean("qrNoPaidPermanent", z).apply();
            byte b2 = e89Var.d;
            if (b2 == 0) {
                if (e89Var.n != 0) {
                    ConnectionsManager.getInstance(e89Var.a).cancelRequest(e89Var.n, true);
                    e89Var.n = 0;
                    return;
                }
                return;
            }
            if (b2 == 2 && (c = e89Var.c()) != null) {
                e89Var.f = c;
                e89Var.b.setFreeLink(e89Var.d(c));
            }
            if (e89Var.d != 1) {
                z2 = false;
            }
            e89Var.n(false, z2);
        }
    }

    @Override
    public final void v(bv2 bv2Var) {
        hhd hhdVar = (hhd) this.b;
        ReentrantLock reentrantLock = hhdVar.o;
        reentrantLock.lock();
        try {
            hhdVar.l = bv2Var;
            hhdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void v1(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        gzb gzbVar = (gzb) this.b;
        psb psbVar = gzbVar.E;
        if (gzbVar.a()) {
            gzbVar.y = 2;
            bm.r(psbVar);
            bm.g3(psbVar, 5000L);
        }
    }

    @Override
    public final boolean w0(vd2 vd2Var) {
        return false;
    }

    @Override
    public final void w1(vd2 vd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(vd2Var.getContext(), str);
    }

    @Override
    public final void x0() {
        switch (this.a) {
            case 7:
                zr9 zr9Var = (zr9) this.b;
                zr9Var.m0(null);
                zr9Var.d0 = null;
                return;
            default:
                ((vic) this.b).h.c(false);
                return;
        }
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final void z1() {
        eq9 eq9Var = ((sn9) this.b).T;
        if (eq9Var != null) {
            jq9 jq9Var = eq9Var.a;
            wo9 wo9Var = jq9Var.S3;
            if (wo9Var != null) {
                wo9Var.g();
            }
            jq9Var.q3.onContentChanged();
        }
    }

    public n19(byte b) {
        this.a = b;
    }

    public n19(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void T1() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void e2() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void l2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void D0(vd2 vd2Var) {
    }

    @Override
    public final void F(vd2 vd2Var) {
    }

    @Override
    public final void F1(float f) {
    }

    @Override
    public final void G0(int i) {
    }

    @Override
    public final void H1(vd2 vd2Var) {
    }

    @Override
    public final void I(Bundle bundle) {
    }

    @Override
    public final void I0(float f) {
    }

    @Override
    public final void J1(vd2 vd2Var) {
    }

    @Override
    public final void K0(vd2 vd2Var) {
    }

    @Override
    public final void O(vd2 vd2Var) {
    }

    @Override
    public final void O0(vd2 vd2Var) {
    }

    @Override
    public final void O1(vd2 vd2Var) {
    }

    @Override
    public final void Q(vd2 vd2Var) {
    }

    @Override
    public final void Q1(float f) {
    }

    @Override
    public final void S(pa7 pa7Var) {
    }

    @Override
    public final void W0(vd2 vd2Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void Y1(ArrayList arrayList) {
    }

    @Override
    public final void a1(vd2 vd2Var) {
    }

    @Override
    public final void a2(float f) {
    }

    @Override
    public final void b1(long j) {
    }

    @Override
    public final void c1(vd2 vd2Var) {
    }

    @Override
    public final void d0(pa7 pa7Var) {
    }

    @Override
    public final void e(int i) {
    }

    @Override
    public final void f1(boolean z) {
    }

    @Override
    public final void f2(vd2 vd2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h2(long j) {
    }

    @Override
    public final void j0(vd2 vd2Var) {
    }

    @Override
    public final void j1(vd2 vd2Var) {
    }

    @Override
    public final void k(vd2 vd2Var) {
    }

    @Override
    public final void m0(float f) {
    }

    @Override
    public final void n2(vd2 vd2Var) {
    }

    @Override
    public final void p1(ma7 ma7Var) {
    }

    @Override
    public final void r1(float f) {
    }

    @Override
    public final void s(float f) {
    }

    @Override
    public final void v0(boolean z) {
    }

    @Override
    public final void x(float f) {
    }

    @Override
    public final void x1(vd2 vd2Var) {
    }

    @Override
    public final void z(vd2 vd2Var) {
    }

    private final void t2(float f, float f2) {
    }

    @Override
    public final void A1(vd2 vd2Var, qr0 qr0Var) {
    }

    @Override
    public final void B(long j, boolean z) {
    }

    @Override
    public final void B0(vd2 vd2Var, boolean z) {
    }

    @Override
    public final void C0(float f, int i) {
    }

    @Override
    public final void J0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void L1(String str, String str2) {
    }

    @Override
    public final void N1(vd2 vd2Var, lb8 lb8Var) {
    }

    @Override
    public final void P1(float f, int i) {
    }

    @Override
    public final void T(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void V1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void c2(int i, long j) {
    }

    @Override
    public final void h0(vd2 vd2Var, int i) {
    }

    @Override
    public final void l0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(vd2 vd2Var, boolean z) {
    }

    @Override
    public final void q1(float f, int i) {
    }

    @Override
    public final void u0(vd2 vd2Var, long j) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }

    private final void A2(View view, float f, float f2) {
    }

    private final void B2(View view, float f, float f2) {
    }

    private final void C2(View view, float f, float f2) {
    }

    private final void x2(View view, float f, float f2) {
    }

    private final void y2(View view, float f, float f2) {
    }

    private final void z2(View view, float f, float f2) {
    }

    @Override
    public final void E(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void G1(vd2 vd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void L(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(vd2 vd2Var, float f, float f2) {
    }

    @Override
    public final void b2(vd2 vd2Var, float f, float f2) {
    }

    @Override
    public final void i1(vd2 vd2Var, float f, float f2) {
    }

    @Override
    public final void i2(vd2 vd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(vd2 vd2Var, int i, int i2) {
    }

    @Override
    public final void s1(bv2 bv2Var, zo zoVar, boolean z) {
    }

    @Override
    public final void u(vd2 vd2Var, float f, float f2) {
    }

    @Override
    public final void u1(vd2 vd2Var, boolean z, boolean z2) {
    }

    private final void v2(jg6 jg6Var, long j, long j2, boolean z) {
    }

    private final void w2(jg6 jg6Var, long j, long j2, int i) {
    }

    @Override
    public final void V(vd2 vd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override
    public final void m(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(vd2 vd2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void y(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void X0(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void e1(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void U1(vd2 vd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
