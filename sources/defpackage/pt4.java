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
public abstract class pt4 {
    public final it4 A;
    public final ol7 B;
    public x9 C;
    public x9 D;
    public x9 E;
    public ArrayDeque F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ArrayList L;
    public ArrayList M;
    public ArrayList N;
    public st4 O;
    public final lw3 P;
    public boolean b;
    public ArrayList e;
    public jy7 g;
    public final ArrayList n;
    public final et4 o;
    public final CopyOnWriteArrayList p;
    public final ft4 q;
    public final ft4 r;
    public final ft4 s;
    public final ft4 t;
    public final ht4 u;
    public int v;
    public ms4 w;
    public vve x;
    public ks4 y;
    public ks4 z;
    public final ArrayList a = new ArrayList();
    public final zfa c = new zfa((byte) 6);
    public ArrayList d = new ArrayList();
    public final dt4 f = new dt4(this);
    public ne0 h = null;
    public boolean i = false;
    public final gt4 j = new gt4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    public pt4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new et4(this);
        this.p = new CopyOnWriteArrayList();
        this.q = new pv2(this) {
            public final pt4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                pt4 pt4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (pt4Var.M()) {
                            pt4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (pt4Var.M() && num.intValue() == 80) {
                            pt4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        un7 un7Var = (un7) obj;
                        if (pt4Var.M()) {
                            boolean z = un7Var.a;
                            pt4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        lk8 lk8Var = (lk8) obj;
                        if (pt4Var.M()) {
                            boolean z2 = lk8Var.a;
                            pt4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.r = new pv2(this) {
            public final pt4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                pt4 pt4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (pt4Var.M()) {
                            pt4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (pt4Var.M() && num.intValue() == 80) {
                            pt4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        un7 un7Var = (un7) obj;
                        if (pt4Var.M()) {
                            boolean z = un7Var.a;
                            pt4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        lk8 lk8Var = (lk8) obj;
                        if (pt4Var.M()) {
                            boolean z2 = lk8Var.a;
                            pt4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.s = new pv2(this) {
            public final pt4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                pt4 pt4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (pt4Var.M()) {
                            pt4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (pt4Var.M() && num.intValue() == 80) {
                            pt4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        un7 un7Var = (un7) obj;
                        if (pt4Var.M()) {
                            boolean z = un7Var.a;
                            pt4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        lk8 lk8Var = (lk8) obj;
                        if (pt4Var.M()) {
                            boolean z2 = lk8Var.a;
                            pt4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.t = new pv2(this) {
            public final pt4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                pt4 pt4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (pt4Var.M()) {
                            pt4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (pt4Var.M() && num.intValue() == 80) {
                            pt4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        un7 un7Var = (un7) obj;
                        if (pt4Var.M()) {
                            boolean z = un7Var.a;
                            pt4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        lk8 lk8Var = (lk8) obj;
                        if (pt4Var.M()) {
                            boolean z2 = lk8Var.a;
                            pt4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.u = new ht4(this);
        this.v = -1;
        this.A = new it4(this);
        this.B = new ol7((byte) 20);
        this.F = new ArrayDeque();
        this.P = new lw3(this, (byte) 10);
    }

    public static HashSet F(ne0 ne0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < ne0Var.a.size(); i++) {
            ks4 ks4Var = ((fu4) ne0Var.a.get(i)).b;
            if (ks4Var != null && ne0Var.g) {
                hashSet.add(ks4Var);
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

    public static boolean L(ks4 ks4Var) {
        ArrayList r = ks4Var.M.c.r();
        int size = r.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = r.get(i);
            i++;
            ks4 ks4Var2 = (ks4) obj;
            if (ks4Var2 != null) {
                z = L(ks4Var2);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(ks4 ks4Var) {
        if (ks4Var != null) {
            if (ks4Var.U) {
                if (ks4Var.K == null || N(ks4Var.N)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean O(ks4 ks4Var) {
        if (ks4Var != null) {
            pt4 pt4Var = ks4Var.K;
            if (ks4Var == pt4Var.z && O(pt4Var.y)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void e0(ks4 ks4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + ks4Var);
        }
        if (ks4Var.R) {
            ks4Var.R = false;
            ks4Var.a0 = !ks4Var.a0;
        }
    }

    public final boolean A(boolean z) {
        boolean z2;
        ne0 ne0Var;
        z(z);
        if (!this.i && (ne0Var = this.h) != null) {
            ne0Var.r = false;
            ne0Var.d();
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
                ks4 ks4Var = ((fu4) obj).b;
                if (ks4Var != null) {
                    ks4Var.y = false;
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
                        z2 |= ((mt4) this.a.get(i2)).a(arrayList2, arrayList3);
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
        zfa zfaVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((ne0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(zfaVar.t());
        ks4 ks4Var = this.z;
        int i6 = i;
        boolean z5 = false;
        while (i6 < i2) {
            ne0 ne0Var = (ne0) arrayList.get(i6);
            boolean booleanValue = ((Boolean) arrayList2.get(i6)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (!booleanValue) {
                ArrayList arrayList6 = ne0Var.a;
                int i7 = 0;
                while (i7 < arrayList6.size()) {
                    fu4 fu4Var = (fu4) arrayList6.get(i7);
                    boolean z6 = z4;
                    int i8 = fu4Var.a;
                    int i9 = i6;
                    int i10 = 1;
                    if (i8 != 1) {
                        z3 = z5;
                        if (i8 != 2) {
                            if (i8 != 3 && i8 != 6) {
                                if (i8 != 7) {
                                    if (i8 == 8) {
                                        arrayList6.add(i7, new fu4(9, ks4Var, 0));
                                        fu4Var.c = true;
                                        i7++;
                                        ks4Var = fu4Var.b;
                                    }
                                } else {
                                    i10 = 1;
                                }
                            } else {
                                arrayList5.remove(fu4Var.b);
                                ks4 ks4Var2 = fu4Var.b;
                                if (ks4Var2 == ks4Var) {
                                    arrayList6.add(i7, new fu4(9, ks4Var2));
                                    i7++;
                                    ks4Var = null;
                                }
                            }
                            i10 = 1;
                        } else {
                            ks4 ks4Var3 = fu4Var.b;
                            int i11 = ks4Var3.P;
                            int size = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size >= 0) {
                                int i12 = size;
                                ks4 ks4Var4 = (ks4) arrayList5.get(size);
                                if (ks4Var4.P == i11) {
                                    if (ks4Var4 == ks4Var3) {
                                        i4 = i11;
                                        z7 = true;
                                    } else {
                                        if (ks4Var4 == ks4Var) {
                                            i4 = i11;
                                            arrayList6.add(i7, new fu4(9, ks4Var4, 0));
                                            i7++;
                                            i5 = 0;
                                            ks4Var = null;
                                        } else {
                                            i4 = i11;
                                            i5 = 0;
                                        }
                                        fu4 fu4Var2 = new fu4(3, ks4Var4, i5);
                                        fu4Var2.d = fu4Var.d;
                                        fu4Var2.f = fu4Var.f;
                                        fu4Var2.e = fu4Var.e;
                                        fu4Var2.g = fu4Var.g;
                                        arrayList6.add(i7, fu4Var2);
                                        arrayList5.remove(ks4Var4);
                                        i7++;
                                        ks4Var = ks4Var;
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
                                fu4Var.a = 1;
                                fu4Var.c = true;
                                arrayList5.add(ks4Var3);
                            }
                        }
                        i7 += i10;
                        z4 = z6;
                        i6 = i9;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(fu4Var.b);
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
                ArrayList arrayList7 = ne0Var.a;
                int size2 = arrayList7.size() - 1;
                while (size2 >= 0) {
                    fu4 fu4Var3 = (fu4) arrayList7.get(size2);
                    int i14 = fu4Var3.a;
                    if (i14 != i13) {
                        if (i14 != 3) {
                            switch (i14) {
                                case 8:
                                    ks4Var = null;
                                    break;
                                case 9:
                                    ks4Var = fu4Var3.b;
                                    break;
                                case 10:
                                    fu4Var3.i = fu4Var3.h;
                                    break;
                            }
                            size2--;
                            i13 = 1;
                        }
                        arrayList5.add(fu4Var3.b);
                        size2--;
                        i13 = 1;
                    }
                    arrayList5.remove(fu4Var3.b);
                    size2--;
                    i13 = 1;
                }
            }
            if (!z2 && !ne0Var.g) {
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
                ArrayList arrayList8 = ((ne0) arrayList.get(i15)).a;
                int size3 = arrayList8.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj = arrayList8.get(i16);
                    i16++;
                    ks4 ks4Var5 = ((fu4) obj).b;
                    if (ks4Var5 != null && ks4Var5.K != null) {
                        zfaVar.y(g(ks4Var5));
                    }
                }
            }
        }
        String str2 = "Unknown cmd: ";
        int i17 = i;
        while (i17 < i2) {
            ne0 ne0Var2 = (ne0) arrayList.get(i17);
            if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                ne0Var2.c(-1);
                pt4 pt4Var = ne0Var2.q;
                ArrayList arrayList9 = ne0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    fu4 fu4Var4 = (fu4) arrayList9.get(size4);
                    ks4 ks4Var6 = fu4Var4.b;
                    if (ks4Var6 != null) {
                        if (ks4Var6.Z != null) {
                            ks4Var6.j().a = z10;
                        }
                        int i18 = ne0Var2.f;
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
                        if (ks4Var6.Z != null || c != 0) {
                            ks4Var6.j();
                            ks4Var6.Z.getClass();
                        }
                        ks4Var6.j();
                        ks4Var6.Z.getClass();
                    }
                    switch (fu4Var4.a) {
                        case 1:
                            ks4Var6.M(fu4Var4.d, fu4Var4.e, fu4Var4.f, fu4Var4.g);
                            z10 = true;
                            pt4Var.a0(ks4Var6, true);
                            pt4Var.V(ks4Var6);
                            break;
                        case 2:
                        default:
                            ql4.e(fu4Var4.a, str2);
                            return;
                        case 3:
                            ks4Var6.M(fu4Var4.d, fu4Var4.e, fu4Var4.f, fu4Var4.g);
                            pt4Var.a(ks4Var6);
                            z10 = true;
                            break;
                        case 4:
                            ks4Var6.M(fu4Var4.d, fu4Var4.e, fu4Var4.f, fu4Var4.g);
                            pt4Var.getClass();
                            e0(ks4Var6);
                            z10 = true;
                            break;
                        case 5:
                            ks4Var6.M(fu4Var4.d, fu4Var4.e, fu4Var4.f, fu4Var4.g);
                            pt4Var.a0(ks4Var6, true);
                            pt4Var.J(ks4Var6);
                            z10 = true;
                            break;
                        case 6:
                            ks4Var6.M(fu4Var4.d, fu4Var4.e, fu4Var4.f, fu4Var4.g);
                            pt4Var.c(ks4Var6);
                            z10 = true;
                            break;
                        case 7:
                            ks4Var6.M(fu4Var4.d, fu4Var4.e, fu4Var4.f, fu4Var4.g);
                            pt4Var.a0(ks4Var6, true);
                            pt4Var.h(ks4Var6);
                            z10 = true;
                            break;
                        case 8:
                            pt4Var.c0(null);
                            z10 = true;
                            break;
                        case 9:
                            pt4Var.c0(ks4Var6);
                            z10 = true;
                            break;
                        case 10:
                            fu4Var4.i = ks4Var6.d0;
                            pt4Var.b0(ks4Var6, fu4Var4.h);
                            z10 = true;
                            break;
                    }
                }
                continue;
            } else {
                ne0Var2.c(1);
                pt4 pt4Var2 = ne0Var2.q;
                ArrayList arrayList10 = ne0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    fu4 fu4Var5 = (fu4) arrayList10.get(i19);
                    ks4 ks4Var7 = fu4Var5.b;
                    if (ks4Var7 != null) {
                        if (ks4Var7.Z != null) {
                            ks4Var7.j().a = false;
                        }
                        int i20 = ne0Var2.f;
                        if (ks4Var7.Z != null || i20 != 0) {
                            ks4Var7.j();
                            ks4Var7.Z.getClass();
                        }
                        ks4Var7.j();
                        ks4Var7.Z.getClass();
                    }
                    switch (fu4Var5.a) {
                        case 1:
                            str = str2;
                            ks4Var7.M(fu4Var5.d, fu4Var5.e, fu4Var5.f, fu4Var5.g);
                            pt4Var2.a0(ks4Var7, false);
                            pt4Var2.a(ks4Var7);
                            break;
                        case 2:
                        default:
                            ql4.e(fu4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            ks4Var7.M(fu4Var5.d, fu4Var5.e, fu4Var5.f, fu4Var5.g);
                            pt4Var2.V(ks4Var7);
                            break;
                        case 4:
                            str = str2;
                            ks4Var7.M(fu4Var5.d, fu4Var5.e, fu4Var5.f, fu4Var5.g);
                            pt4Var2.J(ks4Var7);
                            break;
                        case 5:
                            str = str2;
                            ks4Var7.M(fu4Var5.d, fu4Var5.e, fu4Var5.f, fu4Var5.g);
                            pt4Var2.a0(ks4Var7, false);
                            e0(ks4Var7);
                            break;
                        case 6:
                            str = str2;
                            ks4Var7.M(fu4Var5.d, fu4Var5.e, fu4Var5.f, fu4Var5.g);
                            pt4Var2.h(ks4Var7);
                            break;
                        case 7:
                            str = str2;
                            ks4Var7.M(fu4Var5.d, fu4Var5.e, fu4Var5.f, fu4Var5.g);
                            pt4Var2.a0(ks4Var7, false);
                            pt4Var2.c(ks4Var7);
                            break;
                        case 8:
                            pt4Var2.c0(ks4Var7);
                            str = str2;
                            break;
                        case 9:
                            pt4Var2.c0(null);
                            str = str2;
                            break;
                        case 10:
                            fu4Var5.h = ks4Var7.d0;
                            pt4Var2.b0(ks4Var7, fu4Var5.i);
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
                linkedHashSet.addAll(F((ne0) obj2));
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
                            ks4 ks4Var8 = (ks4) it.next();
                            throw null;
                        }
                    } else {
                        lec.d();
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
                            ks4 ks4Var9 = (ks4) it2.next();
                            throw null;
                        }
                    } else {
                        lec.d();
                        return;
                    }
                }
            }
        }
        for (int i24 = i; i24 < i2; i24++) {
            ne0 ne0Var3 = (ne0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = ne0Var3.a.size() - 1; size9 >= 0; size9--) {
                    ks4 ks4Var10 = ((fu4) ne0Var3.a.get(size9)).b;
                    if (ks4Var10 != null) {
                        g(ks4Var10).j();
                    }
                }
            } else {
                ArrayList arrayList11 = ne0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    ks4 ks4Var11 = ((fu4) obj5).b;
                    if (ks4Var11 != null) {
                        g(ks4Var11).j();
                    }
                }
            }
        }
        Q(this.v, true);
        int i26 = i;
        Iterator it3 = f(i26, i2, arrayList).iterator();
        while (it3.hasNext()) {
            ye3 ye3Var = (ye3) it3.next();
            ye3Var.e = booleanValue2;
            synchronized (ye3Var.b) {
                ye3Var.e();
                ArrayList arrayList12 = ye3Var.b;
                ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                if (listIterator.hasPrevious()) {
                    dwa dwaVar = (dwa) listIterator.previous();
                    throw null;
                }
            }
            ye3Var.b();
        }
        while (i26 < i2) {
            ne0 ne0Var4 = (ne0) arrayList.get(i26);
            if (((Boolean) arrayList2.get(i26)).booleanValue() && ne0Var4.s >= 0) {
                ne0Var4.s = -1;
            }
            if (ne0Var4.p != null) {
                for (int i27 = 0; i27 < ne0Var4.p.size(); i27++) {
                    ((Runnable) ne0Var4.p.get(i27)).run();
                }
                ne0Var4.p = null;
            }
            i26++;
        }
        if (z9 && arrayList3.size() > 0) {
            arrayList3.get(0).getClass();
            lec.d();
        }
    }

    public final ks4 C(int i) {
        zfa zfaVar = this.c;
        ArrayList arrayList = (ArrayList) zfaVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ks4 ks4Var = (ks4) arrayList.get(size);
            if (ks4Var != null && ks4Var.O == i) {
                return ks4Var;
            }
        }
        for (cu4 cu4Var : ((HashMap) zfaVar.b).values()) {
            if (cu4Var != null) {
                ks4 ks4Var2 = cu4Var.c;
                if (ks4Var2.O == i) {
                    return ks4Var2;
                }
            }
        }
        return null;
    }

    public final ks4 D(String str) {
        zfa zfaVar = this.c;
        ArrayList arrayList = (ArrayList) zfaVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ks4 ks4Var = (ks4) arrayList.get(size);
            if (ks4Var != null && str.equals(ks4Var.Q)) {
                return ks4Var;
            }
        }
        for (cu4 cu4Var : ((HashMap) zfaVar.b).values()) {
            if (cu4Var != null) {
                ks4 ks4Var2 = cu4Var.c;
                if (str.equals(ks4Var2.Q)) {
                    return ks4Var2;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((ye3) it.next()).getClass();
        }
    }

    public final ViewGroup G(ks4 ks4Var) {
        ViewGroup viewGroup = ks4Var.W;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (ks4Var.P > 0 && this.x.c()) {
            View b = this.x.b(ks4Var.P);
            if (b instanceof ViewGroup) {
                return (ViewGroup) b;
            }
            return null;
        }
        return null;
    }

    public final it4 H() {
        ks4 ks4Var = this.y;
        if (ks4Var != null) {
            return ks4Var.K.H();
        }
        return this.A;
    }

    public final ol7 I() {
        ks4 ks4Var = this.y;
        if (ks4Var != null) {
            return ks4Var.K.I();
        }
        return this.B;
    }

    public final void J(ks4 ks4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + ks4Var);
        }
        if (!ks4Var.R) {
            ks4Var.R = true;
            ks4Var.a0 = !ks4Var.a0;
            d0(ks4Var);
        }
    }

    public final boolean M() {
        ks4 ks4Var = this.y;
        if (ks4Var == null) {
            return true;
        }
        if (ks4Var.t() && this.y.p().M()) {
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
        ms4 ms4Var;
        if (this.w == null && i != -1) {
            fpb.c("No activity");
        } else if (z || i != this.v) {
            this.v = i;
            zfa zfaVar = this.c;
            HashMap hashMap = (HashMap) zfaVar.b;
            ArrayList arrayList = (ArrayList) zfaVar.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                cu4 cu4Var = (cu4) hashMap.get(((ks4) obj).e);
                if (cu4Var != null) {
                    cu4Var.j();
                }
            }
            for (cu4 cu4Var2 : hashMap.values()) {
                if (cu4Var2 != null) {
                    cu4Var2.j();
                    ks4 ks4Var = cu4Var2.c;
                    if (ks4Var.x && !ks4Var.v()) {
                        zfaVar.z(cu4Var2);
                    }
                }
            }
            f0();
            if (this.G && (ms4Var = this.w) != null && this.v == 7) {
                ms4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (ks4 ks4Var : this.c.t()) {
                if (ks4Var != null) {
                    ks4Var.M.R();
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
        ks4 ks4Var = this.z;
        if (ks4Var != null && i < 0 && ks4Var.l().S()) {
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
                        ne0 ne0Var = (ne0) this.d.get(size);
                        if (i < 0 || i != ne0Var.s) {
                            size--;
                        } else if (z) {
                            i3 = size;
                            while (i3 > 0) {
                                ne0 ne0Var2 = (ne0) this.d.get(i3 - 1);
                                if (i < 0 || i != ne0Var2.s) {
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
            arrayList.add((ne0) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void V(ks4 ks4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + ks4Var + " nesting=" + ks4Var.J);
        }
        boolean v = ks4Var.v();
        if (ks4Var.S && v) {
            return;
        }
        zfa zfaVar = this.c;
        synchronized (((ArrayList) zfaVar.a)) {
            ((ArrayList) zfaVar.a).remove(ks4Var);
        }
        ks4Var.w = false;
        if (L(ks4Var)) {
            this.G = true;
        }
        ks4Var.x = true;
        d0(ks4Var);
    }

    public final void W(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    if (!((ne0) arrayList.get(i)).o) {
                        if (i2 != i) {
                            B(arrayList, arrayList2, i2, i);
                        }
                        i2 = i + 1;
                        if (((Boolean) arrayList2.get(i)).booleanValue()) {
                            while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((ne0) arrayList.get(i2)).o) {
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
            fpb.c("Internal error with the back stack records");
        }
    }

    public final void X(Bundle bundle) {
        et4 et4Var;
        int i;
        boolean z;
        int i2;
        Bundle bundle2;
        cu4 cu4Var;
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
        zfa zfaVar = this.c;
        HashMap hashMap2 = (HashMap) zfaVar.c;
        HashMap hashMap3 = (HashMap) zfaVar.b;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        rt4 rt4Var = (rt4) bundle.getParcelable("state");
        if (rt4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = rt4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            et4Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle I = zfaVar.I((String) obj, null);
            if (I != null) {
                ks4 ks4Var = (ks4) this.O.b.get(((bu4) I.getParcelable("state")).b);
                if (ks4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + ks4Var);
                    } else {
                        i2 = 2;
                    }
                    cu4Var = new cu4(et4Var, zfaVar, ks4Var, I);
                    bundle2 = I;
                } else {
                    i2 = 2;
                    bundle2 = I;
                    cu4Var = new cu4(this.o, this.c, this.w.b.getClassLoader(), H(), I);
                }
                ks4 ks4Var2 = cu4Var.c;
                ks4Var2.b = bundle2;
                ks4Var2.K = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + ks4Var2.e + "): " + ks4Var2);
                }
                cu4Var.l(this.w.b.getClassLoader());
                zfaVar.y(cu4Var);
                cu4Var.e = this.v;
            }
        }
        st4 st4Var = this.O;
        st4Var.getClass();
        ArrayList arrayList2 = new ArrayList(st4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            ks4 ks4Var3 = (ks4) obj2;
            if (hashMap3.get(ks4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + ks4Var3 + " that was not found in the set of active Fragments " + rt4Var.a);
                }
                this.O.f(ks4Var3);
                ks4Var3.K = this;
                cu4 cu4Var2 = new cu4(et4Var, zfaVar, ks4Var3);
                cu4Var2.e = 1;
                cu4Var2.j();
                ks4Var3.x = true;
                cu4Var2.j();
            }
        }
        ArrayList arrayList3 = rt4Var.b;
        ((ArrayList) zfaVar.a).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                ks4 m = zfaVar.m(str3);
                if (m != null) {
                    if (K(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + m);
                    }
                    zfaVar.c(m);
                } else {
                    fpb.c(xg4.y("No instantiated fragment for (", str3, ")"));
                    return;
                }
            }
        }
        if (rt4Var.c != null) {
            this.d = new ArrayList(rt4Var.c.length);
            int i6 = 0;
            while (true) {
                oe0[] oe0VarArr = rt4Var.c;
                if (i6 >= oe0VarArr.length) {
                    break;
                }
                oe0 oe0Var = oe0VarArr[i6];
                ArrayList arrayList4 = oe0Var.b;
                ne0 ne0Var = new ne0(this);
                int[] iArr = oe0Var.a;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    ?? obj4 = new Object();
                    int i9 = i7 + 1;
                    obj4.a = iArr[i7];
                    if (K(2)) {
                        Log.v("FragmentManager", "Instantiate " + ne0Var + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    obj4.h = l76.values()[oe0Var.c[i8]];
                    obj4.i = l76.values()[oe0Var.d[i8]];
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
                    ne0Var.b = i11;
                    ne0Var.c = i12;
                    ne0Var.d = i14;
                    ne0Var.e = i15;
                    ne0Var.b(obj4);
                    i8++;
                    iArr = iArr2;
                }
                ne0Var.f = oe0Var.e;
                ne0Var.h = oe0Var.f;
                ne0Var.g = true;
                ne0Var.i = oe0Var.n;
                ne0Var.j = oe0Var.r;
                ne0Var.k = oe0Var.s;
                ne0Var.l = oe0Var.w;
                ne0Var.m = oe0Var.x;
                ne0Var.n = oe0Var.y;
                ne0Var.o = oe0Var.E;
                ne0Var.s = oe0Var.h;
                for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                    String str4 = (String) arrayList4.get(i16);
                    if (str4 != null) {
                        ((fu4) ne0Var.a.get(i16)).b = zfaVar.m(str4);
                    }
                }
                ne0Var.c(1);
                if (K(2)) {
                    StringBuilder m2 = to9.m(i6, "restoreAllState: back stack #", " (index ");
                    m2.append(ne0Var.s);
                    m2.append("): ");
                    m2.append(ne0Var);
                    Log.v("FragmentManager", m2.toString());
                    PrintWriter printWriter = new PrintWriter(new xi6());
                    ne0Var.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(ne0Var);
                i6++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = new ArrayList();
        }
        this.k.set(rt4Var.d);
        String str5 = rt4Var.e;
        if (str5 != null) {
            ks4 m3 = zfaVar.m(str5);
            this.z = m3;
            r(m3);
        }
        ArrayList arrayList5 = rt4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (pe0) rt4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(rt4Var.n);
    }

    public final Bundle Y() {
        int i;
        ArrayList arrayList;
        oe0[] oe0VarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        E();
        x();
        A(true);
        this.H = true;
        this.O.g = true;
        zfa zfaVar = this.c;
        zfaVar.getClass();
        HashMap hashMap = (HashMap) zfaVar.b;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            cu4 cu4Var = (cu4) it.next();
            if (cu4Var != null) {
                ks4 ks4Var = cu4Var.c;
                String str = ks4Var.e;
                Bundle bundle3 = new Bundle();
                ks4 ks4Var2 = cu4Var.c;
                if (ks4Var2.a == -1 && (bundle = ks4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new bu4(ks4Var2));
                if (ks4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    ks4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    cu4Var.a.u(ks4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    ks4Var2.h0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = ks4Var2.M.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = ks4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = ks4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = ks4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                zfaVar.I(str, bundle3);
                arrayList2.add(ks4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + ks4Var + ": " + ks4Var.b);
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
            zfa zfaVar2 = this.c;
            synchronized (((ArrayList) zfaVar2.a)) {
                if (((ArrayList) zfaVar2.a).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) zfaVar2.a).size());
                    ArrayList arrayList3 = (ArrayList) zfaVar2.a;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        ks4 ks4Var3 = (ks4) obj;
                        arrayList.add(ks4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + ks4Var3.e + "): " + ks4Var3);
                        }
                    }
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                oe0VarArr = new oe0[size2];
                for (i = 0; i < size2; i++) {
                    oe0VarArr[i] = new oe0((ne0) this.d.get(i));
                    if (K(2)) {
                        StringBuilder m = to9.m(i, "saveAllState: adding back stack #", ": ");
                        m.append(this.d.get(i));
                        Log.v("FragmentManager", m.toString());
                    }
                }
            } else {
                oe0VarArr = null;
            }
            ?? obj2 = new Object();
            obj2.e = null;
            ArrayList arrayList4 = new ArrayList();
            obj2.f = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            obj2.h = arrayList5;
            obj2.a = arrayList2;
            obj2.b = arrayList;
            obj2.c = oe0VarArr;
            obj2.d = this.k.get();
            ks4 ks4Var4 = this.z;
            if (ks4Var4 != null) {
                obj2.e = ks4Var4.e;
            }
            arrayList4.addAll(this.l.keySet());
            arrayList5.addAll(this.l.values());
            obj2.n = new ArrayList(this.F);
            bundle2.putParcelable("state", obj2);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(f10.i("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(f10.i("fragment_", str3), (Bundle) hashMap2.get(str3));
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

    public final cu4 a(ks4 ks4Var) {
        String str = ks4Var.c0;
        if (str != null) {
            eu4.c(ks4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + ks4Var);
        }
        cu4 g = g(ks4Var);
        ks4Var.K = this;
        zfa zfaVar = this.c;
        zfaVar.y(g);
        if (!ks4Var.S) {
            zfaVar.c(ks4Var);
            ks4Var.x = false;
            ks4Var.a0 = false;
            if (L(ks4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(ks4 ks4Var, boolean z) {
        ViewGroup G = G(ks4Var);
        if (G != null && (G instanceof os4)) {
            ((os4) G).setDrawDisappearingViewsLast(!z);
        }
    }

    public final void b(ms4 ms4Var, vve vveVar, ks4 ks4Var) {
        st4 st4Var;
        String str;
        ms4 ms4Var2;
        if (this.w == null) {
            this.w = ms4Var;
            this.x = vveVar;
            this.y = ks4Var;
            CopyOnWriteArrayList copyOnWriteArrayList = this.p;
            if (ks4Var != 0) {
                copyOnWriteArrayList.add(new jt4(ks4Var));
            } else if (ms4Var != null) {
                copyOnWriteArrayList.add(ms4Var);
            }
            if (this.y != null) {
                h0();
            }
            if (ms4Var != null) {
                jy7 p = ms4Var.e.p();
                this.g = p;
                if (ks4Var != 0) {
                    ms4Var2 = ks4Var;
                } else {
                    ms4Var2 = ms4Var;
                }
                p.getClass();
                gt4 gt4Var = this.j;
                gt4Var.getClass();
                w76 m = ms4Var2.m();
                if (m.b != l76.a) {
                    gt4Var.b.add(new hy7(p, m, gt4Var));
                    p.c();
                    gt4Var.c = new k23(0, p, jy7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
                }
            }
            if (ks4Var != 0) {
                st4 st4Var2 = ks4Var.K.O;
                HashMap hashMap = st4Var2.c;
                st4Var = (st4) hashMap.get(ks4Var.e);
                if (st4Var == null) {
                    st4Var = new st4(st4Var2.e);
                    hashMap.put(ks4Var.e, st4Var);
                }
                this.O = st4Var;
            } else if (ms4Var != null) {
                st4Var = (st4) new sg9(ms4Var.e.f(), st4.h).i(st4.class);
                this.O = st4Var;
            } else {
                st4Var = new st4(false);
                this.O = st4Var;
            }
            st4Var.g = P();
            this.c.d = this.O;
            ms4 ms4Var3 = this.w;
            if (ms4Var3 != null && ks4Var == 0) {
                gp g = ms4Var3.g();
                g.f("android:support:fragments", new cs2(this, (byte) 2));
                Bundle c = g.c("android:support:fragments");
                if (c != null) {
                    X(c);
                }
            }
            ms4 ms4Var4 = this.w;
            if (ms4Var4 != null) {
                es2 es2Var = ms4Var4.e.x;
                if (ks4Var != 0) {
                    str = f10.k(new StringBuilder(), ks4Var.e, ":");
                } else {
                    str = "";
                }
                String concat = "FragmentManager:".concat(str);
                this.C = es2Var.c(concat.concat("StartActivityForResult"), new v9((byte) 1), new ad3(this, (byte) 9));
                this.D = es2Var.c(concat.concat("StartIntentSenderForResult"), new v9((byte) 3), new kt4(this, (byte) 0));
                this.E = es2Var.c(concat.concat("RequestPermissions"), new v9((byte) 0), new pm4(this));
            }
            ms4 ms4Var5 = this.w;
            if (ms4Var5 != null) {
                ms4Var5.e.o(this.q);
            }
            ms4 ms4Var6 = this.w;
            if (ms4Var6 != null) {
                ms4Var6.e.E.add(this.r);
            }
            ms4 ms4Var7 = this.w;
            if (ms4Var7 != null) {
                ms4Var7.e.G.add(this.s);
            }
            ms4 ms4Var8 = this.w;
            if (ms4Var8 != null) {
                ms4Var8.e.H.add(this.t);
            }
            ms4 ms4Var9 = this.w;
            if (ms4Var9 != null && ks4Var == 0) {
                uo3 uo3Var = ms4Var9.e.c;
                ((CopyOnWriteArrayList) uo3Var.c).add(this.u);
                ((Runnable) uo3Var.b).run();
                return;
            }
            return;
        }
        fpb.c("Already attached");
    }

    public final void b0(ks4 ks4Var, l76 l76Var) {
        if (ks4Var == this.c.m(ks4Var.e) && (ks4Var.L == null || ks4Var.K == this)) {
            ks4Var.d0 = l76Var;
        } else {
            p32.g("Fragment ", ks4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(ks4 ks4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + ks4Var);
        }
        if (ks4Var.S) {
            ks4Var.S = false;
            if (!ks4Var.w) {
                this.c.c(ks4Var);
                if (K(2)) {
                    Log.v("FragmentManager", "add from attach: " + ks4Var);
                }
                if (L(ks4Var)) {
                    this.G = true;
                }
            }
        }
    }

    public final void c0(ks4 ks4Var) {
        if (ks4Var != null) {
            if (ks4Var != this.c.m(ks4Var.e) || (ks4Var.L != null && ks4Var.K != this)) {
                p32.g("Fragment ", ks4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        ks4 ks4Var2 = this.z;
        this.z = ks4Var;
        r(ks4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(ks4 ks4Var) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup G = G(ks4Var);
        if (G != null) {
            js4 js4Var = ks4Var.Z;
            boolean z = false;
            if (js4Var == null) {
                i = 0;
            } else {
                i = js4Var.b;
            }
            if (js4Var == null) {
                i2 = 0;
            } else {
                i2 = js4Var.c;
            }
            int i5 = i2 + i;
            if (js4Var == null) {
                i3 = 0;
            } else {
                i3 = js4Var.d;
            }
            int i6 = i3 + i5;
            if (js4Var == null) {
                i4 = 0;
            } else {
                i4 = js4Var.e;
            }
            if (i4 + i6 > 0) {
                if (G.getTag(2131296735) == null) {
                    G.setTag(2131296735, ks4Var);
                }
                ks4 ks4Var2 = (ks4) G.getTag(2131296735);
                js4 js4Var2 = ks4Var.Z;
                if (js4Var2 != null) {
                    z = js4Var2.a;
                }
                if (ks4Var2.Z != null) {
                    ks4Var2.j().a = z;
                }
            }
        }
    }

    public final HashSet e() {
        ye3 ye3Var;
        HashSet hashSet = new HashSet();
        ArrayList q = this.c.q();
        int size = q.size();
        int i = 0;
        while (i < size) {
            Object obj = q.get(i);
            i++;
            ViewGroup viewGroup = ((cu4) obj).c.W;
            if (viewGroup != null) {
                I().getClass();
                Object tag = viewGroup.getTag(2131296663);
                if (tag instanceof ye3) {
                    ye3Var = (ye3) tag;
                } else {
                    ye3Var = new ye3(viewGroup);
                    viewGroup.setTag(2131296663, ye3Var);
                }
                hashSet.add(ye3Var);
            }
        }
        return hashSet;
    }

    public final HashSet f(int i, int i2, ArrayList arrayList) {
        ViewGroup viewGroup;
        ye3 ye3Var;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((ne0) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                ks4 ks4Var = ((fu4) obj).b;
                if (ks4Var != null && (viewGroup = ks4Var.W) != null) {
                    I().getClass();
                    Object tag = viewGroup.getTag(2131296663);
                    if (tag instanceof ye3) {
                        ye3Var = (ye3) tag;
                    } else {
                        ye3Var = new ye3(viewGroup);
                        viewGroup.setTag(2131296663, ye3Var);
                    }
                    hashSet.add(ye3Var);
                }
            }
            i++;
        }
        return hashSet;
    }

    public final void f0() {
        ArrayList q = this.c.q();
        int size = q.size();
        int i = 0;
        while (i < size) {
            Object obj = q.get(i);
            i++;
            cu4 cu4Var = (cu4) obj;
            ks4 ks4Var = cu4Var.c;
            if (ks4Var.X) {
                if (this.b) {
                    this.K = true;
                } else {
                    ks4Var.X = false;
                    cu4Var.j();
                }
            }
        }
    }

    public final cu4 g(ks4 ks4Var) {
        String str = ks4Var.e;
        zfa zfaVar = this.c;
        cu4 cu4Var = (cu4) ((HashMap) zfaVar.b).get(str);
        if (cu4Var != null) {
            return cu4Var;
        }
        cu4 cu4Var2 = new cu4(this.o, zfaVar, ks4Var);
        cu4Var2.l(this.w.b.getClassLoader());
        cu4Var2.e = this.v;
        return cu4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new xi6());
        ms4 ms4Var = this.w;
        if (ms4Var != null) {
            try {
                ms4Var.e.dump("  ", null, printWriter, new String[0]);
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

    public final void h(ks4 ks4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + ks4Var);
        }
        if (!ks4Var.S) {
            ks4Var.S = true;
            if (ks4Var.w) {
                if (K(2)) {
                    Log.v("FragmentManager", "remove from detach: " + ks4Var);
                }
                zfa zfaVar = this.c;
                synchronized (((ArrayList) zfaVar.a)) {
                    ((ArrayList) zfaVar.a).remove(ks4Var);
                }
                ks4Var.w = false;
                if (L(ks4Var)) {
                    this.G = true;
                }
                d0(ks4Var);
            }
        }
    }

    public final void h0() {
        int i;
        synchronized (this.a) {
            boolean z = true;
            if (!this.a.isEmpty()) {
                gt4 gt4Var = this.j;
                gt4Var.a = true;
                yu4 yu4Var = gt4Var.c;
                if (yu4Var != null) {
                    yu4Var.invoke();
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
            gt4 gt4Var2 = this.j;
            gt4Var2.a = z;
            yu4 yu4Var2 = gt4Var2.c;
            if (yu4Var2 != null) {
                yu4Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (ks4 ks4Var : this.c.t()) {
            if (ks4Var != null) {
                ks4Var.onConfigurationChanged(configuration);
                if (z) {
                    ks4Var.M.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        boolean z;
        if (this.v >= 1) {
            for (ks4 ks4Var : this.c.t()) {
                if (ks4Var != null) {
                    if (!ks4Var.R) {
                        z = ks4Var.M.j();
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
        for (ks4 ks4Var : this.c.t()) {
            if (ks4Var != null && N(ks4Var)) {
                if (!ks4Var.R) {
                    z = ks4Var.M.k();
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(ks4Var);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                ks4 ks4Var2 = (ks4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(ks4Var2)) {
                    ks4Var2.getClass();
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
        ms4 ms4Var = this.w;
        zfa zfaVar = this.c;
        if (ms4Var != null) {
            z = ((st4) zfaVar.d).f;
        } else {
            Context context = ms4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z) {
            for (pe0 pe0Var : this.l.values()) {
                ArrayList arrayList = pe0Var.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((st4) zfaVar.d).d((String) obj, false);
                }
            }
        }
        u(-1);
        ms4 ms4Var2 = this.w;
        if (ms4Var2 != null) {
            ms4Var2.e.E.remove(this.r);
        }
        ms4 ms4Var3 = this.w;
        if (ms4Var3 != null) {
            ms4Var3.e.y.remove(this.q);
        }
        ms4 ms4Var4 = this.w;
        if (ms4Var4 != null) {
            ms4Var4.e.G.remove(this.s);
        }
        ms4 ms4Var5 = this.w;
        if (ms4Var5 != null) {
            ms4Var5.e.H.remove(this.t);
        }
        ms4 ms4Var6 = this.w;
        if (ms4Var6 != null && this.y == null) {
            uo3 uo3Var = ms4Var6.e.c;
            ht4 ht4Var = this.u;
            ((CopyOnWriteArrayList) uo3Var.c).remove(ht4Var);
            if (((HashMap) uo3Var.d).remove(ht4Var) == null) {
                ((Runnable) uo3Var.b).run();
            } else {
                lec.d();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it = this.j.b.iterator();
            while (it.hasNext()) {
                ((yb1) it.next()).cancel();
            }
            this.g = null;
        }
        x9 x9Var = this.C;
        if (x9Var != null) {
            x9Var.d.e(x9Var.b);
            x9 x9Var2 = this.D;
            x9Var2.d.e(x9Var2.b);
            x9 x9Var3 = this.E;
            x9Var3.d.e(x9Var3.b);
        }
    }

    public final void m(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (ks4 ks4Var : this.c.t()) {
            if (ks4Var != null) {
                ks4Var.V = true;
                if (z) {
                    ks4Var.M.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (ks4 ks4Var : this.c.t()) {
            if (ks4Var != null && z) {
                ks4Var.M.n(true);
            }
        }
    }

    public final void o() {
        ArrayList r = this.c.r();
        int size = r.size();
        int i = 0;
        while (i < size) {
            Object obj = r.get(i);
            i++;
            ks4 ks4Var = (ks4) obj;
            if (ks4Var != null) {
                ks4Var.u();
                ks4Var.M.o();
            }
        }
    }

    public final boolean p() {
        boolean z;
        if (this.v >= 1) {
            for (ks4 ks4Var : this.c.t()) {
                if (ks4Var != null) {
                    if (!ks4Var.R) {
                        z = ks4Var.M.p();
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
            for (ks4 ks4Var : this.c.t()) {
                if (ks4Var != null && !ks4Var.R) {
                    ks4Var.M.q();
                }
            }
        }
    }

    public final void r(ks4 ks4Var) {
        if (ks4Var != null) {
            if (ks4Var == this.c.m(ks4Var.e)) {
                ks4Var.K.getClass();
                boolean O = O(ks4Var);
                Boolean bool = ks4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    ks4Var.s = Boolean.valueOf(O);
                    qt4 qt4Var = ks4Var.M;
                    qt4Var.h0();
                    qt4Var.r(qt4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (ks4 ks4Var : this.c.t()) {
            if (ks4Var != null && z) {
                ks4Var.M.s(true);
            }
        }
    }

    public final boolean t() {
        boolean z;
        if (this.v < 1) {
            return false;
        }
        boolean z2 = false;
        for (ks4 ks4Var : this.c.t()) {
            if (ks4Var != null && N(ks4Var)) {
                if (!ks4Var.R) {
                    z = ks4Var.M.t();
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
        ks4 ks4Var = this.y;
        if (ks4Var != null) {
            sb.append(ks4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            ms4 ms4Var = this.w;
            if (ms4Var != null) {
                sb.append(ms4Var.getClass().getSimpleName());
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
            for (cu4 cu4Var : ((HashMap) this.c.b).values()) {
                if (cu4Var != null) {
                    cu4Var.e = i;
                }
            }
            Q(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((ye3) it.next()).c();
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
        String o = xg4.o(str, "    ");
        zfa zfaVar = this.c;
        ArrayList arrayList = (ArrayList) zfaVar.a;
        String o2 = xg4.o(str, "    ");
        HashMap hashMap = (HashMap) zfaVar.b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (cu4 cu4Var : hashMap.values()) {
                printWriter.print(str);
                if (cu4Var != null) {
                    ks4 ks4Var = cu4Var.c;
                    printWriter.println(ks4Var);
                    ks4Var.i(o2, fileDescriptor, printWriter, strArr);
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
                printWriter.println(((ks4) arrayList.get(i)).toString());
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
                printWriter.println(((ks4) this.e.get(i2)).toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                ne0 ne0Var = (ne0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(ne0Var.toString());
                ne0Var.g(o, printWriter, true);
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
                    printWriter.println((mt4) this.a.get(i4));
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
            ((ye3) it.next()).c();
        }
    }

    public final void y(mt4 mt4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    fpb.c("FragmentManager has been destroyed");
                    return;
                } else {
                    fpb.c("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (P()) {
                fpb.c("Can not perform this action after onSaveInstanceState");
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
            this.a.add(mt4Var);
            Z();
        }
    }

    public final void z(boolean z) {
        if (!this.b) {
            if (this.w == null) {
                if (this.J) {
                    fpb.c("FragmentManager has been destroyed");
                    return;
                } else {
                    fpb.c("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (Looper.myLooper() == this.w.c.getLooper()) {
                if (!z && P()) {
                    fpb.c("Can not perform this action after onSaveInstanceState");
                    return;
                } else if (this.L == null) {
                    this.L = new ArrayList();
                    this.M = new ArrayList();
                    return;
                } else {
                    return;
                }
            } else {
                fpb.c("Must be called from main thread of fragment host");
                return;
            }
        }
        fpb.c("FragmentManager is already executing transactions");
    }
}
