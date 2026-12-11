package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.o;
public final class a55 implements k77, f87, k6a, jm0, ssa, v81, rmb, ryb, uj1, f77, za4, f3a, h63, lg6, p2a, y4a, al2 {
    public static volatile a55 b;
    public static volatile a55 d;
    public Object a;
    public static final Object c = new Object();
    public static final dpd e = new dpd((byte) 2);

    public a55(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                return;
            case 2:
                wne wneVar = wne.c;
                r6d r6dVar = new r6d(new yle[]{psf.h, e}, (byte) 10);
                Charset charset = wge.a;
                this.a = r6dVar;
                return;
            case 23:
                this.a = new fu8(ly4.l, (byte) 6);
                return;
            default:
                this.a = new HashSet();
                return;
        }
    }

    public static a55 F() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new a55((byte) 1);
                }
            }
        }
        a55 a55Var = d;
        f5f.h(a55Var);
        return a55Var;
    }

    @Override
    public final boolean A(m77 m77Var, MenuItem menuItem) {
        g9 g9Var = ((ActionMenuView) this.a).Q;
        if (g9Var != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((tf8) g9Var).b).a0.c).iterator();
            while (it.hasNext()) {
                if (((lt4) it.next()).a.p()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean A1(int i) {
        return true;
    }

    public final b83 B() {
        Context context = (Context) this.a;
        if (context != null) {
            ?? obj = new Object();
            obj.a = zr3.a(zmd.a);
            w64 w64Var = new w64(context, (byte) 13);
            obj.b = w64Var;
            obj.c = zr3.a(new it4(w64Var, new h43(w64Var, (byte) 0), (byte) 10));
            w64 w64Var2 = obj.b;
            obj.d = new uj9(w64Var2, (byte) 4);
            u49 a = zr3.a(new it4(obj.d, zr3.a(new h43(w64Var2, (byte) 1)), (byte) 26));
            obj.e = a;
            wff wffVar = new wff((byte) 25);
            w64 w64Var3 = obj.b;
            op9 op9Var = new op9(w64Var3, a, wffVar, false, (byte) 4);
            u49 u49Var = obj.a;
            u49 u49Var2 = obj.c;
            obj.f = zr3.a(new op9(new ao2(u49Var, u49Var2, op9Var, a, a, (byte) 4), new x5c(w64Var3, u49Var2, a, op9Var, u49Var, a, a), new mga(u49Var, a, op9Var, a, false, (byte) 20), false, (byte) 11));
            return obj;
        }
        String canonicalName = Context.class.getCanonicalName();
        throw new IllegalStateException(canonicalName + " must be set");
    }

    @Override
    public final View C() {
        return (gwc) this.a;
    }

    public final defpackage.cc3 D(defpackage.hl4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a55.D(hl4):cc3");
    }

    @Override
    public final vn6 D0() {
        return null;
    }

    @Override
    public final int F0() {
        wc0 wc0Var = (wc0) this.a;
        xm0 xm0Var = wc0Var.b0;
        return vo2.f(wc0Var.c0, 352321535, xm0Var.a(xm0Var.d));
    }

    @Override
    public final int F1() {
        wc0 wc0Var = (wc0) this.a;
        xm0 xm0Var = wc0Var.b0;
        return jwb.r1(wc0Var.c0, xm0Var.a(xm0Var.b));
    }

    public final Set G() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    @Override
    public final void H(float f, float f2) {
        iq5 iq5Var;
        iq5Var = ((e) ((tl3) this.a).e0).parentLayout;
        ((ActionBarLayout) iq5Var).o();
    }

    @Override
    public final float H0() {
        return -1.0f;
    }

    @Override
    public final void I(float f, int i) {
        oa2 oa2Var = (oa2) this.a;
        oa2Var.c.setLayerType(0, null);
        if (f == 0.0f && !oa2Var.P) {
            oa2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                oa2Var.F.setFocusableInTouchMode(false);
            }
        }
        ru7.e().k(ru7.m1, 512);
    }

    @Override
    public final void I0(int i, int i2, CharSequence charSequence, boolean z) {
        b32 b32Var = (b32) this.a;
        if (b32Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b32Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                ay3.l(spannableStringBuilder, b32Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            b32Var.j0().setText(spannableStringBuilder);
            b32Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    public final void J(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if (!(serviceConnection instanceof vif) && concurrentHashMap.containsKey(serviceConnection)) {
            try {
                try {
                    context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
                }
                return;
            } finally {
                concurrentHashMap.remove(serviceConnection);
            }
        }
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
        }
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final boolean K(m77 m77Var) {
        Window.Callback callback;
        aq aqVar = (aq) this.a;
        if (m77Var == m77Var.k() && aqVar.P && (callback = aqVar.f.getCallback()) != null && !aqVar.a0) {
            callback.onMenuOpened(108, m77Var);
            return true;
        }
        return true;
    }

    public final void L(int i, Object obj, t1a t1aVar) {
        xm2 xm2Var = (xm2) this.a;
        xm2Var.A(i, 3);
        t1aVar.i((p3) obj, xm2Var.a);
        xm2Var.A(i, 4);
    }

    @Override
    public final boolean L0(int i, View view) {
        return false;
    }

    public final boolean M(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((fcd.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!(serviceConnection instanceof vif)) {
            ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
            if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
                Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
            }
            try {
                boolean bindService = context.bindService(intent, serviceConnection, i);
                if (!bindService) {
                    return false;
                }
                return bindService;
            } finally {
                concurrentHashMap.remove(serviceConnection, serviceConnection);
            }
        }
        return context.bindService(intent, serviceConnection, i);
    }

    @Override
    public final void Q1(m77 m77Var) {
        fu8 fu8Var = ((ActionMenuView) this.a).L;
        if (fu8Var != null) {
            fu8Var.Q1(m77Var);
        }
    }

    @Override
    public final boolean R0(float f, float f2) {
        return ((tl3) this.a).e0.isInPreviewMode();
    }

    @Override
    public final int U() {
        wc0 wc0Var = (wc0) this.a;
        xm0 xm0Var = wc0Var.b0;
        return vo2.f(wc0Var.c0, 553648127, xm0Var.a(xm0Var.c));
    }

    @Override
    public final boolean U0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void V() {
        ((s53) this.a).d.invalidate();
    }

    @Override
    public final vn6 W0() {
        return null;
    }

    @Override
    public final boolean Y1() {
        return false;
    }

    @Override
    public final void a(float f) {
        ki3 ki3Var = (ki3) this.a;
        ji3[] ji3VarArr = ki3Var.f;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || ji3VarArr[1].getVisibility() == 0) {
            if (ki3Var.r) {
                ji3 ji3Var = ji3VarArr[0];
                ji3Var.setTranslationX((-f) * ji3Var.getMeasuredWidth());
                ji3VarArr[1].setTranslationX(ji3VarArr[0].getMeasuredWidth() - (f * ji3VarArr[0].getMeasuredWidth()));
            } else {
                ji3 ji3Var2 = ji3VarArr[0];
                ji3Var2.setTranslationX(ji3Var2.getMeasuredWidth() * f);
                ji3VarArr[1].setTranslationX((f * ji3VarArr[0].getMeasuredWidth()) - ji3VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                ji3 ji3Var3 = ji3VarArr[0];
                ji3VarArr[0] = ji3VarArr[1];
                ji3VarArr[1] = ji3Var3;
                ji3Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final boolean b() {
        fj1 fj1Var = (fj1) this.a;
        if (fj1.o0(fj1Var) != null) {
            return fj1.p0(fj1Var).b();
        }
        return jwb.I.o();
    }

    @Override
    public final int b2() {
        wc0 wc0Var = (wc0) this.a;
        xm0 xm0Var = wc0Var.b0;
        return jwb.r1(wc0Var.c0, xm0Var.a(xm0Var.e));
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        ki3 ki3Var = (ki3) this.a;
        ji3[] ji3VarArr = ki3Var.f;
        if (ji3VarArr[0].f == i) {
            return;
        }
        if (i == ki3Var.e.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        ki3Var.x = z2;
        ji3 ji3Var = ji3VarArr[1];
        ji3Var.f = i;
        ji3Var.setVisibility(0);
        ki3Var.s0(true);
        ki3Var.r = z;
    }

    @Override
    public final void clear() {
        ((i81) this.a).j0();
    }

    @Override
    public final boolean d0() {
        return true;
    }

    @Override
    public final void e(m77 m77Var, boolean z) {
        boolean z2;
        int i;
        zp zpVar;
        aq aqVar = (aq) this.a;
        m77 k = m77Var.k();
        int i2 = 0;
        if (k != m77Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            m77Var = k;
        }
        zp[] zpVarArr = aqVar.V;
        if (zpVarArr != null) {
            i = zpVarArr.length;
        } else {
            i = 0;
        }
        while (true) {
            if (i2 < i) {
                zpVar = zpVarArr[i2];
                if (zpVar != null && zpVar.h == m77Var) {
                    break;
                }
                i2++;
            } else {
                zpVar = null;
                break;
            }
        }
        if (zpVar != null) {
            if (z2) {
                aqVar.f(zpVar.a, zpVar, k);
                aqVar.h(zpVar, true);
                return;
            }
            aqVar.h(zpVar, z);
        }
    }

    @Override
    public final void f() {
        p83 p83Var = (p83) this.a;
        p83Var.F.f();
        IOException iOException = p83Var.H;
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    @Override
    public final Paint.FontMetricsInt f0() {
        return ((b32) this.a).N1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final void finish() {
        Point point = am.q;
        if (point.x > point.y) {
            ((am3) this.a).finishPreviewFragment();
        }
    }

    @Override
    public final int g(long j) {
        if (j < 0) {
            return 0;
        }
        return -1;
    }

    @Override
    public final CharSequence getContentDescription() {
        xx xxVar = (xx) this.a;
        byte b2 = xxVar.b;
        return String.valueOf(Math.round((xxVar.a.getProgress() * (xxVar.c - b2)) + b2));
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final void h(float f) {
        Point point = am.q;
        if (point.x > point.y) {
            ((am3) this.a).movePreviewFragment(f);
        }
    }

    @Override
    public final int h0() {
        xx xxVar = (xx) this.a;
        return xxVar.c - xxVar.b;
    }

    @Override
    public final long i(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        g5f.f(z);
        return 0L;
    }

    @Override
    public final void k(c81 c81Var, l81 l81Var, boolean z) {
        HashSet hashSet;
        int i;
        i81 i81Var = (i81) this.a;
        if (c81Var != null) {
            if (i81Var.e0.j.size() <= 0 && !z) {
                if (i81Var.H > 0 && i81Var.getParentActivity() != null) {
                    c81Var.getClass();
                    m81 m81Var = new m81(true);
                    SparseArray sparseArray = c81Var.d;
                    Object obj = sparseArray.get(0);
                    ArrayList arrayList = m81Var.d;
                    if (obj != null) {
                        arrayList.addAll(((d81) sparseArray.get(0)).b);
                    }
                    if (sparseArray.get(1) != null) {
                        arrayList.addAll(((d81) sparseArray.get(1)).b);
                    }
                    Object obj2 = sparseArray.get(2);
                    ArrayList arrayList2 = m81Var.e;
                    if (obj2 != null) {
                        arrayList2.addAll(((d81) sparseArray.get(2)).b);
                    }
                    Object obj3 = sparseArray.get(3);
                    ArrayList arrayList3 = m81Var.f;
                    if (obj3 != null) {
                        arrayList3.addAll(((d81) sparseArray.get(3)).b);
                    }
                    Object obj4 = sparseArray.get(4);
                    ArrayList arrayList4 = m81Var.g;
                    if (obj4 != null) {
                        arrayList4.addAll(((d81) sparseArray.get(4)).b);
                    }
                    int i2 = 0;
                    while (true) {
                        int size = arrayList.size();
                        hashSet = m81Var.j;
                        if (i2 >= size) {
                            break;
                        }
                        hashSet.add((l81) arrayList.get(i2));
                        if (((l81) arrayList.get(i2)).d == 0) {
                            m81Var.r += ((l81) arrayList.get(i2)).c;
                            i = i2;
                        } else {
                            i = i2;
                            m81Var.s += ((l81) arrayList.get(i)).c;
                        }
                        i2 = i + 1;
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        hashSet.add((l81) arrayList2.get(i3));
                        m81Var.t += ((l81) arrayList2.get(i3)).c;
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        hashSet.add((l81) arrayList3.get(i4));
                        m81Var.u += ((l81) arrayList3.get(i4)).c;
                    }
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        hashSet.add((l81) arrayList4.get(i5));
                        m81Var.v += ((l81) arrayList4.get(i5)).c;
                    }
                    m81Var.m = true;
                    m81Var.n = true;
                    m81Var.o = true;
                    m81Var.p = true;
                    m81Var.q = true;
                    Collections.sort(arrayList, new va((byte) 14));
                    Collections.sort(arrayList2, new va((byte) 14));
                    Collections.sort(arrayList3, new va((byte) 14));
                    Collections.sort(arrayList4, new va((byte) 14));
                    Collections.sort(m81Var.h, new va((byte) 14));
                    mh3 mh3Var = new mh3(i81Var, c81Var, m81Var, new w27(i81Var, c81Var, (byte) 10));
                    i81Var.a0 = mh3Var;
                    i81Var.showDialog(mh3Var);
                    return;
                }
                return;
            }
            m81 m81Var2 = i81Var.e0;
            HashSet hashSet2 = m81Var2.j;
            HashSet hashSet3 = m81Var2.l;
            long j = c81Var.a;
            SparseArray sparseArray2 = c81Var.d;
            if (!hashSet3.contains(Long.valueOf(j))) {
                for (int i6 = 0; i6 < sparseArray2.size(); i6++) {
                    ArrayList arrayList5 = ((d81) sparseArray2.valueAt(i6)).b;
                    int size2 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        l81 l81Var2 = (l81) obj5;
                        if (hashSet2.add(l81Var2)) {
                            m81Var2.k += l81Var2.c;
                        }
                    }
                }
            } else {
                for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                    ArrayList arrayList6 = ((d81) sparseArray2.valueAt(i8)).b;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj6 = arrayList6.get(i9);
                        i9++;
                        l81 l81Var3 = (l81) obj6;
                        if (hashSet2.remove(l81Var3)) {
                            m81Var2.k -= l81Var3.c;
                        }
                    }
                }
            }
            m81Var2.c();
            i81Var.N.e();
            i81Var.y0();
        } else if (l81Var != null) {
            i81Var.e0.i(l81Var);
            i81Var.N.e();
            i81Var.y0();
        }
    }

    @Override
    public final float k0() {
        return j10.d(9.66f, oh0.h(ju0.a0((ju0) this.a).b), 0);
    }

    @Override
    public final void m(boolean z, float f) {
        byte b2;
        xx xxVar = (xx) this.a;
        int round = Math.round(((xxVar.c - b2) * f) + xxVar.b);
        if (round != uma.U0) {
            uma.U0 = round;
            SharedPreferences.Editor edit = li7.e1().edit();
            edit.putInt("iv_font_size", uma.U0);
            edit.commit();
            xxVar.f.v0[0].getAdapter().E.clear();
            o oVar = xxVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.v0[i].c.f();
                zx zxVar = oVar.v0[i].c;
                ArrayList arrayList = zxVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(zxVar.M);
                Utilities.e.c(zxVar.M, 100L);
            }
            xxVar.invalidate();
        }
    }

    @Override
    public final List n(long j) {
        if (j >= 0) {
            return (List) this.a;
        }
        return Collections.EMPTY_LIST;
    }

    @Override
    public final int n0() {
        return ju0.b0((ju0) this.a).d;
    }

    @Override
    public final void o(int i) {
        am.f3(new je2(this, (byte) 5));
    }

    @Override
    public final void p(xh3 xh3Var) {
        ((am3) this.a).d5(xh3Var);
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        ((oa2) this.a).k0(f);
    }

    @Override
    public final float r1() {
        return 0.0f;
    }

    @Override
    public final int s() {
        return 1;
    }

    @Override
    public final int s1() {
        return 0;
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final int t0() {
        return 0;
    }

    @Override
    public final void u(boolean z) {
        ((gwc) this.a).setLanguagePillHidden(z);
    }

    @Override
    public final void v(boolean z) {
        on0 on0Var = ((ju0) this.a).s;
        if (on0Var != null) {
            on0Var.a(z, true);
        }
    }

    @Override
    public final void x(RectF rectF) {
        rectF.set(((gwc) this.a).T);
    }

    @Override
    public final void y(boolean z) {
        fj1 fj1Var = (fj1) this.a;
        if (fj1.q0(fj1Var) instanceof ej1) {
            fj1 fj1Var2 = ((ej1) fj1.r0(fj1Var)).a;
            fj1Var2.K = !fj1Var2.K;
            fj1Var2.l1();
            fj1Var2.h1(false);
        }
        fj1Var.c1(b(), false);
        fj1Var.h1(false);
    }

    @Override
    public final void z() {
        i81 i81Var = (i81) this.a;
        m81 m81Var = i81Var.e0;
        if (m81Var != null && m81Var.j.size() > 0) {
            i81Var.e0.d();
            u71 u71Var = i81Var.N;
            if (u71Var != null) {
                u71Var.f(false);
                i81Var.N.e();
            }
        }
    }

    @Override
    public final void G0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void dismiss() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void w0() {
    }

    @Override
    public final void M0(String str) {
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    @Override
    public final void i0(boolean z) {
    }

    @Override
    public final void z0(boolean z) {
    }

    @Override
    public final void l(float f, float f2) {
    }

    @Override
    public final void E(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override
    public final void E1(View view, float f, float f2) {
    }

    @Override
    public final void j(View view, float f, float f2) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }

    @Override
    public final void u0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    public a55(Object obj) {
        this.a = obj;
    }
}
