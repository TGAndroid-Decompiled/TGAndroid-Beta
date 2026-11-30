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
public final class t05 implements h37, c47, e1a, a86, fna, m71, ygb, xsb, ni1, hhc, uh4, SuccessContinuation, jn4, nn3, ula {
    public static volatile t05 b;
    public static volatile t05 d;
    public Object a;
    public static final Object c = new Object();
    public static final bjd e = new bjd((byte) 2);

    public t05(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                return;
            case 2:
                whe wheVar = whe.c;
                ltd ltdVar = new ltd(new yfe[]{pmf.h, e});
                Charset charset = uae.a;
                this.a = ltdVar;
                return;
            case 19:
                this.a = new LinkedHashMap();
                return;
            case 28:
                this.a = new ej6();
                return;
            default:
                this.a = new HashSet();
                return;
        }
    }

    public static t05 E() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new t05((byte) 1);
                }
            }
        }
        t05 t05Var = d;
        vye.h(t05Var);
        return t05Var;
    }

    public final kj A(float f, float f2, int i, int i2) {
        int i3;
        kj b2;
        kj b3;
        int i4 = (int) (f2 * f);
        int max = Math.max(0, i - i4);
        rj0 rj0Var = (rj0) this.a;
        int min = Math.min(rj0Var.a - 1, i + i4) - max;
        float f3 = 3.0f * f;
        if (min >= f3) {
            int max2 = Math.max(0, i2 - i4);
            int min2 = Math.min(rj0Var.b - 1, i2 + i4) - max2;
            if (min2 >= f3) {
                rj0 rj0Var2 = (rj0) this.a;
                lj ljVar = new lj(rj0Var2, max, max2, min, min2, f);
                int i5 = ljVar.e;
                int i6 = ljVar.c;
                int i7 = i5 + i6;
                int i8 = ljVar.f;
                int i9 = (i8 / 2) + ljVar.d;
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
                    while (i12 < i7 && !rj0Var2.b(i12, i11)) {
                        i12++;
                    }
                    int i13 = 0;
                    while (i12 < i7) {
                        if (rj0Var2.b(i12, i11)) {
                            if (i13 == 1) {
                                iArr[1] = iArr[1] + 1;
                            } else if (i13 == 2) {
                                if (ljVar.a(iArr) && (b3 = ljVar.b(i11, i12, iArr)) != null) {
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
                    if (ljVar.a(iArr) && (b2 = ljVar.b(i11, i7, iArr)) != null) {
                        return b2;
                    }
                }
                ArrayList arrayList = ljVar.b;
                if (!arrayList.isEmpty()) {
                    return (kj) arrayList.get(0);
                }
                throw oo7.a();
            }
            throw oo7.a();
        }
        throw oo7.a();
    }

    @Override
    public final boolean B(j37 j37Var, MenuItem menuItem) {
        e9 e9Var = ((ActionMenuView) this.a).Q;
        if (e9Var != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((r29) e9Var).b).a0.c).iterator();
            while (it.hasNext()) {
                if (((ar4) it.next()).a.p()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final SparseIntArray C(long j) {
        return (SparseIntArray) ((ej6) this.a).f(j);
    }

    public final Set F() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    public final ai2 G() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (ai2 ai2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(ai2Var.b);
            arrayList2.add(ai2Var.c);
            arrayList3.add(ai2Var.d);
            arrayList4.add(ai2Var.e);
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
        yye.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new ai2(iArr3, qve.a((long[][]) arrayList2.toArray(new long[arrayList2.size()])), qve.a((long[][]) arrayList3.toArray(new long[arrayList3.size()])), qve.a((long[][]) arrayList4.toArray(new long[arrayList4.size()])));
    }

    @Override
    public final void H() {
        ((lc0) this.a).a.invalidate();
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
        t05 t05Var;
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
                    t05Var = this;
                } else {
                    z2 = false;
                    t05Var = this;
                    i13 = abs;
                }
                if (z2 == ((rj0) t05Var.a).b(i11, i12)) {
                    if (i20 == 2) {
                        return awe.b(i18, i19, i5, i6);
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
            return awe.b(i17, i8, i5, i6);
        }
        return Float.NaN;
    }

    public final float J(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        rj0 rj0Var = (rj0) this.a;
        float I = I(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = rj0Var.a;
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
            int i10 = rj0Var.b;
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
        if (!(serviceConnection instanceof vcf) && concurrentHashMap.containsKey(serviceConnection)) {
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
                if ((e6d.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!(serviceConnection instanceof vcf)) {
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
    public final void Q1(j37 j37Var) {
        t29 t29Var = ((ActionMenuView) this.a).L;
        if (t29Var != null) {
            t29Var.Q1(j37Var);
        }
    }

    @Override
    public final boolean a() {
        yh1 yh1Var = (yh1) this.a;
        if (yh1.l0(yh1Var) != null) {
            return yh1.m0(yh1Var).a();
        }
        return pqb.I.o();
    }

    @Override
    public final int b(long j) {
        if (j < 0) {
            return 0;
        }
        return -1;
    }

    @Override
    public final void clear() {
        ((a71) this.a).g0();
    }

    @Override
    public final boolean d(nh4 nh4Var) {
        return false;
    }

    @Override
    public final float e0() {
        return b00.d(9.66f, eg0.f(at0.X((at0) this.a).b), 0);
    }

    @Override
    public final void f(j37 j37Var, boolean z) {
        boolean z2;
        int i;
        ap apVar;
        bp bpVar = (bp) this.a;
        j37 k = j37Var.k();
        int i2 = 0;
        if (k != j37Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            j37Var = k;
        }
        ap[] apVarArr = bpVar.V;
        if (apVarArr != null) {
            i = apVarArr.length;
        } else {
            i = 0;
        }
        while (true) {
            if (i2 < i) {
                apVar = apVarArr[i2];
                if (apVar != null && apVar.h == j37Var) {
                    break;
                }
                i2++;
            } else {
                apVar = null;
                break;
            }
        }
        if (apVar != null) {
            if (z2) {
                bpVar.f(apVar.a, apVar, k);
                bpVar.h(apVar, true);
                return;
            }
            bpVar.h(apVar, z);
        }
    }

    @Override
    public final void f0(boolean z) {
        ((pqc) this.a).setLanguagePillHidden(z);
    }

    @Override
    public final void g(u61 u61Var, d71 d71Var, boolean z) {
        HashSet hashSet;
        int i;
        a71 a71Var = (a71) this.a;
        if (u61Var != null) {
            if (a71Var.e0.j.size() <= 0 && !z) {
                if (a71Var.H > 0 && a71Var.getParentActivity() != null) {
                    u61Var.getClass();
                    e71 e71Var = new e71(true);
                    SparseArray sparseArray = u61Var.d;
                    Object obj = sparseArray.get(0);
                    ArrayList arrayList = e71Var.d;
                    if (obj != null) {
                        arrayList.addAll(((v61) sparseArray.get(0)).b);
                    }
                    if (sparseArray.get(1) != null) {
                        arrayList.addAll(((v61) sparseArray.get(1)).b);
                    }
                    Object obj2 = sparseArray.get(2);
                    ArrayList arrayList2 = e71Var.e;
                    if (obj2 != null) {
                        arrayList2.addAll(((v61) sparseArray.get(2)).b);
                    }
                    Object obj3 = sparseArray.get(3);
                    ArrayList arrayList3 = e71Var.f;
                    if (obj3 != null) {
                        arrayList3.addAll(((v61) sparseArray.get(3)).b);
                    }
                    Object obj4 = sparseArray.get(4);
                    ArrayList arrayList4 = e71Var.g;
                    if (obj4 != null) {
                        arrayList4.addAll(((v61) sparseArray.get(4)).b);
                    }
                    int i2 = 0;
                    while (true) {
                        int size = arrayList.size();
                        hashSet = e71Var.j;
                        if (i2 >= size) {
                            break;
                        }
                        hashSet.add((d71) arrayList.get(i2));
                        if (((d71) arrayList.get(i2)).d == 0) {
                            e71Var.r += ((d71) arrayList.get(i2)).c;
                            i = i2;
                        } else {
                            i = i2;
                            e71Var.s += ((d71) arrayList.get(i)).c;
                        }
                        i2 = i + 1;
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        hashSet.add((d71) arrayList2.get(i3));
                        e71Var.t += ((d71) arrayList2.get(i3)).c;
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        hashSet.add((d71) arrayList3.get(i4));
                        e71Var.u += ((d71) arrayList3.get(i4)).c;
                    }
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        hashSet.add((d71) arrayList4.get(i5));
                        e71Var.v += ((d71) arrayList4.get(i5)).c;
                    }
                    e71Var.m = true;
                    e71Var.n = true;
                    e71Var.o = true;
                    e71Var.p = true;
                    e71Var.q = true;
                    Collections.sort(arrayList, new sa((byte) 14));
                    Collections.sort(arrayList2, new sa((byte) 14));
                    Collections.sort(arrayList3, new sa((byte) 14));
                    Collections.sort(arrayList4, new sa((byte) 14));
                    Collections.sort(e71Var.h, new sa((byte) 14));
                    mf3 mf3Var = new mf3(a71Var, u61Var, e71Var, new uy6(a71Var, u61Var, (byte) 11));
                    a71Var.a0 = mf3Var;
                    a71Var.showDialog(mf3Var);
                    return;
                }
                return;
            }
            e71 e71Var2 = a71Var.e0;
            HashSet hashSet2 = e71Var2.j;
            HashSet hashSet3 = e71Var2.l;
            long j = u61Var.a;
            SparseArray sparseArray2 = u61Var.d;
            if (!hashSet3.contains(Long.valueOf(j))) {
                for (int i6 = 0; i6 < sparseArray2.size(); i6++) {
                    ArrayList arrayList5 = ((v61) sparseArray2.valueAt(i6)).b;
                    int size2 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        d71 d71Var2 = (d71) obj5;
                        if (hashSet2.add(d71Var2)) {
                            e71Var2.k += d71Var2.c;
                        }
                    }
                }
            } else {
                for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                    ArrayList arrayList6 = ((v61) sparseArray2.valueAt(i8)).b;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj6 = arrayList6.get(i9);
                        i9++;
                        d71 d71Var3 = (d71) obj6;
                        if (hashSet2.remove(d71Var3)) {
                            e71Var2.k -= d71Var3.c;
                        }
                    }
                }
            }
            e71Var2.c();
            a71Var.N.e();
            a71Var.w0();
        } else if (d71Var != null) {
            a71Var.e0.i(d71Var);
            a71Var.N.e();
            a71Var.w0();
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        bx bxVar = (bx) this.a;
        byte b2 = bxVar.b;
        return String.valueOf(Math.round((bxVar.a.getProgress() * (bxVar.c - b2)) + b2));
    }

    @Override
    public final long i(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        yye.f(z);
        return 0L;
    }

    @Override
    public final int i0() {
        bx bxVar = (bx) this.a;
        return bxVar.c - bxVar.b;
    }

    @Override
    public final void invalidate() {
        ((ec2) ((vb2) this.a).b).invalidate();
    }

    @Override
    public final int j0() {
        return at0.Y((at0) this.a).d;
    }

    @Override
    public final Object k(kn4 kn4Var, ix2 ix2Var) {
        Object k = ((vn4) this.a).k(new i83(kn4Var, (byte) 0), ix2Var);
        if (k == ey2.a) {
            return k;
        }
        return xbc.a;
    }

    @Override
    public final List l(long j) {
        if (j >= 0) {
            return (List) this.a;
        }
        return Collections.EMPTY_LIST;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final void m0(RectF rectF) {
        rectF.set(((pqc) this.a).R);
    }

    @Override
    public final boolean n(float f) {
        return false;
    }

    @Override
    public final void o(boolean z, float f) {
        byte b2;
        bx bxVar = (bx) this.a;
        int round = Math.round(((bxVar.c - b2) * f) + bxVar.b);
        if (round != kha.V0) {
            kha.V0 = round;
            SharedPreferences.Editor edit = ce7.e1().edit();
            edit.putInt("iv_font_size", kha.V0);
            edit.commit();
            bxVar.f.v0[0].getAdapter().E.clear();
            o oVar = bxVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.v0[i].c.f();
                dx dxVar = oVar.v0[i].c;
                ArrayList arrayList = dxVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(dxVar.M);
                Utilities.e.d(dxVar.M, 100L);
            }
            bxVar.invalidate();
        }
    }

    @Override
    public final int q() {
        return 1;
    }

    @Override
    public final void r(y57 y57Var) {
        gp2 gp2Var = (gp2) this.a;
        gp2Var.t1.presentFragment(zz9.N(gp2Var.a, y57Var));
        gp2Var.dismiss();
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void t(boolean z) {
        fm0 fm0Var = ((at0) this.a).s;
        if (fm0Var != null) {
            fm0Var.a(z, true);
        }
    }

    @Override
    public final Task then(Object obj) {
        uda udaVar = (uda) obj;
        hz2 hz2Var = ((fz2) this.a).e;
        if (udaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        bz2 bz2Var = hz2.r;
        return Tasks.whenAll(hz2Var.h(), hz2Var.m.h((r03) hz2Var.e.b, null));
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final void v() {
        a71 a71Var = (a71) this.a;
        e71 e71Var = a71Var.e0;
        if (e71Var != null && e71Var.j.size() > 0) {
            a71Var.e0.d();
            m61 m61Var = a71Var.N;
            if (m61Var != null) {
                m61Var.f(false);
                a71Var.N.e();
            }
        }
    }

    @Override
    public final void w(boolean z) {
        yh1 yh1Var = (yh1) this.a;
        if (yh1.n0(yh1Var) instanceof xh1) {
            yh1 yh1Var2 = ((xh1) yh1.o0(yh1Var)).a;
            yh1Var2.K = !yh1Var2.K;
            yh1Var2.j1();
            yh1Var2.f1(false);
        }
        yh1Var.a1(a(), false);
        yh1Var.f1(false);
    }

    @Override
    public final View x0() {
        return (pqc) this.a;
    }

    public final void y(ai2 ai2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = ai2Var.e;
        if (jArr.length > 0 && !linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            linkedHashMap.put(Long.valueOf(ai2Var.e[0]), ai2Var);
        }
    }

    public final float z(qi4 qi4Var, qi4 qi4Var2) {
        int i = (int) qi4Var.b;
        int i2 = (int) qi4Var2.b;
        float J = J((int) qi4Var.a, i, (int) qi4Var2.a, i2);
        float J2 = J((int) qi4Var2.a, i2, (int) qi4Var.a, i);
        if (Float.isNaN(J)) {
            return J2 / 7.0f;
        }
        if (Float.isNaN(J2)) {
            return J / 7.0f;
        }
        return (J + J2) / 14.0f;
    }

    @Override
    public final boolean z0(j37 j37Var) {
        Window.Callback callback;
        bp bpVar = (bp) this.a;
        if (j37Var == j37Var.k() && bpVar.P && (callback = bpVar.f.getCallback()) != null && !bpVar.a0) {
            callback.onMenuOpened(108, j37Var);
            return true;
        }
        return true;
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
    public final void j(boolean z) {
    }

    @Override
    public final void h(y57 y57Var, View view, int i) {
    }

    public t05(zl5 zl5Var) {
        vye.h(zl5Var);
        this.a = zl5Var;
    }

    public t05(Object obj) {
        this.a = obj;
    }
}
