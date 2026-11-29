package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.RectF;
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
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class p15 implements b47, w47, m1a, v86, ona, m81, ihb, ktb, lj1, shc, ei4, SuccessContinuation, pn4, ko3 {
    public static volatile p15 b;
    public static volatile p15 d;
    public Object a;
    public static final Object c = new Object();
    public static final njd e = new njd((byte) 2);

    public p15(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                return;
            case 2:
                jie jieVar = jie.c;
                zee zeeVar = new zee(new lge[]{bnf.h, e});
                Charset charset = ibe.a;
                this.a = zeeVar;
                return;
            case 19:
                this.a = new LinkedHashMap();
                return;
            case 28:
                this.a = new zj6();
                return;
            case 29:
                this.a = new HashMap();
                return;
            default:
                this.a = new HashSet();
                return;
        }
    }

    public static p15 F() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new p15((byte) 1);
                }
            }
        }
        p15 p15Var = d;
        hze.h(p15Var);
        return p15Var;
    }

    @Override
    public final void A() {
        ((ld0) this.a).a.invalidate();
    }

    @Override
    public final boolean B(d47 d47Var, MenuItem menuItem) {
        e9 e9Var = ((ActionMenuView) this.a).Q;
        if (e9Var != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((ha9) e9Var).b).a0.c).iterator();
            while (it.hasNext()) {
                if (((fr4) it.next()).a.p()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final lk C(float f, float f2, int i, int i2) {
        int i3;
        lk b2;
        lk b3;
        int i4 = (int) (f2 * f);
        int max = Math.max(0, i - i4);
        rk0 rk0Var = (rk0) this.a;
        int min = Math.min(rk0Var.a - 1, i + i4) - max;
        float f3 = 3.0f * f;
        if (min >= f3) {
            int max2 = Math.max(0, i2 - i4);
            int min2 = Math.min(rk0Var.b - 1, i2 + i4) - max2;
            if (min2 >= f3) {
                rk0 rk0Var2 = (rk0) this.a;
                mk mkVar = new mk(rk0Var2, max, max2, min, min2, f);
                int i5 = mkVar.e;
                int i6 = mkVar.c;
                int i7 = i5 + i6;
                int i8 = mkVar.f;
                int i9 = (i8 / 2) + mkVar.d;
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
                    while (i12 < i7 && !rk0Var2.b(i12, i11)) {
                        i12++;
                    }
                    int i13 = 0;
                    while (i12 < i7) {
                        if (rk0Var2.b(i12, i11)) {
                            if (i13 == 1) {
                                iArr[1] = iArr[1] + 1;
                            } else if (i13 == 2) {
                                if (mkVar.a(iArr) && (b3 = mkVar.b(i11, i12, iArr)) != null) {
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
                    if (mkVar.a(iArr) && (b2 = mkVar.b(i11, i7, iArr)) != null) {
                        return b2;
                    }
                }
                ArrayList arrayList = mkVar.b;
                if (!arrayList.isEmpty()) {
                    return (lk) arrayList.get(0);
                }
                throw yo7.a();
            }
            throw yo7.a();
        }
        throw yo7.a();
    }

    public final SparseIntArray E(long j) {
        return (SparseIntArray) ((zj6) this.a).f(j);
    }

    public final Set G() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    public final zi2 H() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (zi2 zi2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(zi2Var.b);
            arrayList2.add(zi2Var.c);
            arrayList3.add(zi2Var.d);
            arrayList4.add(zi2Var.e);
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
        kze.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new zi2(iArr3, dwe.a((long[][]) arrayList2.toArray(new long[arrayList2.size()])), dwe.a((long[][]) arrayList3.toArray(new long[arrayList3.size()])), dwe.a((long[][]) arrayList4.toArray(new long[arrayList4.size()])));
    }

    public final float I(int i, int i2, int i3, int i4) {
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
        p15 p15Var;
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
                    p15Var = this;
                } else {
                    z2 = false;
                    p15Var = this;
                    i13 = abs;
                }
                if (z2 == ((rk0) p15Var.a).b(i11, i12)) {
                    if (i20 == 2) {
                        return nwe.b(i18, i19, i5, i6);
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
            return nwe.b(i17, i8, i5, i6);
        }
        return Float.NaN;
    }

    public final float J(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        rk0 rk0Var = (rk0) this.a;
        float I = I(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = rk0Var.a;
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
            int i10 = rk0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (I(i, i2, (int) (((i5 - i) * f2) + i), i6) + I) - 1.0f;
    }

    public final void K(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if (!(serviceConnection instanceof hdf) && concurrentHashMap.containsKey(serviceConnection)) {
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

    public final boolean L(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((r6d.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!(serviceConnection instanceof hdf)) {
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
    public final void Q1(d47 d47Var) {
        e29 e29Var = ((ActionMenuView) this.a).L;
        if (e29Var != null) {
            e29Var.Q1(d47Var);
        }
    }

    @Override
    public final boolean a() {
        wi1 wi1Var = (wi1) this.a;
        if (wi1.n0(wi1Var) != null) {
            return wi1.o0(wi1Var).a();
        }
        return brb.I.o();
    }

    @Override
    public final int b(long j) {
        if (j < 0) {
            return 0;
        }
        return -1;
    }

    @Override
    public final float c0() {
        return b10.d(9.66f, fh0.f(au0.Z((au0) this.a).b), 0);
    }

    @Override
    public final void clear() {
        ((z71) this.a).i0();
    }

    @Override
    public final boolean d(wh4 wh4Var) {
        return false;
    }

    @Override
    public final void d0(boolean z) {
        ((zqc) this.a).setLanguagePillHidden(z);
    }

    @Override
    public final void f(d47 d47Var, boolean z) {
        boolean z2;
        int i;
        aq aqVar;
        bq bqVar = (bq) this.a;
        d47 k = d47Var.k();
        int i2 = 0;
        if (k != d47Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            d47Var = k;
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
                if (aqVar != null && aqVar.h == d47Var) {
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
    public final void g(t71 t71Var, c81 c81Var, boolean z) {
        HashSet hashSet;
        int i;
        z71 z71Var = (z71) this.a;
        if (t71Var != null) {
            if (z71Var.e0.j.size() <= 0 && !z) {
                if (z71Var.H > 0 && z71Var.getParentActivity() != null) {
                    t71Var.getClass();
                    d81 d81Var = new d81(true);
                    SparseArray sparseArray = t71Var.d;
                    Object obj = sparseArray.get(0);
                    ArrayList arrayList = d81Var.d;
                    if (obj != null) {
                        arrayList.addAll(((u71) sparseArray.get(0)).b);
                    }
                    if (sparseArray.get(1) != null) {
                        arrayList.addAll(((u71) sparseArray.get(1)).b);
                    }
                    Object obj2 = sparseArray.get(2);
                    ArrayList arrayList2 = d81Var.e;
                    if (obj2 != null) {
                        arrayList2.addAll(((u71) sparseArray.get(2)).b);
                    }
                    Object obj3 = sparseArray.get(3);
                    ArrayList arrayList3 = d81Var.f;
                    if (obj3 != null) {
                        arrayList3.addAll(((u71) sparseArray.get(3)).b);
                    }
                    Object obj4 = sparseArray.get(4);
                    ArrayList arrayList4 = d81Var.g;
                    if (obj4 != null) {
                        arrayList4.addAll(((u71) sparseArray.get(4)).b);
                    }
                    int i2 = 0;
                    while (true) {
                        int size = arrayList.size();
                        hashSet = d81Var.j;
                        if (i2 >= size) {
                            break;
                        }
                        hashSet.add((c81) arrayList.get(i2));
                        if (((c81) arrayList.get(i2)).d == 0) {
                            d81Var.r += ((c81) arrayList.get(i2)).c;
                            i = i2;
                        } else {
                            i = i2;
                            d81Var.s += ((c81) arrayList.get(i)).c;
                        }
                        i2 = i + 1;
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        hashSet.add((c81) arrayList2.get(i3));
                        d81Var.t += ((c81) arrayList2.get(i3)).c;
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        hashSet.add((c81) arrayList3.get(i4));
                        d81Var.u += ((c81) arrayList3.get(i4)).c;
                    }
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        hashSet.add((c81) arrayList4.get(i5));
                        d81Var.v += ((c81) arrayList4.get(i5)).c;
                    }
                    d81Var.m = true;
                    d81Var.n = true;
                    d81Var.o = true;
                    d81Var.p = true;
                    d81Var.q = true;
                    Collections.sort(arrayList, new ta((byte) 14));
                    Collections.sort(arrayList2, new ta((byte) 14));
                    Collections.sort(arrayList3, new ta((byte) 14));
                    Collections.sort(arrayList4, new ta((byte) 14));
                    Collections.sort(d81Var.h, new ta((byte) 14));
                    mg3 mg3Var = new mg3(z71Var, t71Var, d81Var, new si2(z71Var, t71Var, false, (byte) 13));
                    z71Var.a0 = mg3Var;
                    z71Var.showDialog(mg3Var);
                    return;
                }
                return;
            }
            d81 d81Var2 = z71Var.e0;
            HashSet hashSet2 = d81Var2.j;
            HashSet hashSet3 = d81Var2.l;
            long j = t71Var.a;
            SparseArray sparseArray2 = t71Var.d;
            if (!hashSet3.contains(Long.valueOf(j))) {
                for (int i6 = 0; i6 < sparseArray2.size(); i6++) {
                    ArrayList arrayList5 = ((u71) sparseArray2.valueAt(i6)).b;
                    int size2 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        c81 c81Var2 = (c81) obj5;
                        if (hashSet2.add(c81Var2)) {
                            d81Var2.k += c81Var2.c;
                        }
                    }
                }
            } else {
                for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                    ArrayList arrayList6 = ((u71) sparseArray2.valueAt(i8)).b;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj6 = arrayList6.get(i9);
                        i9++;
                        c81 c81Var3 = (c81) obj6;
                        if (hashSet2.remove(c81Var3)) {
                            d81Var2.k -= c81Var3.c;
                        }
                    }
                }
            }
            d81Var2.c();
            z71Var.N.e();
            z71Var.x0();
        } else if (c81Var != null) {
            z71Var.e0.i(c81Var);
            z71Var.N.e();
            z71Var.x0();
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        cy cyVar = (cy) this.a;
        byte b2 = cyVar.b;
        return String.valueOf(Math.round((cyVar.a.getProgress() * (cyVar.c - b2)) + b2));
    }

    @Override
    public final int h0() {
        return au0.a0((au0) this.a).d;
    }

    @Override
    public final long i(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        kze.f(z);
        return 0L;
    }

    @Override
    public final int i0() {
        cy cyVar = (cy) this.a;
        return cyVar.c - cyVar.b;
    }

    @Override
    public final void invalidate() {
        ((bd2) ((sc2) this.a).b).invalidate();
    }

    @Override
    public final Object j(qn4 qn4Var, fy2 fy2Var) {
        Object j = ((pk4) this.a).j(new h93(qn4Var, (byte) 0), fy2Var);
        if (j == bz2.a) {
            return j;
        }
        return icc.a;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void l0(RectF rectF) {
        rectF.set(((zqc) this.a).R);
    }

    @Override
    public final List m(long j) {
        if (j >= 0) {
            return (List) this.a;
        }
        return Collections.EMPTY_LIST;
    }

    @Override
    public final boolean n(float f) {
        return false;
    }

    @Override
    public final void o(boolean z, float f) {
        byte b2;
        cy cyVar = (cy) this.a;
        int round = Math.round(((cyVar.c - b2) * f) + cyVar.b);
        if (round != rha.V0) {
            rha.V0 = round;
            SharedPreferences.Editor edit = ye7.f1().edit();
            edit.putInt("iv_font_size", rha.V0);
            edit.commit();
            cyVar.f.v0[0].getAdapter().E.clear();
            o oVar = cyVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.v0[i].c.f();
                ey eyVar = oVar.v0[i].c;
                ArrayList arrayList = eyVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(eyVar.M);
                Utilities.e.d(eyVar.M, 100L);
            }
            cyVar.invalidate();
        }
    }

    @Override
    public final int q() {
        return 1;
    }

    @Override
    public final void r(s67 s67Var) {
        dq2 dq2Var = (dq2) this.a;
        dq2Var.t1.presentFragment(h0a.N(dq2Var.a, s67Var));
        dq2Var.dismiss();
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void t(boolean z) {
        fn0 fn0Var = ((au0) this.a).s;
        if (fn0Var != null) {
            fn0Var.a(z, true);
        }
    }

    @Override
    public final Task then(Object obj) {
        aea aeaVar = (aea) obj;
        d03 d03Var = ((b03) this.a).e;
        if (aeaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        yz2 yz2Var = d03.r;
        return Tasks.whenAll(d03Var.h(), d03Var.m.h((n13) d03Var.e.b, null));
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final void v() {
        z71 z71Var = (z71) this.a;
        d81 d81Var = z71Var.e0;
        if (d81Var != null && d81Var.j.size() > 0) {
            z71Var.e0.d();
            l71 l71Var = z71Var.N;
            if (l71Var != null) {
                l71Var.f(false);
                z71Var.N.e();
            }
        }
    }

    @Override
    public final void w(boolean z) {
        wi1 wi1Var = (wi1) this.a;
        if (wi1.p0(wi1Var) instanceof vi1) {
            wi1 wi1Var2 = ((vi1) wi1.q0(wi1Var)).a;
            wi1Var2.K = !wi1Var2.K;
            wi1Var2.k1();
            wi1Var2.g1(false);
        }
        wi1Var.b1(a(), false);
        wi1Var.g1(false);
    }

    @Override
    public final View w0() {
        return (zqc) this.a;
    }

    @Override
    public final boolean x0(d47 d47Var) {
        Window.Callback callback;
        bq bqVar = (bq) this.a;
        if (d47Var == d47Var.k() && bqVar.P && (callback = bqVar.f.getCallback()) != null && !bqVar.a0) {
            callback.onMenuOpened(108, d47Var);
            return true;
        }
        return true;
    }

    public final void y(zi2 zi2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = zi2Var.e;
        if (jArr.length > 0 && !linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            linkedHashMap.put(Long.valueOf(zi2Var.e[0]), zi2Var);
        }
    }

    public final float z(zi4 zi4Var, zi4 zi4Var2) {
        int i = (int) zi4Var.b;
        int i2 = (int) zi4Var2.b;
        float J = J((int) zi4Var.a, i, (int) zi4Var2.a, i2);
        float J2 = J((int) zi4Var2.a, i2, (int) zi4Var.a, i);
        if (Float.isNaN(J)) {
            return J2 / 7.0f;
        }
        if (Float.isNaN(J2)) {
            return J / 7.0f;
        }
        return (J + J2) / 14.0f;
    }

    @Override
    public final void c() {
    }

    @Override
    public final void dismiss() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void h(s67 s67Var, View view, int i) {
    }

    public p15(um5 um5Var) {
        hze.h(um5Var);
        this.a = um5Var;
    }

    public p15(Object obj) {
        this.a = obj;
    }
}
