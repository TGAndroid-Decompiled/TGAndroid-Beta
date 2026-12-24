package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class d65 implements n97, ia7, p9a, im0, yva, v81, c3c, uj1, i97, isc, uk4, SuccessContinuation, jq4, eq3, mua {
    public static volatile d65 b;
    public static volatile d65 d;
    public Object a;
    public static final Object c = new Object();
    public static final rud e = new rud((byte) 2);

    public d65(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                return;
            case 2:
                lte lteVar = lte.c;
                yfe yfeVar = new yfe(new nre[]{eyf.h, e});
                Charset charset = lme.a;
                this.a = yfeVar;
                return;
            case 18:
                this.a = new LinkedHashMap();
                return;
            case 27:
                this.a = new kp6();
                return;
            case 28:
                this.a = new HashMap();
                return;
            default:
                this.a = new HashSet();
                return;
        }
    }

    public static d65 w() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new d65((byte) 1);
                }
            }
        }
        d65 d65Var = d;
        saf.h(d65Var);
        return d65Var;
    }

    public final float B(int i, int i2, int i3, int i4) {
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        d65 d65Var;
        int i13;
        boolean z3 = true;
        if (Math.abs(i4 - i2) > Math.abs(i3 - i)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i14 = 2;
        int i15 = (-abs) / 2;
        int i16 = -1;
        if (i5 < i7) {
            i9 = 1;
        } else {
            i9 = -1;
        }
        if (i6 < i8) {
            i16 = 1;
        }
        int i17 = i7 + i9;
        int i18 = i5;
        int i19 = i6;
        int i20 = 0;
        while (true) {
            if (i18 != i17) {
                if (z) {
                    i12 = i18;
                    i11 = i19;
                } else {
                    i11 = i18;
                    i12 = i19;
                }
                boolean z4 = z;
                if (i20 == z3) {
                    z2 = z3;
                    i13 = abs;
                    d65Var = this;
                } else {
                    z2 = false;
                    d65Var = this;
                    i13 = abs;
                }
                if (z2 == ((al0) d65Var.a).b(i11, i12)) {
                    if (i20 == 2) {
                        return t7f.b(i18, i19, i5, i6);
                    }
                    i20++;
                }
                i15 += abs2;
                if (i15 > 0) {
                    if (i19 == i8) {
                        i10 = 2;
                        break;
                    }
                    i19 += i16;
                    i15 -= i13;
                }
                i18 += i9;
                abs = i13;
                z = z4;
                z3 = true;
                i14 = 2;
            } else {
                i10 = i14;
                break;
            }
        }
        if (i20 == i10) {
            return t7f.b(i17, i8, i5, i6);
        }
        return Float.NaN;
    }

    public final float C(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        al0 al0Var = (al0) this.a;
        float B = B(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = al0Var.a;
            if (i5 >= i7) {
                int i8 = i7 - 1;
                f = ((i7 - 1) - i) / (i5 - i);
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f3 = i2;
        int i9 = (int) (f3 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f3 / (i2 - i9);
        } else {
            int i10 = al0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (B(i, i2, (int) (((i5 - i) * f2) + i), i6) + B) - 1.0f;
    }

    @Override
    public final boolean D(p97 p97Var, MenuItem menuItem) {
        h9 h9Var = ((ActionMenuView) this.a).Q;
        if (h9Var != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((k59) h9Var).b).a0.d).iterator();
            while (it.hasNext()) {
                if (((au4) it.next()).a.p()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public final void E(int i, int i2, CharSequence charSequence, boolean z) {
        u22 u22Var = (u22) this.a;
        if (u22Var.i0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(u22Var.i0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                sy3.l(spannableStringBuilder, u22Var.i0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            u22Var.i0().setText(spannableStringBuilder);
            u22Var.i0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    public final void F(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if (!(serviceConnection instanceof kof) && concurrentHashMap.containsKey(serviceConnection)) {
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
    public final void G(boolean z) {
        ((t1d) this.a).setLanguagePillHidden(z);
    }

    public final boolean H(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((vhd.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!(serviceConnection instanceof kof)) {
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
    public final int H0() {
        return 0;
    }

    @Override
    public final float L() {
        return o40.d(9.66f, oh0.h(fu0.Z((fu0) this.a).b), 0);
    }

    @Override
    public final void M(RectF rectF) {
        rectF.set(((t1d) this.a).T);
    }

    @Override
    public final int N() {
        return fu0.a0((fu0) this.a).d;
    }

    @Override
    public final int P0() {
        xc0 xc0Var = (xc0) this.a;
        vm0 vm0Var = xc0Var.b0;
        return fp2.f(xc0Var.c0, 352321535, vm0Var.a(vm0Var.d));
    }

    @Override
    public final int P1() {
        xc0 xc0Var = (xc0) this.a;
        vm0 vm0Var = xc0Var.b0;
        return p0c.p1(xc0Var.c0, vm0Var.a(vm0Var.b));
    }

    @Override
    public final float S0() {
        return -1.0f;
    }

    @Override
    public final float T0() {
        return -1.0f;
    }

    @Override
    public final View U() {
        return (t1d) this.a;
    }

    @Override
    public final boolean a() {
        fj1 fj1Var = (fj1) this.a;
        if (fj1.n0(fj1Var) != null) {
            return fj1.p0(fj1Var).a();
        }
        return p0c.I.o();
    }

    @Override
    public final boolean b(nk4 nk4Var) {
        return false;
    }

    @Override
    public final void clear() {
        ((i81) this.a).i0();
    }

    @Override
    public final void d(c81 c81Var, l81 l81Var, boolean z) {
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
                    Collections.sort(arrayList, new wa((byte) 14));
                    Collections.sort(arrayList2, new wa((byte) 14));
                    Collections.sort(arrayList3, new wa((byte) 14));
                    Collections.sort(arrayList4, new wa((byte) 14));
                    Collections.sort(m81Var.h, new wa((byte) 14));
                    wh3 wh3Var = new wh3(i81Var, c81Var, m81Var, new vj2(i81Var, c81Var, false, (byte) 12));
                    i81Var.a0 = wh3Var;
                    i81Var.showDialog(wh3Var);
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
    public final void d2(p97 p97Var) {
        hm8 hm8Var = ((ActionMenuView) this.a).L;
        if (hm8Var != null) {
            hm8Var.d2(p97Var);
        }
    }

    @Override
    public final Object e(kq4 kq4Var, nz2 nz2Var) {
        Object e2 = ((fn4) this.a).e(new pa3(kq4Var, (byte) 0), nz2Var);
        if (e2 == j03.a) {
            return e2;
        }
        return emc.a;
    }

    @Override
    public final void g(p97 p97Var, boolean z) {
        boolean z2;
        int i;
        aq aqVar;
        bq bqVar = (bq) this.a;
        p97 k = p97Var.k();
        int i2 = 0;
        if (k != p97Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            p97Var = k;
        }
        aq[] aqVarArr = bqVar.V;
        if (aqVarArr != null) {
            i = aqVarArr.length;
        } else {
            i = 0;
        }
        while (true) {
            if (i2 < i) {
                aqVar = aqVarArr[i2];
                if (aqVar != null && aqVar.h == p97Var) {
                    break;
                }
                i2++;
            } else {
                aqVar = null;
                break;
            }
        }
        if (aqVar != null) {
            if (z2) {
                bqVar.f(aqVar.a, aqVar, k);
                bqVar.h(aqVar, true);
                return;
            }
            bqVar.h(aqVar, z);
        }
    }

    @Override
    public final boolean g0(p97 p97Var) {
        Window.Callback callback;
        bq bqVar = (bq) this.a;
        if (p97Var == p97Var.k() && bqVar.P && (callback = bqVar.f.getCallback()) != null && !bqVar.a0) {
            callback.onMenuOpened(108, p97Var);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence getContentDescription() {
        yx yxVar = (yx) this.a;
        byte b2 = yxVar.b;
        return String.valueOf(Math.round((yxVar.a.getProgress() * (yxVar.c - b2)) + b2));
    }

    @Override
    public final void h(fc7 fc7Var) {
        gr2 gr2Var = (gr2) this.a;
        gr2Var.p1.presentFragment(i8a.M(gr2Var.a, fc7Var));
        gr2Var.dismiss();
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final void invalidate() {
        ((yd2) ((od2) this.a).b).invalidate();
    }

    @Override
    public final int j() {
        xc0 xc0Var = (xc0) this.a;
        vm0 vm0Var = xc0Var.b0;
        return p0c.p1(xc0Var.c0, vm0Var.a(vm0Var.e));
    }

    @Override
    public final void l(boolean z, float f) {
        byte b2;
        yx yxVar = (yx) this.a;
        int round = Math.round(((yxVar.c - b2) * f) + yxVar.b);
        if (round != hqa.W0) {
            hqa.W0 = round;
            SharedPreferences.Editor edit = pk7.e1().edit();
            edit.putInt("iv_font_size", hqa.W0);
            edit.commit();
            yxVar.f.v0[0].getAdapter().E.clear();
            o oVar = yxVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.v0[i].c.f();
                ay ayVar = oVar.v0[i].c;
                ArrayList arrayList = ayVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(ayVar.M);
                Utilities.e.c(ayVar.M, 100L);
            }
            yxVar.invalidate();
        }
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final int m0() {
        yx yxVar = (yx) this.a;
        return yxVar.c - yxVar.b;
    }

    @Override
    public final void n(boolean z) {
        fj1 fj1Var = (fj1) this.a;
        if (fj1.q0(fj1Var) instanceof ej1) {
            fj1 fj1Var2 = ((ej1) fj1.r0(fj1Var)).a;
            fj1Var2.K = !fj1Var2.K;
            fj1Var2.l1();
            fj1Var2.h1(false);
        }
        fj1Var.c1(a(), false);
        fj1Var.h1(false);
    }

    @Override
    public final void o(boolean z) {
        mn0 mn0Var = ((fu0) this.a).s;
        if (mn0Var != null) {
            mn0Var.a(z, true);
        }
    }

    public final void p(ck2 ck2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = ck2Var.e;
        if (jArr.length > 0 && !linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            linkedHashMap.put(Long.valueOf(ck2Var.e[0]), ck2Var);
        }
    }

    @Override
    public final Paint.FontMetricsInt r() {
        return ((u22) this.a).N1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final int r0() {
        xc0 xc0Var = (xc0) this.a;
        vm0 vm0Var = xc0Var.b0;
        return fp2.f(xc0Var.c0, 553648127, vm0Var.a(vm0Var.c));
    }

    @Override
    public final void s() {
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

    public final float t(ql4 ql4Var, ql4 ql4Var2) {
        int i = (int) ql4Var.b;
        int i2 = (int) ql4Var2.b;
        float C = C((int) ql4Var.a, i, (int) ql4Var2.a, i2);
        float C2 = C((int) ql4Var2.a, i2, (int) ql4Var.a, i);
        if (Float.isNaN(C)) {
            return C2 / 7.0f;
        }
        if (Float.isNaN(C2)) {
            return C / 7.0f;
        }
        return (C + C2) / 14.0f;
    }

    @Override
    public final Task then(Object obj) {
        nma nmaVar = (nma) obj;
        l13 l13Var = ((j13) this.a).e;
        if (nmaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        g13 g13Var = l13.r;
        return Tasks.whenAll(l13Var.h(), l13Var.m.h((w23) l13Var.e.b, null));
    }

    public final fk u(float f, float f2, int i, int i2) {
        int i3;
        fk b2;
        fk b3;
        int i4 = (int) (f2 * f);
        int max = Math.max(0, i - i4);
        al0 al0Var = (al0) this.a;
        int min = Math.min(al0Var.a - 1, i + i4) - max;
        float f3 = 3.0f * f;
        if (min >= f3) {
            int max2 = Math.max(0, i2 - i4);
            int min2 = Math.min(al0Var.b - 1, i2 + i4) - max2;
            if (min2 >= f3) {
                al0 al0Var2 = (al0) this.a;
                gk gkVar = new gk(al0Var2, max, max2, min, min2, f);
                int i5 = gkVar.e;
                int i6 = gkVar.c;
                int i7 = i5 + i6;
                int i8 = gkVar.f;
                int i9 = (i8 / 2) + gkVar.d;
                int[] iArr = new int[3];
                for (int i10 = 0; i10 < i8; i10++) {
                    if ((i10 & 1) == 0) {
                        i3 = (i10 + 1) / 2;
                    } else {
                        i3 = -((i10 + 1) / 2);
                    }
                    int i11 = i3 + i9;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    iArr[2] = 0;
                    int i12 = i6;
                    while (i12 < i7 && !al0Var2.b(i12, i11)) {
                        i12++;
                    }
                    int i13 = 0;
                    while (i12 < i7) {
                        if (al0Var2.b(i12, i11)) {
                            if (i13 == 1) {
                                iArr[1] = iArr[1] + 1;
                            } else if (i13 == 2) {
                                if (gkVar.a(iArr) && (b3 = gkVar.b(i11, i12, iArr)) != null) {
                                    return b3;
                                }
                                iArr[0] = iArr[2];
                                iArr[1] = 1;
                                iArr[2] = 0;
                                i13 = 1;
                            } else {
                                i13++;
                                iArr[i13] = iArr[i13] + 1;
                            }
                        } else {
                            if (i13 == 1) {
                                i13++;
                            }
                            iArr[i13] = iArr[i13] + 1;
                        }
                        i12++;
                    }
                    if (gkVar.a(iArr) && (b2 = gkVar.b(i11, i7, iArr)) != null) {
                        return b2;
                    }
                }
                ArrayList arrayList = gkVar.b;
                if (!arrayList.isEmpty()) {
                    return (fk) arrayList.get(0);
                }
                throw gw7.a();
            }
            throw gw7.a();
        }
        throw gw7.a();
    }

    public final SparseIntArray v(long j) {
        return (SparseIntArray) ((kp6) this.a).f(j);
    }

    public final Set x() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    @Override
    public final float x1() {
        return 0.0f;
    }

    public final ck2 y() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (ck2 ck2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(ck2Var.b);
            arrayList2.add(ck2Var.c);
            arrayList3.add(ck2Var.d);
            arrayList4.add(ck2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        if (j == i) {
            z = true;
        } else {
            z = false;
        }
        vaf.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new ck2(iArr3, m7f.a((long[][]) arrayList2.toArray(new long[arrayList2.size()])), m7f.a((long[][]) arrayList3.toArray(new long[arrayList3.size()])), m7f.a((long[][]) arrayList4.toArray(new long[arrayList4.size()])));
    }

    @Override
    public final int y1() {
        return 0;
    }

    @Override
    public final void A() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void dismiss() {
    }

    @Override
    public final void I(String str) {
    }

    @Override
    public final void f(fc7 fc7Var, View view, int i) {
    }

    @Override
    public final void k(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override
    public final void z(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    public d65(Object obj) {
        this.a = obj;
    }
}
