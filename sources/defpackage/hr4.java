package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import j$.util.DesugarCollections;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class hr4 {
    public final br4 A;
    public final zh7 B;
    public u9 C;
    public u9 D;
    public u9 E;
    public ArrayDeque F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ArrayList L;
    public ArrayList M;
    public ArrayList N;
    public kr4 O;
    public final i04 P;
    public boolean b;
    public ArrayList e;
    public qt7 g;
    public final ArrayList n;
    public final rn4 o;
    public final CopyOnWriteArrayList p;
    public final yq4 q;
    public final yq4 r;
    public final yq4 s;
    public final yq4 t;
    public final ar4 u;
    public int v;
    public gq4 w;
    public xpe x;
    public eq4 y;
    public eq4 z;
    public final ArrayList a = new ArrayList();
    public final hba c = new hba((byte) 6);
    public ArrayList d = new ArrayList();
    public final xq4 f = new xq4(this);
    public kd0 h = null;
    public boolean i = false;
    public final zq4 j = new zq4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    public hr4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new rn4(this);
        this.p = new CopyOnWriteArrayList();
        this.q = new yt2(this) {
            public final hr4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                hr4 hr4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (hr4Var.M()) {
                            hr4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (hr4Var.M() && num.intValue() == 80) {
                            hr4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        lk7 lk7Var = (lk7) obj;
                        if (hr4Var.M()) {
                            boolean z = lk7Var.a;
                            hr4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        sf8 sf8Var = (sf8) obj;
                        if (hr4Var.M()) {
                            boolean z2 = sf8Var.a;
                            hr4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.r = new yt2(this) {
            public final hr4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                hr4 hr4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (hr4Var.M()) {
                            hr4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (hr4Var.M() && num.intValue() == 80) {
                            hr4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        lk7 lk7Var = (lk7) obj;
                        if (hr4Var.M()) {
                            boolean z = lk7Var.a;
                            hr4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        sf8 sf8Var = (sf8) obj;
                        if (hr4Var.M()) {
                            boolean z2 = sf8Var.a;
                            hr4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.s = new yt2(this) {
            public final hr4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                hr4 hr4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (hr4Var.M()) {
                            hr4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (hr4Var.M() && num.intValue() == 80) {
                            hr4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        lk7 lk7Var = (lk7) obj;
                        if (hr4Var.M()) {
                            boolean z = lk7Var.a;
                            hr4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        sf8 sf8Var = (sf8) obj;
                        if (hr4Var.M()) {
                            boolean z2 = sf8Var.a;
                            hr4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.t = new yt2(this) {
            public final hr4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                hr4 hr4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (hr4Var.M()) {
                            hr4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (hr4Var.M() && num.intValue() == 80) {
                            hr4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        lk7 lk7Var = (lk7) obj;
                        if (hr4Var.M()) {
                            boolean z = lk7Var.a;
                            hr4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        sf8 sf8Var = (sf8) obj;
                        if (hr4Var.M()) {
                            boolean z2 = sf8Var.a;
                            hr4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.u = new ar4(this);
        this.v = -1;
        this.A = new br4(this);
        this.B = new zh7((byte) 20);
        this.F = new ArrayDeque();
        this.P = new i04(this, (byte) 8);
    }

    public static HashSet F(kd0 kd0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < kd0Var.a.size(); i++) {
            eq4 eq4Var = ((xr4) kd0Var.a.get(i)).b;
            if (eq4Var != null && kd0Var.g) {
                hashSet.add(eq4Var);
            }
        }
        return hashSet;
    }

    public static boolean K(int i) {
        if (Log.isLoggable("FragmentManager", i)) {
            return true;
        }
        return false;
    }

    public static boolean L(eq4 eq4Var) {
        ArrayList t = eq4Var.M.c.t();
        int size = t.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = t.get(i);
            i++;
            eq4 eq4Var2 = (eq4) obj;
            if (eq4Var2 != null) {
                z = L(eq4Var2);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(eq4 eq4Var) {
        if (eq4Var != null) {
            if (eq4Var.U) {
                if (eq4Var.K == null || N(eq4Var.N)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean O(eq4 eq4Var) {
        if (eq4Var != null) {
            hr4 hr4Var = eq4Var.K;
            if (eq4Var == hr4Var.z && O(hr4Var.y)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void e0(eq4 eq4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + eq4Var);
        }
        if (eq4Var.R) {
            eq4Var.R = false;
            eq4Var.a0 = !eq4Var.a0;
        }
    }

    public final boolean A(boolean z) {
        boolean z2;
        kd0 kd0Var;
        z(z);
        if (!this.i && (kd0Var = this.h) != null) {
            kd0Var.r = false;
            kd0Var.d();
            if (K(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.h + " as part of execPendingActions for actions " + this.a);
            }
            this.h.e(false, false);
            this.a.add(0, this.h);
            ArrayList arrayList = this.h.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                eq4 eq4Var = ((xr4) obj).b;
                if (eq4Var != null) {
                    eq4Var.y = false;
                }
            }
            this.h = null;
        }
        boolean z3 = false;
        while (true) {
            ArrayList arrayList2 = this.L;
            ArrayList arrayList3 = this.M;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    z2 = false;
                } else {
                    int size2 = this.a.size();
                    z2 = false;
                    for (int i2 = 0; i2 < size2; i2++) {
                        z2 |= ((er4) this.a.get(i2)).a(arrayList2, arrayList3);
                    }
                    this.a.clear();
                    this.w.c.removeCallbacks(this.P);
                }
            }
            if (z2) {
                z3 = true;
                this.b = true;
                try {
                    W(this.L, this.M);
                } finally {
                    d();
                }
            } else {
                h0();
                v();
                ((HashMap) this.c.b).values().removeAll(Collections.singleton(null));
                return z3;
            }
        }
    }

    public final void B(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        String str;
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        hba hbaVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((kd0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(hbaVar.u());
        eq4 eq4Var = this.z;
        int i6 = i;
        boolean z5 = false;
        while (i6 < i2) {
            kd0 kd0Var = (kd0) arrayList.get(i6);
            boolean booleanValue = ((Boolean) arrayList2.get(i6)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (!booleanValue) {
                ArrayList arrayList6 = kd0Var.a;
                int i7 = 0;
                while (i7 < arrayList6.size()) {
                    xr4 xr4Var = (xr4) arrayList6.get(i7);
                    boolean z6 = z4;
                    int i8 = xr4Var.a;
                    int i9 = i6;
                    int i10 = 1;
                    if (i8 != 1) {
                        z3 = z5;
                        if (i8 != 2) {
                            if (i8 != 3 && i8 != 6) {
                                if (i8 != 7) {
                                    if (i8 == 8) {
                                        arrayList6.add(i7, new xr4(9, eq4Var, 0));
                                        xr4Var.c = true;
                                        i7++;
                                        eq4Var = xr4Var.b;
                                    }
                                } else {
                                    i10 = 1;
                                }
                            } else {
                                arrayList5.remove(xr4Var.b);
                                eq4 eq4Var2 = xr4Var.b;
                                if (eq4Var2 == eq4Var) {
                                    arrayList6.add(i7, new xr4(9, eq4Var2));
                                    i7++;
                                    eq4Var = null;
                                }
                            }
                            i10 = 1;
                        } else {
                            eq4 eq4Var3 = xr4Var.b;
                            int i11 = eq4Var3.P;
                            int size = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size >= 0) {
                                int i12 = size;
                                eq4 eq4Var4 = (eq4) arrayList5.get(size);
                                if (eq4Var4.P == i11) {
                                    if (eq4Var4 == eq4Var3) {
                                        i4 = i11;
                                        z7 = true;
                                    } else {
                                        if (eq4Var4 == eq4Var) {
                                            i4 = i11;
                                            arrayList6.add(i7, new xr4(9, eq4Var4, 0));
                                            i7++;
                                            i5 = 0;
                                            eq4Var = null;
                                        } else {
                                            i4 = i11;
                                            i5 = 0;
                                        }
                                        xr4 xr4Var2 = new xr4(3, eq4Var4, i5);
                                        xr4Var2.d = xr4Var.d;
                                        xr4Var2.f = xr4Var.f;
                                        xr4Var2.e = xr4Var.e;
                                        xr4Var2.g = xr4Var.g;
                                        arrayList6.add(i7, xr4Var2);
                                        arrayList5.remove(eq4Var4);
                                        i7++;
                                        eq4Var = eq4Var;
                                    }
                                } else {
                                    i4 = i11;
                                }
                                size = i12 - 1;
                                i11 = i4;
                            }
                            i10 = 1;
                            if (z7) {
                                arrayList6.remove(i7);
                                i7--;
                            } else {
                                xr4Var.a = 1;
                                xr4Var.c = true;
                                arrayList5.add(eq4Var3);
                            }
                        }
                        i7 += i10;
                        z4 = z6;
                        i6 = i9;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(xr4Var.b);
                    i7 += i10;
                    z4 = z6;
                    i6 = i9;
                    z5 = z3;
                }
                z = z4;
                i3 = i6;
                z2 = z5;
            } else {
                z = z4;
                i3 = i6;
                z2 = z5;
                int i13 = 1;
                ArrayList arrayList7 = kd0Var.a;
                int size2 = arrayList7.size() - 1;
                while (size2 >= 0) {
                    xr4 xr4Var3 = (xr4) arrayList7.get(size2);
                    int i14 = xr4Var3.a;
                    if (i14 != i13) {
                        if (i14 != 3) {
                            switch (i14) {
                                case 8:
                                    eq4Var = null;
                                    break;
                                case 9:
                                    eq4Var = xr4Var3.b;
                                    break;
                                case 10:
                                    xr4Var3.i = xr4Var3.h;
                                    break;
                            }
                            size2--;
                            i13 = 1;
                        }
                        arrayList5.add(xr4Var3.b);
                        size2--;
                        i13 = 1;
                    }
                    arrayList5.remove(xr4Var3.b);
                    size2--;
                    i13 = 1;
                }
            }
            if (!z2 && !kd0Var.g) {
                z5 = false;
            } else {
                z5 = true;
            }
            i6 = i3 + 1;
            z4 = z;
        }
        boolean z8 = z4;
        boolean z9 = z5;
        this.N.clear();
        if (!z8 && this.v >= 1) {
            for (int i15 = i; i15 < i2; i15++) {
                ArrayList arrayList8 = ((kd0) arrayList.get(i15)).a;
                int size3 = arrayList8.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj = arrayList8.get(i16);
                    i16++;
                    eq4 eq4Var5 = ((xr4) obj).b;
                    if (eq4Var5 != null && eq4Var5.K != null) {
                        hbaVar.y(g(eq4Var5));
                    }
                }
            }
        }
        String str2 = "Unknown cmd: ";
        int i17 = i;
        while (i17 < i2) {
            kd0 kd0Var2 = (kd0) arrayList.get(i17);
            if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                kd0Var2.c(-1);
                hr4 hr4Var = kd0Var2.q;
                ArrayList arrayList9 = kd0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    xr4 xr4Var4 = (xr4) arrayList9.get(size4);
                    eq4 eq4Var6 = xr4Var4.b;
                    if (eq4Var6 != null) {
                        if (eq4Var6.Z != null) {
                            eq4Var6.j().a = z10;
                        }
                        int i18 = kd0Var2.f;
                        char c = 8194;
                        char c2 = 4097;
                        if (i18 != 4097) {
                            if (i18 != 8194) {
                                c = 4100;
                                if (i18 != 8197) {
                                    c2 = 4099;
                                    if (i18 != 4099) {
                                        if (i18 != 4100) {
                                            c = 0;
                                        } else {
                                            c = 8197;
                                        }
                                    }
                                }
                            }
                            c = c2;
                        }
                        if (eq4Var6.Z != null || c != 0) {
                            eq4Var6.j();
                            eq4Var6.Z.getClass();
                        }
                        eq4Var6.j();
                        eq4Var6.Z.getClass();
                    }
                    switch (xr4Var4.a) {
                        case 1:
                            eq4Var6.M(xr4Var4.d, xr4Var4.e, xr4Var4.f, xr4Var4.g);
                            z10 = true;
                            hr4Var.a0(eq4Var6, true);
                            hr4Var.V(eq4Var6);
                            break;
                        case 2:
                        default:
                            uj4.g(xr4Var4.a, str2);
                            return;
                        case 3:
                            eq4Var6.M(xr4Var4.d, xr4Var4.e, xr4Var4.f, xr4Var4.g);
                            hr4Var.a(eq4Var6);
                            z10 = true;
                            break;
                        case 4:
                            eq4Var6.M(xr4Var4.d, xr4Var4.e, xr4Var4.f, xr4Var4.g);
                            hr4Var.getClass();
                            e0(eq4Var6);
                            z10 = true;
                            break;
                        case 5:
                            eq4Var6.M(xr4Var4.d, xr4Var4.e, xr4Var4.f, xr4Var4.g);
                            hr4Var.a0(eq4Var6, true);
                            hr4Var.J(eq4Var6);
                            z10 = true;
                            break;
                        case 6:
                            eq4Var6.M(xr4Var4.d, xr4Var4.e, xr4Var4.f, xr4Var4.g);
                            hr4Var.c(eq4Var6);
                            z10 = true;
                            break;
                        case 7:
                            eq4Var6.M(xr4Var4.d, xr4Var4.e, xr4Var4.f, xr4Var4.g);
                            hr4Var.a0(eq4Var6, true);
                            hr4Var.h(eq4Var6);
                            z10 = true;
                            break;
                        case 8:
                            hr4Var.c0(null);
                            z10 = true;
                            break;
                        case 9:
                            hr4Var.c0(eq4Var6);
                            z10 = true;
                            break;
                        case 10:
                            xr4Var4.i = eq4Var6.d0;
                            hr4Var.b0(eq4Var6, xr4Var4.h);
                            z10 = true;
                            break;
                    }
                }
                continue;
            } else {
                kd0Var2.c(1);
                hr4 hr4Var2 = kd0Var2.q;
                ArrayList arrayList10 = kd0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    xr4 xr4Var5 = (xr4) arrayList10.get(i19);
                    eq4 eq4Var7 = xr4Var5.b;
                    if (eq4Var7 != null) {
                        if (eq4Var7.Z != null) {
                            eq4Var7.j().a = false;
                        }
                        int i20 = kd0Var2.f;
                        if (eq4Var7.Z != null || i20 != 0) {
                            eq4Var7.j();
                            eq4Var7.Z.getClass();
                        }
                        eq4Var7.j();
                        eq4Var7.Z.getClass();
                    }
                    switch (xr4Var5.a) {
                        case 1:
                            str = str2;
                            eq4Var7.M(xr4Var5.d, xr4Var5.e, xr4Var5.f, xr4Var5.g);
                            hr4Var2.a0(eq4Var7, false);
                            hr4Var2.a(eq4Var7);
                            break;
                        case 2:
                        default:
                            uj4.g(xr4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            eq4Var7.M(xr4Var5.d, xr4Var5.e, xr4Var5.f, xr4Var5.g);
                            hr4Var2.V(eq4Var7);
                            break;
                        case 4:
                            str = str2;
                            eq4Var7.M(xr4Var5.d, xr4Var5.e, xr4Var5.f, xr4Var5.g);
                            hr4Var2.J(eq4Var7);
                            break;
                        case 5:
                            str = str2;
                            eq4Var7.M(xr4Var5.d, xr4Var5.e, xr4Var5.f, xr4Var5.g);
                            hr4Var2.a0(eq4Var7, false);
                            e0(eq4Var7);
                            break;
                        case 6:
                            str = str2;
                            eq4Var7.M(xr4Var5.d, xr4Var5.e, xr4Var5.f, xr4Var5.g);
                            hr4Var2.h(eq4Var7);
                            break;
                        case 7:
                            str = str2;
                            eq4Var7.M(xr4Var5.d, xr4Var5.e, xr4Var5.f, xr4Var5.g);
                            hr4Var2.a0(eq4Var7, false);
                            hr4Var2.c(eq4Var7);
                            break;
                        case 8:
                            hr4Var2.c0(eq4Var7);
                            str = str2;
                            break;
                        case 9:
                            hr4Var2.c0(null);
                            str = str2;
                            break;
                        case 10:
                            xr4Var5.h = eq4Var7.d0;
                            hr4Var2.b0(eq4Var7, xr4Var5.i);
                            str = str2;
                            break;
                    }
                    i19++;
                    str2 = str;
                }
                continue;
            }
            i17++;
            str2 = str2;
        }
        boolean booleanValue2 = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
        if (z9 && !arrayList3.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size6 = arrayList.size();
            int i21 = 0;
            while (i21 < size6) {
                Object obj2 = arrayList.get(i21);
                i21++;
                linkedHashSet.addAll(F((kd0) obj2));
            }
            if (this.h == null) {
                int size7 = arrayList3.size();
                int i22 = 0;
                while (i22 < size7) {
                    Object obj3 = arrayList3.get(i22);
                    i22++;
                    if (obj3 == null) {
                        Iterator it = linkedHashSet.iterator();
                        if (it.hasNext()) {
                            eq4 eq4Var8 = (eq4) it.next();
                            throw null;
                        }
                    } else {
                        wtb.o();
                        return;
                    }
                }
                int size8 = arrayList3.size();
                int i23 = 0;
                while (i23 < size8) {
                    Object obj4 = arrayList3.get(i23);
                    i23++;
                    if (obj4 == null) {
                        Iterator it2 = linkedHashSet.iterator();
                        if (it2.hasNext()) {
                            eq4 eq4Var9 = (eq4) it2.next();
                            throw null;
                        }
                    } else {
                        wtb.o();
                        return;
                    }
                }
            }
        }
        for (int i24 = i; i24 < i2; i24++) {
            kd0 kd0Var3 = (kd0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = kd0Var3.a.size() - 1; size9 >= 0; size9--) {
                    eq4 eq4Var10 = ((xr4) kd0Var3.a.get(size9)).b;
                    if (eq4Var10 != null) {
                        g(eq4Var10).j();
                    }
                }
            } else {
                ArrayList arrayList11 = kd0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    eq4 eq4Var11 = ((xr4) obj5).b;
                    if (eq4Var11 != null) {
                        g(eq4Var11).j();
                    }
                }
            }
        }
        Q(this.v, true);
        int i26 = i;
        Iterator it3 = f(i26, i2, arrayList).iterator();
        while (it3.hasNext()) {
            cd3 cd3Var = (cd3) it3.next();
            cd3Var.e = booleanValue2;
            synchronized (cd3Var.b) {
                cd3Var.e();
                ArrayList arrayList12 = cd3Var.b;
                ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                if (listIterator.hasPrevious()) {
                    cra craVar = (cra) listIterator.previous();
                    throw null;
                }
            }
            cd3Var.b();
        }
        while (i26 < i2) {
            kd0 kd0Var4 = (kd0) arrayList.get(i26);
            if (((Boolean) arrayList2.get(i26)).booleanValue() && kd0Var4.s >= 0) {
                kd0Var4.s = -1;
            }
            if (kd0Var4.p != null) {
                for (int i27 = 0; i27 < kd0Var4.p.size(); i27++) {
                    ((Runnable) kd0Var4.p.get(i27)).run();
                }
                kd0Var4.p = null;
            }
            i26++;
        }
        if (z9 && arrayList3.size() > 0) {
            arrayList3.get(0).getClass();
            wtb.o();
        }
    }

    public final eq4 C(int i) {
        hba hbaVar = this.c;
        ArrayList arrayList = (ArrayList) hbaVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            eq4 eq4Var = (eq4) arrayList.get(size);
            if (eq4Var != null && eq4Var.O == i) {
                return eq4Var;
            }
        }
        for (ur4 ur4Var : ((HashMap) hbaVar.b).values()) {
            if (ur4Var != null) {
                eq4 eq4Var2 = ur4Var.c;
                if (eq4Var2.O == i) {
                    return eq4Var2;
                }
            }
        }
        return null;
    }

    public final eq4 D(String str) {
        hba hbaVar = this.c;
        ArrayList arrayList = (ArrayList) hbaVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            eq4 eq4Var = (eq4) arrayList.get(size);
            if (eq4Var != null && str.equals(eq4Var.Q)) {
                return eq4Var;
            }
        }
        for (ur4 ur4Var : ((HashMap) hbaVar.b).values()) {
            if (ur4Var != null) {
                eq4 eq4Var2 = ur4Var.c;
                if (str.equals(eq4Var2.Q)) {
                    return eq4Var2;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((cd3) it.next()).getClass();
        }
    }

    public final ViewGroup G(eq4 eq4Var) {
        ViewGroup viewGroup = eq4Var.W;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (eq4Var.P > 0 && this.x.c()) {
            View b = this.x.b(eq4Var.P);
            if (b instanceof ViewGroup) {
                return (ViewGroup) b;
            }
            return null;
        }
        return null;
    }

    public final br4 H() {
        eq4 eq4Var = this.y;
        if (eq4Var != null) {
            return eq4Var.K.H();
        }
        return this.A;
    }

    public final zh7 I() {
        eq4 eq4Var = this.y;
        if (eq4Var != null) {
            return eq4Var.K.I();
        }
        return this.B;
    }

    public final void J(eq4 eq4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + eq4Var);
        }
        if (!eq4Var.R) {
            eq4Var.R = true;
            eq4Var.a0 = !eq4Var.a0;
            d0(eq4Var);
        }
    }

    public final boolean M() {
        eq4 eq4Var = this.y;
        if (eq4Var == null) {
            return true;
        }
        if (eq4Var.t() && this.y.p().M()) {
            return true;
        }
        return false;
    }

    public final boolean P() {
        if (!this.H && !this.I) {
            return false;
        }
        return true;
    }

    public final void Q(int i, boolean z) {
        gq4 gq4Var;
        if (this.w == null && i != -1) {
            wtb.i("No activity");
        } else if (z || i != this.v) {
            this.v = i;
            hba hbaVar = this.c;
            HashMap hashMap = (HashMap) hbaVar.b;
            ArrayList arrayList = (ArrayList) hbaVar.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ur4 ur4Var = (ur4) hashMap.get(((eq4) obj).e);
                if (ur4Var != null) {
                    ur4Var.j();
                }
            }
            for (ur4 ur4Var2 : hashMap.values()) {
                if (ur4Var2 != null) {
                    ur4Var2.j();
                    eq4 eq4Var = ur4Var2.c;
                    if (eq4Var.x && !eq4Var.v()) {
                        hbaVar.z(ur4Var2);
                    }
                }
            }
            f0();
            if (this.G && (gq4Var = this.w) != null && this.v == 7) {
                gq4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (eq4 eq4Var : this.c.u()) {
                if (eq4Var != null) {
                    eq4Var.M.R();
                }
            }
        }
    }

    public final boolean S() {
        return T(-1, 0);
    }

    public final boolean T(int i, int i2) {
        A(false);
        z(true);
        eq4 eq4Var = this.z;
        if (eq4Var != null && i < 0 && eq4Var.l().S()) {
            return true;
        }
        boolean U = U(this.L, this.M, i, i2);
        if (U) {
            this.b = true;
            try {
                W(this.L, this.M);
            } finally {
                d();
            }
        }
        h0();
        v();
        ((HashMap) this.c.b).values().removeAll(Collections.singleton(null));
        return U;
    }

    public final boolean U(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z;
        if ((i2 & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        int i3 = -1;
        if (!this.d.isEmpty()) {
            if (i < 0) {
                i3 = z ? 0 : this.d.size() - 1;
            } else {
                int size = this.d.size() - 1;
                while (true) {
                    if (size >= 0) {
                        kd0 kd0Var = (kd0) this.d.get(size);
                        if (i < 0 || i != kd0Var.s) {
                            size--;
                        } else if (z) {
                            i3 = size;
                            while (i3 > 0) {
                                kd0 kd0Var2 = (kd0) this.d.get(i3 - 1);
                                if (i < 0 || i != kd0Var2.s) {
                                    break;
                                }
                                i3--;
                            }
                        } else if (size != this.d.size() - 1) {
                            i3 = size + 1;
                        }
                    } else {
                        i3 = size;
                        break;
                    }
                }
            }
        }
        if (i3 < 0) {
            return false;
        }
        for (int size2 = this.d.size() - 1; size2 >= i3; size2--) {
            arrayList.add((kd0) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void V(eq4 eq4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + eq4Var + " nesting=" + eq4Var.J);
        }
        boolean v = eq4Var.v();
        if (eq4Var.S && v) {
            return;
        }
        hba hbaVar = this.c;
        synchronized (((ArrayList) hbaVar.a)) {
            ((ArrayList) hbaVar.a).remove(eq4Var);
        }
        eq4Var.w = false;
        if (L(eq4Var)) {
            this.G = true;
        }
        eq4Var.x = true;
        d0(eq4Var);
    }

    public final void W(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    if (!((kd0) arrayList.get(i)).o) {
                        if (i2 != i) {
                            B(arrayList, arrayList2, i2, i);
                        }
                        i2 = i + 1;
                        if (((Boolean) arrayList2.get(i)).booleanValue()) {
                            while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((kd0) arrayList.get(i2)).o) {
                                i2++;
                            }
                        }
                        B(arrayList, arrayList2, i, i2);
                        i = i2 - 1;
                    }
                    i++;
                }
                if (i2 != size) {
                    B(arrayList, arrayList2, i2, size);
                    return;
                }
                return;
            }
            wtb.i("Internal error with the back stack records");
        }
    }

    public final void X(Bundle bundle) {
        rn4 rn4Var;
        int i;
        boolean z;
        int i2;
        Bundle bundle2;
        ur4 ur4Var;
        Bundle bundle3;
        Bundle bundle4;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle4 = bundle.getBundle(str)) != null) {
                bundle4.setClassLoader(this.w.b.getClassLoader());
                this.m.put(str.substring(7), bundle4);
            }
        }
        HashMap hashMap = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle3 = bundle.getBundle(str2)) != null) {
                bundle3.setClassLoader(this.w.b.getClassLoader());
                hashMap.put(str2.substring(9), bundle3);
            }
        }
        hba hbaVar = this.c;
        HashMap hashMap2 = (HashMap) hbaVar.c;
        HashMap hashMap3 = (HashMap) hbaVar.b;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        jr4 jr4Var = (jr4) bundle.getParcelable("state");
        if (jr4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = jr4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            rn4Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle I = hbaVar.I((String) obj, null);
            if (I != null) {
                eq4 eq4Var = (eq4) this.O.b.get(((tr4) I.getParcelable("state")).b);
                if (eq4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + eq4Var);
                    } else {
                        i2 = 2;
                    }
                    ur4Var = new ur4(rn4Var, hbaVar, eq4Var, I);
                    bundle2 = I;
                } else {
                    i2 = 2;
                    bundle2 = I;
                    ur4Var = new ur4(this.o, this.c, this.w.b.getClassLoader(), H(), I);
                }
                eq4 eq4Var2 = ur4Var.c;
                eq4Var2.b = bundle2;
                eq4Var2.K = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + eq4Var2.e + "): " + eq4Var2);
                }
                ur4Var.l(this.w.b.getClassLoader());
                hbaVar.y(ur4Var);
                ur4Var.e = this.v;
            }
        }
        kr4 kr4Var = this.O;
        kr4Var.getClass();
        ArrayList arrayList2 = new ArrayList(kr4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            eq4 eq4Var3 = (eq4) obj2;
            if (hashMap3.get(eq4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + eq4Var3 + " that was not found in the set of active Fragments " + jr4Var.a);
                }
                this.O.f(eq4Var3);
                eq4Var3.K = this;
                ur4 ur4Var2 = new ur4(rn4Var, hbaVar, eq4Var3);
                ur4Var2.e = 1;
                ur4Var2.j();
                eq4Var3.x = true;
                ur4Var2.j();
            }
        }
        ArrayList arrayList3 = jr4Var.b;
        ((ArrayList) hbaVar.a).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                eq4 o = hbaVar.o(str3);
                if (o != null) {
                    if (K(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + o);
                    }
                    hbaVar.c(o);
                } else {
                    wtb.i(me4.y("No instantiated fragment for (", str3, ")"));
                    return;
                }
            }
        }
        if (jr4Var.c != null) {
            this.d = new ArrayList(jr4Var.c.length);
            int i6 = 0;
            while (true) {
                ld0[] ld0VarArr = jr4Var.c;
                if (i6 >= ld0VarArr.length) {
                    break;
                }
                ld0 ld0Var = ld0VarArr[i6];
                ArrayList arrayList4 = ld0Var.b;
                kd0 kd0Var = new kd0(this);
                int[] iArr = ld0Var.a;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    ?? obj4 = new Object();
                    int i9 = i7 + 1;
                    obj4.a = iArr[i7];
                    if (K(2)) {
                        Log.v("FragmentManager", "Instantiate " + kd0Var + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    obj4.h = b46.values()[ld0Var.c[i8]];
                    obj4.i = b46.values()[ld0Var.d[i8]];
                    int i10 = i7 + 2;
                    if (iArr[i9] != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    obj4.c = z;
                    int i11 = iArr[i10];
                    obj4.d = i11;
                    int i12 = iArr[i7 + 3];
                    obj4.e = i12;
                    int i13 = i7 + 5;
                    int i14 = iArr[i7 + 4];
                    obj4.f = i14;
                    i7 += 6;
                    int[] iArr2 = iArr;
                    int i15 = iArr2[i13];
                    obj4.g = i15;
                    kd0Var.b = i11;
                    kd0Var.c = i12;
                    kd0Var.d = i14;
                    kd0Var.e = i15;
                    kd0Var.b(obj4);
                    i8++;
                    iArr = iArr2;
                }
                kd0Var.f = ld0Var.e;
                kd0Var.h = ld0Var.f;
                kd0Var.g = true;
                kd0Var.i = ld0Var.n;
                kd0Var.j = ld0Var.r;
                kd0Var.k = ld0Var.s;
                kd0Var.l = ld0Var.w;
                kd0Var.m = ld0Var.x;
                kd0Var.n = ld0Var.y;
                kd0Var.o = ld0Var.E;
                kd0Var.s = ld0Var.h;
                for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                    String str4 = (String) arrayList4.get(i16);
                    if (str4 != null) {
                        ((xr4) kd0Var.a.get(i16)).b = hbaVar.o(str4);
                    }
                }
                kd0Var.c(1);
                if (K(2)) {
                    StringBuilder m = ck9.m(i6, "restoreAllState: back stack #", " (index ");
                    m.append(kd0Var.s);
                    m.append("): ");
                    m.append(kd0Var);
                    Log.v("FragmentManager", m.toString());
                    PrintWriter printWriter = new PrintWriter(new kf6());
                    kd0Var.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(kd0Var);
                i6++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = new ArrayList();
        }
        this.k.set(jr4Var.d);
        String str5 = jr4Var.e;
        if (str5 != null) {
            eq4 o2 = hbaVar.o(str5);
            this.z = o2;
            r(o2);
        }
        ArrayList arrayList5 = jr4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (md0) jr4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(jr4Var.n);
    }

    public final Bundle Y() {
        int i;
        ArrayList arrayList;
        ld0[] ld0VarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        E();
        x();
        A(true);
        this.H = true;
        this.O.g = true;
        hba hbaVar = this.c;
        hbaVar.getClass();
        HashMap hashMap = (HashMap) hbaVar.b;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ur4 ur4Var = (ur4) it.next();
            if (ur4Var != null) {
                eq4 eq4Var = ur4Var.c;
                String str = eq4Var.e;
                Bundle bundle3 = new Bundle();
                eq4 eq4Var2 = ur4Var.c;
                if (eq4Var2.a == -1 && (bundle = eq4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new tr4(eq4Var2));
                if (eq4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    eq4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    ur4Var.a.J(eq4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    eq4Var2.h0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = eq4Var2.M.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = eq4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = eq4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = eq4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                hbaVar.I(str, bundle3);
                arrayList2.add(eq4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + eq4Var + ": " + eq4Var.b);
                }
            }
        }
        HashMap hashMap2 = (HashMap) this.c.c;
        if (hashMap2.isEmpty()) {
            if (K(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
                return bundle2;
            }
        } else {
            hba hbaVar2 = this.c;
            synchronized (((ArrayList) hbaVar2.a)) {
                if (((ArrayList) hbaVar2.a).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) hbaVar2.a).size());
                    ArrayList arrayList3 = (ArrayList) hbaVar2.a;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        eq4 eq4Var3 = (eq4) obj;
                        arrayList.add(eq4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + eq4Var3.e + "): " + eq4Var3);
                        }
                    }
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                ld0VarArr = new ld0[size2];
                for (i = 0; i < size2; i++) {
                    ld0VarArr[i] = new ld0((kd0) this.d.get(i));
                    if (K(2)) {
                        StringBuilder m = ck9.m(i, "saveAllState: adding back stack #", ": ");
                        m.append(this.d.get(i));
                        Log.v("FragmentManager", m.toString());
                    }
                }
            } else {
                ld0VarArr = null;
            }
            ?? obj2 = new Object();
            obj2.e = null;
            ArrayList arrayList4 = new ArrayList();
            obj2.f = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            obj2.h = arrayList5;
            obj2.a = arrayList2;
            obj2.b = arrayList;
            obj2.c = ld0VarArr;
            obj2.d = this.k.get();
            eq4 eq4Var4 = this.z;
            if (eq4Var4 != null) {
                obj2.e = eq4Var4.e;
            }
            arrayList4.addAll(this.l.keySet());
            arrayList5.addAll(this.l.values());
            obj2.n = new ArrayList(this.F);
            bundle2.putParcelable("state", obj2);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(b00.i("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(b00.i("fragment_", str3), (Bundle) hashMap2.get(str3));
            }
        }
        return bundle2;
    }

    public final void Z() {
        synchronized (this.a) {
            if (this.a.size() == 1) {
                this.w.c.removeCallbacks(this.P);
                this.w.c.post(this.P);
                h0();
            }
        }
    }

    public final ur4 a(eq4 eq4Var) {
        String str = eq4Var.c0;
        if (str != null) {
            wr4.c(eq4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + eq4Var);
        }
        ur4 g = g(eq4Var);
        eq4Var.K = this;
        hba hbaVar = this.c;
        hbaVar.y(g);
        if (!eq4Var.S) {
            hbaVar.c(eq4Var);
            eq4Var.x = false;
            eq4Var.a0 = false;
            if (L(eq4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(eq4 eq4Var, boolean z) {
        ViewGroup G = G(eq4Var);
        if (G != null && (G instanceof iq4)) {
            ((iq4) G).setDrawDisappearingViewsLast(!z);
        }
    }

    public final void b(gq4 gq4Var, xpe xpeVar, eq4 eq4Var) {
        kr4 kr4Var;
        String str;
        gq4 gq4Var2;
        if (this.w == null) {
            this.w = gq4Var;
            this.x = xpeVar;
            this.y = eq4Var;
            CopyOnWriteArrayList copyOnWriteArrayList = this.p;
            if (eq4Var != 0) {
                copyOnWriteArrayList.add(new cr4(eq4Var));
            } else if (gq4Var != null) {
                copyOnWriteArrayList.add(gq4Var);
            }
            if (this.y != null) {
                h0();
            }
            if (gq4Var != null) {
                qt7 p = gq4Var.e.p();
                this.g = p;
                if (eq4Var != 0) {
                    gq4Var2 = eq4Var;
                } else {
                    gq4Var2 = gq4Var;
                }
                p.getClass();
                zq4 zq4Var = this.j;
                zq4Var.getClass();
                m46 m = gq4Var2.m();
                if (m.b != b46.a) {
                    zq4Var.b.add(new ot7(p, m, zq4Var));
                    p.c();
                    zq4Var.c = new s03(0, p, qt7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
                }
            }
            if (eq4Var != 0) {
                kr4 kr4Var2 = eq4Var.K.O;
                HashMap hashMap = kr4Var2.c;
                kr4Var = (kr4) hashMap.get(eq4Var.e);
                if (kr4Var == null) {
                    kr4Var = new kr4(kr4Var2.e);
                    hashMap.put(eq4Var.e, kr4Var);
                }
                this.O = kr4Var;
            } else if (gq4Var != null) {
                kr4Var = (kr4) new us8(gq4Var.e.f(), kr4.h).n(kr4.class);
                this.O = kr4Var;
            } else {
                kr4Var = new kr4(false);
                this.O = kr4Var;
            }
            kr4Var.g = P();
            this.c.d = this.O;
            gq4 gq4Var3 = this.w;
            if (gq4Var3 != null && eq4Var == 0) {
                oo g = gq4Var3.g();
                g.f("android:support:fragments", new qq2(this, (byte) 2));
                Bundle c = g.c("android:support:fragments");
                if (c != null) {
                    X(c);
                }
            }
            gq4 gq4Var4 = this.w;
            if (gq4Var4 != null) {
                sq2 sq2Var = gq4Var4.e.x;
                if (eq4Var != 0) {
                    str = b00.k(new StringBuilder(), eq4Var.e, ":");
                } else {
                    str = "";
                }
                String concat = "FragmentManager:".concat(str);
                this.C = sq2Var.c(concat.concat("StartActivityForResult"), new s9((byte) 1), new ui4(this, (byte) 2));
                this.D = sq2Var.c(concat.concat("StartIntentSenderForResult"), new s9((byte) 3), new jj3(this, (byte) 7));
                this.E = sq2Var.c(concat.concat("RequestPermissions"), new s9((byte) 0), new hk4(this, (byte) 2));
            }
            gq4 gq4Var5 = this.w;
            if (gq4Var5 != null) {
                gq4Var5.e.o(this.q);
            }
            gq4 gq4Var6 = this.w;
            if (gq4Var6 != null) {
                gq4Var6.e.E.add(this.r);
            }
            gq4 gq4Var7 = this.w;
            if (gq4Var7 != null) {
                gq4Var7.e.G.add(this.s);
            }
            gq4 gq4Var8 = this.w;
            if (gq4Var8 != null) {
                gq4Var8.e.H.add(this.t);
            }
            gq4 gq4Var9 = this.w;
            if (gq4Var9 != null && eq4Var == 0) {
                zm3 zm3Var = gq4Var9.e.c;
                ((CopyOnWriteArrayList) zm3Var.c).add(this.u);
                ((Runnable) zm3Var.b).run();
                return;
            }
            return;
        }
        wtb.i("Already attached");
    }

    public final void b0(eq4 eq4Var, b46 b46Var) {
        if (eq4Var == this.c.o(eq4Var.e) && (eq4Var.L == null || eq4Var.K == this)) {
            eq4Var.d0 = b46Var;
        } else {
            h22.d("Fragment ", eq4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(eq4 eq4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + eq4Var);
        }
        if (eq4Var.S) {
            eq4Var.S = false;
            if (!eq4Var.w) {
                this.c.c(eq4Var);
                if (K(2)) {
                    Log.v("FragmentManager", "add from attach: " + eq4Var);
                }
                if (L(eq4Var)) {
                    this.G = true;
                }
            }
        }
    }

    public final void c0(eq4 eq4Var) {
        if (eq4Var != null) {
            if (eq4Var != this.c.o(eq4Var.e) || (eq4Var.L != null && eq4Var.K != this)) {
                h22.d("Fragment ", eq4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        eq4 eq4Var2 = this.z;
        this.z = eq4Var;
        r(eq4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(eq4 eq4Var) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup G = G(eq4Var);
        if (G != null) {
            dq4 dq4Var = eq4Var.Z;
            boolean z = false;
            if (dq4Var == null) {
                i = 0;
            } else {
                i = dq4Var.b;
            }
            if (dq4Var == null) {
                i2 = 0;
            } else {
                i2 = dq4Var.c;
            }
            int i5 = i2 + i;
            if (dq4Var == null) {
                i3 = 0;
            } else {
                i3 = dq4Var.d;
            }
            int i6 = i3 + i5;
            if (dq4Var == null) {
                i4 = 0;
            } else {
                i4 = dq4Var.e;
            }
            if (i4 + i6 > 0) {
                if (G.getTag(2131296735) == null) {
                    G.setTag(2131296735, eq4Var);
                }
                eq4 eq4Var2 = (eq4) G.getTag(2131296735);
                dq4 dq4Var2 = eq4Var.Z;
                if (dq4Var2 != null) {
                    z = dq4Var2.a;
                }
                if (eq4Var2.Z != null) {
                    eq4Var2.j().a = z;
                }
            }
        }
    }

    public final HashSet e() {
        cd3 cd3Var;
        HashSet hashSet = new HashSet();
        ArrayList r = this.c.r();
        int size = r.size();
        int i = 0;
        while (i < size) {
            Object obj = r.get(i);
            i++;
            ViewGroup viewGroup = ((ur4) obj).c.W;
            if (viewGroup != null) {
                I().getClass();
                Object tag = viewGroup.getTag(2131296663);
                if (tag instanceof cd3) {
                    cd3Var = (cd3) tag;
                } else {
                    cd3Var = new cd3(viewGroup);
                    viewGroup.setTag(2131296663, cd3Var);
                }
                hashSet.add(cd3Var);
            }
        }
        return hashSet;
    }

    public final HashSet f(int i, int i2, ArrayList arrayList) {
        ViewGroup viewGroup;
        cd3 cd3Var;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((kd0) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                eq4 eq4Var = ((xr4) obj).b;
                if (eq4Var != null && (viewGroup = eq4Var.W) != null) {
                    I().getClass();
                    Object tag = viewGroup.getTag(2131296663);
                    if (tag instanceof cd3) {
                        cd3Var = (cd3) tag;
                    } else {
                        cd3Var = new cd3(viewGroup);
                        viewGroup.setTag(2131296663, cd3Var);
                    }
                    hashSet.add(cd3Var);
                }
            }
            i++;
        }
        return hashSet;
    }

    public final void f0() {
        ArrayList r = this.c.r();
        int size = r.size();
        int i = 0;
        while (i < size) {
            Object obj = r.get(i);
            i++;
            ur4 ur4Var = (ur4) obj;
            eq4 eq4Var = ur4Var.c;
            if (eq4Var.X) {
                if (this.b) {
                    this.K = true;
                } else {
                    eq4Var.X = false;
                    ur4Var.j();
                }
            }
        }
    }

    public final ur4 g(eq4 eq4Var) {
        String str = eq4Var.e;
        hba hbaVar = this.c;
        ur4 ur4Var = (ur4) ((HashMap) hbaVar.b).get(str);
        if (ur4Var != null) {
            return ur4Var;
        }
        ur4 ur4Var2 = new ur4(this.o, hbaVar, eq4Var);
        ur4Var2.l(this.w.b.getClassLoader());
        ur4Var2.e = this.v;
        return ur4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new kf6());
        gq4 gq4Var = this.w;
        if (gq4Var != null) {
            try {
                gq4Var.e.dump("  ", null, printWriter, new String[0]);
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
            }
        } else {
            try {
                w("  ", null, printWriter, new String[0]);
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
            }
        }
        throw illegalStateException;
    }

    public final void h(eq4 eq4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + eq4Var);
        }
        if (!eq4Var.S) {
            eq4Var.S = true;
            if (eq4Var.w) {
                if (K(2)) {
                    Log.v("FragmentManager", "remove from detach: " + eq4Var);
                }
                hba hbaVar = this.c;
                synchronized (((ArrayList) hbaVar.a)) {
                    ((ArrayList) hbaVar.a).remove(eq4Var);
                }
                eq4Var.w = false;
                if (L(eq4Var)) {
                    this.G = true;
                }
                d0(eq4Var);
            }
        }
    }

    public final void h0() {
        int i;
        synchronized (this.a) {
            boolean z = true;
            if (!this.a.isEmpty()) {
                zq4 zq4Var = this.j;
                zq4Var.a = true;
                ps4 ps4Var = zq4Var.c;
                if (ps4Var != null) {
                    ps4Var.invoke();
                }
                if (K(3)) {
                    Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                }
                return;
            }
            int size = this.d.size();
            if (this.h != null) {
                i = 1;
            } else {
                i = 0;
            }
            if (size + i <= 0 || !O(this.y)) {
                z = false;
            }
            if (K(3)) {
                Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z);
            }
            zq4 zq4Var2 = this.j;
            zq4Var2.a = z;
            ps4 ps4Var2 = zq4Var2.c;
            if (ps4Var2 != null) {
                ps4Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (eq4 eq4Var : this.c.u()) {
            if (eq4Var != null) {
                eq4Var.onConfigurationChanged(configuration);
                if (z) {
                    eq4Var.M.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        boolean z;
        if (this.v >= 1) {
            for (eq4 eq4Var : this.c.u()) {
                if (eq4Var != null) {
                    if (!eq4Var.R) {
                        z = eq4Var.M.j();
                    } else {
                        z = false;
                    }
                    if (z) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean k() {
        boolean z;
        if (this.v < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z2 = false;
        for (eq4 eq4Var : this.c.u()) {
            if (eq4Var != null && N(eq4Var)) {
                if (!eq4Var.R) {
                    z = eq4Var.M.k();
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(eq4Var);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                eq4 eq4Var2 = (eq4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(eq4Var2)) {
                    eq4Var2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z2;
    }

    public final void l() {
        boolean z = true;
        this.J = true;
        A(true);
        x();
        gq4 gq4Var = this.w;
        hba hbaVar = this.c;
        if (gq4Var != null) {
            z = ((kr4) hbaVar.d).f;
        } else {
            Context context = gq4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z) {
            for (md0 md0Var : this.l.values()) {
                ArrayList arrayList = md0Var.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((kr4) hbaVar.d).d((String) obj, false);
                }
            }
        }
        u(-1);
        gq4 gq4Var2 = this.w;
        if (gq4Var2 != null) {
            gq4Var2.e.E.remove(this.r);
        }
        gq4 gq4Var3 = this.w;
        if (gq4Var3 != null) {
            gq4Var3.e.y.remove(this.q);
        }
        gq4 gq4Var4 = this.w;
        if (gq4Var4 != null) {
            gq4Var4.e.G.remove(this.s);
        }
        gq4 gq4Var5 = this.w;
        if (gq4Var5 != null) {
            gq4Var5.e.H.remove(this.t);
        }
        gq4 gq4Var6 = this.w;
        if (gq4Var6 != null && this.y == null) {
            zm3 zm3Var = gq4Var6.e.c;
            ar4 ar4Var = this.u;
            ((CopyOnWriteArrayList) zm3Var.c).remove(ar4Var);
            if (((HashMap) zm3Var.d).remove(ar4Var) == null) {
                ((Runnable) zm3Var.b).run();
            } else {
                wtb.o();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it = this.j.b.iterator();
            while (it.hasNext()) {
                ((ua1) it.next()).cancel();
            }
            this.g = null;
        }
        u9 u9Var = this.C;
        if (u9Var != null) {
            u9Var.d.e(u9Var.b);
            u9 u9Var2 = this.D;
            u9Var2.d.e(u9Var2.b);
            u9 u9Var3 = this.E;
            u9Var3.d.e(u9Var3.b);
        }
    }

    public final void m(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (eq4 eq4Var : this.c.u()) {
            if (eq4Var != null) {
                eq4Var.V = true;
                if (z) {
                    eq4Var.M.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (eq4 eq4Var : this.c.u()) {
            if (eq4Var != null && z) {
                eq4Var.M.n(true);
            }
        }
    }

    public final void o() {
        ArrayList t = this.c.t();
        int size = t.size();
        int i = 0;
        while (i < size) {
            Object obj = t.get(i);
            i++;
            eq4 eq4Var = (eq4) obj;
            if (eq4Var != null) {
                eq4Var.u();
                eq4Var.M.o();
            }
        }
    }

    public final boolean p() {
        boolean z;
        if (this.v >= 1) {
            for (eq4 eq4Var : this.c.u()) {
                if (eq4Var != null) {
                    if (!eq4Var.R) {
                        z = eq4Var.M.p();
                    } else {
                        z = false;
                    }
                    if (z) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void q() {
        if (this.v >= 1) {
            for (eq4 eq4Var : this.c.u()) {
                if (eq4Var != null && !eq4Var.R) {
                    eq4Var.M.q();
                }
            }
        }
    }

    public final void r(eq4 eq4Var) {
        if (eq4Var != null) {
            if (eq4Var == this.c.o(eq4Var.e)) {
                eq4Var.K.getClass();
                boolean O = O(eq4Var);
                Boolean bool = eq4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    eq4Var.s = Boolean.valueOf(O);
                    ir4 ir4Var = eq4Var.M;
                    ir4Var.h0();
                    ir4Var.r(ir4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (eq4 eq4Var : this.c.u()) {
            if (eq4Var != null && z) {
                eq4Var.M.s(true);
            }
        }
    }

    public final boolean t() {
        boolean z;
        if (this.v < 1) {
            return false;
        }
        boolean z2 = false;
        for (eq4 eq4Var : this.c.u()) {
            if (eq4Var != null && N(eq4Var)) {
                if (!eq4Var.R) {
                    z = eq4Var.M.t();
                } else {
                    z = false;
                }
                if (z) {
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        eq4 eq4Var = this.y;
        if (eq4Var != null) {
            sb.append(eq4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            gq4 gq4Var = this.w;
            if (gq4Var != null) {
                sb.append(gq4Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.w)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(int i) {
        try {
            this.b = true;
            for (ur4 ur4Var : ((HashMap) this.c.b).values()) {
                if (ur4Var != null) {
                    ur4Var.e = i;
                }
            }
            Q(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((cd3) it.next()).c();
            }
            this.b = false;
            A(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final void v() {
        if (this.K) {
            this.K = false;
            f0();
        }
    }

    public final void w(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String o = me4.o(str, "    ");
        hba hbaVar = this.c;
        ArrayList arrayList = (ArrayList) hbaVar.a;
        String o2 = me4.o(str, "    ");
        HashMap hashMap = (HashMap) hbaVar.b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (ur4 ur4Var : hashMap.values()) {
                printWriter.print(str);
                if (ur4Var != null) {
                    eq4 eq4Var = ur4Var.c;
                    printWriter.println(eq4Var);
                    eq4Var.i(o2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size2; i++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(((eq4) arrayList.get(i)).toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(((eq4) this.e.get(i2)).toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                kd0 kd0Var = (kd0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(kd0Var.toString());
                kd0Var.g(o, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.k.get());
        synchronized (this.a) {
            int size4 = this.a.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i4 = 0; i4 < size4; i4++) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i4);
                    printWriter.print(": ");
                    printWriter.println((er4) this.a.get(i4));
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.w);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.x);
        if (this.y != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.y);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.v);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.H);
        printWriter.print(" mStopped=");
        printWriter.print(this.I);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.J);
        if (this.G) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.G);
        }
    }

    public final void x() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((cd3) it.next()).c();
        }
    }

    public final void y(er4 er4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    wtb.i("FragmentManager has been destroyed");
                    return;
                } else {
                    wtb.i("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (P()) {
                wtb.i("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            if (this.w == null) {
                if (z) {
                    return;
                }
                throw new IllegalStateException("Activity has been destroyed");
            }
            this.a.add(er4Var);
            Z();
        }
    }

    public final void z(boolean z) {
        if (!this.b) {
            if (this.w == null) {
                if (this.J) {
                    wtb.i("FragmentManager has been destroyed");
                    return;
                } else {
                    wtb.i("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (Looper.myLooper() == this.w.c.getLooper()) {
                if (!z && P()) {
                    wtb.i("Can not perform this action after onSaveInstanceState");
                    return;
                } else if (this.L == null) {
                    this.L = new ArrayList();
                    this.M = new ArrayList();
                    return;
                } else {
                    return;
                }
            } else {
                wtb.i("Must be called from main thread of fragment host");
                return;
            }
        }
        wtb.i("FragmentManager is already executing transactions");
    }
}
