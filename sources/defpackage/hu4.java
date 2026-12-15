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
public abstract class hu4 {
    public final bu4 A;
    public final hn7 B;
    public y9 C;
    public y9 D;
    public y9 E;
    public ArrayDeque F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ArrayList L;
    public ArrayList M;
    public ArrayList N;
    public ku4 O;
    public final dx3 P;
    public boolean b;
    public ArrayList e;
    public d08 g;
    public final ArrayList n;
    public final xt4 o;
    public final CopyOnWriteArrayList p;
    public final yt4 q;
    public final yt4 r;
    public final yt4 s;
    public final yt4 t;
    public final au4 u;
    public int v;
    public ft4 w;
    public mye x;
    public dt4 y;
    public dt4 z;
    public final ArrayList a = new ArrayList();
    public final zha c = new zha((byte) 6);
    public ArrayList d = new ArrayList();
    public final wt4 f = new wt4(this);
    public te0 h = null;
    public boolean i = false;
    public final zt4 j = new zt4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    public hu4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new xt4(this);
        this.p = new CopyOnWriteArrayList();
        this.q = new fw2(this) {
            public final hu4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                hu4 hu4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (hu4Var.M()) {
                            hu4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (hu4Var.M() && num.intValue() == 80) {
                            hu4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        np7 np7Var = (np7) obj;
                        if (hu4Var.M()) {
                            boolean z = np7Var.a;
                            hu4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        lm8 lm8Var = (lm8) obj;
                        if (hu4Var.M()) {
                            boolean z2 = lm8Var.a;
                            hu4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.r = new fw2(this) {
            public final hu4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                hu4 hu4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (hu4Var.M()) {
                            hu4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (hu4Var.M() && num.intValue() == 80) {
                            hu4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        np7 np7Var = (np7) obj;
                        if (hu4Var.M()) {
                            boolean z = np7Var.a;
                            hu4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        lm8 lm8Var = (lm8) obj;
                        if (hu4Var.M()) {
                            boolean z2 = lm8Var.a;
                            hu4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.s = new fw2(this) {
            public final hu4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                hu4 hu4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (hu4Var.M()) {
                            hu4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (hu4Var.M() && num.intValue() == 80) {
                            hu4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        np7 np7Var = (np7) obj;
                        if (hu4Var.M()) {
                            boolean z = np7Var.a;
                            hu4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        lm8 lm8Var = (lm8) obj;
                        if (hu4Var.M()) {
                            boolean z2 = lm8Var.a;
                            hu4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.t = new fw2(this) {
            public final hu4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                hu4 hu4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (hu4Var.M()) {
                            hu4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (hu4Var.M() && num.intValue() == 80) {
                            hu4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        np7 np7Var = (np7) obj;
                        if (hu4Var.M()) {
                            boolean z = np7Var.a;
                            hu4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        lm8 lm8Var = (lm8) obj;
                        if (hu4Var.M()) {
                            boolean z2 = lm8Var.a;
                            hu4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.u = new au4(this);
        this.v = -1;
        this.A = new bu4(this);
        this.B = new hn7((byte) 20);
        this.F = new ArrayDeque();
        this.P = new dx3(this, (byte) 10);
    }

    public static HashSet F(te0 te0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < te0Var.a.size(); i++) {
            dt4 dt4Var = ((xu4) te0Var.a.get(i)).b;
            if (dt4Var != null && te0Var.g) {
                hashSet.add(dt4Var);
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

    public static boolean L(dt4 dt4Var) {
        ArrayList A = dt4Var.M.c.A();
        int size = A.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = A.get(i);
            i++;
            dt4 dt4Var2 = (dt4) obj;
            if (dt4Var2 != null) {
                z = L(dt4Var2);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(dt4 dt4Var) {
        if (dt4Var != null) {
            if (dt4Var.U) {
                if (dt4Var.K == null || N(dt4Var.N)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean O(dt4 dt4Var) {
        if (dt4Var != null) {
            hu4 hu4Var = dt4Var.K;
            if (dt4Var == hu4Var.z && O(hu4Var.y)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void e0(dt4 dt4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + dt4Var);
        }
        if (dt4Var.R) {
            dt4Var.R = false;
            dt4Var.a0 = !dt4Var.a0;
        }
    }

    public final boolean A(boolean z) {
        boolean z2;
        te0 te0Var;
        z(z);
        if (!this.i && (te0Var = this.h) != null) {
            te0Var.r = false;
            te0Var.d();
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
                dt4 dt4Var = ((xu4) obj).b;
                if (dt4Var != null) {
                    dt4Var.y = false;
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
                        z2 |= ((eu4) this.a.get(i2)).a(arrayList2, arrayList3);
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
                ((HashMap) this.c.c).values().removeAll(Collections.singleton(null));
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
        zha zhaVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((te0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(zhaVar.D());
        dt4 dt4Var = this.z;
        int i6 = i;
        boolean z5 = false;
        while (i6 < i2) {
            te0 te0Var = (te0) arrayList.get(i6);
            boolean booleanValue = ((Boolean) arrayList2.get(i6)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (!booleanValue) {
                ArrayList arrayList6 = te0Var.a;
                int i7 = 0;
                while (i7 < arrayList6.size()) {
                    xu4 xu4Var = (xu4) arrayList6.get(i7);
                    boolean z6 = z4;
                    int i8 = xu4Var.a;
                    int i9 = i6;
                    int i10 = 1;
                    if (i8 != 1) {
                        z3 = z5;
                        if (i8 != 2) {
                            if (i8 != 3 && i8 != 6) {
                                if (i8 != 7) {
                                    if (i8 == 8) {
                                        arrayList6.add(i7, new xu4(9, dt4Var, 0));
                                        xu4Var.c = true;
                                        i7++;
                                        dt4Var = xu4Var.b;
                                    }
                                } else {
                                    i10 = 1;
                                }
                            } else {
                                arrayList5.remove(xu4Var.b);
                                dt4 dt4Var2 = xu4Var.b;
                                if (dt4Var2 == dt4Var) {
                                    arrayList6.add(i7, new xu4(9, dt4Var2));
                                    i7++;
                                    dt4Var = null;
                                }
                            }
                            i10 = 1;
                        } else {
                            dt4 dt4Var3 = xu4Var.b;
                            int i11 = dt4Var3.P;
                            int size = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size >= 0) {
                                int i12 = size;
                                dt4 dt4Var4 = (dt4) arrayList5.get(size);
                                if (dt4Var4.P == i11) {
                                    if (dt4Var4 == dt4Var3) {
                                        i4 = i11;
                                        z7 = true;
                                    } else {
                                        if (dt4Var4 == dt4Var) {
                                            i4 = i11;
                                            arrayList6.add(i7, new xu4(9, dt4Var4, 0));
                                            i7++;
                                            i5 = 0;
                                            dt4Var = null;
                                        } else {
                                            i4 = i11;
                                            i5 = 0;
                                        }
                                        xu4 xu4Var2 = new xu4(3, dt4Var4, i5);
                                        xu4Var2.d = xu4Var.d;
                                        xu4Var2.f = xu4Var.f;
                                        xu4Var2.e = xu4Var.e;
                                        xu4Var2.g = xu4Var.g;
                                        arrayList6.add(i7, xu4Var2);
                                        arrayList5.remove(dt4Var4);
                                        i7++;
                                        dt4Var = dt4Var;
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
                                xu4Var.a = 1;
                                xu4Var.c = true;
                                arrayList5.add(dt4Var3);
                            }
                        }
                        i7 += i10;
                        z4 = z6;
                        i6 = i9;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(xu4Var.b);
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
                ArrayList arrayList7 = te0Var.a;
                int size2 = arrayList7.size() - 1;
                while (size2 >= 0) {
                    xu4 xu4Var3 = (xu4) arrayList7.get(size2);
                    int i14 = xu4Var3.a;
                    if (i14 != i13) {
                        if (i14 != 3) {
                            switch (i14) {
                                case 8:
                                    dt4Var = null;
                                    break;
                                case 9:
                                    dt4Var = xu4Var3.b;
                                    break;
                                case 10:
                                    xu4Var3.i = xu4Var3.h;
                                    break;
                            }
                            size2--;
                            i13 = 1;
                        }
                        arrayList5.add(xu4Var3.b);
                        size2--;
                        i13 = 1;
                    }
                    arrayList5.remove(xu4Var3.b);
                    size2--;
                    i13 = 1;
                }
            }
            if (!z2 && !te0Var.g) {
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
                ArrayList arrayList8 = ((te0) arrayList.get(i15)).a;
                int size3 = arrayList8.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj = arrayList8.get(i16);
                    i16++;
                    dt4 dt4Var5 = ((xu4) obj).b;
                    if (dt4Var5 != null && dt4Var5.K != null) {
                        zhaVar.P(g(dt4Var5));
                    }
                }
            }
        }
        String str2 = "Unknown cmd: ";
        int i17 = i;
        while (i17 < i2) {
            te0 te0Var2 = (te0) arrayList.get(i17);
            if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                te0Var2.c(-1);
                hu4 hu4Var = te0Var2.q;
                ArrayList arrayList9 = te0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    xu4 xu4Var4 = (xu4) arrayList9.get(size4);
                    dt4 dt4Var6 = xu4Var4.b;
                    if (dt4Var6 != null) {
                        if (dt4Var6.Z != null) {
                            dt4Var6.j().a = z10;
                        }
                        int i18 = te0Var2.f;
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
                        if (dt4Var6.Z != null || c != 0) {
                            dt4Var6.j();
                            dt4Var6.Z.getClass();
                        }
                        dt4Var6.j();
                        dt4Var6.Z.getClass();
                    }
                    switch (xu4Var4.a) {
                        case 1:
                            dt4Var6.M(xu4Var4.d, xu4Var4.e, xu4Var4.f, xu4Var4.g);
                            z10 = true;
                            hu4Var.a0(dt4Var6, true);
                            hu4Var.V(dt4Var6);
                            break;
                        case 2:
                        default:
                            km4.f(xu4Var4.a, str2);
                            return;
                        case 3:
                            dt4Var6.M(xu4Var4.d, xu4Var4.e, xu4Var4.f, xu4Var4.g);
                            hu4Var.a(dt4Var6);
                            z10 = true;
                            break;
                        case 4:
                            dt4Var6.M(xu4Var4.d, xu4Var4.e, xu4Var4.f, xu4Var4.g);
                            hu4Var.getClass();
                            e0(dt4Var6);
                            z10 = true;
                            break;
                        case 5:
                            dt4Var6.M(xu4Var4.d, xu4Var4.e, xu4Var4.f, xu4Var4.g);
                            hu4Var.a0(dt4Var6, true);
                            hu4Var.J(dt4Var6);
                            z10 = true;
                            break;
                        case 6:
                            dt4Var6.M(xu4Var4.d, xu4Var4.e, xu4Var4.f, xu4Var4.g);
                            hu4Var.c(dt4Var6);
                            z10 = true;
                            break;
                        case 7:
                            dt4Var6.M(xu4Var4.d, xu4Var4.e, xu4Var4.f, xu4Var4.g);
                            hu4Var.a0(dt4Var6, true);
                            hu4Var.h(dt4Var6);
                            z10 = true;
                            break;
                        case 8:
                            hu4Var.c0(null);
                            z10 = true;
                            break;
                        case 9:
                            hu4Var.c0(dt4Var6);
                            z10 = true;
                            break;
                        case 10:
                            xu4Var4.i = dt4Var6.d0;
                            hu4Var.b0(dt4Var6, xu4Var4.h);
                            z10 = true;
                            break;
                    }
                }
                continue;
            } else {
                te0Var2.c(1);
                hu4 hu4Var2 = te0Var2.q;
                ArrayList arrayList10 = te0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    xu4 xu4Var5 = (xu4) arrayList10.get(i19);
                    dt4 dt4Var7 = xu4Var5.b;
                    if (dt4Var7 != null) {
                        if (dt4Var7.Z != null) {
                            dt4Var7.j().a = false;
                        }
                        int i20 = te0Var2.f;
                        if (dt4Var7.Z != null || i20 != 0) {
                            dt4Var7.j();
                            dt4Var7.Z.getClass();
                        }
                        dt4Var7.j();
                        dt4Var7.Z.getClass();
                    }
                    switch (xu4Var5.a) {
                        case 1:
                            str = str2;
                            dt4Var7.M(xu4Var5.d, xu4Var5.e, xu4Var5.f, xu4Var5.g);
                            hu4Var2.a0(dt4Var7, false);
                            hu4Var2.a(dt4Var7);
                            break;
                        case 2:
                        default:
                            km4.f(xu4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            dt4Var7.M(xu4Var5.d, xu4Var5.e, xu4Var5.f, xu4Var5.g);
                            hu4Var2.V(dt4Var7);
                            break;
                        case 4:
                            str = str2;
                            dt4Var7.M(xu4Var5.d, xu4Var5.e, xu4Var5.f, xu4Var5.g);
                            hu4Var2.J(dt4Var7);
                            break;
                        case 5:
                            str = str2;
                            dt4Var7.M(xu4Var5.d, xu4Var5.e, xu4Var5.f, xu4Var5.g);
                            hu4Var2.a0(dt4Var7, false);
                            e0(dt4Var7);
                            break;
                        case 6:
                            str = str2;
                            dt4Var7.M(xu4Var5.d, xu4Var5.e, xu4Var5.f, xu4Var5.g);
                            hu4Var2.h(dt4Var7);
                            break;
                        case 7:
                            str = str2;
                            dt4Var7.M(xu4Var5.d, xu4Var5.e, xu4Var5.f, xu4Var5.g);
                            hu4Var2.a0(dt4Var7, false);
                            hu4Var2.c(dt4Var7);
                            break;
                        case 8:
                            hu4Var2.c0(dt4Var7);
                            str = str2;
                            break;
                        case 9:
                            hu4Var2.c0(null);
                            str = str2;
                            break;
                        case 10:
                            xu4Var5.h = dt4Var7.d0;
                            hu4Var2.b0(dt4Var7, xu4Var5.i);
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
                linkedHashSet.addAll(F((te0) obj2));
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
                            dt4 dt4Var8 = (dt4) it.next();
                            throw null;
                        }
                    } else {
                        nfc.e();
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
                            dt4 dt4Var9 = (dt4) it2.next();
                            throw null;
                        }
                    } else {
                        nfc.e();
                        return;
                    }
                }
            }
        }
        for (int i24 = i; i24 < i2; i24++) {
            te0 te0Var3 = (te0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = te0Var3.a.size() - 1; size9 >= 0; size9--) {
                    dt4 dt4Var10 = ((xu4) te0Var3.a.get(size9)).b;
                    if (dt4Var10 != null) {
                        g(dt4Var10).j();
                    }
                }
            } else {
                ArrayList arrayList11 = te0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    dt4 dt4Var11 = ((xu4) obj5).b;
                    if (dt4Var11 != null) {
                        g(dt4Var11).j();
                    }
                }
            }
        }
        Q(this.v, true);
        int i26 = i;
        Iterator it3 = f(i26, i2, arrayList).iterator();
        while (it3.hasNext()) {
            of3 of3Var = (of3) it3.next();
            of3Var.e = booleanValue2;
            synchronized (of3Var.b) {
                of3Var.e();
                ArrayList arrayList12 = of3Var.b;
                ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                if (listIterator.hasPrevious()) {
                    fya fyaVar = (fya) listIterator.previous();
                    throw null;
                }
            }
            of3Var.b();
        }
        while (i26 < i2) {
            te0 te0Var4 = (te0) arrayList.get(i26);
            if (((Boolean) arrayList2.get(i26)).booleanValue() && te0Var4.s >= 0) {
                te0Var4.s = -1;
            }
            if (te0Var4.p != null) {
                for (int i27 = 0; i27 < te0Var4.p.size(); i27++) {
                    ((Runnable) te0Var4.p.get(i27)).run();
                }
                te0Var4.p = null;
            }
            i26++;
        }
        if (z9 && arrayList3.size() > 0) {
            arrayList3.get(0).getClass();
            nfc.e();
        }
    }

    public final dt4 C(int i) {
        zha zhaVar = this.c;
        ArrayList arrayList = (ArrayList) zhaVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            dt4 dt4Var = (dt4) arrayList.get(size);
            if (dt4Var != null && dt4Var.O == i) {
                return dt4Var;
            }
        }
        for (uu4 uu4Var : ((HashMap) zhaVar.c).values()) {
            if (uu4Var != null) {
                dt4 dt4Var2 = uu4Var.c;
                if (dt4Var2.O == i) {
                    return dt4Var2;
                }
            }
        }
        return null;
    }

    public final dt4 D(String str) {
        zha zhaVar = this.c;
        ArrayList arrayList = (ArrayList) zhaVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            dt4 dt4Var = (dt4) arrayList.get(size);
            if (dt4Var != null && str.equals(dt4Var.Q)) {
                return dt4Var;
            }
        }
        for (uu4 uu4Var : ((HashMap) zhaVar.c).values()) {
            if (uu4Var != null) {
                dt4 dt4Var2 = uu4Var.c;
                if (str.equals(dt4Var2.Q)) {
                    return dt4Var2;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((of3) it.next()).getClass();
        }
    }

    public final ViewGroup G(dt4 dt4Var) {
        ViewGroup viewGroup = dt4Var.W;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (dt4Var.P > 0 && this.x.c()) {
            View b = this.x.b(dt4Var.P);
            if (b instanceof ViewGroup) {
                return (ViewGroup) b;
            }
            return null;
        }
        return null;
    }

    public final bu4 H() {
        dt4 dt4Var = this.y;
        if (dt4Var != null) {
            return dt4Var.K.H();
        }
        return this.A;
    }

    public final hn7 I() {
        dt4 dt4Var = this.y;
        if (dt4Var != null) {
            return dt4Var.K.I();
        }
        return this.B;
    }

    public final void J(dt4 dt4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + dt4Var);
        }
        if (!dt4Var.R) {
            dt4Var.R = true;
            dt4Var.a0 = !dt4Var.a0;
            d0(dt4Var);
        }
    }

    public final boolean M() {
        dt4 dt4Var = this.y;
        if (dt4Var == null) {
            return true;
        }
        if (dt4Var.t() && this.y.p().M()) {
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
        ft4 ft4Var;
        if (this.w == null && i != -1) {
            prb.b("No activity");
        } else if (z || i != this.v) {
            this.v = i;
            zha zhaVar = this.c;
            HashMap hashMap = (HashMap) zhaVar.c;
            ArrayList arrayList = (ArrayList) zhaVar.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                uu4 uu4Var = (uu4) hashMap.get(((dt4) obj).e);
                if (uu4Var != null) {
                    uu4Var.j();
                }
            }
            for (uu4 uu4Var2 : hashMap.values()) {
                if (uu4Var2 != null) {
                    uu4Var2.j();
                    dt4 dt4Var = uu4Var2.c;
                    if (dt4Var.x && !dt4Var.v()) {
                        zhaVar.Q(uu4Var2);
                    }
                }
            }
            f0();
            if (this.G && (ft4Var = this.w) != null && this.v == 7) {
                ft4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (dt4 dt4Var : this.c.D()) {
                if (dt4Var != null) {
                    dt4Var.M.R();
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
        dt4 dt4Var = this.z;
        if (dt4Var != null && i < 0 && dt4Var.l().S()) {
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
        ((HashMap) this.c.c).values().removeAll(Collections.singleton(null));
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
                        te0 te0Var = (te0) this.d.get(size);
                        if (i < 0 || i != te0Var.s) {
                            size--;
                        } else if (z) {
                            i3 = size;
                            while (i3 > 0) {
                                te0 te0Var2 = (te0) this.d.get(i3 - 1);
                                if (i < 0 || i != te0Var2.s) {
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
            arrayList.add((te0) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void V(dt4 dt4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + dt4Var + " nesting=" + dt4Var.J);
        }
        boolean v = dt4Var.v();
        if (dt4Var.S && v) {
            return;
        }
        zha zhaVar = this.c;
        synchronized (((ArrayList) zhaVar.b)) {
            ((ArrayList) zhaVar.b).remove(dt4Var);
        }
        dt4Var.w = false;
        if (L(dt4Var)) {
            this.G = true;
        }
        dt4Var.x = true;
        d0(dt4Var);
    }

    public final void W(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    if (!((te0) arrayList.get(i)).o) {
                        if (i2 != i) {
                            B(arrayList, arrayList2, i2, i);
                        }
                        i2 = i + 1;
                        if (((Boolean) arrayList2.get(i)).booleanValue()) {
                            while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((te0) arrayList.get(i2)).o) {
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
            prb.b("Internal error with the back stack records");
        }
    }

    public final void X(Bundle bundle) {
        xt4 xt4Var;
        int i;
        boolean z;
        int i2;
        Bundle bundle2;
        uu4 uu4Var;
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
        zha zhaVar = this.c;
        HashMap hashMap2 = (HashMap) zhaVar.d;
        HashMap hashMap3 = (HashMap) zhaVar.c;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ju4 ju4Var = (ju4) bundle.getParcelable("state");
        if (ju4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = ju4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            xt4Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle c0 = zhaVar.c0((String) obj, null);
            if (c0 != null) {
                dt4 dt4Var = (dt4) this.O.b.get(((tu4) c0.getParcelable("state")).b);
                if (dt4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + dt4Var);
                    } else {
                        i2 = 2;
                    }
                    uu4Var = new uu4(xt4Var, zhaVar, dt4Var, c0);
                    bundle2 = c0;
                } else {
                    i2 = 2;
                    bundle2 = c0;
                    uu4Var = new uu4(this.o, this.c, this.w.b.getClassLoader(), H(), c0);
                }
                dt4 dt4Var2 = uu4Var.c;
                dt4Var2.b = bundle2;
                dt4Var2.K = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + dt4Var2.e + "): " + dt4Var2);
                }
                uu4Var.l(this.w.b.getClassLoader());
                zhaVar.P(uu4Var);
                uu4Var.e = this.v;
            }
        }
        ku4 ku4Var = this.O;
        ku4Var.getClass();
        ArrayList arrayList2 = new ArrayList(ku4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            dt4 dt4Var3 = (dt4) obj2;
            if (hashMap3.get(dt4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + dt4Var3 + " that was not found in the set of active Fragments " + ju4Var.a);
                }
                this.O.f(dt4Var3);
                dt4Var3.K = this;
                uu4 uu4Var2 = new uu4(xt4Var, zhaVar, dt4Var3);
                uu4Var2.e = 1;
                uu4Var2.j();
                dt4Var3.x = true;
                uu4Var2.j();
            }
        }
        ArrayList arrayList3 = ju4Var.b;
        ((ArrayList) zhaVar.b).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                dt4 w = zhaVar.w(str3);
                if (w != null) {
                    if (K(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + w);
                    }
                    zhaVar.b(w);
                } else {
                    prb.b(io4.x("No instantiated fragment for (", str3, ")"));
                    return;
                }
            }
        }
        if (ju4Var.c != null) {
            this.d = new ArrayList(ju4Var.c.length);
            int i6 = 0;
            while (true) {
                ue0[] ue0VarArr = ju4Var.c;
                if (i6 >= ue0VarArr.length) {
                    break;
                }
                ue0 ue0Var = ue0VarArr[i6];
                ArrayList arrayList4 = ue0Var.b;
                te0 te0Var = new te0(this);
                int[] iArr = ue0Var.a;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    ?? obj4 = new Object();
                    int i9 = i7 + 1;
                    obj4.a = iArr[i7];
                    if (K(2)) {
                        Log.v("FragmentManager", "Instantiate " + te0Var + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    obj4.h = o96.values()[ue0Var.c[i8]];
                    obj4.i = o96.values()[ue0Var.d[i8]];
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
                    te0Var.b = i11;
                    te0Var.c = i12;
                    te0Var.d = i14;
                    te0Var.e = i15;
                    te0Var.b(obj4);
                    i8++;
                    iArr = iArr2;
                }
                te0Var.f = ue0Var.e;
                te0Var.h = ue0Var.f;
                te0Var.g = true;
                te0Var.i = ue0Var.n;
                te0Var.j = ue0Var.r;
                te0Var.k = ue0Var.s;
                te0Var.l = ue0Var.w;
                te0Var.m = ue0Var.x;
                te0Var.n = ue0Var.y;
                te0Var.o = ue0Var.E;
                te0Var.s = ue0Var.h;
                for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                    String str4 = (String) arrayList4.get(i16);
                    if (str4 != null) {
                        ((xu4) te0Var.a.get(i16)).b = zhaVar.w(str4);
                    }
                }
                te0Var.c(1);
                if (K(2)) {
                    StringBuilder l = ps9.l(i6, "restoreAllState: back stack #", " (index ");
                    l.append(te0Var.s);
                    l.append("): ");
                    l.append(te0Var);
                    Log.v("FragmentManager", l.toString());
                    PrintWriter printWriter = new PrintWriter(new zk6());
                    te0Var.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(te0Var);
                i6++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = new ArrayList();
        }
        this.k.set(ju4Var.d);
        String str5 = ju4Var.e;
        if (str5 != null) {
            dt4 w2 = zhaVar.w(str5);
            this.z = w2;
            r(w2);
        }
        ArrayList arrayList5 = ju4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (ve0) ju4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(ju4Var.n);
    }

    public final Bundle Y() {
        int i;
        ArrayList arrayList;
        ue0[] ue0VarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        E();
        x();
        A(true);
        this.H = true;
        this.O.g = true;
        zha zhaVar = this.c;
        zhaVar.getClass();
        HashMap hashMap = (HashMap) zhaVar.c;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            uu4 uu4Var = (uu4) it.next();
            if (uu4Var != null) {
                dt4 dt4Var = uu4Var.c;
                String str = dt4Var.e;
                Bundle bundle3 = new Bundle();
                dt4 dt4Var2 = uu4Var.c;
                if (dt4Var2.a == -1 && (bundle = dt4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new tu4(dt4Var2));
                if (dt4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    dt4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    uu4Var.a.x(dt4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    dt4Var2.h0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = dt4Var2.M.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = dt4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = dt4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = dt4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                zhaVar.c0(str, bundle3);
                arrayList2.add(dt4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + dt4Var + ": " + dt4Var.b);
                }
            }
        }
        HashMap hashMap2 = (HashMap) this.c.d;
        if (hashMap2.isEmpty()) {
            if (K(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
                return bundle2;
            }
        } else {
            zha zhaVar2 = this.c;
            synchronized (((ArrayList) zhaVar2.b)) {
                if (((ArrayList) zhaVar2.b).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) zhaVar2.b).size());
                    ArrayList arrayList3 = (ArrayList) zhaVar2.b;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        dt4 dt4Var3 = (dt4) obj;
                        arrayList.add(dt4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + dt4Var3.e + "): " + dt4Var3);
                        }
                    }
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                ue0VarArr = new ue0[size2];
                for (i = 0; i < size2; i++) {
                    ue0VarArr[i] = new ue0((te0) this.d.get(i));
                    if (K(2)) {
                        StringBuilder l = ps9.l(i, "saveAllState: adding back stack #", ": ");
                        l.append(this.d.get(i));
                        Log.v("FragmentManager", l.toString());
                    }
                }
            } else {
                ue0VarArr = null;
            }
            ?? obj2 = new Object();
            obj2.e = null;
            ArrayList arrayList4 = new ArrayList();
            obj2.f = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            obj2.h = arrayList5;
            obj2.a = arrayList2;
            obj2.b = arrayList;
            obj2.c = ue0VarArr;
            obj2.d = this.k.get();
            dt4 dt4Var4 = this.z;
            if (dt4Var4 != null) {
                obj2.e = dt4Var4.e;
            }
            arrayList4.addAll(this.l.keySet());
            arrayList5.addAll(this.l.values());
            obj2.n = new ArrayList(this.F);
            bundle2.putParcelable("state", obj2);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(o40.j("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(o40.j("fragment_", str3), (Bundle) hashMap2.get(str3));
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

    public final uu4 a(dt4 dt4Var) {
        String str = dt4Var.c0;
        if (str != null) {
            wu4.c(dt4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + dt4Var);
        }
        uu4 g = g(dt4Var);
        dt4Var.K = this;
        zha zhaVar = this.c;
        zhaVar.P(g);
        if (!dt4Var.S) {
            zhaVar.b(dt4Var);
            dt4Var.x = false;
            dt4Var.a0 = false;
            if (L(dt4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(dt4 dt4Var, boolean z) {
        ViewGroup G = G(dt4Var);
        if (G != null && (G instanceof ht4)) {
            ((ht4) G).setDrawDisappearingViewsLast(!z);
        }
    }

    public final void b(ft4 ft4Var, mye myeVar, dt4 dt4Var) {
        ku4 ku4Var;
        String str;
        ft4 ft4Var2;
        if (this.w == null) {
            this.w = ft4Var;
            this.x = myeVar;
            this.y = dt4Var;
            CopyOnWriteArrayList copyOnWriteArrayList = this.p;
            if (dt4Var != 0) {
                copyOnWriteArrayList.add(new cu4(dt4Var));
            } else if (ft4Var != null) {
                copyOnWriteArrayList.add(ft4Var);
            }
            if (this.y != null) {
                h0();
            }
            if (ft4Var != null) {
                d08 p = ft4Var.e.p();
                this.g = p;
                if (dt4Var != 0) {
                    ft4Var2 = dt4Var;
                } else {
                    ft4Var2 = ft4Var;
                }
                p.getClass();
                zt4 zt4Var = this.j;
                zt4Var.getClass();
                z96 m = ft4Var2.m();
                if (m.b != o96.a) {
                    zt4Var.b.add(new b08(p, m, zt4Var));
                    p.c();
                    zt4Var.c = new z23(0, p, d08.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
                }
            }
            if (dt4Var != 0) {
                ku4 ku4Var2 = dt4Var.K.O;
                HashMap hashMap = ku4Var2.c;
                ku4Var = (ku4) hashMap.get(dt4Var.e);
                if (ku4Var == null) {
                    ku4Var = new ku4(ku4Var2.e);
                    hashMap.put(dt4Var.e, ku4Var);
                }
                this.O = ku4Var;
            } else if (ft4Var != null) {
                ku4Var = (ku4) new kx8(ft4Var.e.f(), ku4.h).g(ku4.class);
                this.O = ku4Var;
            } else {
                ku4Var = new ku4(false);
                this.O = ku4Var;
            }
            ku4Var.g = P();
            this.c.e = this.O;
            ft4 ft4Var3 = this.w;
            if (ft4Var3 != null && dt4Var == 0) {
                op g = ft4Var3.g();
                g.f("android:support:fragments", new ss2(this, (byte) 2));
                Bundle c = g.c("android:support:fragments");
                if (c != null) {
                    X(c);
                }
            }
            ft4 ft4Var4 = this.w;
            if (ft4Var4 != null) {
                us2 us2Var = ft4Var4.e.x;
                if (dt4Var != 0) {
                    str = o40.l(new StringBuilder(), dt4Var.e, ":");
                } else {
                    str = "";
                }
                String concat = "FragmentManager:".concat(str);
                this.C = us2Var.c(concat.concat("StartActivityForResult"), new w9((byte) 1), new wl4(this, (byte) 3));
                this.D = us2Var.c(concat.concat("StartIntentSenderForResult"), new w9((byte) 3), new xl4(this, (byte) 3));
                this.E = us2Var.c(concat.concat("RequestPermissions"), new w9((byte) 0), new pd3(this, (byte) 8));
            }
            ft4 ft4Var5 = this.w;
            if (ft4Var5 != null) {
                ft4Var5.e.o(this.q);
            }
            ft4 ft4Var6 = this.w;
            if (ft4Var6 != null) {
                ft4Var6.e.E.add(this.r);
            }
            ft4 ft4Var7 = this.w;
            if (ft4Var7 != null) {
                ft4Var7.e.G.add(this.s);
            }
            ft4 ft4Var8 = this.w;
            if (ft4Var8 != null) {
                ft4Var8.e.H.add(this.t);
            }
            ft4 ft4Var9 = this.w;
            if (ft4Var9 != null && dt4Var == 0) {
                lp3 lp3Var = ft4Var9.e.c;
                ((CopyOnWriteArrayList) lp3Var.c).add(this.u);
                ((Runnable) lp3Var.b).run();
                return;
            }
            return;
        }
        prb.b("Already attached");
    }

    public final void b0(dt4 dt4Var, o96 o96Var) {
        if (dt4Var == this.c.w(dt4Var.e) && (dt4Var.L == null || dt4Var.K == this)) {
            dt4Var.d0 = o96Var;
        } else {
            p32.g("Fragment ", dt4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(dt4 dt4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + dt4Var);
        }
        if (dt4Var.S) {
            dt4Var.S = false;
            if (!dt4Var.w) {
                this.c.b(dt4Var);
                if (K(2)) {
                    Log.v("FragmentManager", "add from attach: " + dt4Var);
                }
                if (L(dt4Var)) {
                    this.G = true;
                }
            }
        }
    }

    public final void c0(dt4 dt4Var) {
        if (dt4Var != null) {
            if (dt4Var != this.c.w(dt4Var.e) || (dt4Var.L != null && dt4Var.K != this)) {
                p32.g("Fragment ", dt4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        dt4 dt4Var2 = this.z;
        this.z = dt4Var;
        r(dt4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(dt4 dt4Var) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup G = G(dt4Var);
        if (G != null) {
            ct4 ct4Var = dt4Var.Z;
            boolean z = false;
            if (ct4Var == null) {
                i = 0;
            } else {
                i = ct4Var.b;
            }
            if (ct4Var == null) {
                i2 = 0;
            } else {
                i2 = ct4Var.c;
            }
            int i5 = i2 + i;
            if (ct4Var == null) {
                i3 = 0;
            } else {
                i3 = ct4Var.d;
            }
            int i6 = i3 + i5;
            if (ct4Var == null) {
                i4 = 0;
            } else {
                i4 = ct4Var.e;
            }
            if (i4 + i6 > 0) {
                if (G.getTag(2131296735) == null) {
                    G.setTag(2131296735, dt4Var);
                }
                dt4 dt4Var2 = (dt4) G.getTag(2131296735);
                ct4 ct4Var2 = dt4Var.Z;
                if (ct4Var2 != null) {
                    z = ct4Var2.a;
                }
                if (dt4Var2.Z != null) {
                    dt4Var2.j().a = z;
                }
            }
        }
    }

    public final HashSet e() {
        of3 of3Var;
        HashSet hashSet = new HashSet();
        ArrayList z = this.c.z();
        int size = z.size();
        int i = 0;
        while (i < size) {
            Object obj = z.get(i);
            i++;
            ViewGroup viewGroup = ((uu4) obj).c.W;
            if (viewGroup != null) {
                I().getClass();
                Object tag = viewGroup.getTag(2131296663);
                if (tag instanceof of3) {
                    of3Var = (of3) tag;
                } else {
                    of3Var = new of3(viewGroup);
                    viewGroup.setTag(2131296663, of3Var);
                }
                hashSet.add(of3Var);
            }
        }
        return hashSet;
    }

    public final HashSet f(int i, int i2, ArrayList arrayList) {
        ViewGroup viewGroup;
        of3 of3Var;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((te0) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                dt4 dt4Var = ((xu4) obj).b;
                if (dt4Var != null && (viewGroup = dt4Var.W) != null) {
                    I().getClass();
                    Object tag = viewGroup.getTag(2131296663);
                    if (tag instanceof of3) {
                        of3Var = (of3) tag;
                    } else {
                        of3Var = new of3(viewGroup);
                        viewGroup.setTag(2131296663, of3Var);
                    }
                    hashSet.add(of3Var);
                }
            }
            i++;
        }
        return hashSet;
    }

    public final void f0() {
        ArrayList z = this.c.z();
        int size = z.size();
        int i = 0;
        while (i < size) {
            Object obj = z.get(i);
            i++;
            uu4 uu4Var = (uu4) obj;
            dt4 dt4Var = uu4Var.c;
            if (dt4Var.X) {
                if (this.b) {
                    this.K = true;
                } else {
                    dt4Var.X = false;
                    uu4Var.j();
                }
            }
        }
    }

    public final uu4 g(dt4 dt4Var) {
        String str = dt4Var.e;
        zha zhaVar = this.c;
        uu4 uu4Var = (uu4) ((HashMap) zhaVar.c).get(str);
        if (uu4Var != null) {
            return uu4Var;
        }
        uu4 uu4Var2 = new uu4(this.o, zhaVar, dt4Var);
        uu4Var2.l(this.w.b.getClassLoader());
        uu4Var2.e = this.v;
        return uu4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new zk6());
        ft4 ft4Var = this.w;
        if (ft4Var != null) {
            try {
                ft4Var.e.dump("  ", null, printWriter, new String[0]);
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

    public final void h(dt4 dt4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + dt4Var);
        }
        if (!dt4Var.S) {
            dt4Var.S = true;
            if (dt4Var.w) {
                if (K(2)) {
                    Log.v("FragmentManager", "remove from detach: " + dt4Var);
                }
                zha zhaVar = this.c;
                synchronized (((ArrayList) zhaVar.b)) {
                    ((ArrayList) zhaVar.b).remove(dt4Var);
                }
                dt4Var.w = false;
                if (L(dt4Var)) {
                    this.G = true;
                }
                d0(dt4Var);
            }
        }
    }

    public final void h0() {
        int i;
        synchronized (this.a) {
            boolean z = true;
            if (!this.a.isEmpty()) {
                zt4 zt4Var = this.j;
                zt4Var.a = true;
                qv4 qv4Var = zt4Var.c;
                if (qv4Var != null) {
                    qv4Var.invoke();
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
            zt4 zt4Var2 = this.j;
            zt4Var2.a = z;
            qv4 qv4Var2 = zt4Var2.c;
            if (qv4Var2 != null) {
                qv4Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (dt4 dt4Var : this.c.D()) {
            if (dt4Var != null) {
                dt4Var.onConfigurationChanged(configuration);
                if (z) {
                    dt4Var.M.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        boolean z;
        if (this.v >= 1) {
            for (dt4 dt4Var : this.c.D()) {
                if (dt4Var != null) {
                    if (!dt4Var.R) {
                        z = dt4Var.M.j();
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
        for (dt4 dt4Var : this.c.D()) {
            if (dt4Var != null && N(dt4Var)) {
                if (!dt4Var.R) {
                    z = dt4Var.M.k();
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(dt4Var);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                dt4 dt4Var2 = (dt4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(dt4Var2)) {
                    dt4Var2.getClass();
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
        ft4 ft4Var = this.w;
        zha zhaVar = this.c;
        if (ft4Var != null) {
            z = ((ku4) zhaVar.e).f;
        } else {
            Context context = ft4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z) {
            for (ve0 ve0Var : this.l.values()) {
                ArrayList arrayList = ve0Var.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ku4) zhaVar.e).d((String) obj, false);
                }
            }
        }
        u(-1);
        ft4 ft4Var2 = this.w;
        if (ft4Var2 != null) {
            ft4Var2.e.E.remove(this.r);
        }
        ft4 ft4Var3 = this.w;
        if (ft4Var3 != null) {
            ft4Var3.e.y.remove(this.q);
        }
        ft4 ft4Var4 = this.w;
        if (ft4Var4 != null) {
            ft4Var4.e.G.remove(this.s);
        }
        ft4 ft4Var5 = this.w;
        if (ft4Var5 != null) {
            ft4Var5.e.H.remove(this.t);
        }
        ft4 ft4Var6 = this.w;
        if (ft4Var6 != null && this.y == null) {
            lp3 lp3Var = ft4Var6.e.c;
            au4 au4Var = this.u;
            ((CopyOnWriteArrayList) lp3Var.c).remove(au4Var);
            if (((HashMap) lp3Var.d).remove(au4Var) == null) {
                ((Runnable) lp3Var.b).run();
            } else {
                nfc.e();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it = this.j.b.iterator();
            while (it.hasNext()) {
                ((gc1) it.next()).cancel();
            }
            this.g = null;
        }
        y9 y9Var = this.C;
        if (y9Var != null) {
            y9Var.d.e(y9Var.b);
            y9 y9Var2 = this.D;
            y9Var2.d.e(y9Var2.b);
            y9 y9Var3 = this.E;
            y9Var3.d.e(y9Var3.b);
        }
    }

    public final void m(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (dt4 dt4Var : this.c.D()) {
            if (dt4Var != null) {
                dt4Var.V = true;
                if (z) {
                    dt4Var.M.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (dt4 dt4Var : this.c.D()) {
            if (dt4Var != null && z) {
                dt4Var.M.n(true);
            }
        }
    }

    public final void o() {
        ArrayList A = this.c.A();
        int size = A.size();
        int i = 0;
        while (i < size) {
            Object obj = A.get(i);
            i++;
            dt4 dt4Var = (dt4) obj;
            if (dt4Var != null) {
                dt4Var.u();
                dt4Var.M.o();
            }
        }
    }

    public final boolean p() {
        boolean z;
        if (this.v >= 1) {
            for (dt4 dt4Var : this.c.D()) {
                if (dt4Var != null) {
                    if (!dt4Var.R) {
                        z = dt4Var.M.p();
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
            for (dt4 dt4Var : this.c.D()) {
                if (dt4Var != null && !dt4Var.R) {
                    dt4Var.M.q();
                }
            }
        }
    }

    public final void r(dt4 dt4Var) {
        if (dt4Var != null) {
            if (dt4Var == this.c.w(dt4Var.e)) {
                dt4Var.K.getClass();
                boolean O = O(dt4Var);
                Boolean bool = dt4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    dt4Var.s = Boolean.valueOf(O);
                    iu4 iu4Var = dt4Var.M;
                    iu4Var.h0();
                    iu4Var.r(iu4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (dt4 dt4Var : this.c.D()) {
            if (dt4Var != null && z) {
                dt4Var.M.s(true);
            }
        }
    }

    public final boolean t() {
        boolean z;
        if (this.v < 1) {
            return false;
        }
        boolean z2 = false;
        for (dt4 dt4Var : this.c.D()) {
            if (dt4Var != null && N(dt4Var)) {
                if (!dt4Var.R) {
                    z = dt4Var.M.t();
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
        dt4 dt4Var = this.y;
        if (dt4Var != null) {
            sb.append(dt4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            ft4 ft4Var = this.w;
            if (ft4Var != null) {
                sb.append(ft4Var.getClass().getSimpleName());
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
            for (uu4 uu4Var : ((HashMap) this.c.c).values()) {
                if (uu4Var != null) {
                    uu4Var.e = i;
                }
            }
            Q(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((of3) it.next()).c();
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
        String o = io4.o(str, "    ");
        zha zhaVar = this.c;
        ArrayList arrayList = (ArrayList) zhaVar.b;
        String o2 = io4.o(str, "    ");
        HashMap hashMap = (HashMap) zhaVar.c;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (uu4 uu4Var : hashMap.values()) {
                printWriter.print(str);
                if (uu4Var != null) {
                    dt4 dt4Var = uu4Var.c;
                    printWriter.println(dt4Var);
                    dt4Var.i(o2, fileDescriptor, printWriter, strArr);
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
                printWriter.println(((dt4) arrayList.get(i)).toString());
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
                printWriter.println(((dt4) this.e.get(i2)).toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                te0 te0Var = (te0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(te0Var.toString());
                te0Var.g(o, printWriter, true);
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
                    printWriter.println((eu4) this.a.get(i4));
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
            ((of3) it.next()).c();
        }
    }

    public final void y(eu4 eu4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    prb.b("FragmentManager has been destroyed");
                    return;
                } else {
                    prb.b("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (P()) {
                prb.b("Can not perform this action after onSaveInstanceState");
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
            this.a.add(eu4Var);
            Z();
        }
    }

    public final void z(boolean z) {
        if (!this.b) {
            if (this.w == null) {
                if (this.J) {
                    prb.b("FragmentManager has been destroyed");
                    return;
                } else {
                    prb.b("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (Looper.myLooper() == this.w.c.getLooper()) {
                if (!z && P()) {
                    prb.b("Can not perform this action after onSaveInstanceState");
                    return;
                } else if (this.L == null) {
                    this.L = new ArrayList();
                    this.M = new ArrayList();
                    return;
                } else {
                    return;
                }
            } else {
                prb.b("Must be called from main thread of fragment host");
                return;
            }
        }
        prb.b("FragmentManager is already executing transactions");
    }
}
