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
public class jv8 implements tpc, mmb, frc, p7a, bk, do9, yo9, jna, wz7, nga, pra, e93, u58, et6, s7a, sd2, j87, ml2, p4a, jad, hhd {
    public final byte a;
    public final Object b;

    public jv8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final long A0(long j, long j2) {
        return 0L;
    }

    @Override
    public final boolean A1(bb7 bb7Var) {
        return ds1.a(bb7Var);
    }

    @Override
    public final c8 B0(String str) {
        c8 g = ((t06) this.b).g();
        g.setText(str);
        return g;
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        if (i == ((d1c) this.b).E) {
            return true;
        }
        return false;
    }

    @Override
    public final iwb B2() {
        return null;
    }

    @Override
    public final boolean C(l87 l87Var, MenuItem menuItem) {
        return false;
    }

    @Override
    public final View C1(int i) {
        return ((qg9) this.b).q(i);
    }

    @Override
    public final hwb E0() {
        zr9 zr9Var = ((bs9) this.b).H;
        if (zr9Var != null) {
            return ((gr9) zr9Var).a.getTextSelectionHelper();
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
    public final void F1(zo9 zo9Var) {
        wl0 wl0Var;
        lu9 lu9Var = (lu9) this.b;
        ju9 ju9Var = lu9Var.s;
        if (ju9Var != null && (wl0Var = lu9Var.a) != null) {
            kr9 kr9Var = ((rq9) ju9Var).a;
            ArrayList arrayList = kr9Var.u3;
            long j = wl0Var.t;
            if (j != 0) {
                int i = -1;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((wl0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                        i = i2;
                    }
                }
                if (i >= 0) {
                    yp9 yp9Var = kr9Var.S3;
                    if (yp9Var != null) {
                        yp9Var.d();
                    }
                    wl0 wl0Var2 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                    ArrayList arrayList2 = wl0Var.k;
                    ArrayList arrayList3 = wl0Var2.k;
                    arrayList3.addAll(arrayList2);
                    if (!arrayList3.isEmpty()) {
                        jo4.v(1, arrayList3);
                    }
                    arrayList.add(i + 1, wl0Var2);
                    kr9Var.A4();
                    kr9Var.h3.O(false);
                    yp9 yp9Var2 = kr9Var.S3;
                    if (yp9Var2 != null) {
                        yp9Var2.h();
                    }
                    kr9Var.post(new gq9(kr9Var, wl0Var2, (byte) 26));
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
        d1c d1cVar = (d1c) this.b;
        fub fubVar = d1cVar.F;
        if (d1cVar.a()) {
            d1cVar.E = 2;
            yd2Var.invalidate();
            bm.r(fubVar);
            bm.g3(fubVar, 5000L);
        }
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        up9 up9Var = (up9) this.b;
        up9Var.x0(i, i2, z);
        cd7 cd7Var = up9Var.P0;
        if (cd7Var != null) {
            cd7Var.g();
            up9Var.P0 = null;
        }
    }

    @Override
    public final boolean H0(yd2 yd2Var) {
        return false;
    }

    @Override
    public final void I(zo9 zo9Var, int i, int i2) {
        ju9 ju9Var;
        hwb textSelectionHelper;
        lu9 lu9Var = (lu9) this.b;
        if (!lu9Var.x && i != i2 && (ju9Var = lu9Var.s) != null && (textSelectionHelper = ((rq9) ju9Var).a.getTextSelectionHelper()) != null) {
            zo9Var.post(new q01(this, zo9Var, i2, textSelectionHelper, i, (byte) 4));
        }
    }

    @Override
    public final int I0() {
        return 0;
    }

    @Override
    public final void I1(bb7 bb7Var, String str, String str2, String str3, String str4, int i, int i2) {
        d1c d1cVar = (d1c) this.b;
        fub fubVar = d1cVar.F;
        if (d1cVar.a()) {
            d1cVar.E = 2;
            bm.r(fubVar);
            bm.g3(fubVar, 5000L);
        }
    }

    @Override
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(yd2Var.getContext(), str);
    }

    @Override
    public final boolean K0(float f, float f2) {
        int M = bm.M(9.0f);
        RectF rectF = ((nkc) this.b).g;
        float f3 = -M;
        rectF.inset(f3, f3);
        boolean contains = rectF.contains(f, f2);
        float f4 = M;
        rectF.inset(f4, f4);
        return contains;
    }

    @Override
    public final void K1(float f) {
        ((jdb) this.b).setOutlineWidth(f);
    }

    @Override
    public final int L(View view) {
        return qg9.w(view) - ((ViewGroup.MarginLayoutParams) ((rg9) view.getLayoutParams())).leftMargin;
    }

    @Override
    public final void L0(CharSequence charSequence) {
        zr9 zr9Var = ((bs9) this.b).H;
        if (zr9Var != null) {
            gr9 gr9Var = (gr9) zr9Var;
            if (charSequence != null && charSequence.length() > 0) {
                gr9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void M(float f, float f2) {
        Runnable runnable = ((nkc) this.b).j;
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
        d1c d1cVar = (d1c) this.b;
        fub fubVar = d1cVar.F;
        if (d1cVar.a()) {
            d1cVar.E = 0;
            yd2Var.invalidate();
            bm.r(fubVar);
            bm.g3(fubVar, 5000L);
        }
    }

    @Override
    public final boolean N0(long j) {
        return false;
    }

    public final oka N2(JSONObject jSONObject) {
        fla bm2Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            bm2Var = new glf((byte) 17);
        } else {
            bm2Var = new bm2((byte) 26);
        }
        return bm2Var.h0((aff) this.b, jSONObject);
    }

    @Override
    public final int O0() {
        qg9 qg9Var = (qg9) this.b;
        return qg9Var.m - qg9Var.D();
    }

    @Override
    public final boolean O1(boolean z) {
        return false;
    }

    public final void O2(fh9 fh9Var, p99 p99Var, p99 p99Var2) {
        int i;
        int i2;
        boolean z;
        fh9 V;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(fh9Var);
        recyclerView.h(fh9Var);
        fh9Var.q(false);
        uva uvaVar = (uva) recyclerView.d0;
        uvaVar.getClass();
        int i4 = p99Var.b;
        int i5 = p99Var.c;
        View view = fh9Var.a;
        if (p99Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = p99Var2.b;
            i = p99Var2.c;
            i2 = i6;
        }
        if (!fh9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = uvaVar.r(fh9Var, p99Var, i4, i5, i2, i);
        } else {
            int i7 = fh9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (V = recyclerView.V(childAt)) != null && !V.j() && (i3 = V.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            fh9Var.i = (fh9Var.h - i8) + (i8 * 1000);
            uvaVar.s(fh9Var, p99Var);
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
    public final gwb P0() {
        return (bs9) this.b;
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

    public final void Q2(fh9 fh9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        qg9 qg9Var = recyclerView.y;
        View view = fh9Var.a;
        yj2 yj2Var = recyclerView.b;
        w37 w37Var = qg9Var.a;
        lx8 lx8Var = (lx8) w37Var.b;
        int indexOfChild = ((RecyclerView) lx8Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((jj2) w37Var.c).x(indexOfChild)) {
                w37Var.v0(view);
            }
            lx8Var.Q(indexOfChild);
        }
        yj2Var.h(view);
    }

    @Override
    public final boolean R() {
        return false;
    }

    @Override
    public final void R1(l87 l87Var) {
        Toolbar toolbar = (Toolbar) this.b;
        e9 e9Var = toolbar.a.K;
        if (e9Var != null && e9Var.f()) {
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
        while (it.hasNext()) {
            ((bu4) it.next()).a.t();
        }
    }

    @Override
    public final void S() {
        byte b = this.a;
    }

    @Override
    public final uo6 S0() {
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
    public final boolean U(zo9 zo9Var) {
        return false;
    }

    @Override
    public final int U1(View view) {
        return qg9.x(view) + ((ViewGroup.MarginLayoutParams) ((rg9) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final qb9 V(long j) {
        return (qb9) this.b;
    }

    @Override
    public final wl0 V0() {
        return ((bs9) this.b).a;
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
        zr9 zr9Var = ((bs9) this.b).H;
        if (zr9Var != null && ((gr9) zr9Var).a.c5()) {
            return true;
        }
        return false;
    }

    @Override
    public final ym8 Y1() {
        return null;
    }

    @Override
    public final long Z1(long j) {
        return 1L;
    }

    @Override
    public final void a() {
        jhd jhdVar = (jhd) this.b;
        ReentrantLock reentrantLock = jhdVar.a;
        reentrantLock.lock();
        try {
            jhdVar.m = new bhd(jhdVar, jhdVar.j, jhdVar.k, jhdVar.d, jhdVar.l, reentrantLock, jhdVar.c);
            jhdVar.m.x1();
            jhdVar.b.signalAll();
        } finally {
            jhdVar.a.unlock();
        }
    }

    @Override
    public final qw1 a0() {
        return null;
    }

    @Override
    public final boolean b() {
        return ((d1c) this.b).a();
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
    public final void d(zo9 zo9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                zr9 zr9Var = ((bs9) obj).H;
                if (zr9Var != null) {
                    kr9 kr9Var = ((gr9) zr9Var).a;
                    kr9Var.p4(zo9Var);
                    kr9Var.q3.r(zo9Var, true);
                    return;
                }
                return;
            default:
                ju9 ju9Var = ((lu9) obj).s;
                if (ju9Var != null) {
                    kr9 kr9Var2 = ((rq9) ju9Var).a;
                    kr9Var2.p4(zo9Var);
                    kr9Var2.q3.r(zo9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d1(int i, int i2) {
        yp9 yp9Var;
        zr9 zr9Var = ((bs9) this.b).H;
        if (zr9Var != null && (yp9Var = ((gr9) zr9Var).a.S3) != null) {
            yp9Var.f(i, i2);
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
        t06 t06Var = (t06) this.b;
        int A = t06Var.A();
        t06Var.b(i, str, new iy6(runnable, z2, t06Var, (byte) 23), z);
        View z3 = t06Var.z(A);
        if (z3 instanceof c8) {
            return (c8) z3;
        }
        return null;
    }

    @Override
    public final void f(float f) {
        tn9 tn9Var = (tn9) this.b;
        bb7 bb7Var = tn9Var.Q;
        if (bb7Var == null) {
            return;
        }
        bb7Var.b0 = f;
        MediaController.y().f0(tn9Var.Q, f);
    }

    @Override
    public final boolean f0() {
        return false;
    }

    @Override
    public final boolean f2(bb7 bb7Var) {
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
        rga rgaVar = (rga) this.b;
        HashMap hashMap = rgaVar.n;
        rgaVar.getNotificationCenter().k(sv7.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override
    public final long g2(long j, long j2) {
        return 1L;
    }

    @Override
    public final float get() {
        return ((jdb) this.b).G;
    }

    @Override
    public final CharSequence getContentDescription() {
        zyb zybVar = (zyb) this.b;
        byte b = zybVar.c;
        return String.valueOf(Math.round((zybVar.b.getProgress() * (zybVar.d - b)) + b));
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
        bb7 bb7Var = ((tn9) this.b).Q;
        if (bb7Var == null) {
            return;
        }
        bb7Var.b0 = f;
    }

    @Override
    public final int h0() {
        return ((qg9) this.b).C();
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
    public final void j0(long j, int i, oe8 oe8Var) {
        int i2 = ProfileStoriesView.t0;
        ((lz8) this.b).f(true, false);
        oe8Var.run();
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
        zyb zybVar = (zyb) this.b;
        ThemeActivity themeActivity = zybVar.I;
        byte b = zybVar.c;
        themeActivity.F0(Math.round(((zybVar.d - b) * f) + b));
    }

    @Override
    public final boolean k0() {
        return ((d1c) this.b).a();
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
        ((lu9) this.b).g();
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final void m0() {
        ((nkc) this.b).h.c(true);
    }

    @Override
    public final void m1() {
        zr9 zr9Var = ((bs9) this.b).H;
        if (zr9Var != null) {
            kr9 kr9Var = ((gr9) zr9Var).a;
            yp9 yp9Var = kr9Var.S3;
            if (yp9Var != null) {
                yp9Var.g();
            }
            kr9Var.q3.onContentChanged();
        }
    }

    @Override
    public final boolean m2() {
        return false;
    }

    @Override
    public final void n2() {
        zr9 zr9Var = ((bs9) this.b).H;
        if (zr9Var != null) {
            ((gr9) zr9Var).a.d4();
        }
    }

    public final void o2() {
        nj9 nj9Var = ((pj9) this.b).d;
        if (nj9Var != null) {
            mj9 mj9Var = nj9Var.s;
            if (mj9Var != null) {
                nj9Var.cancelRunnable(mj9Var);
                nj9Var.s = null;
            }
            mj9 mj9Var2 = new mj9(nj9Var, (byte) 2);
            nj9Var.s = mj9Var2;
            nj9Var.postRunnable(mj9Var2, 1L);
        }
    }

    @Override
    public final void onError(vpc vpcVar, Exception exc) {
        byte b = this.a;
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                return;
            default:
                bm.f3(new jv9(this, (byte) 18));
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
                kv8 kv8Var = (kv8) obj;
                vpc vpcVar = kv8Var.y;
                if (vpcVar != null) {
                    boolean c0 = vpcVar.c0();
                    iv8 iv8Var = kv8Var.N;
                    if (c0) {
                        bm.f3(iv8Var);
                        return;
                    } else {
                        bm.r(iv8Var);
                        return;
                    }
                }
                return;
            default:
                h7a h7aVar = (h7a) obj;
                if (i == 4) {
                    h7aVar.dismiss();
                    return;
                }
                bm.r(h7aVar.a0);
                bm.g3(h7aVar.a0, 16L);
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
                oy9 oy9Var = ((kv8) this.b).x;
                if (oy9Var != null) {
                    float f2 = i / i2;
                    if (Math.abs(oy9Var.A0 - f2) >= 1.0E-4f) {
                        oy9Var.A0 = f2;
                        oy9Var.requestLayout();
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
        bs9 bs9Var = (bs9) this.b;
        zr9 zr9Var = bs9Var.H;
        if (zr9Var != null) {
            ((gr9) zr9Var).a.a4(bs9Var.a);
        }
    }

    @Override
    public final int p0() {
        zyb zybVar = (zyb) this.b;
        return zybVar.d - zybVar.c;
    }

    @Override
    public final boolean q0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                if (bm.F3()) {
                    ((d0a) obj).J.k(0L, 33, null, null, null, null);
                }
                return true;
            default:
                e41 k = ((t4b) obj).j().k(false);
                k.u = true;
                k.j();
                return true;
        }
    }

    @Override
    public final void q1(Location location) {
        rga rgaVar = (rga) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = bm.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = bm.c0(location.getLongitude());
        HashMap hashMap = rgaVar.n;
        for (Map.Entry entry : hashMap.entrySet()) {
            bb7 bb7Var = (bb7) entry.getValue();
            rgaVar.q0(pga.d(tL_messageMediaGeo, bb7.B0(bb7Var.k), bb7Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override
    public final void r0() {
        ((nkc) this.b).h.c(false);
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        vw5 I0 = bm.I0(pddVar, false);
        k3a k3aVar = (k3a) this.b;
        k3aVar.w.setPadding(I0.a, I0.b, I0.c, I0.d);
        k3aVar.s.requestLayout();
        return pdd.b;
    }

    @Override
    public final void s(int i) {
        d5d d5dVar = (d5d) this.b;
        if (!d5dVar.r && i == d5dVar.K) {
            d5dVar.k0(d5dVar.O.getText().toString().trim());
        }
    }

    @Override
    public final boolean s0(zo9 zo9Var) {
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
    public final uo6 u1() {
        return null;
    }

    public void v2() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override
    public final boolean w(long j, int i, int i2, int i3, nmb nmbVar) {
        ImageReceiver imageReceiver;
        o49 o49Var;
        o49 o49Var2;
        o49 o49Var3;
        o49 o49Var4;
        nmbVar.b = null;
        nmbVar.c = null;
        lz8 lz8Var = (lz8) this.b;
        iz8 iz8Var = lz8Var.h;
        ArrayList arrayList = lz8Var.x;
        if (lz8Var.O < 0.2f) {
            nmbVar.b = iz8Var.getImageReceiver();
            nmbVar.c = null;
            nmbVar.a = iz8Var;
            nmbVar.h = 0.0f;
            nmbVar.i = bm.q.y;
            nmbVar.g = (View) lz8Var.getParent();
            nmbVar.d = lz8Var.E;
            nmbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                o49 o49Var5 = (o49) arrayList.get(i4);
                if (o49Var5.e >= 1.0f && o49Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        o49Var3 = (o49) arrayList.get(i5);
                    } else {
                        o49Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        o49Var4 = (o49) arrayList.get(i6);
                    } else {
                        o49Var4 = null;
                    }
                    o49 d = ProfileStoriesView.d(o49Var3, o49Var4, o49Var5);
                    imageReceiver = o49Var5.b;
                    o49Var2 = d;
                    o49Var = o49Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                o49Var = null;
                o49Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        nmbVar.c = imageReceiver;
        nmbVar.b = null;
        nmbVar.a = lz8Var;
        nmbVar.h = 0.0f;
        nmbVar.i = bm.q.y;
        nmbVar.g = (View) lz8Var.getParent();
        if (o49Var != null && o49Var2 != null) {
            nmbVar.f = new rh(this, new RectF(o49Var.m), o49Var, new RectF(o49Var2.m), o49Var2);
            return true;
        }
        nmbVar.f = null;
        return true;
    }

    @Override
    public final void w0() {
        ((t06) this.b).k();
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
        jhd jhdVar = (jhd) this.b;
        Iterator it = ((jt) jhdVar.f.values()).iterator();
        while (it.hasNext()) {
            ((z55) it.next()).c();
        }
        jhdVar.o.G = Collections.EMPTY_SET;
    }

    @Override
    public final boolean y2(yd2 yd2Var, bb7 bb7Var) {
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
    public final void E1(ya7 ya7Var) {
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
    public final void b0(bb7 bb7Var) {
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
    public final void l0(bb7 bb7Var) {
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

    private final void A2(vpc vpcVar, Exception exc) {
    }

    private final void x2(vpc vpcVar, Exception exc) {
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
    public final void c2(yd2 yd2Var, ic8 ic8Var) {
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
