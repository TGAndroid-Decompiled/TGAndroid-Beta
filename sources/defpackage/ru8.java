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
import org.telegram.ui.ProfileActivity;
public final class ru8 implements o7, nq5, ck9, ek2, lo4, m19, qd6, jxb, o3a, sc2, h57, l0a, y4d, zbd, icd, me9, rjd {
    public final byte a;
    public Object b;

    public ru8(eo3 eo3Var) {
        this.a = (byte) 3;
        this.b = (ppd) eo3Var.b;
    }

    @Override
    public final boolean A0(long j) {
        return false;
    }

    @Override
    public final boolean B(j57 j57Var, MenuItem menuItem) {
        return false;
    }

    @Override
    public final void C0(int i) {
        zt2 zt2Var;
        udd uddVar = (udd) this.b;
        ReentrantLock reentrantLock = uddVar.o;
        reentrantLock.lock();
        try {
            if (!uddVar.n && (zt2Var = uddVar.m) != null && zt2Var.c()) {
                uddVar.n = true;
                uddVar.e.onConnectionSuspended(i);
            } else {
                uddVar.n = false;
                uddVar.b.C0(i);
                uddVar.m = null;
                uddVar.l = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean D1(gm gmVar) {
        return false;
    }

    @Override
    public final boolean E(yc2 yc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final void E1() {
        dn9 dn9Var = ((rk9) this.b).T;
        if (dn9Var != null) {
            in9 in9Var = dn9Var.a;
            vl9 vl9Var = in9Var.R3;
            if (vl9Var != null) {
                vl9Var.g();
            }
            in9Var.p3.onContentChanged();
        }
    }

    @Override
    public final boolean F1(int i) {
        return true;
    }

    @Override
    public final fl6 G0() {
        return null;
    }

    @Override
    public final void G1(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void H(yc2 yc2Var, int i, float f, float f2, boolean z) {
        xvb xvbVar = (xvb) this.b;
        pbb pbbVar = xvbVar.E;
        if (xvbVar.a()) {
            xvbVar.y = 0;
            yc2Var.invalidate();
            gl.r(pbbVar);
            gl.e3(pbbVar, 5000L);
        }
    }

    @Override
    public final grb H0() {
        dn9 dn9Var = ((rk9) this.b).T;
        if (dn9Var == null) {
            return null;
        }
        return dn9Var.a.getTextSelectionHelper();
    }

    @Override
    public final void I(float f, float f2) {
        bq9 bq9Var;
        sc2 sc2Var;
        switch (this.a) {
            case 8:
                zo9 zo9Var = (zo9) this.b;
                yo9 yo9Var = zo9Var.d0;
                if (yo9Var != null && (sc2Var = (bq9Var = zo9Var.a).F) != null) {
                    sc2Var.L0(bq9Var.E, yo9Var.c);
                    return;
                }
                return;
            default:
                Runnable runnable = ((kfc) this.b).j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean J0(yc2 yc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void K1() {
        bcd bcdVar = (bcd) this.b;
        Iterator it = ((is) bcdVar.f.values()).iterator();
        while (it.hasNext()) {
            ((s25) it.next()).c();
        }
        bcdVar.o.G = Collections.EMPTY_SET;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        tx8 tx8Var = ((wx8) this.b).h.H0;
        if (tx8Var != null) {
            tx8Var.d();
        }
    }

    @Override
    public final si8 M1() {
        return null;
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final void O0(CharSequence charSequence) {
        dn9 dn9Var = ((rk9) this.b).T;
        if (dn9Var != null && charSequence != null && charSequence.length() > 0) {
            dn9Var.a.A4(charSequence.toString());
        }
    }

    @Override
    public final boolean O1(long j) {
        return false;
    }

    @Override
    public final String P0(yc2 yc2Var) {
        return null;
    }

    @Override
    public final int Q(yc2 yc2Var) {
        return 0;
    }

    @Override
    public final String[] R0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override
    public final xv1 S() {
        return null;
    }

    @Override
    public final boolean S0(yc2 yc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final void T1(j57 j57Var) {
        Toolbar toolbar = (Toolbar) this.b;
        b9 b9Var = toolbar.a.K;
        if (b9Var != null && b9Var.h()) {
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
        while (it.hasNext()) {
            ((bs4) it.next()).a.t();
        }
    }

    @Override
    public final boolean U1(z77 z77Var) {
        return true;
    }

    @Override
    public final void W0(td6 td6Var, long j, long j2, int i) {
        switch (this.a) {
            case 14:
                return;
            default:
                s28 s28Var = (s28) td6Var;
                l7b l7bVar = (l7b) this.b;
                if (l7bVar.j) {
                    od6 a = l7b.a(s28Var, j, j2);
                    jp jpVar = l7bVar.f;
                    jpVar.getClass();
                    jpVar.u(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    return;
                }
                return;
        }
    }

    @Override
    public final void X(boolean z, float f) {
        ((h9b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override
    public final frb Y0() {
        return (rk9) this.b;
    }

    @Override
    public final boolean Y1(yc2 yc2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final boolean Z1(yc2 yc2Var) {
        return false;
    }

    @Override
    public final void a() {
        bcd bcdVar = (bcd) this.b;
        ReentrantLock reentrantLock = bcdVar.a;
        reentrantLock.lock();
        try {
            bcdVar.m = new tbd(bcdVar, bcdVar.j, bcdVar.k, bcdVar.d, bcdVar.l, reentrantLock, bcdVar.c);
            bcdVar.m.K1();
            bcdVar.b.signalAll();
        } finally {
            bcdVar.a.unlock();
        }
    }

    @Override
    public final CharacterStyle a0(yc2 yc2Var) {
        return null;
    }

    @Override
    public final boolean a1(float f, float f2) {
        switch (this.a) {
            case 8:
                zo9 zo9Var = (zo9) this.b;
                yo9 j0 = zo9Var.j0(f, f2);
                j0 = (j0 == null || j0.b) ? null : null;
                zo9Var.d0 = j0;
                if (j0 != null) {
                    return true;
                }
                return false;
            default:
                int M = gl.M(9.0f);
                RectF rectF = ((kfc) this.b).g;
                float f3 = -M;
                rectF.inset(f3, f3);
                boolean contains = rectF.contains(f, f2);
                float f4 = M;
                rectF.inset(f4, f4);
                return contains;
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        f68 f68Var = (f68) this.b;
        ggd ggdVar = (ggd) obj;
        Bundle B = ggdVar.B();
        B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
        xfd xfdVar = new xfd((TaskCompletionSource) obj2, (byte) 0);
        try {
            enf enfVar = (enf) ggdVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
            int i = krd.a;
            obtain.writeInt(1);
            f68Var.writeToParcel(obtain, 0);
            obtain.writeInt(1);
            B.writeToParcel(obtain, 0);
            obtain.writeStrongBinder(xfdVar);
            enfVar.a.transact(19, obtain, null, 1);
            obtain.recycle();
        } catch (RemoteException e) {
            Log.e("WalletClientImpl", "RemoteException getting payment data", e);
            Bundle bundle = Bundle.EMPTY;
            xfdVar.R(Status.h, null);
        }
    }

    @Override
    public final boolean b() {
        return ((xvb) this.b).a();
    }

    @Override
    public final boolean b2() {
        switch (this.a) {
            case 8:
                return true;
            default:
                return false;
        }
    }

    @Override
    public final ug0 c(ug0 ug0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override
    public final void c0(java.lang.String r13, long r14, int r16, defpackage.djd r17, long r18, long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru8.c0(java.lang.String, long, int, djd, long, long):void");
    }

    @Override
    public final boolean c1(View view, float f, float f2) {
        switch (this.a) {
            case 8:
                zo9 zo9Var = (zo9) this.b;
                if (zo9Var.d0 == null) {
                    return false;
                }
                yo9 j0 = zo9Var.j0(f, f2);
                yo9 yo9Var = zo9Var.d0;
                if (j0 != yo9Var) {
                    return false;
                }
                bq9 bq9Var = zo9Var.a;
                sc2 sc2Var = bq9Var.F;
                if (sc2Var != null) {
                    sc2Var.m0(bq9Var.E, yo9Var.c);
                }
                return true;
            default:
                return false;
        }
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) bz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override
    public final boolean d0() {
        return ((xvb) this.b).a();
    }

    @Override
    public final xk0 d1() {
        return ((rk9) this.b).a;
    }

    @Override
    public final void e(xk9 xk9Var) {
        dn9 dn9Var = ((rk9) this.b).T;
        if (dn9Var != null) {
            in9 in9Var = dn9Var.a;
            in9Var.o4(xk9Var);
            in9Var.p3.g(xk9Var, true);
        }
    }

    @Override
    public final fl6 e1() {
        return null;
    }

    @Override
    public final boolean f0() {
        byte b = this.a;
        return true;
    }

    @Override
    public final rd6 f2(td6 td6Var, long j, long j2, IOException iOException, int i) {
        int i2;
        long j3;
        switch (this.a) {
            case 14:
                ((l73) this.b).a.y(iOException);
                return u07.y;
            default:
                s28 s28Var = (s28) td6Var;
                rd6 rd6Var = u07.y;
                l7b l7bVar = (l7b) this.b;
                if (l7bVar.j) {
                    if (iOException instanceof nl5) {
                        i2 = ((nl5) iOException).c;
                    } else {
                        i2 = Integer.MAX_VALUE;
                    }
                    boolean z = false;
                    if (i2 == 410) {
                        u07 u07Var = l7bVar.i;
                        u07Var.getClass();
                        u07Var.g0(null);
                        amb ambVar = l7bVar.h;
                        ambVar.getClass();
                        ambVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) s28Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    bld.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            j7b j7bVar = l7bVar.g;
                            if (j7bVar != null) {
                                long j4 = j7bVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    if (j3 != -9223372036854775807L) {
                        amb ambVar2 = l7bVar.h;
                        ambVar2.getClass();
                        ambVar2.a.postDelayed(new k7b(l7bVar, (byte) 1), j3);
                    } else {
                        z = true;
                    }
                    l7bVar.c.e(new b88(this, iOException, z));
                    od6 a = l7b.a(s28Var, j, j2);
                    jp jpVar = l7bVar.f;
                    jpVar.getClass();
                    jpVar.s(a, 8, iOException, z);
                }
                return rd6Var;
        }
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void g0(td6 td6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 14:
                l73 l73Var = (l73) this.b;
                synchronized (qnd.b) {
                    z = qnd.c;
                }
                if (!z) {
                    l73Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
                l73Var.a();
                return;
            default:
                s28 s28Var = (s28) td6Var;
                if (((l7b) this.b).j) {
                    j7b j7bVar = (j7b) s28Var.f;
                    j7bVar.getClass();
                    l7b l7bVar = (l7b) this.b;
                    l7bVar.g = j7bVar;
                    l7bVar.c.e(new w1b(this, j7bVar, (byte) 4));
                    l7b l7bVar2 = (l7b) this.b;
                    Uri uri = l7bVar2.d;
                    uri.getClass();
                    Uri uri2 = j7bVar.c;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        if (uri3 != null && a8f.a(uri3)[0] != -1) {
                            uri = uri2;
                        } else {
                            uri = a8f.d(uri.toString(), uri2.toString());
                        }
                    }
                    l7bVar2.d = uri;
                    long j3 = j7bVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    amb ambVar = ((l7b) this.b).h;
                    ambVar.getClass();
                    ambVar.a.postDelayed(new k7b((l7b) this.b, (byte) 0), j3);
                    od6 a = l7b.a(s28Var, j, j2);
                    jp jpVar = ((l7b) this.b).f;
                    jpVar.getClass();
                    jpVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean g1() {
        dn9 dn9Var = ((rk9) this.b).T;
        if (dn9Var != null && dn9Var.a.b5()) {
            return true;
        }
        return false;
    }

    @Override
    public final Object mo14get() {
        return new nea((xea) ((m19) this.b).mo14get());
    }

    @Override
    public final CharSequence getContentDescription() {
        ptb ptbVar = (ptb) this.b;
        return String.valueOf(Math.round((ptbVar.a.getProgress() * ptbVar.b) + 0.0f));
    }

    @Override
    public final long getLongPressDuration() {
        byte b = this.a;
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) bz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override
    public final void h2() {
        RectF rectF = ProfileActivity.Z6;
        gz9.d(new cn8((ProfileActivity) this.b, (byte) 4));
    }

    @Override
    public final void i(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void j(float f, float f2) {
        switch (this.a) {
            case 8:
                zo9 zo9Var = (zo9) this.b;
                yo9 j0 = zo9Var.j0(f, f2);
                yo9 yo9Var = zo9Var.d0;
                if (j0 != yo9Var) {
                    yo9Var = null;
                }
                zo9Var.m0(yo9Var);
                return;
            default:
                return;
        }
    }

    @Override
    public final int j0() {
        return ((ptb) this.b).b;
    }

    @Override
    public final void j1(Bundle bundle) {
        udd uddVar = (udd) this.b;
        ReentrantLock reentrantLock = uddVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = uddVar.k;
            if (bundle2 == null) {
                uddVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            uddVar.l = zt2.f;
            uddVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void j2() {
        dn9 dn9Var = ((rk9) this.b).T;
        if (dn9Var != null) {
            dn9Var.a.c4();
        }
    }

    @Override
    public final java.lang.Object k(defpackage.mo4 r5, defpackage.dy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru8.k(mo4, dy2):java.lang.Object");
    }

    @Override
    public final boolean l0(yc2 yc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean l1() {
        return false;
    }

    @Override
    public final boolean m1(z77 z77Var) {
        return pp1.a(z77Var);
    }

    @Override
    public final boolean m2(int i) {
        return false;
    }

    @Override
    public final void n(boolean z, float f) {
        ptb ptbVar = (ptb) this.b;
        ptbVar.e.C0(Math.round((ptbVar.b * f) + 0.0f), false);
    }

    @Override
    public final boolean n1(yc2 yc2Var, int i) {
        if (i == ((xvb) this.b).y) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean n2(yc2 yc2Var, z77 z77Var) {
        return false;
    }

    @Override
    public final void o(int i) {
        xzc xzcVar = (xzc) this.b;
        if (!xzcVar.r && i == xzcVar.K) {
            xzcVar.j0(xzcVar.O.getText().toString().trim());
        }
    }

    @Override
    public final void p() {
        rk9 rk9Var = (rk9) this.b;
        dn9 dn9Var = rk9Var.T;
        if (dn9Var != null) {
            dn9Var.a.Z3(rk9Var.a);
        }
    }

    @Override
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean p1() {
        return true;
    }

    @Override
    public final hrb p2() {
        return null;
    }

    @Override
    public final void q0() {
        switch (this.a) {
            case 8:
                zo9 zo9Var = (zo9) this.b;
                zo9Var.m0(zo9Var.d0);
                return;
            default:
                ((kfc) this.b).h.c(true);
                return;
        }
    }

    @Override
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void r1(int i, int i2) {
        vl9 vl9Var;
        dn9 dn9Var = ((rk9) this.b).T;
        if (dn9Var != null && (vl9Var = dn9Var.a.R3) != null) {
            vl9Var.f(i, i2);
        }
    }

    public final int r2(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        int i4;
        zw4 zw4Var = (zw4) this.b;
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
                int i8 = zw4Var.a[(zw4Var.g ? 1 : 0) + i7];
                if (i8 == 0) {
                    i4 = iArr2[iArr2.length - 1];
                } else {
                    if (i8 == 1) {
                        i3 = 0;
                        for (int i9 : iArr2) {
                            zw4 zw4Var2 = zw4.h;
                            i3 ^= i9;
                        }
                    } else {
                        i3 = iArr2[0];
                        int length2 = iArr2.length;
                        for (int i10 = 1; i10 < length2; i10++) {
                            i3 = zw4Var.c(i8, i3) ^ iArr2[i10];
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
            ax4 ax4Var = new ax4(zw4Var, iArr5);
            ax4 a = zw4Var.a(i, 1);
            ax4 ax4Var2 = zw4Var.c;
            if (a.d() >= ax4Var.d()) {
                a = ax4Var;
                ax4Var = a;
            }
            ax4 ax4Var3 = zw4Var.d;
            ax4 ax4Var4 = a;
            ax4 ax4Var5 = ax4Var;
            ax4 ax4Var6 = ax4Var4;
            ax4 ax4Var7 = ax4Var2;
            while ((ax4Var6.d() << 1) >= i) {
                if (!ax4Var6.e()) {
                    int b = zw4Var.b(ax4Var6.c(ax4Var6.d()));
                    ax4 ax4Var8 = ax4Var2;
                    while (ax4Var5.d() >= ax4Var6.d() && !ax4Var5.e()) {
                        int d = ax4Var5.d() - ax4Var6.d();
                        int c = zw4Var.c(ax4Var5.c(ax4Var5.d()), b);
                        ax4Var8 = ax4Var8.a(zw4Var.a(d, c));
                        ax4Var5 = ax4Var5.a(ax4Var6.h(d, c));
                    }
                    ax4 a2 = ax4Var8.g(ax4Var3).a(ax4Var7);
                    if (ax4Var5.d() < ax4Var6.d()) {
                        ax4 ax4Var9 = ax4Var5;
                        ax4Var5 = ax4Var6;
                        ax4Var6 = ax4Var9;
                        ax4Var7 = ax4Var3;
                        ax4Var3 = a2;
                    } else {
                        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + ax4Var5 + ", rLast: " + ax4Var6);
                    }
                } else {
                    throw new Exception("r_{i-1} was zero");
                }
            }
            int c2 = ax4Var3.c(0);
            if (c2 != 0) {
                int b2 = zw4Var.b(c2);
                ax4[] ax4VarArr = {ax4Var3.f(b2), ax4Var6.f(b2)};
                ax4 ax4Var10 = ax4VarArr[0];
                ax4 ax4Var11 = ax4VarArr[1];
                int d2 = ax4Var10.d();
                if (d2 == 1) {
                    iArr3 = new int[]{ax4Var10.c(1)};
                } else {
                    int[] iArr6 = new int[d2];
                    int i11 = 0;
                    for (int i12 = 1; i12 < zw4Var.e && i11 < d2; i12++) {
                        if (ax4Var10.b(i12) == 0) {
                            iArr6[i11] = zw4Var.b(i12);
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
                    int b3 = zw4Var.b(iArr3[i13]);
                    int i14 = 1;
                    for (int i15 = 0; i15 < length3; i15++) {
                        if (i13 != i15) {
                            int c3 = zw4Var.c(iArr3[i15], b3);
                            if ((c3 & 1) == 0) {
                                i2 = c3 | 1;
                            } else {
                                i2 = c3 & (-2);
                            }
                            i14 = zw4Var.c(i14, i2);
                        }
                    }
                    int c4 = zw4Var.c(ax4Var11.b(b3), zw4Var.b(i14));
                    iArr7[i13] = c4;
                    if (zw4Var.g) {
                        iArr7[i13] = zw4Var.c(c4, b3);
                    }
                }
                for (int i16 = 0; i16 < iArr3.length; i16++) {
                    int length4 = iArr.length - 1;
                    int i17 = iArr3[i16];
                    if (i17 != 0) {
                        int i18 = length4 - zw4Var.b[i17];
                        if (i18 >= 0) {
                            iArr[i18] = iArr[i18] ^ iArr7[i16];
                        } else {
                            throw new Exception("Bad error location");
                        }
                    } else {
                        af8.d();
                        return 0;
                    }
                }
                return iArr3.length;
            }
            throw new Exception("sigmaTilde(0) was zero");
        }
        af8.d();
        return 0;
    }

    public final void s2(ga gaVar) {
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
    public final String t(long j) {
        return null;
    }

    @Override
    public final boolean t0(yc2 yc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void t1(yc2 yc2Var, int i) {
        xvb xvbVar = (xvb) this.b;
        pbb pbbVar = xvbVar.E;
        if (xvbVar.a()) {
            xvbVar.y = 2;
            yc2Var.invalidate();
            gl.r(pbbVar);
            gl.e3(pbbVar, 5000L);
        }
    }

    public final void t2(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int U = recyclerView.e.U();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < U; i6++) {
            View T = recyclerView.e.T(i6);
            zc9 V = RecyclerView.V(T);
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
                ((lc9) T.getLayoutParams()).c = true;
            }
        }
        qi2 qi2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) qi2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            zc9 zc9Var = (zc9) arrayList2.get(size);
            if (zc9Var != null && (i3 = zc9Var.c) >= i && i3 < i5) {
                zc9Var.a(2);
                qi2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    @Override
    public final void u0(String str, long j, long j2, long j3) {
        znd zndVar = (znd) this.b;
        try {
            zndVar.a(new ind(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            oh6 oh6Var = pe9.k;
            Log.e(oh6Var.a, oh6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = zndVar.q.i.iterator();
        while (it.hasNext()) {
            ((oe9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    public final void u2(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int U = recyclerView.e.U();
        for (int i3 = 0; i3 < U; i3++) {
            zc9 V = RecyclerView.V(recyclerView.e.T(i3));
            if (V != null && !V.r() && V.c >= i) {
                V.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            zc9 zc9Var = (zc9) arrayList.get(i4);
            if (zc9Var != null && zc9Var.c >= i) {
                zc9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override
    public final void v(zt2 zt2Var) {
        udd uddVar = (udd) this.b;
        ReentrantLock reentrantLock = uddVar.o;
        reentrantLock.lock();
        try {
            uddVar.l = zt2Var;
            uddVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void v2(int i, int i2) {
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
            zc9 V = RecyclerView.V(recyclerView.e.T(i11));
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
            zc9 zc9Var = (zc9) arrayList.get(i12);
            if (zc9Var != null && (i8 = zc9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    zc9Var.n(i2 - i, false);
                } else {
                    zc9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override
    public final void w(td6 td6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 14:
                return;
            default:
                s28 s28Var = (s28) td6Var;
                l7b l7bVar = (l7b) this.b;
                if (l7bVar.j) {
                    od6 a = l7b.a(s28Var, j, j2);
                    jp jpVar = l7bVar.f;
                    jpVar.getClass();
                    jpVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void w1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
        xvb xvbVar = (xvb) this.b;
        pbb pbbVar = xvbVar.E;
        if (xvbVar.a()) {
            xvbVar.y = 2;
            gl.r(pbbVar);
            gl.e3(pbbVar, 5000L);
        }
    }

    @Override
    public final boolean x0(yc2 yc2Var) {
        return false;
    }

    @Override
    public final void x1(yc2 yc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        y01.u(yc2Var.getContext(), str);
    }

    public final void x2(int i) {
        boolean z;
        TLRPC.TL_exportedNoPaidMessagesToken c;
        p49 p49Var = ((l49) this.b).e;
        if (p49Var != null && p49Var.d != i) {
            boolean z2 = true;
            byte b = i;
            b = i;
            if (p49Var.c.d && i == 2) {
                b = 1;
            }
            p49Var.d = b;
            SharedPreferences.Editor edit = p49Var.f().edit();
            if (p49Var.d == 2) {
                z = true;
            } else {
                z = false;
            }
            edit.putBoolean("qrNoPaidPermanent", z).apply();
            byte b2 = p49Var.d;
            if (b2 == 0) {
                if (p49Var.n != 0) {
                    ConnectionsManager.getInstance(p49Var.a).cancelRequest(p49Var.n, true);
                    p49Var.n = 0;
                    return;
                }
                return;
            }
            if (b2 == 2 && (c = p49Var.c()) != null) {
                p49Var.f = c;
                p49Var.b.setFreeLink(p49Var.d(c));
            }
            if (p49Var.d != 1) {
                z2 = false;
            }
            p49Var.n(false, z2);
        }
    }

    @Override
    public final void y0() {
        switch (this.a) {
            case 8:
                zo9 zo9Var = (zo9) this.b;
                zo9Var.m0(null);
                zo9Var.d0 = null;
                return;
            default:
                ((kfc) this.b).h.c(false);
                return;
        }
    }

    @Override
    public final boolean z1() {
        return false;
    }

    public ru8(byte b) {
        this.a = b;
    }

    public ru8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void T0() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void V1() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void g2() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void o2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void z0() {
    }

    @Override
    public final void A(yc2 yc2Var) {
    }

    @Override
    public final void F0(yc2 yc2Var) {
    }

    @Override
    public final void G(yc2 yc2Var) {
    }

    @Override
    public final void H1(float f) {
    }

    @Override
    public final void I0(int i) {
    }

    @Override
    public final void J(Bundle bundle) {
    }

    @Override
    public final void J1(yc2 yc2Var) {
    }

    @Override
    public final void K0(float f) {
    }

    @Override
    public final void L1(yc2 yc2Var) {
    }

    @Override
    public final void M0(yc2 yc2Var) {
    }

    @Override
    public final void P(yc2 yc2Var) {
    }

    @Override
    public final void Q0(yc2 yc2Var) {
    }

    @Override
    public final void Q1(yc2 yc2Var) {
    }

    @Override
    public final void R(yc2 yc2Var) {
    }

    @Override
    public final void S1(float f) {
    }

    @Override
    public final void T(z77 z77Var) {
    }

    @Override
    public final void U0(yc2 yc2Var) {
    }

    @Override
    public final void X0(yc2 yc2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Z0(yc2 yc2Var) {
    }

    @Override
    public final void a2(ArrayList arrayList) {
    }

    @Override
    public final void c2(float f) {
    }

    @Override
    public final void e0(z77 z77Var) {
    }

    @Override
    public final void f(int i) {
    }

    @Override
    public final void f1(long j) {
    }

    @Override
    public final void h0(String str) {
    }

    @Override
    public final void h1(boolean z) {
    }

    @Override
    public final void i2(yc2 yc2Var) {
    }

    @Override
    public final void k0(yc2 yc2Var) {
    }

    @Override
    public final void k1(yc2 yc2Var) {
    }

    @Override
    public final void k2(long j) {
    }

    @Override
    public final void l(yc2 yc2Var) {
    }

    @Override
    public final void n0(float f) {
    }

    @Override
    public final void q1(w77 w77Var) {
    }

    @Override
    public final void q2(yc2 yc2Var) {
    }

    @Override
    public final void s(float f) {
    }

    @Override
    public final void v1(float f) {
    }

    @Override
    public final void w0(boolean z) {
    }

    @Override
    public final void y(float f) {
    }

    @Override
    public final void y1(yc2 yc2Var) {
    }

    private final void w2(float f, float f2) {
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }

    @Override
    public final void B1(yc2 yc2Var, tq0 tq0Var) {
    }

    @Override
    public final void C(long j, boolean z) {
    }

    @Override
    public final void D0(yc2 yc2Var, boolean z) {
    }

    @Override
    public final void E0(float f, int i) {
    }

    @Override
    public final void L0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void N1(String str, String str2) {
    }

    @Override
    public final void P1(yc2 yc2Var, b88 b88Var) {
    }

    @Override
    public final void R1(float f, int i) {
    }

    @Override
    public final void U(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void X1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void e2(int i, long j) {
    }

    @Override
    public final void i0(yc2 yc2Var, int i) {
    }

    @Override
    public final void m0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(yc2 yc2Var, boolean z) {
    }

    @Override
    public final void s1(float f, int i) {
    }

    @Override
    public final void v0(yc2 yc2Var, long j) {
    }

    private final void A2(View view, float f, float f2) {
    }

    private final void B2(View view, float f, float f2) {
    }

    private final void C2(View view, float f, float f2) {
    }

    private final void D2(View view, float f, float f2) {
    }

    private final void E2(View view, float f, float f2) {
    }

    private final void F2(View view, float f, float f2) {
    }

    @Override
    public final void A1(zt2 zt2Var, yn ynVar, boolean z) {
    }

    @Override
    public final void F(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void I1(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void M(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void N0(yc2 yc2Var, float f, float f2) {
    }

    @Override
    public final void d2(yc2 yc2Var, float f, float f2) {
    }

    @Override
    public final void i1(yc2 yc2Var, float f, float f2) {
    }

    @Override
    public final void l2(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void o0(yc2 yc2Var, int i, int i2) {
    }

    @Override
    public final void u(yc2 yc2Var, float f, float f2) {
    }

    @Override
    public final void u1(yc2 yc2Var, boolean z, boolean z2) {
    }

    private final void y2(td6 td6Var, long j, long j2, boolean z) {
    }

    private final void z2(td6 td6Var, long j, long j2, int i) {
    }

    @Override
    public final void W(yc2 yc2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override
    public final void m(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void r0(yc2 yc2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void z(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void V0(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void b1(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void W1(yc2 yc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
