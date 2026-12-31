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
public abstract class os4 {
    public final is4 A;
    public final qci B;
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
    public rs4 O;
    public final bt3 P;
    public boolean b;
    public ArrayList e;
    public tx7 g;
    public final ArrayList n;
    public final nw3 o;
    public final CopyOnWriteArrayList p;
    public final fs4 q;
    public final fs4 r;
    public final fs4 s;
    public final fs4 t;
    public final hs4 u;
    public int v;
    public or4 w;
    public cyh x;
    public mr4 y;
    public mr4 z;
    public final ArrayList a = new ArrayList();
    public final r7g c = new r7g((byte) 6);
    public ArrayList d = new ArrayList();
    public final es4 f = new es4(this);
    public df0 h = null;
    public boolean i = false;
    public final gs4 j = new gs4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    public os4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new nw3(this);
        this.p = new CopyOnWriteArrayList();
        this.q = new au2(this) {
            public final os4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                os4 os4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (os4Var.M()) {
                            os4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (os4Var.M() && num.intValue() == 80) {
                            os4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        nm7 nm7Var = (nm7) obj;
                        if (os4Var.M()) {
                            boolean z = nm7Var.a;
                            os4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        aj8 aj8Var = (aj8) obj;
                        if (os4Var.M()) {
                            boolean z2 = aj8Var.a;
                            os4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.r = new au2(this) {
            public final os4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                os4 os4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (os4Var.M()) {
                            os4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (os4Var.M() && num.intValue() == 80) {
                            os4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        nm7 nm7Var = (nm7) obj;
                        if (os4Var.M()) {
                            boolean z = nm7Var.a;
                            os4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        aj8 aj8Var = (aj8) obj;
                        if (os4Var.M()) {
                            boolean z2 = aj8Var.a;
                            os4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.s = new au2(this) {
            public final os4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                os4 os4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (os4Var.M()) {
                            os4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (os4Var.M() && num.intValue() == 80) {
                            os4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        nm7 nm7Var = (nm7) obj;
                        if (os4Var.M()) {
                            boolean z = nm7Var.a;
                            os4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        aj8 aj8Var = (aj8) obj;
                        if (os4Var.M()) {
                            boolean z2 = aj8Var.a;
                            os4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.t = new au2(this) {
            public final os4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                os4 os4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (os4Var.M()) {
                            os4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (os4Var.M() && num.intValue() == 80) {
                            os4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        nm7 nm7Var = (nm7) obj;
                        if (os4Var.M()) {
                            boolean z = nm7Var.a;
                            os4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        aj8 aj8Var = (aj8) obj;
                        if (os4Var.M()) {
                            boolean z2 = aj8Var.a;
                            os4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.u = new hs4(this);
        this.v = -1;
        this.A = new is4(this);
        this.B = new qci((byte) 21);
        this.F = new ArrayDeque();
        this.P = new bt3(this, (byte) 11);
    }

    public static HashSet F(df0 df0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < df0Var.a.size(); i++) {
            mr4 mr4Var = ((et4) df0Var.a.get(i)).b;
            if (mr4Var != null && df0Var.g) {
                hashSet.add(mr4Var);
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

    public static boolean L(mr4 mr4Var) {
        ArrayList v = mr4Var.P.c.v();
        int size = v.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = v.get(i);
            i++;
            mr4 mr4Var2 = (mr4) obj;
            if (mr4Var2 != null) {
                z = L(mr4Var2);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(mr4 mr4Var) {
        if (mr4Var != null) {
            if (mr4Var.X) {
                if (mr4Var.N == null || N(mr4Var.Q)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean O(mr4 mr4Var) {
        if (mr4Var != null) {
            os4 os4Var = mr4Var.N;
            if (mr4Var == os4Var.z && O(os4Var.y)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void e0(mr4 mr4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + mr4Var);
        }
        if (mr4Var.U) {
            mr4Var.U = false;
            mr4Var.d0 = !mr4Var.d0;
        }
    }

    public final boolean A(boolean z) {
        boolean z2;
        df0 df0Var;
        z(z);
        if (!this.i && (df0Var = this.h) != null) {
            df0Var.r = false;
            df0Var.d();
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
                mr4 mr4Var = ((et4) obj).b;
                if (mr4Var != null) {
                    mr4Var.y = false;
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
                        z2 |= ((ls4) this.a.get(i2)).a(arrayList2, arrayList3);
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
        r7g r7gVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((df0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(r7gVar.y());
        mr4 mr4Var = this.z;
        int i6 = i;
        boolean z5 = false;
        while (i6 < i2) {
            df0 df0Var = (df0) arrayList.get(i6);
            boolean booleanValue = ((Boolean) arrayList2.get(i6)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (!booleanValue) {
                ArrayList arrayList6 = df0Var.a;
                int i7 = 0;
                while (i7 < arrayList6.size()) {
                    et4 et4Var = (et4) arrayList6.get(i7);
                    boolean z6 = z4;
                    int i8 = et4Var.a;
                    int i9 = i6;
                    int i10 = 1;
                    if (i8 != 1) {
                        z3 = z5;
                        if (i8 != 2) {
                            if (i8 != 3 && i8 != 6) {
                                if (i8 != 7) {
                                    if (i8 == 8) {
                                        arrayList6.add(i7, new et4(9, mr4Var, 0));
                                        et4Var.c = true;
                                        i7++;
                                        mr4Var = et4Var.b;
                                    }
                                } else {
                                    i10 = 1;
                                }
                            } else {
                                arrayList5.remove(et4Var.b);
                                mr4 mr4Var2 = et4Var.b;
                                if (mr4Var2 == mr4Var) {
                                    arrayList6.add(i7, new et4(9, mr4Var2));
                                    i7++;
                                    mr4Var = null;
                                }
                            }
                            i10 = 1;
                        } else {
                            mr4 mr4Var3 = et4Var.b;
                            int i11 = mr4Var3.S;
                            int size = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size >= 0) {
                                int i12 = size;
                                mr4 mr4Var4 = (mr4) arrayList5.get(size);
                                if (mr4Var4.S == i11) {
                                    if (mr4Var4 == mr4Var3) {
                                        i4 = i11;
                                        z7 = true;
                                    } else {
                                        if (mr4Var4 == mr4Var) {
                                            i4 = i11;
                                            arrayList6.add(i7, new et4(9, mr4Var4, 0));
                                            i7++;
                                            i5 = 0;
                                            mr4Var = null;
                                        } else {
                                            i4 = i11;
                                            i5 = 0;
                                        }
                                        et4 et4Var2 = new et4(3, mr4Var4, i5);
                                        et4Var2.d = et4Var.d;
                                        et4Var2.f = et4Var.f;
                                        et4Var2.e = et4Var.e;
                                        et4Var2.g = et4Var.g;
                                        arrayList6.add(i7, et4Var2);
                                        arrayList5.remove(mr4Var4);
                                        i7++;
                                        mr4Var = mr4Var;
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
                                et4Var.a = 1;
                                et4Var.c = true;
                                arrayList5.add(mr4Var3);
                            }
                        }
                        i7 += i10;
                        z4 = z6;
                        i6 = i9;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(et4Var.b);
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
                ArrayList arrayList7 = df0Var.a;
                int size2 = arrayList7.size() - 1;
                while (size2 >= 0) {
                    et4 et4Var3 = (et4) arrayList7.get(size2);
                    int i14 = et4Var3.a;
                    if (i14 != i13) {
                        if (i14 != 3) {
                            switch (i14) {
                                case 8:
                                    mr4Var = null;
                                    break;
                                case 9:
                                    mr4Var = et4Var3.b;
                                    break;
                                case 10:
                                    et4Var3.i = et4Var3.h;
                                    break;
                            }
                            size2--;
                            i13 = 1;
                        }
                        arrayList5.add(et4Var3.b);
                        size2--;
                        i13 = 1;
                    }
                    arrayList5.remove(et4Var3.b);
                    size2--;
                    i13 = 1;
                }
            }
            if (!z2 && !df0Var.g) {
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
                ArrayList arrayList8 = ((df0) arrayList.get(i15)).a;
                int size3 = arrayList8.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj = arrayList8.get(i16);
                    i16++;
                    mr4 mr4Var5 = ((et4) obj).b;
                    if (mr4Var5 != null && mr4Var5.N != null) {
                        r7gVar.H(g(mr4Var5));
                    }
                }
            }
        }
        String str2 = "Unknown cmd: ";
        int i17 = i;
        while (i17 < i2) {
            df0 df0Var2 = (df0) arrayList.get(i17);
            if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                df0Var2.c(-1);
                os4 os4Var = df0Var2.q;
                ArrayList arrayList9 = df0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    et4 et4Var4 = (et4) arrayList9.get(size4);
                    mr4 mr4Var6 = et4Var4.b;
                    if (mr4Var6 != null) {
                        if (mr4Var6.c0 != null) {
                            mr4Var6.j().a = z10;
                        }
                        int i18 = df0Var2.f;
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
                        if (mr4Var6.c0 != null || c != 0) {
                            mr4Var6.j();
                            mr4Var6.c0.getClass();
                        }
                        mr4Var6.j();
                        mr4Var6.c0.getClass();
                    }
                    switch (et4Var4.a) {
                        case 1:
                            mr4Var6.M(et4Var4.d, et4Var4.e, et4Var4.f, et4Var4.g);
                            z10 = true;
                            os4Var.a0(mr4Var6, true);
                            os4Var.V(mr4Var6);
                            break;
                        case 2:
                        default:
                            xi7.i(et4Var4.a, str2);
                            return;
                        case 3:
                            mr4Var6.M(et4Var4.d, et4Var4.e, et4Var4.f, et4Var4.g);
                            os4Var.a(mr4Var6);
                            z10 = true;
                            break;
                        case 4:
                            mr4Var6.M(et4Var4.d, et4Var4.e, et4Var4.f, et4Var4.g);
                            os4Var.getClass();
                            e0(mr4Var6);
                            z10 = true;
                            break;
                        case 5:
                            mr4Var6.M(et4Var4.d, et4Var4.e, et4Var4.f, et4Var4.g);
                            os4Var.a0(mr4Var6, true);
                            os4Var.J(mr4Var6);
                            z10 = true;
                            break;
                        case 6:
                            mr4Var6.M(et4Var4.d, et4Var4.e, et4Var4.f, et4Var4.g);
                            os4Var.c(mr4Var6);
                            z10 = true;
                            break;
                        case 7:
                            mr4Var6.M(et4Var4.d, et4Var4.e, et4Var4.f, et4Var4.g);
                            os4Var.a0(mr4Var6, true);
                            os4Var.h(mr4Var6);
                            z10 = true;
                            break;
                        case 8:
                            os4Var.c0(null);
                            z10 = true;
                            break;
                        case 9:
                            os4Var.c0(mr4Var6);
                            z10 = true;
                            break;
                        case 10:
                            et4Var4.i = mr4Var6.g0;
                            os4Var.b0(mr4Var6, et4Var4.h);
                            z10 = true;
                            break;
                    }
                }
                continue;
            } else {
                df0Var2.c(1);
                os4 os4Var2 = df0Var2.q;
                ArrayList arrayList10 = df0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    et4 et4Var5 = (et4) arrayList10.get(i19);
                    mr4 mr4Var7 = et4Var5.b;
                    if (mr4Var7 != null) {
                        if (mr4Var7.c0 != null) {
                            mr4Var7.j().a = false;
                        }
                        int i20 = df0Var2.f;
                        if (mr4Var7.c0 != null || i20 != 0) {
                            mr4Var7.j();
                            mr4Var7.c0.getClass();
                        }
                        mr4Var7.j();
                        mr4Var7.c0.getClass();
                    }
                    switch (et4Var5.a) {
                        case 1:
                            str = str2;
                            mr4Var7.M(et4Var5.d, et4Var5.e, et4Var5.f, et4Var5.g);
                            os4Var2.a0(mr4Var7, false);
                            os4Var2.a(mr4Var7);
                            break;
                        case 2:
                        default:
                            xi7.i(et4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            mr4Var7.M(et4Var5.d, et4Var5.e, et4Var5.f, et4Var5.g);
                            os4Var2.V(mr4Var7);
                            break;
                        case 4:
                            str = str2;
                            mr4Var7.M(et4Var5.d, et4Var5.e, et4Var5.f, et4Var5.g);
                            os4Var2.J(mr4Var7);
                            break;
                        case 5:
                            str = str2;
                            mr4Var7.M(et4Var5.d, et4Var5.e, et4Var5.f, et4Var5.g);
                            os4Var2.a0(mr4Var7, false);
                            e0(mr4Var7);
                            break;
                        case 6:
                            str = str2;
                            mr4Var7.M(et4Var5.d, et4Var5.e, et4Var5.f, et4Var5.g);
                            os4Var2.h(mr4Var7);
                            break;
                        case 7:
                            str = str2;
                            mr4Var7.M(et4Var5.d, et4Var5.e, et4Var5.f, et4Var5.g);
                            os4Var2.a0(mr4Var7, false);
                            os4Var2.c(mr4Var7);
                            break;
                        case 8:
                            os4Var2.c0(mr4Var7);
                            str = str2;
                            break;
                        case 9:
                            os4Var2.c0(null);
                            str = str2;
                            break;
                        case 10:
                            et4Var5.h = mr4Var7.g0;
                            os4Var2.b0(mr4Var7, et4Var5.i);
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
                linkedHashSet.addAll(F((df0) obj2));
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
                            mr4 mr4Var8 = (mr4) it.next();
                            throw null;
                        }
                    } else {
                        v8f.e();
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
                            mr4 mr4Var9 = (mr4) it2.next();
                            throw null;
                        }
                    } else {
                        v8f.e();
                        return;
                    }
                }
            }
        }
        for (int i24 = i; i24 < i2; i24++) {
            df0 df0Var3 = (df0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = df0Var3.a.size() - 1; size9 >= 0; size9--) {
                    mr4 mr4Var10 = ((et4) df0Var3.a.get(size9)).b;
                    if (mr4Var10 != null) {
                        g(mr4Var10).j();
                    }
                }
            } else {
                ArrayList arrayList11 = df0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    mr4 mr4Var11 = ((et4) obj5).b;
                    if (mr4Var11 != null) {
                        g(mr4Var11).j();
                    }
                }
            }
        }
        Q(this.v, true);
        int i26 = i;
        Iterator it3 = f(i26, i2, arrayList).iterator();
        while (it3.hasNext()) {
            xd3 xd3Var = (xd3) it3.next();
            xd3Var.e = booleanValue2;
            synchronized (xd3Var.b) {
                xd3Var.e();
                ArrayList arrayList12 = xd3Var.b;
                ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                if (listIterator.hasPrevious()) {
                    ura uraVar = (ura) listIterator.previous();
                    throw null;
                }
            }
            xd3Var.b();
        }
        while (i26 < i2) {
            df0 df0Var4 = (df0) arrayList.get(i26);
            if (((Boolean) arrayList2.get(i26)).booleanValue() && df0Var4.s >= 0) {
                df0Var4.s = -1;
            }
            if (df0Var4.p != null) {
                for (int i27 = 0; i27 < df0Var4.p.size(); i27++) {
                    ((Runnable) df0Var4.p.get(i27)).run();
                }
                df0Var4.p = null;
            }
            i26++;
        }
        if (z9 && arrayList3.size() > 0) {
            arrayList3.get(0).getClass();
            v8f.e();
        }
    }

    public final mr4 C(int i) {
        r7g r7gVar = this.c;
        ArrayList arrayList = (ArrayList) r7gVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            mr4 mr4Var = (mr4) arrayList.get(size);
            if (mr4Var != null && mr4Var.R == i) {
                return mr4Var;
            }
        }
        for (bt4 bt4Var : ((HashMap) r7gVar.b).values()) {
            if (bt4Var != null) {
                mr4 mr4Var2 = bt4Var.c;
                if (mr4Var2.R == i) {
                    return mr4Var2;
                }
            }
        }
        return null;
    }

    public final mr4 D(String str) {
        r7g r7gVar = this.c;
        ArrayList arrayList = (ArrayList) r7gVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            mr4 mr4Var = (mr4) arrayList.get(size);
            if (mr4Var != null && str.equals(mr4Var.T)) {
                return mr4Var;
            }
        }
        for (bt4 bt4Var : ((HashMap) r7gVar.b).values()) {
            if (bt4Var != null) {
                mr4 mr4Var2 = bt4Var.c;
                if (str.equals(mr4Var2.T)) {
                    return mr4Var2;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((xd3) it.next()).getClass();
        }
    }

    public final ViewGroup G(mr4 mr4Var) {
        ViewGroup viewGroup = mr4Var.Z;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (mr4Var.S > 0 && this.x.c()) {
            View b = this.x.b(mr4Var.S);
            if (b instanceof ViewGroup) {
                return (ViewGroup) b;
            }
            return null;
        }
        return null;
    }

    public final is4 H() {
        mr4 mr4Var = this.y;
        if (mr4Var != null) {
            return mr4Var.N.H();
        }
        return this.A;
    }

    public final qci I() {
        mr4 mr4Var = this.y;
        if (mr4Var != null) {
            return mr4Var.N.I();
        }
        return this.B;
    }

    public final void J(mr4 mr4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + mr4Var);
        }
        if (!mr4Var.U) {
            mr4Var.U = true;
            mr4Var.d0 = !mr4Var.d0;
            d0(mr4Var);
        }
    }

    public final boolean M() {
        mr4 mr4Var = this.y;
        if (mr4Var == null) {
            return true;
        }
        if (mr4Var.t() && this.y.p().M()) {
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
        or4 or4Var;
        if (this.w == null && i != -1) {
            une.b("No activity");
        } else if (z || i != this.v) {
            this.v = i;
            r7g r7gVar = this.c;
            HashMap hashMap = (HashMap) r7gVar.b;
            ArrayList arrayList = (ArrayList) r7gVar.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                bt4 bt4Var = (bt4) hashMap.get(((mr4) obj).e);
                if (bt4Var != null) {
                    bt4Var.j();
                }
            }
            for (bt4 bt4Var2 : hashMap.values()) {
                if (bt4Var2 != null) {
                    bt4Var2.j();
                    mr4 mr4Var = bt4Var2.c;
                    if (mr4Var.x && !mr4Var.v()) {
                        r7gVar.I(bt4Var2);
                    }
                }
            }
            f0();
            if (this.G && (or4Var = this.w) != null && this.v == 7) {
                or4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (mr4 mr4Var : this.c.y()) {
                if (mr4Var != null) {
                    mr4Var.P.R();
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
        mr4 mr4Var = this.z;
        if (mr4Var != null && i < 0 && mr4Var.l().S()) {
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
                        df0 df0Var = (df0) this.d.get(size);
                        if (i < 0 || i != df0Var.s) {
                            size--;
                        } else if (z) {
                            i3 = size;
                            while (i3 > 0) {
                                df0 df0Var2 = (df0) this.d.get(i3 - 1);
                                if (i < 0 || i != df0Var2.s) {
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
            arrayList.add((df0) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void V(mr4 mr4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + mr4Var + " nesting=" + mr4Var.M);
        }
        boolean v = mr4Var.v();
        if (mr4Var.V && v) {
            return;
        }
        r7g r7gVar = this.c;
        synchronized (((ArrayList) r7gVar.a)) {
            ((ArrayList) r7gVar.a).remove(mr4Var);
        }
        mr4Var.w = false;
        if (L(mr4Var)) {
            this.G = true;
        }
        mr4Var.x = true;
        d0(mr4Var);
    }

    public final void W(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    if (!((df0) arrayList.get(i)).o) {
                        if (i2 != i) {
                            B(arrayList, arrayList2, i2, i);
                        }
                        i2 = i + 1;
                        if (((Boolean) arrayList2.get(i)).booleanValue()) {
                            while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((df0) arrayList.get(i2)).o) {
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
            une.b("Internal error with the back stack records");
        }
    }

    public final void X(Bundle bundle) {
        nw3 nw3Var;
        int i;
        boolean z;
        int i2;
        Bundle bundle2;
        bt4 bt4Var;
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
        r7g r7gVar = this.c;
        HashMap hashMap2 = (HashMap) r7gVar.c;
        HashMap hashMap3 = (HashMap) r7gVar.b;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        qs4 qs4Var = (qs4) bundle.getParcelable("state");
        if (qs4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = qs4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            nw3Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle R = r7gVar.R((String) obj, null);
            if (R != null) {
                mr4 mr4Var = (mr4) this.O.b.get(((at4) R.getParcelable("state")).b);
                if (mr4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + mr4Var);
                    } else {
                        i2 = 2;
                    }
                    bt4Var = new bt4(nw3Var, r7gVar, mr4Var, R);
                    bundle2 = R;
                } else {
                    i2 = 2;
                    bundle2 = R;
                    bt4Var = new bt4(this.o, this.c, this.w.b.getClassLoader(), H(), R);
                }
                mr4 mr4Var2 = bt4Var.c;
                mr4Var2.b = bundle2;
                mr4Var2.N = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + mr4Var2.e + "): " + mr4Var2);
                }
                bt4Var.l(this.w.b.getClassLoader());
                r7gVar.H(bt4Var);
                bt4Var.e = this.v;
            }
        }
        rs4 rs4Var = this.O;
        rs4Var.getClass();
        ArrayList arrayList2 = new ArrayList(rs4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            mr4 mr4Var3 = (mr4) obj2;
            if (hashMap3.get(mr4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + mr4Var3 + " that was not found in the set of active Fragments " + qs4Var.a);
                }
                this.O.f(mr4Var3);
                mr4Var3.N = this;
                bt4 bt4Var2 = new bt4(nw3Var, r7gVar, mr4Var3);
                bt4Var2.e = 1;
                bt4Var2.j();
                mr4Var3.x = true;
                bt4Var2.j();
            }
        }
        ArrayList arrayList3 = qs4Var.b;
        ((ArrayList) r7gVar.a).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                mr4 r = r7gVar.r(str3);
                if (r != null) {
                    if (K(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + r);
                    }
                    r7gVar.c(r);
                } else {
                    une.b(zo6.o("No instantiated fragment for (", str3, ")"));
                    return;
                }
            }
        }
        if (qs4Var.c != null) {
            this.d = new ArrayList(qs4Var.c.length);
            int i6 = 0;
            while (true) {
                ef0[] ef0VarArr = qs4Var.c;
                if (i6 >= ef0VarArr.length) {
                    break;
                }
                ef0 ef0Var = ef0VarArr[i6];
                ArrayList arrayList4 = ef0Var.b;
                df0 df0Var = new df0(this);
                int[] iArr = ef0Var.a;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    ?? obj4 = new Object();
                    int i9 = i7 + 1;
                    obj4.a = iArr[i7];
                    if (K(2)) {
                        Log.v("FragmentManager", "Instantiate " + df0Var + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    obj4.h = n66.values()[ef0Var.c[i8]];
                    obj4.i = n66.values()[ef0Var.d[i8]];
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
                    df0Var.b = i11;
                    df0Var.c = i12;
                    df0Var.d = i14;
                    df0Var.e = i15;
                    df0Var.b(obj4);
                    i8++;
                    iArr = iArr2;
                }
                df0Var.f = ef0Var.e;
                df0Var.h = ef0Var.f;
                df0Var.g = true;
                df0Var.i = ef0Var.n;
                df0Var.j = ef0Var.r;
                df0Var.k = ef0Var.s;
                df0Var.l = ef0Var.w;
                df0Var.m = ef0Var.x;
                df0Var.n = ef0Var.y;
                df0Var.o = ef0Var.H;
                df0Var.s = ef0Var.h;
                for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                    String str4 = (String) arrayList4.get(i16);
                    if (str4 != null) {
                        ((et4) df0Var.a.get(i16)).b = r7gVar.r(str4);
                    }
                }
                df0Var.c(1);
                if (K(2)) {
                    StringBuilder n = loa.n(i6, "restoreAllState: back stack #", " (index ");
                    n.append(df0Var.s);
                    n.append("): ");
                    n.append(df0Var);
                    Log.v("FragmentManager", n.toString());
                    PrintWriter printWriter = new PrintWriter(new gi6());
                    df0Var.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(df0Var);
                i6++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = new ArrayList();
        }
        this.k.set(qs4Var.d);
        String str5 = qs4Var.e;
        if (str5 != null) {
            mr4 r2 = r7gVar.r(str5);
            this.z = r2;
            r(r2);
        }
        ArrayList arrayList5 = qs4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (ff0) qs4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(qs4Var.n);
    }

    public final Bundle Y() {
        int i;
        ArrayList arrayList;
        ef0[] ef0VarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        E();
        x();
        A(true);
        this.H = true;
        this.O.g = true;
        r7g r7gVar = this.c;
        r7gVar.getClass();
        HashMap hashMap = (HashMap) r7gVar.b;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            bt4 bt4Var = (bt4) it.next();
            if (bt4Var != null) {
                mr4 mr4Var = bt4Var.c;
                String str = mr4Var.e;
                Bundle bundle3 = new Bundle();
                mr4 mr4Var2 = bt4Var.c;
                if (mr4Var2.a == -1 && (bundle = mr4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new at4(mr4Var2));
                if (mr4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    mr4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    bt4Var.a.G(mr4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    mr4Var2.k0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = mr4Var2.P.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = mr4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = mr4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = mr4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                r7gVar.R(str, bundle3);
                arrayList2.add(mr4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + mr4Var + ": " + mr4Var.b);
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
            r7g r7gVar2 = this.c;
            synchronized (((ArrayList) r7gVar2.a)) {
                if (((ArrayList) r7gVar2.a).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) r7gVar2.a).size());
                    ArrayList arrayList3 = (ArrayList) r7gVar2.a;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        mr4 mr4Var3 = (mr4) obj;
                        arrayList.add(mr4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + mr4Var3.e + "): " + mr4Var3);
                        }
                    }
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                ef0VarArr = new ef0[size2];
                for (i = 0; i < size2; i++) {
                    ef0VarArr[i] = new ef0((df0) this.d.get(i));
                    if (K(2)) {
                        StringBuilder n = loa.n(i, "saveAllState: adding back stack #", ": ");
                        n.append(this.d.get(i));
                        Log.v("FragmentManager", n.toString());
                    }
                }
            } else {
                ef0VarArr = null;
            }
            ?? obj2 = new Object();
            obj2.e = null;
            ArrayList arrayList4 = new ArrayList();
            obj2.f = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            obj2.h = arrayList5;
            obj2.a = arrayList2;
            obj2.b = arrayList;
            obj2.c = ef0VarArr;
            obj2.d = this.k.get();
            mr4 mr4Var4 = this.z;
            if (mr4Var4 != null) {
                obj2.e = mr4Var4.e;
            }
            arrayList4.addAll(this.l.keySet());
            arrayList5.addAll(this.l.values());
            obj2.n = new ArrayList(this.F);
            bundle2.putParcelable("state", obj2);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(c50.i("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(c50.i("fragment_", str3), (Bundle) hashMap2.get(str3));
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

    public final bt4 a(mr4 mr4Var) {
        String str = mr4Var.f0;
        if (str != null) {
            dt4.c(mr4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + mr4Var);
        }
        bt4 g = g(mr4Var);
        mr4Var.N = this;
        r7g r7gVar = this.c;
        r7gVar.H(g);
        if (!mr4Var.V) {
            r7gVar.c(mr4Var);
            mr4Var.x = false;
            mr4Var.d0 = false;
            if (L(mr4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(mr4 mr4Var, boolean z) {
        ViewGroup G = G(mr4Var);
        if (G != null && (G instanceof qr4)) {
            ((qr4) G).setDrawDisappearingViewsLast(!z);
        }
    }

    public final void b(or4 or4Var, cyh cyhVar, mr4 mr4Var) {
        rs4 rs4Var;
        String str;
        or4 or4Var2;
        if (this.w == null) {
            this.w = or4Var;
            this.x = cyhVar;
            this.y = mr4Var;
            CopyOnWriteArrayList copyOnWriteArrayList = this.p;
            if (mr4Var != 0) {
                copyOnWriteArrayList.add(new js4(mr4Var));
            } else if (or4Var != null) {
                copyOnWriteArrayList.add(or4Var);
            }
            if (this.y != null) {
                h0();
            }
            if (or4Var != null) {
                tx7 p = or4Var.e.p();
                this.g = p;
                if (mr4Var != 0) {
                    or4Var2 = mr4Var;
                } else {
                    or4Var2 = or4Var;
                }
                p.getClass();
                gs4 gs4Var = this.j;
                gs4Var.getClass();
                y66 m = or4Var2.m();
                if (m.b != n66.a) {
                    gs4Var.b.add(new rx7(p, m, gs4Var));
                    p.c();
                    gs4Var.c = new q03(0, p, tx7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
                }
            }
            if (mr4Var != 0) {
                rs4 rs4Var2 = mr4Var.N.O;
                HashMap hashMap = rs4Var2.c;
                rs4Var = (rs4) hashMap.get(mr4Var.e);
                if (rs4Var == null) {
                    rs4Var = new rs4(rs4Var2.e);
                    hashMap.put(mr4Var.e, rs4Var);
                }
                this.O = rs4Var;
            } else if (or4Var != null) {
                rs4Var = (rs4) new w6b(or4Var.e.f(), rs4.h).b(rs4.class);
                this.O = rs4Var;
            } else {
                rs4Var = new rs4(false);
                this.O = rs4Var;
            }
            rs4Var.g = P();
            this.c.d = this.O;
            or4 or4Var3 = this.w;
            if (or4Var3 != null && mr4Var == 0) {
                cq g = or4Var3.g();
                g.f("android:support:fragments", new oq2(this, (byte) 2));
                Bundle c = g.c("android:support:fragments");
                if (c != null) {
                    X(c);
                }
            }
            or4 or4Var4 = this.w;
            if (or4Var4 != null) {
                qq2 qq2Var = or4Var4.e.x;
                if (mr4Var != 0) {
                    str = c50.k(new StringBuilder(), mr4Var.e, ":");
                } else {
                    str = "";
                }
                String concat = "FragmentManager:".concat(str);
                this.C = qq2Var.c(concat.concat("StartActivityForResult"), new w9((byte) 1), new lh3(this, (byte) 6));
                this.D = qq2Var.c(concat.concat("StartIntentSenderForResult"), new w9((byte) 3), new b93(this));
                this.E = qq2Var.c(concat.concat("RequestPermissions"), new w9((byte) 0), new bn3(this, (byte) 6));
            }
            or4 or4Var5 = this.w;
            if (or4Var5 != null) {
                or4Var5.e.o(this.q);
            }
            or4 or4Var6 = this.w;
            if (or4Var6 != null) {
                or4Var6.e.H.add(this.r);
            }
            or4 or4Var7 = this.w;
            if (or4Var7 != null) {
                or4Var7.e.J.add(this.s);
            }
            or4 or4Var8 = this.w;
            if (or4Var8 != null) {
                or4Var8.e.K.add(this.t);
            }
            or4 or4Var9 = this.w;
            if (or4Var9 != null && mr4Var == 0) {
                c27 c27Var = or4Var9.e.c;
                ((CopyOnWriteArrayList) c27Var.c).add(this.u);
                ((Runnable) c27Var.b).run();
                return;
            }
            return;
        }
        une.b("Already attached");
    }

    public final void b0(mr4 mr4Var, n66 n66Var) {
        if (mr4Var == this.c.r(mr4Var.e) && (mr4Var.O == null || mr4Var.N == this)) {
            mr4Var.g0 = n66Var;
        } else {
            zw1.f("Fragment ", mr4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(mr4 mr4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + mr4Var);
        }
        if (mr4Var.V) {
            mr4Var.V = false;
            if (!mr4Var.w) {
                this.c.c(mr4Var);
                if (K(2)) {
                    Log.v("FragmentManager", "add from attach: " + mr4Var);
                }
                if (L(mr4Var)) {
                    this.G = true;
                }
            }
        }
    }

    public final void c0(mr4 mr4Var) {
        if (mr4Var != null) {
            if (mr4Var != this.c.r(mr4Var.e) || (mr4Var.O != null && mr4Var.N != this)) {
                zw1.f("Fragment ", mr4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        mr4 mr4Var2 = this.z;
        this.z = mr4Var;
        r(mr4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(mr4 mr4Var) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup G = G(mr4Var);
        if (G != null) {
            lr4 lr4Var = mr4Var.c0;
            boolean z = false;
            if (lr4Var == null) {
                i = 0;
            } else {
                i = lr4Var.b;
            }
            if (lr4Var == null) {
                i2 = 0;
            } else {
                i2 = lr4Var.c;
            }
            int i5 = i2 + i;
            if (lr4Var == null) {
                i3 = 0;
            } else {
                i3 = lr4Var.d;
            }
            int i6 = i3 + i5;
            if (lr4Var == null) {
                i4 = 0;
            } else {
                i4 = lr4Var.e;
            }
            if (i4 + i6 > 0) {
                if (G.getTag(2131296735) == null) {
                    G.setTag(2131296735, mr4Var);
                }
                mr4 mr4Var2 = (mr4) G.getTag(2131296735);
                lr4 lr4Var2 = mr4Var.c0;
                if (lr4Var2 != null) {
                    z = lr4Var2.a;
                }
                if (mr4Var2.c0 != null) {
                    mr4Var2.j().a = z;
                }
            }
        }
    }

    public final HashSet e() {
        xd3 xd3Var;
        HashSet hashSet = new HashSet();
        ArrayList u = this.c.u();
        int size = u.size();
        int i = 0;
        while (i < size) {
            Object obj = u.get(i);
            i++;
            ViewGroup viewGroup = ((bt4) obj).c.Z;
            if (viewGroup != null) {
                I().getClass();
                Object tag = viewGroup.getTag(2131296663);
                if (tag instanceof xd3) {
                    xd3Var = (xd3) tag;
                } else {
                    xd3Var = new xd3(viewGroup);
                    viewGroup.setTag(2131296663, xd3Var);
                }
                hashSet.add(xd3Var);
            }
        }
        return hashSet;
    }

    public final HashSet f(int i, int i2, ArrayList arrayList) {
        ViewGroup viewGroup;
        xd3 xd3Var;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((df0) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                mr4 mr4Var = ((et4) obj).b;
                if (mr4Var != null && (viewGroup = mr4Var.Z) != null) {
                    I().getClass();
                    Object tag = viewGroup.getTag(2131296663);
                    if (tag instanceof xd3) {
                        xd3Var = (xd3) tag;
                    } else {
                        xd3Var = new xd3(viewGroup);
                        viewGroup.setTag(2131296663, xd3Var);
                    }
                    hashSet.add(xd3Var);
                }
            }
            i++;
        }
        return hashSet;
    }

    public final void f0() {
        ArrayList u = this.c.u();
        int size = u.size();
        int i = 0;
        while (i < size) {
            Object obj = u.get(i);
            i++;
            bt4 bt4Var = (bt4) obj;
            mr4 mr4Var = bt4Var.c;
            if (mr4Var.a0) {
                if (this.b) {
                    this.K = true;
                } else {
                    mr4Var.a0 = false;
                    bt4Var.j();
                }
            }
        }
    }

    public final bt4 g(mr4 mr4Var) {
        String str = mr4Var.e;
        r7g r7gVar = this.c;
        bt4 bt4Var = (bt4) ((HashMap) r7gVar.b).get(str);
        if (bt4Var != null) {
            return bt4Var;
        }
        bt4 bt4Var2 = new bt4(this.o, r7gVar, mr4Var);
        bt4Var2.l(this.w.b.getClassLoader());
        bt4Var2.e = this.v;
        return bt4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new gi6());
        or4 or4Var = this.w;
        if (or4Var != null) {
            try {
                or4Var.e.dump("  ", null, printWriter, new String[0]);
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

    public final void h(mr4 mr4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + mr4Var);
        }
        if (!mr4Var.V) {
            mr4Var.V = true;
            if (mr4Var.w) {
                if (K(2)) {
                    Log.v("FragmentManager", "remove from detach: " + mr4Var);
                }
                r7g r7gVar = this.c;
                synchronized (((ArrayList) r7gVar.a)) {
                    ((ArrayList) r7gVar.a).remove(mr4Var);
                }
                mr4Var.w = false;
                if (L(mr4Var)) {
                    this.G = true;
                }
                d0(mr4Var);
            }
        }
    }

    public final void h0() {
        int i;
        synchronized (this.a) {
            boolean z = true;
            if (!this.a.isEmpty()) {
                gs4 gs4Var = this.j;
                gs4Var.a = true;
                fu4 fu4Var = gs4Var.c;
                if (fu4Var != null) {
                    fu4Var.invoke();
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
            gs4 gs4Var2 = this.j;
            gs4Var2.a = z;
            fu4 fu4Var2 = gs4Var2.c;
            if (fu4Var2 != null) {
                fu4Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (mr4 mr4Var : this.c.y()) {
            if (mr4Var != null) {
                mr4Var.onConfigurationChanged(configuration);
                if (z) {
                    mr4Var.P.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        boolean z;
        if (this.v >= 1) {
            for (mr4 mr4Var : this.c.y()) {
                if (mr4Var != null) {
                    if (!mr4Var.U) {
                        z = mr4Var.P.j();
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
        for (mr4 mr4Var : this.c.y()) {
            if (mr4Var != null && N(mr4Var)) {
                if (!mr4Var.U) {
                    z = mr4Var.P.k();
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(mr4Var);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                mr4 mr4Var2 = (mr4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(mr4Var2)) {
                    mr4Var2.getClass();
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
        or4 or4Var = this.w;
        r7g r7gVar = this.c;
        if (or4Var != null) {
            z = ((rs4) r7gVar.d).f;
        } else {
            Context context = or4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z) {
            for (ff0 ff0Var : this.l.values()) {
                ArrayList arrayList = ff0Var.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((rs4) r7gVar.d).d((String) obj, false);
                }
            }
        }
        u(-1);
        or4 or4Var2 = this.w;
        if (or4Var2 != null) {
            or4Var2.e.H.remove(this.r);
        }
        or4 or4Var3 = this.w;
        if (or4Var3 != null) {
            or4Var3.e.y.remove(this.q);
        }
        or4 or4Var4 = this.w;
        if (or4Var4 != null) {
            or4Var4.e.J.remove(this.s);
        }
        or4 or4Var5 = this.w;
        if (or4Var5 != null) {
            or4Var5.e.K.remove(this.t);
        }
        or4 or4Var6 = this.w;
        if (or4Var6 != null && this.y == null) {
            c27 c27Var = or4Var6.e.c;
            hs4 hs4Var = this.u;
            ((CopyOnWriteArrayList) c27Var.c).remove(hs4Var);
            if (((HashMap) c27Var.d).remove(hs4Var) == null) {
                ((Runnable) c27Var.b).run();
            } else {
                v8f.e();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it = this.j.b.iterator();
            while (it.hasNext()) {
                ((ub1) it.next()).cancel();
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
        for (mr4 mr4Var : this.c.y()) {
            if (mr4Var != null) {
                mr4Var.Y = true;
                if (z) {
                    mr4Var.P.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (mr4 mr4Var : this.c.y()) {
            if (mr4Var != null && z) {
                mr4Var.P.n(true);
            }
        }
    }

    public final void o() {
        ArrayList v = this.c.v();
        int size = v.size();
        int i = 0;
        while (i < size) {
            Object obj = v.get(i);
            i++;
            mr4 mr4Var = (mr4) obj;
            if (mr4Var != null) {
                mr4Var.u();
                mr4Var.P.o();
            }
        }
    }

    public final boolean p() {
        boolean z;
        if (this.v >= 1) {
            for (mr4 mr4Var : this.c.y()) {
                if (mr4Var != null) {
                    if (!mr4Var.U) {
                        z = mr4Var.P.p();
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
            for (mr4 mr4Var : this.c.y()) {
                if (mr4Var != null && !mr4Var.U) {
                    mr4Var.P.q();
                }
            }
        }
    }

    public final void r(mr4 mr4Var) {
        if (mr4Var != null) {
            if (mr4Var == this.c.r(mr4Var.e)) {
                mr4Var.N.getClass();
                boolean O = O(mr4Var);
                Boolean bool = mr4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    mr4Var.s = Boolean.valueOf(O);
                    ps4 ps4Var = mr4Var.P;
                    ps4Var.h0();
                    ps4Var.r(ps4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (mr4 mr4Var : this.c.y()) {
            if (mr4Var != null && z) {
                mr4Var.P.s(true);
            }
        }
    }

    public final boolean t() {
        boolean z;
        if (this.v < 1) {
            return false;
        }
        boolean z2 = false;
        for (mr4 mr4Var : this.c.y()) {
            if (mr4Var != null && N(mr4Var)) {
                if (!mr4Var.U) {
                    z = mr4Var.P.t();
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
        mr4 mr4Var = this.y;
        if (mr4Var != null) {
            sb.append(mr4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            or4 or4Var = this.w;
            if (or4Var != null) {
                sb.append(or4Var.getClass().getSimpleName());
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
            for (bt4 bt4Var : ((HashMap) this.c.b).values()) {
                if (bt4Var != null) {
                    bt4Var.e = i;
                }
            }
            Q(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((xd3) it.next()).c();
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
        String r = of4.r(str, "    ");
        r7g r7gVar = this.c;
        ArrayList arrayList = (ArrayList) r7gVar.a;
        String r2 = of4.r(str, "    ");
        HashMap hashMap = (HashMap) r7gVar.b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (bt4 bt4Var : hashMap.values()) {
                printWriter.print(str);
                if (bt4Var != null) {
                    mr4 mr4Var = bt4Var.c;
                    printWriter.println(mr4Var);
                    mr4Var.i(r2, fileDescriptor, printWriter, strArr);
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
                printWriter.println(((mr4) arrayList.get(i)).toString());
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
                printWriter.println(((mr4) this.e.get(i2)).toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                df0 df0Var = (df0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(df0Var.toString());
                df0Var.g(r, printWriter, true);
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
                    printWriter.println((ls4) this.a.get(i4));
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
            ((xd3) it.next()).c();
        }
    }

    public final void y(ls4 ls4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    une.b("FragmentManager has been destroyed");
                    return;
                } else {
                    une.b("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (P()) {
                une.b("Can not perform this action after onSaveInstanceState");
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
            this.a.add(ls4Var);
            Z();
        }
    }

    public final void z(boolean z) {
        if (!this.b) {
            if (this.w == null) {
                if (this.J) {
                    une.b("FragmentManager has been destroyed");
                    return;
                } else {
                    une.b("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (Looper.myLooper() == this.w.c.getLooper()) {
                if (!z && P()) {
                    une.b("Can not perform this action after onSaveInstanceState");
                    return;
                } else if (this.L == null) {
                    this.L = new ArrayList();
                    this.M = new ArrayList();
                    return;
                } else {
                    return;
                }
            } else {
                une.b("Must be called from main thread of fragment host");
                return;
            }
        }
        une.b("FragmentManager is already executing transactions");
    }
}
