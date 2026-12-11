package defpackage;

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.style.CharacterStyle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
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
public final class fu8 implements rnc, dqa, at5, um9, al2, up4, t9a, t49, fg6, n0c, k6a, nd2, k77, f3a, d8d, efd, nfd {
    public final byte a;
    public Object b;

    public fu8(tf8 tf8Var) {
        this.a = (byte) 4;
        this.b = (vsd) tf8Var.b;
    }

    @Override
    public final boolean A(m77 m77Var, MenuItem menuItem) {
        return false;
    }

    @Override
    public final boolean A1(int i) {
        return true;
    }

    @Override
    public final boolean D(td2 td2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final vn6 D0() {
        return null;
    }

    @Override
    public final boolean D1(an anVar) {
        return false;
    }

    @Override
    public final lub E0() {
        xp9 xp9Var = ((jn9) this.b).T;
        if (xp9Var == null) {
            return null;
        }
        return xp9Var.a.getTextSelectionHelper();
    }

    @Override
    public final void E1(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void F1() {
        gfd gfdVar = (gfd) this.b;
        Iterator it = ((ht) gfdVar.f.values()).iterator();
        while (it.hasNext()) {
            ((h55) it.next()).c();
        }
        gfdVar.o.G = Collections.EMPTY_SET;
    }

    @Override
    public final void G(td2 td2Var, int i, float f, float f2, boolean z) {
        czb czbVar = (czb) this.b;
        hub hubVar = czbVar.E;
        if (czbVar.a()) {
            czbVar.y = 0;
            td2Var.invalidate();
            am.r(hubVar);
            am.g3(hubVar, 5000L);
        }
    }

    @Override
    public final boolean G0(td2 td2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void H(float f, float f2) {
        us9 us9Var;
        nd2 nd2Var;
        switch (this.a) {
            case 9:
                sr9 sr9Var = (sr9) this.b;
                rr9 rr9Var = sr9Var.d0;
                if (rr9Var != null && (nd2Var = (us9Var = sr9Var.a).F) != null) {
                    nd2Var.I0(us9Var.E, rr9Var.c);
                    return;
                }
                return;
            default:
                Runnable runnable = ((lic) this.b).j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void J0(ig6 ig6Var, long j, long j2, int i) {
        switch (this.a) {
            case 16:
                return;
            default:
                t58 t58Var = (t58) ig6Var;
                rab rabVar = (rab) this.b;
                if (rabVar.j) {
                    dg6 a = rab.a(t58Var, j, j2);
                    jq jqVar = rabVar.f;
                    jqVar.getClass();
                    jqVar.u(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    return;
                }
                return;
        }
    }

    @Override
    public final ul8 J1() {
        return null;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
        a19 a19Var = ((d19) this.b).h.H0;
        if (a19Var != null) {
            a19Var.d();
        }
    }

    @Override
    public final void L0(CharSequence charSequence) {
        xp9 xp9Var = ((jn9) this.b).T;
        if (xp9Var != null && charSequence != null && charSequence.length() > 0) {
            xp9Var.a.B4(charSequence.toString());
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
    public final kub M0() {
        return (jn9) this.b;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String O0(td2 td2Var) {
        return null;
    }

    @Override
    public final int P(td2 td2Var) {
        return 0;
    }

    @Override
    public final String[] Q0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override
    public final void Q1(m77 m77Var) {
        Toolbar toolbar = (Toolbar) this.b;
        d9 d9Var = toolbar.a.K;
        if (d9Var != null && d9Var.f()) {
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
        while (it.hasNext()) {
            ((lt4) it.next()).a.t();
        }
    }

    @Override
    public final qw1 R() {
        return null;
    }

    @Override
    public final boolean R0(float f, float f2) {
        switch (this.a) {
            case 9:
                sr9 sr9Var = (sr9) this.b;
                rr9 j0 = sr9Var.j0(f, f2);
                j0 = (j0 == null || j0.b) ? null : null;
                sr9Var.d0 = j0;
                if (j0 != null) {
                    return true;
                }
                return false;
            default:
                int M = am.M(9.0f);
                RectF rectF = ((lic) this.b).g;
                float f3 = -M;
                rectF.inset(f3, f3);
                boolean contains = rectF.contains(f, f2);
                float f4 = M;
                rectF.inset(f4, f4);
                return contains;
        }
    }

    @Override
    public final boolean R1(ca7 ca7Var) {
        return true;
    }

    @Override
    public final boolean S0(td2 td2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean U0(View view, float f, float f2) {
        switch (this.a) {
            case 9:
                sr9 sr9Var = (sr9) this.b;
                if (sr9Var.d0 == null) {
                    return false;
                }
                rr9 j0 = sr9Var.j0(f, f2);
                rr9 rr9Var = sr9Var.d0;
                if (j0 != rr9Var) {
                    return false;
                }
                us9 us9Var = sr9Var.a;
                nd2 nd2Var = us9Var.F;
                if (nd2Var != null) {
                    nd2Var.k0(us9Var.E, rr9Var.c);
                }
                return true;
            default:
                return false;
        }
    }

    @Override
    public final wl0 V0() {
        return ((jn9) this.b).a;
    }

    @Override
    public final boolean V1(td2 td2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final void W(boolean z, float f) {
        ((p7b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override
    public final vn6 W0() {
        return null;
    }

    @Override
    public final boolean W1(td2 td2Var) {
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final boolean Y1() {
        switch (this.a) {
            case 9:
                return true;
            default:
                return false;
        }
    }

    @Override
    public final CharacterStyle Z(td2 td2Var) {
        return null;
    }

    @Override
    public final void a() {
        gfd gfdVar = (gfd) this.b;
        ReentrantLock reentrantLock = gfdVar.a;
        reentrantLock.lock();
        try {
            gfdVar.m = new yed(gfdVar, gfdVar.j, gfdVar.k, gfdVar.d, gfdVar.l, reentrantLock, gfdVar.c);
            gfdVar.m.F1();
            gfdVar.b.signalAll();
        } finally {
            gfdVar.a.unlock();
        }
    }

    @Override
    public final boolean a1() {
        xp9 xp9Var = ((jn9) this.b).T;
        if (xp9Var != null && xp9Var.a.c5()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        return ((czb) this.b).a();
    }

    @Override
    public final boolean b0() {
        return ((czb) this.b).a();
    }

    @Override
    public final th0 c(th0 th0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override
    public final gg6 c2(ig6 ig6Var, long j, long j2, IOException iOException, int i) {
        int i2;
        long j3;
        switch (this.a) {
            case 16:
                ((m83) this.b).a.y(iOException);
                return x27.y;
            default:
                t58 t58Var = (t58) ig6Var;
                gg6 gg6Var = x27.y;
                rab rabVar = (rab) this.b;
                if (rabVar.j) {
                    if (iOException instanceof zn5) {
                        i2 = ((zn5) iOException).c;
                    } else {
                        i2 = Integer.MAX_VALUE;
                    }
                    boolean z = false;
                    if (i2 == 410) {
                        x27 x27Var = rabVar.i;
                        x27Var.getClass();
                        x27Var.e0(null);
                        gpb gpbVar = rabVar.h;
                        gpbVar.getClass();
                        gpbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) t58Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    hod.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            pab pabVar = rabVar.g;
                            if (pabVar != null) {
                                long j4 = pabVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    if (j3 != -9223372036854775807L) {
                        gpb gpbVar2 = rabVar.h;
                        gpbVar2.getClass();
                        gpbVar2.a.postDelayed(new qab(rabVar, (byte) 1), j3);
                    } else {
                        z = true;
                    }
                    rabVar.c.e(new cb8(this, iOException, z));
                    dg6 a = rab.a(t58Var, j, j2);
                    jq jqVar = rabVar.f;
                    jqVar.getClass();
                    jqVar.s(a, 8, iOException, z);
                }
                return gg6Var;
        }
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) yz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override
    public final void d(pn9 pn9Var) {
        xp9 xp9Var = ((jn9) this.b).T;
        if (xp9Var != null) {
            cq9 cq9Var = xp9Var.a;
            cq9Var.p4(pn9Var);
            cq9Var.q3.j(pn9Var, true);
        }
    }

    @Override
    public final boolean d0() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void e0(ig6 ig6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 16:
                m83 m83Var = (m83) this.b;
                synchronized (vqd.b) {
                    z = vqd.c;
                }
                if (!z) {
                    m83Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
                m83Var.a();
                return;
            default:
                t58 t58Var = (t58) ig6Var;
                if (((rab) this.b).j) {
                    pab pabVar = (pab) t58Var.f;
                    pabVar.getClass();
                    rab rabVar = (rab) this.b;
                    rabVar.g = pabVar;
                    rabVar.c.e(new zpa(this, pabVar, (byte) 25));
                    rab rabVar2 = (rab) this.b;
                    Uri uri = rabVar2.d;
                    uri.getClass();
                    Uri uri2 = pabVar.c;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        if (uri3 != null && lbf.a(uri3)[0] != -1) {
                            uri = uri2;
                        } else {
                            uri = lbf.d(uri.toString(), uri2.toString());
                        }
                    }
                    rabVar2.d = uri;
                    long j3 = pabVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    gpb gpbVar = ((rab) this.b).h;
                    gpbVar.getClass();
                    gpbVar.a.postDelayed(new qab((rab) this.b, (byte) 0), j3);
                    dg6 a = rab.a(t58Var, j, j2);
                    jq jqVar = ((rab) this.b).f;
                    jqVar.getClass();
                    jqVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void e1(Bundle bundle) {
        zgd zgdVar = (zgd) this.b;
        ReentrantLock reentrantLock = zgdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = zgdVar.k;
            if (bundle2 == null) {
                zgdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            zgdVar.l = av2.f;
            zgdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final void f2() {
        xp9 xp9Var = ((jn9) this.b).T;
        if (xp9Var != null) {
            xp9Var.a.d4();
        }
    }

    @Override
    public final boolean g1() {
        return true;
    }

    @Override
    public final Object mo8get() {
        return new hha((rha) ((t49) this.b).mo8get());
    }

    @Override
    public final CharSequence getContentDescription() {
        uwb uwbVar = (uwb) this.b;
        return String.valueOf(Math.round((uwbVar.a.getProgress() * uwbVar.b) + 0.0f));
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
    public final void h(ig6 ig6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 16:
                return;
            default:
                t58 t58Var = (t58) ig6Var;
                rab rabVar = (rab) this.b;
                if (rabVar.j) {
                    dg6 a = rab.a(t58Var, j, j2);
                    jq jqVar = rabVar.f;
                    jqVar.getClass();
                    jqVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    return;
                }
                return;
        }
    }

    @Override
    public final int h0() {
        return ((uwb) this.b).b;
    }

    @Override
    public final void h1(int i, int i2) {
        oo9 oo9Var;
        xp9 xp9Var = ((jn9) this.b).T;
        if (xp9Var != null && (oo9Var = xp9Var.a.S3) != null) {
            oo9Var.f(i, i2);
        }
    }

    @Override
    public final java.lang.Object i(defpackage.vp4 r5, defpackage.dz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu8.i(vp4, dz2):java.lang.Object");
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
    public final boolean j0(td2 td2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j2(td2 td2Var, ca7 ca7Var) {
        return false;
    }

    @Override
    public final void l(float f, float f2) {
        switch (this.a) {
            case 9:
                sr9 sr9Var = (sr9) this.b;
                rr9 j0 = sr9Var.j0(f, f2);
                rr9 rr9Var = sr9Var.d0;
                if (j0 != rr9Var) {
                    rr9Var = null;
                }
                sr9Var.m0(rr9Var);
                return;
            default:
                return;
        }
    }

    @Override
    public final mub l2() {
        return null;
    }

    @Override
    public final void m(boolean z, float f) {
        uwb uwbVar = (uwb) this.b;
        uwbVar.e.D0(Math.round((uwbVar.b * f) + 0.0f), false);
    }

    @Override
    public final boolean m1() {
        return false;
    }

    @Override
    public final boolean n0(td2 td2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean n1(ca7 ca7Var) {
        return kq1.a(ca7Var);
    }

    public final int n2(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        int i4;
        ly4 ly4Var = (ly4) this.b;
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
                int i8 = ly4Var.a[(ly4Var.g ? 1 : 0) + i7];
                if (i8 == 0) {
                    i4 = iArr2[iArr2.length - 1];
                } else {
                    if (i8 == 1) {
                        i3 = 0;
                        for (int i9 : iArr2) {
                            ly4 ly4Var2 = ly4.h;
                            i3 ^= i9;
                        }
                    } else {
                        i3 = iArr2[0];
                        int length2 = iArr2.length;
                        for (int i10 = 1; i10 < length2; i10++) {
                            i3 = ly4Var.c(i8, i3) ^ iArr2[i10];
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
            my4 my4Var = new my4(ly4Var, iArr5);
            my4 a = ly4Var.a(i, 1);
            my4 my4Var2 = ly4Var.c;
            if (a.d() >= my4Var.d()) {
                a = my4Var;
                my4Var = a;
            }
            my4 my4Var3 = ly4Var.d;
            my4 my4Var4 = a;
            my4 my4Var5 = my4Var;
            my4 my4Var6 = my4Var4;
            my4 my4Var7 = my4Var2;
            while ((my4Var6.d() << 1) >= i) {
                if (!my4Var6.e()) {
                    int b = ly4Var.b(my4Var6.c(my4Var6.d()));
                    my4 my4Var8 = my4Var2;
                    while (my4Var5.d() >= my4Var6.d() && !my4Var5.e()) {
                        int d = my4Var5.d() - my4Var6.d();
                        int c = ly4Var.c(my4Var5.c(my4Var5.d()), b);
                        my4Var8 = my4Var8.a(ly4Var.a(d, c));
                        my4Var5 = my4Var5.a(my4Var6.h(d, c));
                    }
                    my4 a2 = my4Var8.g(my4Var3).a(my4Var7);
                    if (my4Var5.d() < my4Var6.d()) {
                        my4 my4Var9 = my4Var5;
                        my4Var5 = my4Var6;
                        my4Var6 = my4Var9;
                        my4Var7 = my4Var3;
                        my4Var3 = a2;
                    } else {
                        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + my4Var5 + ", rLast: " + my4Var6);
                    }
                } else {
                    throw new Exception("r_{i-1} was zero");
                }
            }
            int c2 = my4Var3.c(0);
            if (c2 != 0) {
                int b2 = ly4Var.b(c2);
                my4[] my4VarArr = {my4Var3.f(b2), my4Var6.f(b2)};
                my4 my4Var10 = my4VarArr[0];
                my4 my4Var11 = my4VarArr[1];
                int d2 = my4Var10.d();
                if (d2 == 1) {
                    iArr3 = new int[]{my4Var10.c(1)};
                } else {
                    int[] iArr6 = new int[d2];
                    int i11 = 0;
                    for (int i12 = 1; i12 < ly4Var.e && i11 < d2; i12++) {
                        if (my4Var10.b(i12) == 0) {
                            iArr6[i11] = ly4Var.b(i12);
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
                    int b3 = ly4Var.b(iArr3[i13]);
                    int i14 = 1;
                    for (int i15 = 0; i15 < length3; i15++) {
                        if (i13 != i15) {
                            int c3 = ly4Var.c(iArr3[i15], b3);
                            if ((c3 & 1) == 0) {
                                i2 = c3 | 1;
                            } else {
                                i2 = c3 & (-2);
                            }
                            i14 = ly4Var.c(i14, i2);
                        }
                    }
                    int c4 = ly4Var.c(my4Var11.b(b3), ly4Var.b(i14));
                    iArr7[i13] = c4;
                    if (ly4Var.g) {
                        iArr7[i13] = ly4Var.c(c4, b3);
                    }
                }
                for (int i16 = 0; i16 < iArr3.length; i16++) {
                    int length4 = iArr.length - 1;
                    int i17 = iArr3[i16];
                    if (i17 != 0) {
                        int i18 = length4 - ly4Var.b[i17];
                        if (i18 >= 0) {
                            iArr[i18] = iArr[i18] ^ iArr7[i16];
                        } else {
                            throw new Exception("Bad error location");
                        }
                    } else {
                        dc8.i();
                        return 0;
                    }
                }
                return iArr3.length;
            }
            throw new Exception("sigmaTilde(0) was zero");
        }
        dc8.i();
        return 0;
    }

    @Override
    public final void o(int i) {
        x2d x2dVar = (x2d) this.b;
        if (!x2dVar.r && i == x2dVar.K) {
            x2dVar.k0(x2dVar.O.getText().toString().trim());
        }
    }

    @Override
    public final void o0() {
        switch (this.a) {
            case 9:
                sr9 sr9Var = (sr9) this.b;
                sr9Var.m0(sr9Var.d0);
                return;
            default:
                ((lic) this.b).h.c(true);
                return;
        }
    }

    @Override
    public final boolean o1(td2 td2Var, int i) {
        if (i == ((czb) this.b).y) {
            return true;
        }
        return false;
    }

    public final void o2(ja jaVar) {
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
    public final void onStateChanged(boolean z, int i) {
        gu8 gu8Var = (gu8) this.b;
        eu8 eu8Var = gu8Var.M;
        am.r(eu8Var);
        tnc tncVar = gu8Var.E;
        if (tncVar != null && tncVar.c0()) {
            am.f3(eu8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((gu8) this.b).h();
    }

    @Override
    public final void p() {
        jn9 jn9Var = (jn9) this.b;
        xp9 xp9Var = jn9Var.T;
        if (xp9Var != null) {
            xp9Var.a.a4(jn9Var.a);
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
            zf9 V = RecyclerView.V(S);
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
                ((lf9) S.getLayoutParams()).c = true;
            }
        }
        mj2 mj2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) mj2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            zf9 zf9Var = (zf9) arrayList2.get(size);
            if (zf9Var != null && (i3 = zf9Var.c) >= i && i3 < i5) {
                zf9Var.a(2);
                mj2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    public final void q2(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int T = recyclerView.e.T();
        for (int i3 = 0; i3 < T; i3++) {
            zf9 V = RecyclerView.V(recyclerView.e.S(i3));
            if (V != null && !V.r() && V.c >= i) {
                V.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            zf9 zf9Var = (zf9) arrayList.get(i4);
            if (zf9Var != null && zf9Var.c >= i) {
                zf9Var.n(i2, true);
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
    public final boolean r0(td2 td2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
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
            zf9 V = RecyclerView.V(recyclerView.e.S(i11));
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
            zf9 zf9Var = (zf9) arrayList.get(i12);
            if (zf9Var != null && (i8 = zf9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    zf9Var.n(i2 - i, false);
                } else {
                    zf9Var.n(i10, false);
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
    public final void t1() {
        xp9 xp9Var = ((jn9) this.b).T;
        if (xp9Var != null) {
            cq9 cq9Var = xp9Var.a;
            oo9 oo9Var = cq9Var.S3;
            if (oo9Var != null) {
                oo9Var.g();
            }
            cq9Var.q3.onContentChanged();
        }
    }

    public final void t2(int i) {
        boolean z;
        TLRPC.TL_exportedNoPaidMessagesToken c;
        v79 v79Var = ((r79) this.b).e;
        if (v79Var != null && v79Var.d != i) {
            boolean z2 = true;
            byte b = i;
            b = i;
            if (v79Var.c.d && i == 2) {
                b = 1;
            }
            v79Var.d = b;
            SharedPreferences.Editor edit = v79Var.f().edit();
            if (v79Var.d == 2) {
                z = true;
            } else {
                z = false;
            }
            edit.putBoolean("qrNoPaidPermanent", z).apply();
            byte b2 = v79Var.d;
            if (b2 == 0) {
                if (v79Var.n != 0) {
                    ConnectionsManager.getInstance(v79Var.a).cancelRequest(v79Var.n, true);
                    v79Var.n = 0;
                    return;
                }
                return;
            }
            if (b2 == 2 && (c = v79Var.c()) != null) {
                v79Var.f = c;
                v79Var.b.setFreeLink(v79Var.d(c));
            }
            if (v79Var.d != 1) {
                z2 = false;
            }
            v79Var.n(false, z2);
        }
    }

    @Override
    public final boolean u0(td2 td2Var) {
        return false;
    }

    @Override
    public final void u1(td2 td2Var, int i) {
        czb czbVar = (czb) this.b;
        hub hubVar = czbVar.E;
        if (czbVar.a()) {
            czbVar.y = 2;
            td2Var.invalidate();
            am.r(hubVar);
            am.g3(hubVar, 5000L);
        }
    }

    @Override
    public final void v(av2 av2Var) {
        zgd zgdVar = (zgd) this.b;
        ReentrantLock reentrantLock = zgdVar.o;
        reentrantLock.lock();
        try {
            zgdVar.l = av2Var;
            zgdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final void w0() {
        switch (this.a) {
            case 9:
                sr9 sr9Var = (sr9) this.b;
                sr9Var.m0(null);
                sr9Var.d0 = null;
                return;
            default:
                ((lic) this.b).h.c(false);
                return;
        }
    }

    @Override
    public final void w1(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
        czb czbVar = (czb) this.b;
        hub hubVar = czbVar.E;
        if (czbVar.a()) {
            czbVar.y = 2;
            am.r(hubVar);
            am.g3(hubVar, 5000L);
        }
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final void x1(td2 td2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(td2Var.getContext(), str);
    }

    @Override
    public final void z0(int i) {
        av2 av2Var;
        zgd zgdVar = (zgd) this.b;
        ReentrantLock reentrantLock = zgdVar.o;
        reentrantLock.lock();
        try {
            if (!zgdVar.n && (av2Var = zgdVar.m) != null && av2Var.c()) {
                zgdVar.n = true;
                zgdVar.e.onConnectionSuspended(i);
            } else {
                zgdVar.n = false;
                zgdVar.b.z0(i);
                zgdVar.m = null;
                zgdVar.l = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    public fu8(byte b) {
        this.a = b;
    }

    public fu8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void S1() {
    }

    @Override
    public final void T0() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void C0(td2 td2Var) {
    }

    @Override
    public final void F(td2 td2Var) {
    }

    @Override
    public final void F0(int i) {
    }

    @Override
    public final void H0(float f) {
    }

    @Override
    public final void H1(td2 td2Var) {
    }

    @Override
    public final void I(Bundle bundle) {
    }

    @Override
    public final void I1(td2 td2Var) {
    }

    @Override
    public final void K0(td2 td2Var) {
    }

    @Override
    public final void N1(td2 td2Var) {
    }

    @Override
    public final void O(td2 td2Var) {
    }

    @Override
    public final void P0(td2 td2Var) {
    }

    @Override
    public final void P1(float f) {
    }

    @Override
    public final void Q(td2 td2Var) {
    }

    @Override
    public final void S(ca7 ca7Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void X0(td2 td2Var) {
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    @Override
    public final void Z0(long j) {
    }

    @Override
    public final void Z1(float f) {
    }

    @Override
    public final void b1(td2 td2Var) {
    }

    @Override
    public final void c0(ca7 ca7Var) {
    }

    @Override
    public final void c1(boolean z) {
    }

    @Override
    public final void d1(td2 td2Var) {
    }

    @Override
    public final void e(int i) {
    }

    @Override
    public final void e2(td2 td2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void g2(long j) {
    }

    @Override
    public final void i0(td2 td2Var) {
    }

    @Override
    public final void k(td2 td2Var) {
    }

    @Override
    public final void k1(td2 td2Var) {
    }

    @Override
    public final void l0(float f) {
    }

    @Override
    public final void l1(float f) {
    }

    @Override
    public final void m2(td2 td2Var) {
    }

    @Override
    public final void onRenderedFirstFrame(nk nkVar) {
    }

    @Override
    public final void onSeekFinished(nk nkVar) {
    }

    @Override
    public final void onSeekStarted(nk nkVar) {
    }

    @Override
    public final void q1(z97 z97Var) {
    }

    @Override
    public final void s(float f) {
    }

    @Override
    public final void s1(float f) {
    }

    @Override
    public final void t0(boolean z) {
    }

    @Override
    public final void x(float f) {
    }

    @Override
    public final void y1(td2 td2Var) {
    }

    @Override
    public final void z(td2 td2Var) {
    }

    private final void s2(float f, float f2) {
    }

    @Override
    public final void A0(td2 td2Var, boolean z) {
    }

    @Override
    public final void B(long j, boolean z) {
    }

    @Override
    public final void B0(float f, int i) {
    }

    @Override
    public final void B1(td2 td2Var, rr0 rr0Var) {
    }

    @Override
    public final void I0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(td2 td2Var, cb8 cb8Var) {
    }

    @Override
    public final void O1(float f, int i) {
    }

    @Override
    public final void T(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void b2(int i, long j) {
    }

    @Override
    public final void g0(td2 td2Var, int i) {
    }

    @Override
    public final void i1(float f, int i) {
    }

    @Override
    public final void k0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void onError(tnc tncVar, Exception exc) {
    }

    @Override
    public final void p1(td2 td2Var, boolean z) {
    }

    @Override
    public final void s0(td2 td2Var, long j) {
    }

    @Override
    public final void y0(int i, Drawable drawable) {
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
    public final void E(td2 td2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void G1(td2 td2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void L(td2 td2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void N0(td2 td2Var, float f, float f2) {
    }

    @Override
    public final void a2(td2 td2Var, float f, float f2) {
    }

    @Override
    public final void h2(td2 td2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(td2 td2Var, float f, float f2) {
    }

    @Override
    public final void m0(td2 td2Var, int i, int i2) {
    }

    @Override
    public final void r1(av2 av2Var, zo zoVar, boolean z) {
    }

    @Override
    public final void u(td2 td2Var, float f, float f2) {
    }

    @Override
    public final void v1(td2 td2Var, boolean z, boolean z2) {
    }

    private final void u2(ig6 ig6Var, long j, long j2, boolean z) {
    }

    private final void v2(ig6 ig6Var, long j, long j2, int i) {
    }

    @Override
    public final void V(td2 td2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override
    public final void n(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void p0(td2 td2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void y(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void Y0(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void f1(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void T1(td2 td2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
