package defpackage;

import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.media.MediaCodec;
import android.os.Bundle;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.ThemeActivity;
public class iv8 implements rpc, jmb, drc, o7a, bk, co9, xo9, ina, vz7, mga, ora, e93, t58, dt6, r7a, sd2, i87, ml2, o4a, had, fhd {
    public final byte a;
    public final Object b;

    public iv8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final long A0(long j, long j2) {
        return 0L;
    }

    @Override
    public final boolean A1(ab7 ab7Var) {
        return ds1.a(ab7Var);
    }

    @Override
    public final c8 B0(String str) {
        c8 g = ((s06) this.b).g();
        g.setText(str);
        return g;
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        if (i == ((b1c) this.b).E) {
            return true;
        }
        return false;
    }

    @Override
    public final gwb B2() {
        return null;
    }

    @Override
    public final boolean C(k87 k87Var, MenuItem menuItem) {
        return false;
    }

    @Override
    public final View C1(int i) {
        return ((pg9) this.b).q(i);
    }

    @Override
    public final fwb E0() {
        yr9 yr9Var = ((as9) this.b).H;
        if (yr9Var != null) {
            return ((fr9) yr9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override
    public final long F(long j, long j2) {
        return 0L;
    }

    @Override
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void F1(yo9 yo9Var) {
        wl0 wl0Var;
        ku9 ku9Var = (ku9) this.b;
        iu9 iu9Var = ku9Var.s;
        if (iu9Var != null && (wl0Var = ku9Var.a) != null) {
            jr9 jr9Var = ((qq9) iu9Var).a;
            ArrayList arrayList = jr9Var.u3;
            long j = wl0Var.t;
            if (j != 0) {
                int i = -1;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((wl0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                        i = i2;
                    }
                }
                if (i >= 0) {
                    xp9 xp9Var = jr9Var.S3;
                    if (xp9Var != null) {
                        xp9Var.d();
                    }
                    wl0 wl0Var2 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                    ArrayList arrayList2 = wl0Var.k;
                    ArrayList arrayList3 = wl0Var2.k;
                    arrayList3.addAll(arrayList2);
                    if (!arrayList3.isEmpty()) {
                        io4.v(1, arrayList3);
                    }
                    arrayList.add(i + 1, wl0Var2);
                    jr9Var.A4();
                    jr9Var.h3.O(false);
                    xp9 xp9Var2 = jr9Var.S3;
                    if (xp9Var2 != null) {
                        xp9Var2.h();
                    }
                    jr9Var.post(new fq9(jr9Var, wl0Var2, (byte) 26));
                }
            }
        }
    }

    @Override
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final void G1(yd2 yd2Var, int i) {
        b1c b1cVar = (b1c) this.b;
        cub cubVar = b1cVar.F;
        if (b1cVar.a()) {
            b1cVar.E = 2;
            yd2Var.invalidate();
            bm.r(cubVar);
            bm.g3(cubVar, 5000L);
        }
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        tp9 tp9Var = (tp9) this.b;
        tp9Var.x0(i, i2, z);
        bd7 bd7Var = tp9Var.P0;
        if (bd7Var != null) {
            bd7Var.g();
            tp9Var.P0 = null;
        }
    }

    @Override
    public final boolean H0(yd2 yd2Var) {
        return false;
    }

    @Override
    public final void I(yo9 yo9Var, int i, int i2) {
        iu9 iu9Var;
        fwb textSelectionHelper;
        ku9 ku9Var = (ku9) this.b;
        if (!ku9Var.x && i != i2 && (iu9Var = ku9Var.s) != null && (textSelectionHelper = ((qq9) iu9Var).a.getTextSelectionHelper()) != null) {
            yo9Var.post(new q01(this, yo9Var, i2, textSelectionHelper, i, (byte) 4));
        }
    }

    @Override
    public final int I0() {
        return 0;
    }

    @Override
    public final void I1(ab7 ab7Var, String str, String str2, String str3, String str4, int i, int i2) {
        b1c b1cVar = (b1c) this.b;
        cub cubVar = b1cVar.F;
        if (b1cVar.a()) {
            b1cVar.E = 2;
            bm.r(cubVar);
            bm.g3(cubVar, 5000L);
        }
    }

    @Override
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(yd2Var.getContext(), str);
    }

    @Override
    public final boolean K0(float f, float f2) {
        int M = bm.M(9.0f);
        RectF rectF = ((lkc) this.b).g;
        float f3 = -M;
        rectF.inset(f3, f3);
        boolean contains = rectF.contains(f, f2);
        float f4 = M;
        rectF.inset(f4, f4);
        return contains;
    }

    @Override
    public final void K1(float f) {
        ((idb) this.b).setOutlineWidth(f);
    }

    @Override
    public final int L(View view) {
        return pg9.w(view) - ((ViewGroup.MarginLayoutParams) ((qg9) view.getLayoutParams())).leftMargin;
    }

    @Override
    public final void L0(CharSequence charSequence) {
        yr9 yr9Var = ((as9) this.b).H;
        if (yr9Var != null) {
            fr9 fr9Var = (fr9) yr9Var;
            if (charSequence != null && charSequence.length() > 0) {
                fr9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void M(float f, float f2) {
        Runnable runnable = ((lkc) this.b).j;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final String[] M0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override
    public final boolean M1() {
        return false;
    }

    @Override
    public final void N(yd2 yd2Var, int i, float f, float f2, boolean z) {
        b1c b1cVar = (b1c) this.b;
        cub cubVar = b1cVar.F;
        if (b1cVar.a()) {
            b1cVar.E = 0;
            yd2Var.invalidate();
            bm.r(cubVar);
            bm.g3(cubVar, 5000L);
        }
    }

    @Override
    public final boolean N0(long j) {
        return false;
    }

    public final nka N2(JSONObject jSONObject) {
        ela bm2Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            bm2Var = new elf((byte) 17);
        } else {
            bm2Var = new bm2((byte) 26);
        }
        return bm2Var.h0((yef) this.b, jSONObject);
    }

    @Override
    public final int O0() {
        pg9 pg9Var = (pg9) this.b;
        return pg9Var.m - pg9Var.D();
    }

    @Override
    public final boolean O1(boolean z) {
        return false;
    }

    public final void O2(eh9 eh9Var, o99 o99Var, o99 o99Var2) {
        int i;
        int i2;
        boolean z;
        eh9 V;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(eh9Var);
        recyclerView.h(eh9Var);
        eh9Var.q(false);
        tva tvaVar = (tva) recyclerView.d0;
        tvaVar.getClass();
        int i4 = o99Var.b;
        int i5 = o99Var.c;
        View view = eh9Var.a;
        if (o99Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = o99Var2.b;
            i = o99Var2.c;
            i2 = i6;
        }
        if (!eh9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = tvaVar.r(eh9Var, o99Var, i4, i5, i2, i);
        } else {
            int i7 = eh9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (V = recyclerView.V(childAt)) != null && !V.j() && (i3 = V.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            eh9Var.i = (eh9Var.h - i8) + (i8 * 1000);
            tvaVar.s(eh9Var, o99Var);
            z = true;
        }
        if (z) {
            recyclerView.q0();
        }
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final ewb P0() {
        return (as9) this.b;
    }

    @Override
    public final long P1() {
        return 0L;
    }

    public void P2() {
        View view;
        View view2 = (View) this.b;
        if (view2 != null) {
            if (!view2.isInEditMode() && !view2.onCheckIsTextEditor()) {
                view = view2.getRootView().findFocus();
            } else {
                view2.requestFocus();
                view = view2;
            }
            if (view == null) {
                view = view2.getRootView().findViewById(16908290);
            }
            if (view != null && view.hasWindowFocus()) {
                view.post(new gd(view, (byte) 6));
            }
        }
    }

    public final void Q2(eh9 eh9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        pg9 pg9Var = recyclerView.y;
        View view = eh9Var.a;
        yj2 yj2Var = recyclerView.b;
        v37 v37Var = pg9Var.a;
        kx8 kx8Var = (kx8) v37Var.b;
        int indexOfChild = ((RecyclerView) kx8Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((jj2) v37Var.c).x(indexOfChild)) {
                v37Var.v0(view);
            }
            kx8Var.Q(indexOfChild);
        }
        yj2Var.h(view);
    }

    @Override
    public final boolean R() {
        return false;
    }

    @Override
    public final void R1(k87 k87Var) {
        Toolbar toolbar = (Toolbar) this.b;
        e9 e9Var = toolbar.a.K;
        if (e9Var != null && e9Var.f()) {
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
        while (it.hasNext()) {
            ((au4) it.next()).a.t();
        }
    }

    @Override
    public final void S() {
        byte b = this.a;
    }

    @Override
    public final to6 S0() {
        return null;
    }

    @Override
    public final boolean S1(bn bnVar) {
        return false;
    }

    @Override
    public final long T(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final boolean T0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final boolean T1(int i) {
        return true;
    }

    @Override
    public final boolean U(yo9 yo9Var) {
        return false;
    }

    @Override
    public final int U1(View view) {
        return pg9.x(view) + ((ViewGroup.MarginLayoutParams) ((qg9) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final pb9 V(long j) {
        return (pb9) this.b;
    }

    @Override
    public final wl0 V0() {
        return ((as9) this.b).a;
    }

    @Override
    public final int W() {
        return 0;
    }

    @Override
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final int Y(yd2 yd2Var) {
        return 0;
    }

    @Override
    public final boolean Y0() {
        yr9 yr9Var = ((as9) this.b).H;
        if (yr9Var != null && ((fr9) yr9Var).a.c5()) {
            return true;
        }
        return false;
    }

    @Override
    public final xm8 Y1() {
        return null;
    }

    @Override
    public final long Z1(long j) {
        return 1L;
    }

    @Override
    public final void a() {
        hhd hhdVar = (hhd) this.b;
        ReentrantLock reentrantLock = hhdVar.a;
        reentrantLock.lock();
        try {
            hhdVar.m = new zgd(hhdVar, hhdVar.j, hhdVar.k, hhdVar.d, hhdVar.l, reentrantLock, hhdVar.c);
            hhdVar.m.x1();
            hhdVar.b.signalAll();
        } finally {
            hhdVar.a.unlock();
        }
    }

    @Override
    public final qw1 a0() {
        return null;
    }

    @Override
    public final boolean b() {
        return ((b1c) this.b).a();
    }

    @Override
    public final boolean b2(long j) {
        return false;
    }

    @Override
    public final long c(long j) {
        return 0L;
    }

    @Override
    public final boolean c1() {
        return true;
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) yz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override
    public final void d(yo9 yo9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                yr9 yr9Var = ((as9) obj).H;
                if (yr9Var != null) {
                    jr9 jr9Var = ((fr9) yr9Var).a;
                    jr9Var.p4(yo9Var);
                    jr9Var.q3.r(yo9Var, true);
                    return;
                }
                return;
            default:
                iu9 iu9Var = ((ku9) obj).s;
                if (iu9Var != null) {
                    jr9 jr9Var2 = ((qq9) iu9Var).a;
                    jr9Var2.p4(yo9Var);
                    jr9Var2.q3.r(yo9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d1(int i, int i2) {
        xp9 xp9Var;
        yr9 yr9Var = ((as9) this.b).H;
        if (yr9Var != null && (xp9Var = ((fr9) yr9Var).a.S3) != null) {
            xp9Var.f(i, i2);
        }
    }

    @Override
    public final void e(int i, b73 b73Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, b73Var.i, j, i2);
    }

    @Override
    public final String e1(yd2 yd2Var) {
        return null;
    }

    @Override
    public final c8 e2(int i, Runnable runnable, String str, boolean z, boolean z2) {
        s06 s06Var = (s06) this.b;
        int A = s06Var.A();
        s06Var.b(i, str, new hy6(runnable, z2, s06Var, (byte) 23), z);
        View z3 = s06Var.z(A);
        if (z3 instanceof c8) {
            return (c8) z3;
        }
        return null;
    }

    @Override
    public final void f(float f) {
        sn9 sn9Var = (sn9) this.b;
        ab7 ab7Var = sn9Var.Q;
        if (ab7Var == null) {
            return;
        }
        ab7Var.b0 = f;
        MediaController.y().f0(sn9Var.Q, f);
    }

    @Override
    public final boolean f0() {
        return false;
    }

    @Override
    public final boolean f2(ab7 ab7Var) {
        return true;
    }

    @Override
    public final th0 g(th0 th0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override
    public final CharacterStyle g0(yd2 yd2Var) {
        return null;
    }

    @Override
    public final void g1() {
        qga qgaVar = (qga) this.b;
        HashMap hashMap = qgaVar.n;
        qgaVar.getNotificationCenter().k(rv7.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override
    public final long g2(long j, long j2) {
        return 1L;
    }

    @Override
    public final float get() {
        return ((idb) this.b).G;
    }

    @Override
    public final CharSequence getContentDescription() {
        xyb xybVar = (xyb) this.b;
        byte b = xybVar.c;
        return String.valueOf(Math.round((xybVar.b.getProgress() * (xybVar.d - b)) + b));
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) yz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override
    public final void h(float f) {
        ab7 ab7Var = ((sn9) this.b).Q;
        if (ab7Var == null) {
            return;
        }
        ab7Var.b0 = f;
    }

    @Override
    public final int h0() {
        return ((pg9) this.b).C();
    }

    @Override
    public final boolean i0() {
        return true;
    }

    @Override
    public final boolean i1() {
        return true;
    }

    @Override
    public final void j(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override
    public final void j0(long j, int i, ne8 ne8Var) {
        int i2 = ProfileStoriesView.t0;
        ((kz8) this.b).f(true, false);
        ne8Var.run();
    }

    @Override
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final void k(boolean z, float f) {
        xyb xybVar = (xyb) this.b;
        ThemeActivity themeActivity = xybVar.I;
        byte b = xybVar.c;
        themeActivity.F0(Math.round(((xybVar.d - b) * f) + b));
    }

    @Override
    public final boolean k0() {
        return ((b1c) this.b).a();
    }

    @Override
    public final boolean k2(yd2 yd2Var) {
        return false;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void l1(Editable editable) {
        ((ku9) this.b).g();
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final void m0() {
        ((lkc) this.b).h.c(true);
    }

    @Override
    public final void m1() {
        yr9 yr9Var = ((as9) this.b).H;
        if (yr9Var != null) {
            jr9 jr9Var = ((fr9) yr9Var).a;
            xp9 xp9Var = jr9Var.S3;
            if (xp9Var != null) {
                xp9Var.g();
            }
            jr9Var.q3.onContentChanged();
        }
    }

    @Override
    public final boolean m2() {
        return false;
    }

    @Override
    public final void n2() {
        yr9 yr9Var = ((as9) this.b).H;
        if (yr9Var != null) {
            ((fr9) yr9Var).a.d4();
        }
    }

    public final void o2() {
        mj9 mj9Var = ((oj9) this.b).d;
        if (mj9Var != null) {
            lj9 lj9Var = mj9Var.s;
            if (lj9Var != null) {
                mj9Var.cancelRunnable(lj9Var);
                mj9Var.s = null;
            }
            lj9 lj9Var2 = new lj9(mj9Var, (byte) 2);
            mj9Var.s = lj9Var2;
            mj9Var.postRunnable(lj9Var2, 1L);
        }
    }

    @Override
    public final void onError(tpc tpcVar, Exception exc) {
        byte b = this.a;
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                return;
            default:
                bm.f3(new iv9(this, (byte) 18));
                return;
        }
    }

    @Override
    public final void onSeekFinished(ok okVar) {
        byte b = this.a;
    }

    @Override
    public final void onSeekStarted(ok okVar) {
        byte b = this.a;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                jv8 jv8Var = (jv8) obj;
                tpc tpcVar = jv8Var.y;
                if (tpcVar != null) {
                    boolean c0 = tpcVar.c0();
                    hv8 hv8Var = jv8Var.N;
                    if (c0) {
                        bm.f3(hv8Var);
                        return;
                    } else {
                        bm.r(hv8Var);
                        return;
                    }
                }
                return;
            default:
                g7a g7aVar = (g7a) obj;
                if (i == 4) {
                    g7aVar.dismiss();
                    return;
                }
                bm.r(g7aVar.a0);
                bm.g3(g7aVar.a0, 16L);
                return;
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 0:
                ny9 ny9Var = ((jv8) this.b).x;
                if (ny9Var != null) {
                    float f2 = i / i2;
                    if (Math.abs(ny9Var.A0 - f2) >= 1.0E-4f) {
                        ny9Var.A0 = f2;
                        ny9Var.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void p() {
        as9 as9Var = (as9) this.b;
        yr9 yr9Var = as9Var.H;
        if (yr9Var != null) {
            ((fr9) yr9Var).a.a4(as9Var.a);
        }
    }

    @Override
    public final int p0() {
        xyb xybVar = (xyb) this.b;
        return xybVar.d - xybVar.c;
    }

    @Override
    public final boolean q0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                if (bm.F3()) {
                    ((c0a) obj).J.k(0L, 33, null, null, null, null);
                }
                return true;
            default:
                e41 k = ((s4b) obj).j().k(false);
                k.u = true;
                k.j();
                return true;
        }
    }

    @Override
    public final void q1(Location location) {
        qga qgaVar = (qga) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = bm.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = bm.c0(location.getLongitude());
        HashMap hashMap = qgaVar.n;
        for (Map.Entry entry : hashMap.entrySet()) {
            ab7 ab7Var = (ab7) entry.getValue();
            qgaVar.q0(oga.d(tL_messageMediaGeo, ab7.B0(ab7Var.k), ab7Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override
    public final void r0() {
        ((lkc) this.b).h.c(false);
    }

    @Override
    public final ndd r1(View view, ndd nddVar) {
        uw5 I0 = bm.I0(nddVar, false);
        j3a j3aVar = (j3a) this.b;
        j3aVar.w.setPadding(I0.a, I0.b, I0.c, I0.d);
        j3aVar.s.requestLayout();
        return ndd.b;
    }

    @Override
    public final void s(int i) {
        b5d b5dVar = (b5d) this.b;
        if (!b5dVar.r && i == b5dVar.K) {
            b5dVar.k0(b5dVar.O.getText().toString().trim());
        }
    }

    @Override
    public final boolean s0(yo9 yo9Var) {
        return false;
    }

    @Override
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override
    public final boolean u0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override
    public final to6 u1() {
        return null;
    }

    public void v2() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override
    public final boolean w(long j, int i, int i2, int i3, kmb kmbVar) {
        ImageReceiver imageReceiver;
        n49 n49Var;
        n49 n49Var2;
        n49 n49Var3;
        n49 n49Var4;
        kmbVar.b = null;
        kmbVar.c = null;
        kz8 kz8Var = (kz8) this.b;
        hz8 hz8Var = kz8Var.h;
        ArrayList arrayList = kz8Var.x;
        if (kz8Var.O < 0.2f) {
            kmbVar.b = hz8Var.getImageReceiver();
            kmbVar.c = null;
            kmbVar.a = hz8Var;
            kmbVar.h = 0.0f;
            kmbVar.i = bm.q.y;
            kmbVar.g = (View) kz8Var.getParent();
            kmbVar.d = kz8Var.E;
            kmbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                n49 n49Var5 = (n49) arrayList.get(i4);
                if (n49Var5.e >= 1.0f && n49Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        n49Var3 = (n49) arrayList.get(i5);
                    } else {
                        n49Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        n49Var4 = (n49) arrayList.get(i6);
                    } else {
                        n49Var4 = null;
                    }
                    n49 d = ProfileStoriesView.d(n49Var3, n49Var4, n49Var5);
                    imageReceiver = n49Var5.b;
                    n49Var2 = d;
                    n49Var = n49Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                n49Var = null;
                n49Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        kmbVar.c = imageReceiver;
        kmbVar.b = null;
        kmbVar.a = kz8Var;
        kmbVar.h = 0.0f;
        kmbVar.i = bm.q.y;
        kmbVar.g = (View) kz8Var.getParent();
        if (n49Var != null && n49Var2 != null) {
            kmbVar.f = new rh(this, new RectF(n49Var.m), n49Var, new RectF(n49Var2.m), n49Var2);
            return true;
        }
        kmbVar.f = null;
        return true;
    }

    @Override
    public final void w0() {
        ((s06) this.b).k();
    }

    @Override
    public final boolean w2(int i) {
        return false;
    }

    @Override
    public final String x(long j) {
        return null;
    }

    @Override
    public final void x1() {
        hhd hhdVar = (hhd) this.b;
        Iterator it = ((jt) hhdVar.f.values()).iterator();
        while (it.hasNext()) {
            ((y55) it.next()).c();
        }
        hhdVar.o.G = Collections.EMPTY_SET;
    }

    @Override
    public final boolean y2(yd2 yd2Var, ab7 ab7Var) {
        return false;
    }

    @Override
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
        byte b = this.a;
    }

    private final void C2() {
    }

    private final void p2() {
    }

    private final void r2() {
    }

    @Override
    public final void A() {
    }

    @Override
    public final void D0() {
    }

    @Override
    public final void Q1() {
    }

    @Override
    public final void W0() {
    }

    @Override
    public final void flush() {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void s2() {
    }

    @Override
    public final void shutdown() {
    }

    @Override
    public final void start() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void v0() {
    }

    @Override
    public final void z2() {
    }

    private final void D2(ok okVar) {
    }

    private final void F2(ok okVar) {
    }

    private final void G2(ok okVar) {
    }

    private final void H2(ok okVar) {
    }

    private final void I2(ok okVar) {
    }

    private final void J2(ok okVar) {
    }

    private final void K2(SurfaceTexture surfaceTexture) {
    }

    private final void L2(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void E(yd2 yd2Var) {
    }

    @Override
    public final void E1(xa7 xa7Var) {
    }

    @Override
    public final void E2(yd2 yd2Var) {
    }

    @Override
    public final void J0(int i) {
    }

    @Override
    public final void K(yd2 yd2Var) {
    }

    @Override
    public final void L1(yd2 yd2Var) {
    }

    @Override
    public final void O(Bundle bundle) {
    }

    @Override
    public final void R0(yd2 yd2Var) {
    }

    @Override
    public final void U0(CharSequence charSequence) {
    }

    @Override
    public final void W1(yd2 yd2Var) {
    }

    @Override
    public final void X(yd2 yd2Var) {
    }

    @Override
    public final void X1(yd2 yd2Var) {
    }

    @Override
    public final void Z(yd2 yd2Var) {
    }

    @Override
    public final void a1(yd2 yd2Var) {
    }

    @Override
    public final void b0(ab7 ab7Var) {
    }

    @Override
    public final void d2(yd2 yd2Var) {
    }

    @Override
    public final void e0(int i) {
    }

    @Override
    public final void f1(yd2 yd2Var) {
    }

    @Override
    public final void i(boolean z) {
    }

    @Override
    public final void l0(ab7 ab7Var) {
    }

    @Override
    public final void l2(ArrayList arrayList) {
    }

    @Override
    public final void n0(String str) {
    }

    @Override
    public final void n1(yd2 yd2Var) {
    }

    @Override
    public final void p1(yd2 yd2Var) {
    }

    @Override
    public final void r(yd2 yd2Var) {
    }

    @Override
    public final void s1(yd2 yd2Var) {
    }

    @Override
    public final void t0(yd2 yd2Var) {
    }

    @Override
    public final void t2(yd2 yd2Var) {
    }

    @Override
    public final void y1(yd2 yd2Var) {
    }

    private final void A2(tpc tpcVar, Exception exc) {
    }

    private final void x2(tpc tpcVar, Exception exc) {
    }

    @Override
    public final void D1(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void G0(yd2 yd2Var, long j) {
    }

    @Override
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
    }

    @Override
    public final void Q0(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void a2(String str, String str2) {
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void c2(yd2 yd2Var, hc8 hc8Var) {
    }

    @Override
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void o(float f, float f2) {
    }

    @Override
    public final void o0(yd2 yd2Var, int i) {
    }

    @Override
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final long y(long j, long j2) {
        return j2;
    }

    @Override
    public final void z(int i, int i2) {
    }

    @Override
    public final void B(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void b1(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void h1(mv2 mv2Var, ap apVar, boolean z) {
    }

    @Override
    public final void n(View view, float f, float f2) {
    }

    @Override
    public final void q2(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(View view, float f, float f2) {
    }

    @Override
    public final void v1(View view, float f, float f2) {
    }

    @Override
    public final void w1(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void y0(yd2 yd2Var, int i, int i2) {
    }

    private final void M2(int i, int i2, float f, int i3) {
    }

    @Override
    public final void C0(yd2 yd2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void d0(yd2 yd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
