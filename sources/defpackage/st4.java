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
public abstract class st4 {
    public final mt4 A;
    public final hm7 B;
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
    public vt4 O;
    public final ow3 P;
    public boolean b;
    public ArrayList e;
    public bz7 g;
    public final ArrayList n;
    public final it4 o;
    public final CopyOnWriteArrayList p;
    public final jt4 q;
    public final jt4 r;
    public final jt4 s;
    public final jt4 t;
    public final lt4 u;
    public int v;
    public qs4 w;
    public gwe x;
    public os4 y;
    public os4 z;
    public final ArrayList a = new ArrayList();
    public final mga c = new mga((byte) 6);
    public ArrayList d = new ArrayList();
    public final ht4 f = new ht4(this);
    public se0 h = null;
    public boolean i = false;
    public final kt4 j = new kt4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    public st4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new it4(this);
        this.p = new CopyOnWriteArrayList();
        this.q = new tv2(this) {
            public final st4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                st4 st4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (st4Var.M()) {
                            st4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (st4Var.M() && num.intValue() == 80) {
                            st4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        oo7 oo7Var = (oo7) obj;
                        if (st4Var.M()) {
                            boolean z = oo7Var.a;
                            st4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        il8 il8Var = (il8) obj;
                        if (st4Var.M()) {
                            boolean z2 = il8Var.a;
                            st4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.r = new tv2(this) {
            public final st4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                st4 st4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (st4Var.M()) {
                            st4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (st4Var.M() && num.intValue() == 80) {
                            st4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        oo7 oo7Var = (oo7) obj;
                        if (st4Var.M()) {
                            boolean z = oo7Var.a;
                            st4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        il8 il8Var = (il8) obj;
                        if (st4Var.M()) {
                            boolean z2 = il8Var.a;
                            st4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.s = new tv2(this) {
            public final st4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                st4 st4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (st4Var.M()) {
                            st4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (st4Var.M() && num.intValue() == 80) {
                            st4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        oo7 oo7Var = (oo7) obj;
                        if (st4Var.M()) {
                            boolean z = oo7Var.a;
                            st4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        il8 il8Var = (il8) obj;
                        if (st4Var.M()) {
                            boolean z2 = il8Var.a;
                            st4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.t = new tv2(this) {
            public final st4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                st4 st4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (st4Var.M()) {
                            st4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (st4Var.M() && num.intValue() == 80) {
                            st4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        oo7 oo7Var = (oo7) obj;
                        if (st4Var.M()) {
                            boolean z = oo7Var.a;
                            st4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        il8 il8Var = (il8) obj;
                        if (st4Var.M()) {
                            boolean z2 = il8Var.a;
                            st4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.u = new lt4(this);
        this.v = -1;
        this.A = new mt4(this);
        this.B = new hm7((byte) 20);
        this.F = new ArrayDeque();
        this.P = new ow3(this, (byte) 10);
    }

    public static HashSet F(se0 se0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < se0Var.a.size(); i++) {
            os4 os4Var = ((iu4) se0Var.a.get(i)).b;
            if (os4Var != null && se0Var.g) {
                hashSet.add(os4Var);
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

    public static boolean L(os4 os4Var) {
        ArrayList z = os4Var.M.c.z();
        int size = z.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = z.get(i);
            i++;
            os4 os4Var2 = (os4) obj;
            if (os4Var2 != null) {
                z2 = L(os4Var2);
                continue;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(os4 os4Var) {
        if (os4Var != null) {
            if (os4Var.U) {
                if (os4Var.K == null || N(os4Var.N)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean O(os4 os4Var) {
        if (os4Var != null) {
            st4 st4Var = os4Var.K;
            if (os4Var == st4Var.z && O(st4Var.y)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void e0(os4 os4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + os4Var);
        }
        if (os4Var.R) {
            os4Var.R = false;
            os4Var.a0 = !os4Var.a0;
        }
    }

    public final boolean A(boolean z) {
        boolean z2;
        se0 se0Var;
        z(z);
        if (!this.i && (se0Var = this.h) != null) {
            se0Var.r = false;
            se0Var.d();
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
                os4 os4Var = ((iu4) obj).b;
                if (os4Var != null) {
                    os4Var.y = false;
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
                        z2 |= ((pt4) this.a.get(i2)).a(arrayList2, arrayList3);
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
        mga mgaVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((se0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(mgaVar.D());
        os4 os4Var = this.z;
        int i6 = i;
        boolean z5 = false;
        while (i6 < i2) {
            se0 se0Var = (se0) arrayList.get(i6);
            boolean booleanValue = ((Boolean) arrayList2.get(i6)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (!booleanValue) {
                ArrayList arrayList6 = se0Var.a;
                int i7 = 0;
                while (i7 < arrayList6.size()) {
                    iu4 iu4Var = (iu4) arrayList6.get(i7);
                    boolean z6 = z4;
                    int i8 = iu4Var.a;
                    int i9 = i6;
                    int i10 = 1;
                    if (i8 != 1) {
                        z3 = z5;
                        if (i8 != 2) {
                            if (i8 != 3 && i8 != 6) {
                                if (i8 != 7) {
                                    if (i8 == 8) {
                                        arrayList6.add(i7, new iu4(9, os4Var, 0));
                                        iu4Var.c = true;
                                        i7++;
                                        os4Var = iu4Var.b;
                                    }
                                } else {
                                    i10 = 1;
                                }
                            } else {
                                arrayList5.remove(iu4Var.b);
                                os4 os4Var2 = iu4Var.b;
                                if (os4Var2 == os4Var) {
                                    arrayList6.add(i7, new iu4(9, os4Var2));
                                    i7++;
                                    os4Var = null;
                                }
                            }
                            i10 = 1;
                        } else {
                            os4 os4Var3 = iu4Var.b;
                            int i11 = os4Var3.P;
                            int size = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size >= 0) {
                                int i12 = size;
                                os4 os4Var4 = (os4) arrayList5.get(size);
                                if (os4Var4.P == i11) {
                                    if (os4Var4 == os4Var3) {
                                        i4 = i11;
                                        z7 = true;
                                    } else {
                                        if (os4Var4 == os4Var) {
                                            i4 = i11;
                                            arrayList6.add(i7, new iu4(9, os4Var4, 0));
                                            i7++;
                                            i5 = 0;
                                            os4Var = null;
                                        } else {
                                            i4 = i11;
                                            i5 = 0;
                                        }
                                        iu4 iu4Var2 = new iu4(3, os4Var4, i5);
                                        iu4Var2.d = iu4Var.d;
                                        iu4Var2.f = iu4Var.f;
                                        iu4Var2.e = iu4Var.e;
                                        iu4Var2.g = iu4Var.g;
                                        arrayList6.add(i7, iu4Var2);
                                        arrayList5.remove(os4Var4);
                                        i7++;
                                        os4Var = os4Var;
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
                                iu4Var.a = 1;
                                iu4Var.c = true;
                                arrayList5.add(os4Var3);
                            }
                        }
                        i7 += i10;
                        z4 = z6;
                        i6 = i9;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(iu4Var.b);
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
                ArrayList arrayList7 = se0Var.a;
                int size2 = arrayList7.size() - 1;
                while (size2 >= 0) {
                    iu4 iu4Var3 = (iu4) arrayList7.get(size2);
                    int i14 = iu4Var3.a;
                    if (i14 != i13) {
                        if (i14 != 3) {
                            switch (i14) {
                                case 8:
                                    os4Var = null;
                                    break;
                                case 9:
                                    os4Var = iu4Var3.b;
                                    break;
                                case 10:
                                    iu4Var3.i = iu4Var3.h;
                                    break;
                            }
                            size2--;
                            i13 = 1;
                        }
                        arrayList5.add(iu4Var3.b);
                        size2--;
                        i13 = 1;
                    }
                    arrayList5.remove(iu4Var3.b);
                    size2--;
                    i13 = 1;
                }
            }
            if (!z2 && !se0Var.g) {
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
                ArrayList arrayList8 = ((se0) arrayList.get(i15)).a;
                int size3 = arrayList8.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj = arrayList8.get(i16);
                    i16++;
                    os4 os4Var5 = ((iu4) obj).b;
                    if (os4Var5 != null && os4Var5.K != null) {
                        mgaVar.O(g(os4Var5));
                    }
                }
            }
        }
        String str2 = "Unknown cmd: ";
        int i17 = i;
        while (i17 < i2) {
            se0 se0Var2 = (se0) arrayList.get(i17);
            if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                se0Var2.c(-1);
                st4 st4Var = se0Var2.q;
                ArrayList arrayList9 = se0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    iu4 iu4Var4 = (iu4) arrayList9.get(size4);
                    os4 os4Var6 = iu4Var4.b;
                    if (os4Var6 != null) {
                        if (os4Var6.Z != null) {
                            os4Var6.j().a = z10;
                        }
                        int i18 = se0Var2.f;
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
                        if (os4Var6.Z != null || c != 0) {
                            os4Var6.j();
                            os4Var6.Z.getClass();
                        }
                        os4Var6.j();
                        os4Var6.Z.getClass();
                    }
                    switch (iu4Var4.a) {
                        case 1:
                            os4Var6.M(iu4Var4.d, iu4Var4.e, iu4Var4.f, iu4Var4.g);
                            z10 = true;
                            st4Var.a0(os4Var6, true);
                            st4Var.V(os4Var6);
                            break;
                        case 2:
                        default:
                            ul4.e(iu4Var4.a, str2);
                            return;
                        case 3:
                            os4Var6.M(iu4Var4.d, iu4Var4.e, iu4Var4.f, iu4Var4.g);
                            st4Var.a(os4Var6);
                            z10 = true;
                            break;
                        case 4:
                            os4Var6.M(iu4Var4.d, iu4Var4.e, iu4Var4.f, iu4Var4.g);
                            st4Var.getClass();
                            e0(os4Var6);
                            z10 = true;
                            break;
                        case 5:
                            os4Var6.M(iu4Var4.d, iu4Var4.e, iu4Var4.f, iu4Var4.g);
                            st4Var.a0(os4Var6, true);
                            st4Var.J(os4Var6);
                            z10 = true;
                            break;
                        case 6:
                            os4Var6.M(iu4Var4.d, iu4Var4.e, iu4Var4.f, iu4Var4.g);
                            st4Var.c(os4Var6);
                            z10 = true;
                            break;
                        case 7:
                            os4Var6.M(iu4Var4.d, iu4Var4.e, iu4Var4.f, iu4Var4.g);
                            st4Var.a0(os4Var6, true);
                            st4Var.h(os4Var6);
                            z10 = true;
                            break;
                        case 8:
                            st4Var.c0(null);
                            z10 = true;
                            break;
                        case 9:
                            st4Var.c0(os4Var6);
                            z10 = true;
                            break;
                        case 10:
                            iu4Var4.i = os4Var6.d0;
                            st4Var.b0(os4Var6, iu4Var4.h);
                            z10 = true;
                            break;
                    }
                }
                continue;
            } else {
                se0Var2.c(1);
                st4 st4Var2 = se0Var2.q;
                ArrayList arrayList10 = se0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    iu4 iu4Var5 = (iu4) arrayList10.get(i19);
                    os4 os4Var7 = iu4Var5.b;
                    if (os4Var7 != null) {
                        if (os4Var7.Z != null) {
                            os4Var7.j().a = false;
                        }
                        int i20 = se0Var2.f;
                        if (os4Var7.Z != null || i20 != 0) {
                            os4Var7.j();
                            os4Var7.Z.getClass();
                        }
                        os4Var7.j();
                        os4Var7.Z.getClass();
                    }
                    switch (iu4Var5.a) {
                        case 1:
                            str = str2;
                            os4Var7.M(iu4Var5.d, iu4Var5.e, iu4Var5.f, iu4Var5.g);
                            st4Var2.a0(os4Var7, false);
                            st4Var2.a(os4Var7);
                            break;
                        case 2:
                        default:
                            ul4.e(iu4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            os4Var7.M(iu4Var5.d, iu4Var5.e, iu4Var5.f, iu4Var5.g);
                            st4Var2.V(os4Var7);
                            break;
                        case 4:
                            str = str2;
                            os4Var7.M(iu4Var5.d, iu4Var5.e, iu4Var5.f, iu4Var5.g);
                            st4Var2.J(os4Var7);
                            break;
                        case 5:
                            str = str2;
                            os4Var7.M(iu4Var5.d, iu4Var5.e, iu4Var5.f, iu4Var5.g);
                            st4Var2.a0(os4Var7, false);
                            e0(os4Var7);
                            break;
                        case 6:
                            str = str2;
                            os4Var7.M(iu4Var5.d, iu4Var5.e, iu4Var5.f, iu4Var5.g);
                            st4Var2.h(os4Var7);
                            break;
                        case 7:
                            str = str2;
                            os4Var7.M(iu4Var5.d, iu4Var5.e, iu4Var5.f, iu4Var5.g);
                            st4Var2.a0(os4Var7, false);
                            st4Var2.c(os4Var7);
                            break;
                        case 8:
                            st4Var2.c0(os4Var7);
                            str = str2;
                            break;
                        case 9:
                            st4Var2.c0(null);
                            str = str2;
                            break;
                        case 10:
                            iu4Var5.h = os4Var7.d0;
                            st4Var2.b0(os4Var7, iu4Var5.i);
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
                linkedHashSet.addAll(F((se0) obj2));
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
                            os4 os4Var8 = (os4) it.next();
                            throw null;
                        }
                    } else {
                        odc.d();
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
                            os4 os4Var9 = (os4) it2.next();
                            throw null;
                        }
                    } else {
                        odc.d();
                        return;
                    }
                }
            }
        }
        for (int i24 = i; i24 < i2; i24++) {
            se0 se0Var3 = (se0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = se0Var3.a.size() - 1; size9 >= 0; size9--) {
                    os4 os4Var10 = ((iu4) se0Var3.a.get(size9)).b;
                    if (os4Var10 != null) {
                        g(os4Var10).j();
                    }
                }
            } else {
                ArrayList arrayList11 = se0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    os4 os4Var11 = ((iu4) obj5).b;
                    if (os4Var11 != null) {
                        g(os4Var11).j();
                    }
                }
            }
        }
        Q(this.v, true);
        int i26 = i;
        Iterator it3 = f(i26, i2, arrayList).iterator();
        while (it3.hasNext()) {
            bf3 bf3Var = (bf3) it3.next();
            bf3Var.e = booleanValue2;
            synchronized (bf3Var.b) {
                bf3Var.e();
                ArrayList arrayList12 = bf3Var.b;
                ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                if (listIterator.hasPrevious()) {
                    twa twaVar = (twa) listIterator.previous();
                    throw null;
                }
            }
            bf3Var.b();
        }
        while (i26 < i2) {
            se0 se0Var4 = (se0) arrayList.get(i26);
            if (((Boolean) arrayList2.get(i26)).booleanValue() && se0Var4.s >= 0) {
                se0Var4.s = -1;
            }
            if (se0Var4.p != null) {
                for (int i27 = 0; i27 < se0Var4.p.size(); i27++) {
                    ((Runnable) se0Var4.p.get(i27)).run();
                }
                se0Var4.p = null;
            }
            i26++;
        }
        if (z9 && arrayList3.size() > 0) {
            arrayList3.get(0).getClass();
            odc.d();
        }
    }

    public final os4 C(int i) {
        mga mgaVar = this.c;
        ArrayList arrayList = (ArrayList) mgaVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            os4 os4Var = (os4) arrayList.get(size);
            if (os4Var != null && os4Var.O == i) {
                return os4Var;
            }
        }
        for (fu4 fu4Var : ((HashMap) mgaVar.c).values()) {
            if (fu4Var != null) {
                os4 os4Var2 = fu4Var.c;
                if (os4Var2.O == i) {
                    return os4Var2;
                }
            }
        }
        return null;
    }

    public final os4 D(String str) {
        mga mgaVar = this.c;
        ArrayList arrayList = (ArrayList) mgaVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            os4 os4Var = (os4) arrayList.get(size);
            if (os4Var != null && str.equals(os4Var.Q)) {
                return os4Var;
            }
        }
        for (fu4 fu4Var : ((HashMap) mgaVar.c).values()) {
            if (fu4Var != null) {
                os4 os4Var2 = fu4Var.c;
                if (str.equals(os4Var2.Q)) {
                    return os4Var2;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((bf3) it.next()).getClass();
        }
    }

    public final ViewGroup G(os4 os4Var) {
        ViewGroup viewGroup = os4Var.W;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (os4Var.P > 0 && this.x.c()) {
            View b = this.x.b(os4Var.P);
            if (b instanceof ViewGroup) {
                return (ViewGroup) b;
            }
            return null;
        }
        return null;
    }

    public final mt4 H() {
        os4 os4Var = this.y;
        if (os4Var != null) {
            return os4Var.K.H();
        }
        return this.A;
    }

    public final hm7 I() {
        os4 os4Var = this.y;
        if (os4Var != null) {
            return os4Var.K.I();
        }
        return this.B;
    }

    public final void J(os4 os4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + os4Var);
        }
        if (!os4Var.R) {
            os4Var.R = true;
            os4Var.a0 = !os4Var.a0;
            d0(os4Var);
        }
    }

    public final boolean M() {
        os4 os4Var = this.y;
        if (os4Var == null) {
            return true;
        }
        if (os4Var.t() && this.y.p().M()) {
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
        qs4 qs4Var;
        if (this.w == null && i != -1) {
            xpb.d("No activity");
        } else if (z || i != this.v) {
            this.v = i;
            mga mgaVar = this.c;
            HashMap hashMap = (HashMap) mgaVar.c;
            ArrayList arrayList = (ArrayList) mgaVar.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                fu4 fu4Var = (fu4) hashMap.get(((os4) obj).e);
                if (fu4Var != null) {
                    fu4Var.j();
                }
            }
            for (fu4 fu4Var2 : hashMap.values()) {
                if (fu4Var2 != null) {
                    fu4Var2.j();
                    os4 os4Var = fu4Var2.c;
                    if (os4Var.x && !os4Var.v()) {
                        mgaVar.P(fu4Var2);
                    }
                }
            }
            f0();
            if (this.G && (qs4Var = this.w) != null && this.v == 7) {
                qs4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (os4 os4Var : this.c.D()) {
                if (os4Var != null) {
                    os4Var.M.R();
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
        os4 os4Var = this.z;
        if (os4Var != null && i < 0 && os4Var.l().S()) {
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
                        se0 se0Var = (se0) this.d.get(size);
                        if (i < 0 || i != se0Var.s) {
                            size--;
                        } else if (z) {
                            i3 = size;
                            while (i3 > 0) {
                                se0 se0Var2 = (se0) this.d.get(i3 - 1);
                                if (i < 0 || i != se0Var2.s) {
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
            arrayList.add((se0) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void V(os4 os4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + os4Var + " nesting=" + os4Var.J);
        }
        boolean v = os4Var.v();
        if (os4Var.S && v) {
            return;
        }
        mga mgaVar = this.c;
        synchronized (((ArrayList) mgaVar.b)) {
            ((ArrayList) mgaVar.b).remove(os4Var);
        }
        os4Var.w = false;
        if (L(os4Var)) {
            this.G = true;
        }
        os4Var.x = true;
        d0(os4Var);
    }

    public final void W(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    if (!((se0) arrayList.get(i)).o) {
                        if (i2 != i) {
                            B(arrayList, arrayList2, i2, i);
                        }
                        i2 = i + 1;
                        if (((Boolean) arrayList2.get(i)).booleanValue()) {
                            while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((se0) arrayList.get(i2)).o) {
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
            xpb.d("Internal error with the back stack records");
        }
    }

    public final void X(Bundle bundle) {
        it4 it4Var;
        int i;
        boolean z;
        int i2;
        Bundle bundle2;
        fu4 fu4Var;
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
        mga mgaVar = this.c;
        HashMap hashMap2 = (HashMap) mgaVar.d;
        HashMap hashMap3 = (HashMap) mgaVar.c;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ut4 ut4Var = (ut4) bundle.getParcelable("state");
        if (ut4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = ut4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            it4Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle b0 = mgaVar.b0((String) obj, null);
            if (b0 != null) {
                os4 os4Var = (os4) this.O.b.get(((eu4) b0.getParcelable("state")).b);
                if (os4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + os4Var);
                    } else {
                        i2 = 2;
                    }
                    fu4Var = new fu4(it4Var, mgaVar, os4Var, b0);
                    bundle2 = b0;
                } else {
                    i2 = 2;
                    bundle2 = b0;
                    fu4Var = new fu4(this.o, this.c, this.w.b.getClassLoader(), H(), b0);
                }
                os4 os4Var2 = fu4Var.c;
                os4Var2.b = bundle2;
                os4Var2.K = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + os4Var2.e + "): " + os4Var2);
                }
                fu4Var.l(this.w.b.getClassLoader());
                mgaVar.O(fu4Var);
                fu4Var.e = this.v;
            }
        }
        vt4 vt4Var = this.O;
        vt4Var.getClass();
        ArrayList arrayList2 = new ArrayList(vt4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            os4 os4Var3 = (os4) obj2;
            if (hashMap3.get(os4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + os4Var3 + " that was not found in the set of active Fragments " + ut4Var.a);
                }
                this.O.f(os4Var3);
                os4Var3.K = this;
                fu4 fu4Var2 = new fu4(it4Var, mgaVar, os4Var3);
                fu4Var2.e = 1;
                fu4Var2.j();
                os4Var3.x = true;
                fu4Var2.j();
            }
        }
        ArrayList arrayList3 = ut4Var.b;
        ((ArrayList) mgaVar.b).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                os4 v = mgaVar.v(str3);
                if (v != null) {
                    if (K(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + v);
                    }
                    mgaVar.b(v);
                } else {
                    xpb.d(ah4.y("No instantiated fragment for (", str3, ")"));
                    return;
                }
            }
        }
        if (ut4Var.c != null) {
            this.d = new ArrayList(ut4Var.c.length);
            int i6 = 0;
            while (true) {
                te0[] te0VarArr = ut4Var.c;
                if (i6 >= te0VarArr.length) {
                    break;
                }
                te0 te0Var = te0VarArr[i6];
                ArrayList arrayList4 = te0Var.b;
                se0 se0Var = new se0(this);
                int[] iArr = te0Var.a;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    ?? obj4 = new Object();
                    int i9 = i7 + 1;
                    obj4.a = iArr[i7];
                    if (K(2)) {
                        Log.v("FragmentManager", "Instantiate " + se0Var + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    obj4.h = q86.values()[te0Var.c[i8]];
                    obj4.i = q86.values()[te0Var.d[i8]];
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
                    se0Var.b = i11;
                    se0Var.c = i12;
                    se0Var.d = i14;
                    se0Var.e = i15;
                    se0Var.b(obj4);
                    i8++;
                    iArr = iArr2;
                }
                se0Var.f = te0Var.e;
                se0Var.h = te0Var.f;
                se0Var.g = true;
                se0Var.i = te0Var.n;
                se0Var.j = te0Var.r;
                se0Var.k = te0Var.s;
                se0Var.l = te0Var.w;
                se0Var.m = te0Var.x;
                se0Var.n = te0Var.y;
                se0Var.o = te0Var.E;
                se0Var.s = te0Var.h;
                for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                    String str4 = (String) arrayList4.get(i16);
                    if (str4 != null) {
                        ((iu4) se0Var.a.get(i16)).b = mgaVar.v(str4);
                    }
                }
                se0Var.c(1);
                if (K(2)) {
                    StringBuilder m = gp9.m(i6, "restoreAllState: back stack #", " (index ");
                    m.append(se0Var.s);
                    m.append("): ");
                    m.append(se0Var);
                    Log.v("FragmentManager", m.toString());
                    PrintWriter printWriter = new PrintWriter(new bk6());
                    se0Var.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(se0Var);
                i6++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = new ArrayList();
        }
        this.k.set(ut4Var.d);
        String str5 = ut4Var.e;
        if (str5 != null) {
            os4 v2 = mgaVar.v(str5);
            this.z = v2;
            r(v2);
        }
        ArrayList arrayList5 = ut4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (ue0) ut4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(ut4Var.n);
    }

    public final Bundle Y() {
        int i;
        ArrayList arrayList;
        te0[] te0VarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        E();
        x();
        A(true);
        this.H = true;
        this.O.g = true;
        mga mgaVar = this.c;
        mgaVar.getClass();
        HashMap hashMap = (HashMap) mgaVar.c;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            fu4 fu4Var = (fu4) it.next();
            if (fu4Var != null) {
                os4 os4Var = fu4Var.c;
                String str = os4Var.e;
                Bundle bundle3 = new Bundle();
                os4 os4Var2 = fu4Var.c;
                if (os4Var2.a == -1 && (bundle = os4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new eu4(os4Var2));
                if (os4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    os4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    fu4Var.a.q(os4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    os4Var2.h0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = os4Var2.M.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = os4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = os4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = os4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                mgaVar.b0(str, bundle3);
                arrayList2.add(os4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + os4Var + ": " + os4Var.b);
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
            mga mgaVar2 = this.c;
            synchronized (((ArrayList) mgaVar2.b)) {
                if (((ArrayList) mgaVar2.b).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) mgaVar2.b).size());
                    ArrayList arrayList3 = (ArrayList) mgaVar2.b;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        os4 os4Var3 = (os4) obj;
                        arrayList.add(os4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + os4Var3.e + "): " + os4Var3);
                        }
                    }
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                te0VarArr = new te0[size2];
                for (i = 0; i < size2; i++) {
                    te0VarArr[i] = new te0((se0) this.d.get(i));
                    if (K(2)) {
                        StringBuilder m = gp9.m(i, "saveAllState: adding back stack #", ": ");
                        m.append(this.d.get(i));
                        Log.v("FragmentManager", m.toString());
                    }
                }
            } else {
                te0VarArr = null;
            }
            ?? obj2 = new Object();
            obj2.e = null;
            ArrayList arrayList4 = new ArrayList();
            obj2.f = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            obj2.h = arrayList5;
            obj2.a = arrayList2;
            obj2.b = arrayList;
            obj2.c = te0VarArr;
            obj2.d = this.k.get();
            os4 os4Var4 = this.z;
            if (os4Var4 != null) {
                obj2.e = os4Var4.e;
            }
            arrayList4.addAll(this.l.keySet());
            arrayList5.addAll(this.l.values());
            obj2.n = new ArrayList(this.F);
            bundle2.putParcelable("state", obj2);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(j10.i("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(j10.i("fragment_", str3), (Bundle) hashMap2.get(str3));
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

    public final fu4 a(os4 os4Var) {
        String str = os4Var.c0;
        if (str != null) {
            hu4.c(os4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + os4Var);
        }
        fu4 g = g(os4Var);
        os4Var.K = this;
        mga mgaVar = this.c;
        mgaVar.O(g);
        if (!os4Var.S) {
            mgaVar.b(os4Var);
            os4Var.x = false;
            os4Var.a0 = false;
            if (L(os4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(os4 os4Var, boolean z) {
        ViewGroup G = G(os4Var);
        if (G != null && (G instanceof ss4)) {
            ((ss4) G).setDrawDisappearingViewsLast(!z);
        }
    }

    public final void b(qs4 qs4Var, gwe gweVar, os4 os4Var) {
        vt4 vt4Var;
        String str;
        qs4 qs4Var2;
        if (this.w == null) {
            this.w = qs4Var;
            this.x = gweVar;
            this.y = os4Var;
            CopyOnWriteArrayList copyOnWriteArrayList = this.p;
            if (os4Var != 0) {
                copyOnWriteArrayList.add(new nt4(os4Var));
            } else if (qs4Var != null) {
                copyOnWriteArrayList.add(qs4Var);
            }
            if (this.y != null) {
                h0();
            }
            if (qs4Var != null) {
                bz7 p = qs4Var.e.p();
                this.g = p;
                if (os4Var != 0) {
                    qs4Var2 = os4Var;
                } else {
                    qs4Var2 = qs4Var;
                }
                p.getClass();
                kt4 kt4Var = this.j;
                kt4Var.getClass();
                b96 m = qs4Var2.m();
                if (m.b != q86.a) {
                    kt4Var.b.add(new zy7(p, m, kt4Var));
                    p.c();
                    kt4Var.c = new n23(0, p, bz7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
                }
            }
            if (os4Var != 0) {
                vt4 vt4Var2 = os4Var.K.O;
                HashMap hashMap = vt4Var2.c;
                vt4Var = (vt4) hashMap.get(os4Var.e);
                if (vt4Var == null) {
                    vt4Var = new vt4(vt4Var2.e);
                    hashMap.put(os4Var.e, vt4Var);
                }
                this.O = vt4Var;
            } else if (qs4Var != null) {
                vt4Var = (vt4) new uj9(qs4Var.e.f(), vt4.h).k(vt4.class);
                this.O = vt4Var;
            } else {
                vt4Var = new vt4(false);
                this.O = vt4Var;
            }
            vt4Var.g = P();
            this.c.e = this.O;
            qs4 qs4Var3 = this.w;
            if (qs4Var3 != null && os4Var == 0) {
                np g = qs4Var3.g();
                g.f("android:support:fragments", new gs2(this, (byte) 2));
                Bundle c = g.c("android:support:fragments");
                if (c != null) {
                    X(c);
                }
            }
            qs4 qs4Var4 = this.w;
            if (qs4Var4 != null) {
                is2 is2Var = qs4Var4.e.x;
                if (os4Var != 0) {
                    str = j10.k(new StringBuilder(), os4Var.e, ":");
                } else {
                    str = "";
                }
                String concat = "FragmentManager:".concat(str);
                this.C = is2Var.c(concat.concat("StartActivityForResult"), new v9((byte) 1), new dd3(this, (byte) 8));
                this.D = is2Var.c(concat.concat("StartIntentSenderForResult"), new v9((byte) 3), new fj4(this, (byte) 4));
                this.E = is2Var.c(concat.concat("RequestPermissions"), new v9((byte) 0), new w64(this, (byte) 5));
            }
            qs4 qs4Var5 = this.w;
            if (qs4Var5 != null) {
                qs4Var5.e.o(this.q);
            }
            qs4 qs4Var6 = this.w;
            if (qs4Var6 != null) {
                qs4Var6.e.E.add(this.r);
            }
            qs4 qs4Var7 = this.w;
            if (qs4Var7 != null) {
                qs4Var7.e.G.add(this.s);
            }
            qs4 qs4Var8 = this.w;
            if (qs4Var8 != null) {
                qs4Var8.e.H.add(this.t);
            }
            qs4 qs4Var9 = this.w;
            if (qs4Var9 != null && os4Var == 0) {
                wo3 wo3Var = qs4Var9.e.c;
                ((CopyOnWriteArrayList) wo3Var.c).add(this.u);
                ((Runnable) wo3Var.b).run();
                return;
            }
            return;
        }
        xpb.d("Already attached");
    }

    public final void b0(os4 os4Var, q86 q86Var) {
        if (os4Var == this.c.v(os4Var.e) && (os4Var.L == null || os4Var.K == this)) {
            os4Var.d0 = q86Var;
        } else {
            p32.f("Fragment ", os4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(os4 os4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + os4Var);
        }
        if (os4Var.S) {
            os4Var.S = false;
            if (!os4Var.w) {
                this.c.b(os4Var);
                if (K(2)) {
                    Log.v("FragmentManager", "add from attach: " + os4Var);
                }
                if (L(os4Var)) {
                    this.G = true;
                }
            }
        }
    }

    public final void c0(os4 os4Var) {
        if (os4Var != null) {
            if (os4Var != this.c.v(os4Var.e) || (os4Var.L != null && os4Var.K != this)) {
                p32.f("Fragment ", os4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        os4 os4Var2 = this.z;
        this.z = os4Var;
        r(os4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(os4 os4Var) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup G = G(os4Var);
        if (G != null) {
            ns4 ns4Var = os4Var.Z;
            boolean z = false;
            if (ns4Var == null) {
                i = 0;
            } else {
                i = ns4Var.b;
            }
            if (ns4Var == null) {
                i2 = 0;
            } else {
                i2 = ns4Var.c;
            }
            int i5 = i2 + i;
            if (ns4Var == null) {
                i3 = 0;
            } else {
                i3 = ns4Var.d;
            }
            int i6 = i3 + i5;
            if (ns4Var == null) {
                i4 = 0;
            } else {
                i4 = ns4Var.e;
            }
            if (i4 + i6 > 0) {
                if (G.getTag(2131296735) == null) {
                    G.setTag(2131296735, os4Var);
                }
                os4 os4Var2 = (os4) G.getTag(2131296735);
                ns4 ns4Var2 = os4Var.Z;
                if (ns4Var2 != null) {
                    z = ns4Var2.a;
                }
                if (os4Var2.Z != null) {
                    os4Var2.j().a = z;
                }
            }
        }
    }

    public final HashSet e() {
        bf3 bf3Var;
        HashSet hashSet = new HashSet();
        ArrayList x = this.c.x();
        int size = x.size();
        int i = 0;
        while (i < size) {
            Object obj = x.get(i);
            i++;
            ViewGroup viewGroup = ((fu4) obj).c.W;
            if (viewGroup != null) {
                I().getClass();
                Object tag = viewGroup.getTag(2131296663);
                if (tag instanceof bf3) {
                    bf3Var = (bf3) tag;
                } else {
                    bf3Var = new bf3(viewGroup);
                    viewGroup.setTag(2131296663, bf3Var);
                }
                hashSet.add(bf3Var);
            }
        }
        return hashSet;
    }

    public final HashSet f(int i, int i2, ArrayList arrayList) {
        ViewGroup viewGroup;
        bf3 bf3Var;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((se0) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                os4 os4Var = ((iu4) obj).b;
                if (os4Var != null && (viewGroup = os4Var.W) != null) {
                    I().getClass();
                    Object tag = viewGroup.getTag(2131296663);
                    if (tag instanceof bf3) {
                        bf3Var = (bf3) tag;
                    } else {
                        bf3Var = new bf3(viewGroup);
                        viewGroup.setTag(2131296663, bf3Var);
                    }
                    hashSet.add(bf3Var);
                }
            }
            i++;
        }
        return hashSet;
    }

    public final void f0() {
        ArrayList x = this.c.x();
        int size = x.size();
        int i = 0;
        while (i < size) {
            Object obj = x.get(i);
            i++;
            fu4 fu4Var = (fu4) obj;
            os4 os4Var = fu4Var.c;
            if (os4Var.X) {
                if (this.b) {
                    this.K = true;
                } else {
                    os4Var.X = false;
                    fu4Var.j();
                }
            }
        }
    }

    public final fu4 g(os4 os4Var) {
        String str = os4Var.e;
        mga mgaVar = this.c;
        fu4 fu4Var = (fu4) ((HashMap) mgaVar.c).get(str);
        if (fu4Var != null) {
            return fu4Var;
        }
        fu4 fu4Var2 = new fu4(this.o, mgaVar, os4Var);
        fu4Var2.l(this.w.b.getClassLoader());
        fu4Var2.e = this.v;
        return fu4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new bk6());
        qs4 qs4Var = this.w;
        if (qs4Var != null) {
            try {
                qs4Var.e.dump("  ", null, printWriter, new String[0]);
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

    public final void h(os4 os4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + os4Var);
        }
        if (!os4Var.S) {
            os4Var.S = true;
            if (os4Var.w) {
                if (K(2)) {
                    Log.v("FragmentManager", "remove from detach: " + os4Var);
                }
                mga mgaVar = this.c;
                synchronized (((ArrayList) mgaVar.b)) {
                    ((ArrayList) mgaVar.b).remove(os4Var);
                }
                os4Var.w = false;
                if (L(os4Var)) {
                    this.G = true;
                }
                d0(os4Var);
            }
        }
    }

    public final void h0() {
        int i;
        synchronized (this.a) {
            boolean z = true;
            if (!this.a.isEmpty()) {
                kt4 kt4Var = this.j;
                kt4Var.a = true;
                bv4 bv4Var = kt4Var.c;
                if (bv4Var != null) {
                    bv4Var.invoke();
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
            kt4 kt4Var2 = this.j;
            kt4Var2.a = z;
            bv4 bv4Var2 = kt4Var2.c;
            if (bv4Var2 != null) {
                bv4Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (os4 os4Var : this.c.D()) {
            if (os4Var != null) {
                os4Var.onConfigurationChanged(configuration);
                if (z) {
                    os4Var.M.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        boolean z;
        if (this.v >= 1) {
            for (os4 os4Var : this.c.D()) {
                if (os4Var != null) {
                    if (!os4Var.R) {
                        z = os4Var.M.j();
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
        for (os4 os4Var : this.c.D()) {
            if (os4Var != null && N(os4Var)) {
                if (!os4Var.R) {
                    z = os4Var.M.k();
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(os4Var);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                os4 os4Var2 = (os4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(os4Var2)) {
                    os4Var2.getClass();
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
        qs4 qs4Var = this.w;
        mga mgaVar = this.c;
        if (qs4Var != null) {
            z = ((vt4) mgaVar.e).f;
        } else {
            Context context = qs4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z) {
            for (ue0 ue0Var : this.l.values()) {
                ArrayList arrayList = ue0Var.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((vt4) mgaVar.e).d((String) obj, false);
                }
            }
        }
        u(-1);
        qs4 qs4Var2 = this.w;
        if (qs4Var2 != null) {
            qs4Var2.e.E.remove(this.r);
        }
        qs4 qs4Var3 = this.w;
        if (qs4Var3 != null) {
            qs4Var3.e.y.remove(this.q);
        }
        qs4 qs4Var4 = this.w;
        if (qs4Var4 != null) {
            qs4Var4.e.G.remove(this.s);
        }
        qs4 qs4Var5 = this.w;
        if (qs4Var5 != null) {
            qs4Var5.e.H.remove(this.t);
        }
        qs4 qs4Var6 = this.w;
        if (qs4Var6 != null && this.y == null) {
            wo3 wo3Var = qs4Var6.e.c;
            lt4 lt4Var = this.u;
            ((CopyOnWriteArrayList) wo3Var.c).remove(lt4Var);
            if (((HashMap) wo3Var.d).remove(lt4Var) == null) {
                ((Runnable) wo3Var.b).run();
            } else {
                odc.d();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it = this.j.b.iterator();
            while (it.hasNext()) {
                ((dc1) it.next()).cancel();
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
        for (os4 os4Var : this.c.D()) {
            if (os4Var != null) {
                os4Var.V = true;
                if (z) {
                    os4Var.M.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (os4 os4Var : this.c.D()) {
            if (os4Var != null && z) {
                os4Var.M.n(true);
            }
        }
    }

    public final void o() {
        ArrayList z = this.c.z();
        int size = z.size();
        int i = 0;
        while (i < size) {
            Object obj = z.get(i);
            i++;
            os4 os4Var = (os4) obj;
            if (os4Var != null) {
                os4Var.u();
                os4Var.M.o();
            }
        }
    }

    public final boolean p() {
        boolean z;
        if (this.v >= 1) {
            for (os4 os4Var : this.c.D()) {
                if (os4Var != null) {
                    if (!os4Var.R) {
                        z = os4Var.M.p();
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
            for (os4 os4Var : this.c.D()) {
                if (os4Var != null && !os4Var.R) {
                    os4Var.M.q();
                }
            }
        }
    }

    public final void r(os4 os4Var) {
        if (os4Var != null) {
            if (os4Var == this.c.v(os4Var.e)) {
                os4Var.K.getClass();
                boolean O = O(os4Var);
                Boolean bool = os4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    os4Var.s = Boolean.valueOf(O);
                    tt4 tt4Var = os4Var.M;
                    tt4Var.h0();
                    tt4Var.r(tt4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (os4 os4Var : this.c.D()) {
            if (os4Var != null && z) {
                os4Var.M.s(true);
            }
        }
    }

    public final boolean t() {
        boolean z;
        if (this.v < 1) {
            return false;
        }
        boolean z2 = false;
        for (os4 os4Var : this.c.D()) {
            if (os4Var != null && N(os4Var)) {
                if (!os4Var.R) {
                    z = os4Var.M.t();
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
        os4 os4Var = this.y;
        if (os4Var != null) {
            sb.append(os4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            qs4 qs4Var = this.w;
            if (qs4Var != null) {
                sb.append(qs4Var.getClass().getSimpleName());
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
            for (fu4 fu4Var : ((HashMap) this.c.c).values()) {
                if (fu4Var != null) {
                    fu4Var.e = i;
                }
            }
            Q(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((bf3) it.next()).c();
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
        String o = ah4.o(str, "    ");
        mga mgaVar = this.c;
        ArrayList arrayList = (ArrayList) mgaVar.b;
        String o2 = ah4.o(str, "    ");
        HashMap hashMap = (HashMap) mgaVar.c;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (fu4 fu4Var : hashMap.values()) {
                printWriter.print(str);
                if (fu4Var != null) {
                    os4 os4Var = fu4Var.c;
                    printWriter.println(os4Var);
                    os4Var.i(o2, fileDescriptor, printWriter, strArr);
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
                printWriter.println(((os4) arrayList.get(i)).toString());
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
                printWriter.println(((os4) this.e.get(i2)).toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                se0 se0Var = (se0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(se0Var.toString());
                se0Var.g(o, printWriter, true);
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
                    printWriter.println((pt4) this.a.get(i4));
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
            ((bf3) it.next()).c();
        }
    }

    public final void y(pt4 pt4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    xpb.d("FragmentManager has been destroyed");
                    return;
                } else {
                    xpb.d("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (P()) {
                xpb.d("Can not perform this action after onSaveInstanceState");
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
            this.a.add(pt4Var);
            Z();
        }
    }

    public final void z(boolean z) {
        if (!this.b) {
            if (this.w == null) {
                if (this.J) {
                    xpb.d("FragmentManager has been destroyed");
                    return;
                } else {
                    xpb.d("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (Looper.myLooper() == this.w.c.getLooper()) {
                if (!z && P()) {
                    xpb.d("Can not perform this action after onSaveInstanceState");
                    return;
                } else if (this.L == null) {
                    this.L = new ArrayList();
                    this.M = new ArrayList();
                    return;
                } else {
                    return;
                }
            } else {
                xpb.d("Must be called from main thread of fragment host");
                return;
            }
        }
        xpb.d("FragmentManager is already executing transactions");
    }
}
