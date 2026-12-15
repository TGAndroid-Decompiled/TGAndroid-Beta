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
public class lv8 implements vpc, omb, hrc, r7a, bk, fo9, ap9, lna, yz7, pga, rra, e93, w58, gt6, u7a, sd2, l87, ml2, r4a, lad, jhd {
    public final byte a;
    public final Object b;

    public lv8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final long A0(long j, long j2) {
        return 0L;
    }

    @Override
    public final boolean A1(db7 db7Var) {
        return ds1.a(db7Var);
    }

    @Override
    public final c8 B0(String str) {
        c8 g = ((v06) this.b).g();
        g.setText(str);
        return g;
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        if (i == ((f1c) this.b).E) {
            return true;
        }
        return false;
    }

    @Override
    public final kwb B2() {
        return null;
    }

    @Override
    public final boolean C(n87 n87Var, MenuItem menuItem) {
        return false;
    }

    @Override
    public final View C1(int i) {
        return ((sg9) this.b).q(i);
    }

    @Override
    public final jwb E0() {
        bs9 bs9Var = ((ds9) this.b).H;
        if (bs9Var != null) {
            return ((ir9) bs9Var).a.getTextSelectionHelper();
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
    public final void F1(bp9 bp9Var) {
        wl0 wl0Var;
        ou9 ou9Var = (ou9) this.b;
        mu9 mu9Var = ou9Var.s;
        if (mu9Var != null && (wl0Var = ou9Var.a) != null) {
            mr9 mr9Var = ((tq9) mu9Var).a;
            ArrayList arrayList = mr9Var.u3;
            long j = wl0Var.t;
            if (j != 0) {
                int i = -1;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((wl0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                        i = i2;
                    }
                }
                if (i >= 0) {
                    aq9 aq9Var = mr9Var.S3;
                    if (aq9Var != null) {
                        aq9Var.d();
                    }
                    wl0 wl0Var2 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                    ArrayList arrayList2 = wl0Var.k;
                    ArrayList arrayList3 = wl0Var2.k;
                    arrayList3.addAll(arrayList2);
                    if (!arrayList3.isEmpty()) {
                        jo4.v(1, arrayList3);
                    }
                    arrayList.add(i + 1, wl0Var2);
                    mr9Var.A4();
                    mr9Var.h3.O(false);
                    aq9 aq9Var2 = mr9Var.S3;
                    if (aq9Var2 != null) {
                        aq9Var2.h();
                    }
                    mr9Var.post(new iq9(mr9Var, wl0Var2, (byte) 26));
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
        f1c f1cVar = (f1c) this.b;
        wrb wrbVar = f1cVar.F;
        if (f1cVar.a()) {
            f1cVar.E = 2;
            yd2Var.invalidate();
            bm.r(wrbVar);
            bm.g3(wrbVar, 5000L);
        }
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        wp9 wp9Var = (wp9) this.b;
        wp9Var.x0(i, i2, z);
        ed7 ed7Var = wp9Var.P0;
        if (ed7Var != null) {
            ed7Var.g();
            wp9Var.P0 = null;
        }
    }

    @Override
    public final boolean H0(yd2 yd2Var) {
        return false;
    }

    @Override
    public final void I(bp9 bp9Var, int i, int i2) {
        mu9 mu9Var;
        jwb textSelectionHelper;
        ou9 ou9Var = (ou9) this.b;
        if (!ou9Var.x && i != i2 && (mu9Var = ou9Var.s) != null && (textSelectionHelper = ((tq9) mu9Var).a.getTextSelectionHelper()) != null) {
            bp9Var.post(new q01(this, bp9Var, i2, textSelectionHelper, i, (byte) 4));
        }
    }

    @Override
    public final int I0() {
        return 0;
    }

    @Override
    public final void I1(db7 db7Var, String str, String str2, String str3, String str4, int i, int i2) {
        f1c f1cVar = (f1c) this.b;
        wrb wrbVar = f1cVar.F;
        if (f1cVar.a()) {
            f1cVar.E = 2;
            bm.r(wrbVar);
            bm.g3(wrbVar, 5000L);
        }
    }

    @Override
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(yd2Var.getContext(), str);
    }

    @Override
    public final boolean K0(float f, float f2) {
        int M = bm.M(9.0f);
        RectF rectF = ((pkc) this.b).g;
        float f3 = -M;
        rectF.inset(f3, f3);
        boolean contains = rectF.contains(f, f2);
        float f4 = M;
        rectF.inset(f4, f4);
        return contains;
    }

    @Override
    public final void K1(float f) {
        ((ldb) this.b).setOutlineWidth(f);
    }

    @Override
    public final int L(View view) {
        return sg9.w(view) - ((ViewGroup.MarginLayoutParams) ((tg9) view.getLayoutParams())).leftMargin;
    }

    @Override
    public final void L0(CharSequence charSequence) {
        bs9 bs9Var = ((ds9) this.b).H;
        if (bs9Var != null) {
            ir9 ir9Var = (ir9) bs9Var;
            if (charSequence != null && charSequence.length() > 0) {
                ir9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void M(float f, float f2) {
        Runnable runnable = ((pkc) this.b).j;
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
        f1c f1cVar = (f1c) this.b;
        wrb wrbVar = f1cVar.F;
        if (f1cVar.a()) {
            f1cVar.E = 0;
            yd2Var.invalidate();
            bm.r(wrbVar);
            bm.g3(wrbVar, 5000L);
        }
    }

    @Override
    public final boolean N0(long j) {
        return false;
    }

    public final qka N2(JSONObject jSONObject) {
        hla bm2Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            bm2Var = new ilf((byte) 17);
        } else {
            bm2Var = new bm2((byte) 26);
        }
        return bm2Var.h0((cff) this.b, jSONObject);
    }

    @Override
    public final int O0() {
        sg9 sg9Var = (sg9) this.b;
        return sg9Var.m - sg9Var.D();
    }

    @Override
    public final boolean O1(boolean z) {
        return false;
    }

    public final void O2(hh9 hh9Var, r99 r99Var, r99 r99Var2) {
        int i;
        int i2;
        boolean z;
        hh9 V;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(hh9Var);
        recyclerView.h(hh9Var);
        hh9Var.q(false);
        wva wvaVar = (wva) recyclerView.d0;
        wvaVar.getClass();
        int i4 = r99Var.b;
        int i5 = r99Var.c;
        View view = hh9Var.a;
        if (r99Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = r99Var2.b;
            i = r99Var2.c;
            i2 = i6;
        }
        if (!hh9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = wvaVar.r(hh9Var, r99Var, i4, i5, i2, i);
        } else {
            int i7 = hh9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (V = recyclerView.V(childAt)) != null && !V.j() && (i3 = V.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            hh9Var.i = (hh9Var.h - i8) + (i8 * 1000);
            wvaVar.s(hh9Var, r99Var);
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
    public final iwb P0() {
        return (ds9) this.b;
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

    public final void Q2(hh9 hh9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        sg9 sg9Var = recyclerView.y;
        View view = hh9Var.a;
        yj2 yj2Var = recyclerView.b;
        y37 y37Var = sg9Var.a;
        nx8 nx8Var = (nx8) y37Var.b;
        int indexOfChild = ((RecyclerView) nx8Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((jj2) y37Var.c).x(indexOfChild)) {
                y37Var.v0(view);
            }
            nx8Var.Q(indexOfChild);
        }
        yj2Var.h(view);
    }

    @Override
    public final boolean R() {
        return false;
    }

    @Override
    public final void R1(n87 n87Var) {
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
    public final wo6 S0() {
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
    public final boolean U(bp9 bp9Var) {
        return false;
    }

    @Override
    public final int U1(View view) {
        return sg9.x(view) + ((ViewGroup.MarginLayoutParams) ((tg9) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final sb9 V(long j) {
        return (sb9) this.b;
    }

    @Override
    public final wl0 V0() {
        return ((ds9) this.b).a;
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
        bs9 bs9Var = ((ds9) this.b).H;
        if (bs9Var != null && ((ir9) bs9Var).a.c5()) {
            return true;
        }
        return false;
    }

    @Override
    public final an8 Y1() {
        return null;
    }

    @Override
    public final long Z1(long j) {
        return 1L;
    }

    @Override
    public final void a() {
        lhd lhdVar = (lhd) this.b;
        ReentrantLock reentrantLock = lhdVar.a;
        reentrantLock.lock();
        try {
            lhdVar.m = new dhd(lhdVar, lhdVar.j, lhdVar.k, lhdVar.d, lhdVar.l, reentrantLock, lhdVar.c);
            lhdVar.m.x1();
            lhdVar.b.signalAll();
        } finally {
            lhdVar.a.unlock();
        }
    }

    @Override
    public final qw1 a0() {
        return null;
    }

    @Override
    public final boolean b() {
        return ((f1c) this.b).a();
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
    public final void d(bp9 bp9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                bs9 bs9Var = ((ds9) obj).H;
                if (bs9Var != null) {
                    mr9 mr9Var = ((ir9) bs9Var).a;
                    mr9Var.p4(bp9Var);
                    mr9Var.q3.r(bp9Var, true);
                    return;
                }
                return;
            default:
                mu9 mu9Var = ((ou9) obj).s;
                if (mu9Var != null) {
                    mr9 mr9Var2 = ((tq9) mu9Var).a;
                    mr9Var2.p4(bp9Var);
                    mr9Var2.q3.r(bp9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d1(int i, int i2) {
        aq9 aq9Var;
        bs9 bs9Var = ((ds9) this.b).H;
        if (bs9Var != null && (aq9Var = ((ir9) bs9Var).a.S3) != null) {
            aq9Var.f(i, i2);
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
        v06 v06Var = (v06) this.b;
        int A = v06Var.A();
        v06Var.b(i, str, new ky6(runnable, z2, v06Var, (byte) 23), z);
        View z3 = v06Var.z(A);
        if (z3 instanceof c8) {
            return (c8) z3;
        }
        return null;
    }

    @Override
    public final void f(float f) {
        vn9 vn9Var = (vn9) this.b;
        db7 db7Var = vn9Var.Q;
        if (db7Var == null) {
            return;
        }
        db7Var.b0 = f;
        MediaController.y().f0(vn9Var.Q, f);
    }

    @Override
    public final boolean f0() {
        return false;
    }

    @Override
    public final boolean f2(db7 db7Var) {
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
        tga tgaVar = (tga) this.b;
        HashMap hashMap = tgaVar.n;
        tgaVar.getNotificationCenter().k(uv7.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override
    public final long g2(long j, long j2) {
        return 1L;
    }

    @Override
    public final float get() {
        return ((ldb) this.b).G;
    }

    @Override
    public final CharSequence getContentDescription() {
        bzb bzbVar = (bzb) this.b;
        byte b = bzbVar.c;
        return String.valueOf(Math.round((bzbVar.b.getProgress() * (bzbVar.d - b)) + b));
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
        db7 db7Var = ((vn9) this.b).Q;
        if (db7Var == null) {
            return;
        }
        db7Var.b0 = f;
    }

    @Override
    public final int h0() {
        return ((sg9) this.b).C();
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
    public final void j0(long j, int i, qe8 qe8Var) {
        int i2 = ProfileStoriesView.t0;
        ((nz8) this.b).f(true, false);
        qe8Var.run();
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
        bzb bzbVar = (bzb) this.b;
        ThemeActivity themeActivity = bzbVar.I;
        byte b = bzbVar.c;
        themeActivity.F0(Math.round(((bzbVar.d - b) * f) + b));
    }

    @Override
    public final boolean k0() {
        return ((f1c) this.b).a();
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
        ((ou9) this.b).g();
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final void m0() {
        ((pkc) this.b).h.c(true);
    }

    @Override
    public final void m1() {
        bs9 bs9Var = ((ds9) this.b).H;
        if (bs9Var != null) {
            mr9 mr9Var = ((ir9) bs9Var).a;
            aq9 aq9Var = mr9Var.S3;
            if (aq9Var != null) {
                aq9Var.g();
            }
            mr9Var.q3.onContentChanged();
        }
    }

    @Override
    public final boolean m2() {
        return false;
    }

    @Override
    public final void n2() {
        bs9 bs9Var = ((ds9) this.b).H;
        if (bs9Var != null) {
            ((ir9) bs9Var).a.d4();
        }
    }

    public final void o2() {
        pj9 pj9Var = ((rj9) this.b).d;
        if (pj9Var != null) {
            oj9 oj9Var = pj9Var.s;
            if (oj9Var != null) {
                pj9Var.cancelRunnable(oj9Var);
                pj9Var.s = null;
            }
            oj9 oj9Var2 = new oj9(pj9Var, (byte) 2);
            pj9Var.s = oj9Var2;
            pj9Var.postRunnable(oj9Var2, 1L);
        }
    }

    @Override
    public final void onError(xpc xpcVar, Exception exc) {
        byte b = this.a;
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                return;
            default:
                bm.f3(new du9(this, (byte) 19));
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
                mv8 mv8Var = (mv8) obj;
                xpc xpcVar = mv8Var.y;
                if (xpcVar != null) {
                    boolean c0 = xpcVar.c0();
                    kv8 kv8Var = mv8Var.N;
                    if (c0) {
                        bm.f3(kv8Var);
                        return;
                    } else {
                        bm.r(kv8Var);
                        return;
                    }
                }
                return;
            default:
                j7a j7aVar = (j7a) obj;
                if (i == 4) {
                    j7aVar.dismiss();
                    return;
                }
                bm.r(j7aVar.a0);
                bm.g3(j7aVar.a0, 16L);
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
                qy9 qy9Var = ((mv8) this.b).x;
                if (qy9Var != null) {
                    float f2 = i / i2;
                    if (Math.abs(qy9Var.A0 - f2) >= 1.0E-4f) {
                        qy9Var.A0 = f2;
                        qy9Var.requestLayout();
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
        ds9 ds9Var = (ds9) this.b;
        bs9 bs9Var = ds9Var.H;
        if (bs9Var != null) {
            ((ir9) bs9Var).a.a4(ds9Var.a);
        }
    }

    @Override
    public final int p0() {
        bzb bzbVar = (bzb) this.b;
        return bzbVar.d - bzbVar.c;
    }

    @Override
    public final boolean q0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                if (bm.F3()) {
                    ((f0a) obj).J.k(0L, 33, null, null, null, null);
                }
                return true;
            default:
                e41 k = ((v4b) obj).j().k(false);
                k.u = true;
                k.j();
                return true;
        }
    }

    @Override
    public final void q1(Location location) {
        tga tgaVar = (tga) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = bm.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = bm.c0(location.getLongitude());
        HashMap hashMap = tgaVar.n;
        for (Map.Entry entry : hashMap.entrySet()) {
            db7 db7Var = (db7) entry.getValue();
            tgaVar.q0(rga.d(tL_messageMediaGeo, db7.B0(db7Var.k), db7Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override
    public final void r0() {
        ((pkc) this.b).h.c(false);
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        xw5 I0 = bm.I0(rddVar, false);
        m3a m3aVar = (m3a) this.b;
        m3aVar.w.setPadding(I0.a, I0.b, I0.c, I0.d);
        m3aVar.s.requestLayout();
        return rdd.b;
    }

    @Override
    public final void s(int i) {
        f5d f5dVar = (f5d) this.b;
        if (!f5dVar.r && i == f5dVar.K) {
            f5dVar.k0(f5dVar.O.getText().toString().trim());
        }
    }

    @Override
    public final boolean s0(bp9 bp9Var) {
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
    public final wo6 u1() {
        return null;
    }

    public void v2() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override
    public final boolean w(long j, int i, int i2, int i3, pmb pmbVar) {
        ImageReceiver imageReceiver;
        q49 q49Var;
        q49 q49Var2;
        q49 q49Var3;
        q49 q49Var4;
        pmbVar.b = null;
        pmbVar.c = null;
        nz8 nz8Var = (nz8) this.b;
        kz8 kz8Var = nz8Var.h;
        ArrayList arrayList = nz8Var.x;
        if (nz8Var.O < 0.2f) {
            pmbVar.b = kz8Var.getImageReceiver();
            pmbVar.c = null;
            pmbVar.a = kz8Var;
            pmbVar.h = 0.0f;
            pmbVar.i = bm.q.y;
            pmbVar.g = (View) nz8Var.getParent();
            pmbVar.d = nz8Var.E;
            pmbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                q49 q49Var5 = (q49) arrayList.get(i4);
                if (q49Var5.e >= 1.0f && q49Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        q49Var3 = (q49) arrayList.get(i5);
                    } else {
                        q49Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        q49Var4 = (q49) arrayList.get(i6);
                    } else {
                        q49Var4 = null;
                    }
                    q49 d = ProfileStoriesView.d(q49Var3, q49Var4, q49Var5);
                    imageReceiver = q49Var5.b;
                    q49Var2 = d;
                    q49Var = q49Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                q49Var = null;
                q49Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        pmbVar.c = imageReceiver;
        pmbVar.b = null;
        pmbVar.a = nz8Var;
        pmbVar.h = 0.0f;
        pmbVar.i = bm.q.y;
        pmbVar.g = (View) nz8Var.getParent();
        if (q49Var != null && q49Var2 != null) {
            pmbVar.f = new rh(this, new RectF(q49Var.m), q49Var, new RectF(q49Var2.m), q49Var2);
            return true;
        }
        pmbVar.f = null;
        return true;
    }

    @Override
    public final void w0() {
        ((v06) this.b).k();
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
        lhd lhdVar = (lhd) this.b;
        Iterator it = ((jt) lhdVar.f.values()).iterator();
        while (it.hasNext()) {
            ((b65) it.next()).c();
        }
        lhdVar.o.G = Collections.EMPTY_SET;
    }

    @Override
    public final boolean y2(yd2 yd2Var, db7 db7Var) {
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
    public final void E1(ab7 ab7Var) {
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
    public final void b0(db7 db7Var) {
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
    public final void l0(db7 db7Var) {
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

    private final void A2(xpc xpcVar, Exception exc) {
    }

    private final void x2(xpc xpcVar, Exception exc) {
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
    public final void c2(yd2 yd2Var, kc8 kc8Var) {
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
