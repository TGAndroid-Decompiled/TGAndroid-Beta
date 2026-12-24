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
public abstract class hz4 {
    public final bz4 A;
    public final bs5 B;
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
    public kz4 O;
    public final z04 P;
    public boolean b;
    public ArrayList e;
    public f88 g;
    public final ArrayList n;
    public final ct4 o;
    public final CopyOnWriteArrayList p;
    public final yy4 q;
    public final yy4 r;
    public final yy4 s;
    public final yy4 t;
    public final az4 u;
    public int v;
    public gy4 w;
    public vbf x;
    public ey4 y;
    public ey4 z;
    public final ArrayList a = new ArrayList();
    public final qra c = new qra((byte) 6);
    public ArrayList d = new ArrayList();
    public final xy4 f = new xy4(this);
    public eg0 h = null;
    public boolean i = false;
    public final zy4 j = new zy4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    public hz4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new ct4(this);
        this.p = new CopyOnWriteArrayList();
        this.q = new oy2(this) {
            public final hz4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                hz4 hz4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (hz4Var.M()) {
                            hz4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (hz4Var.M() && num.intValue() == 80) {
                            hz4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        ww7 ww7Var = (ww7) obj;
                        if (hz4Var.M()) {
                            boolean z = ww7Var.a;
                            hz4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        qu8 qu8Var = (qu8) obj;
                        if (hz4Var.M()) {
                            boolean z2 = qu8Var.a;
                            hz4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.r = new oy2(this) {
            public final hz4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                hz4 hz4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (hz4Var.M()) {
                            hz4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (hz4Var.M() && num.intValue() == 80) {
                            hz4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        ww7 ww7Var = (ww7) obj;
                        if (hz4Var.M()) {
                            boolean z = ww7Var.a;
                            hz4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        qu8 qu8Var = (qu8) obj;
                        if (hz4Var.M()) {
                            boolean z2 = qu8Var.a;
                            hz4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.s = new oy2(this) {
            public final hz4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                hz4 hz4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (hz4Var.M()) {
                            hz4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (hz4Var.M() && num.intValue() == 80) {
                            hz4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        ww7 ww7Var = (ww7) obj;
                        if (hz4Var.M()) {
                            boolean z = ww7Var.a;
                            hz4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        qu8 qu8Var = (qu8) obj;
                        if (hz4Var.M()) {
                            boolean z2 = qu8Var.a;
                            hz4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.t = new oy2(this) {
            public final hz4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                hz4 hz4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (hz4Var.M()) {
                            hz4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (hz4Var.M() && num.intValue() == 80) {
                            hz4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        ww7 ww7Var = (ww7) obj;
                        if (hz4Var.M()) {
                            boolean z = ww7Var.a;
                            hz4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        qu8 qu8Var = (qu8) obj;
                        if (hz4Var.M()) {
                            boolean z2 = qu8Var.a;
                            hz4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.u = new az4(this);
        this.v = -1;
        this.A = new bz4(this);
        this.B = new Object();
        this.F = new ArrayDeque();
        this.P = new z04(this, (byte) 10);
    }

    public static HashSet F(eg0 eg0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < eg0Var.a.size(); i++) {
            ey4 ey4Var = ((xz4) eg0Var.a.get(i)).b;
            if (ey4Var != null && eg0Var.g) {
                hashSet.add(ey4Var);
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

    public static boolean L(ey4 ey4Var) {
        ArrayList x = ey4Var.P.c.x();
        int size = x.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = x.get(i);
            i++;
            ey4 ey4Var2 = (ey4) obj;
            if (ey4Var2 != null) {
                z = L(ey4Var2);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(ey4 ey4Var) {
        if (ey4Var != null) {
            if (ey4Var.X) {
                if (ey4Var.N == null || N(ey4Var.Q)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean O(ey4 ey4Var) {
        if (ey4Var != null) {
            hz4 hz4Var = ey4Var.N;
            if (ey4Var == hz4Var.z && O(hz4Var.y)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void e0(ey4 ey4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + ey4Var);
        }
        if (ey4Var.U) {
            ey4Var.U = false;
            ey4Var.d0 = !ey4Var.d0;
        }
    }

    public final boolean A(boolean z) {
        boolean z2;
        eg0 eg0Var;
        z(z);
        if (!this.i && (eg0Var = this.h) != null) {
            eg0Var.r = false;
            eg0Var.d();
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
                ey4 ey4Var = ((xz4) obj).b;
                if (ey4Var != null) {
                    ey4Var.y = false;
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
                        z2 |= ((ez4) this.a.get(i2)).a(arrayList2, arrayList3);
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
        qra qraVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((eg0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(qraVar.A());
        ey4 ey4Var = this.z;
        int i6 = i;
        boolean z5 = false;
        while (i6 < i2) {
            eg0 eg0Var = (eg0) arrayList.get(i6);
            boolean booleanValue = ((Boolean) arrayList2.get(i6)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (!booleanValue) {
                ArrayList arrayList6 = eg0Var.a;
                int i7 = 0;
                while (i7 < arrayList6.size()) {
                    xz4 xz4Var = (xz4) arrayList6.get(i7);
                    boolean z6 = z4;
                    int i8 = xz4Var.a;
                    int i9 = i6;
                    int i10 = 1;
                    if (i8 != 1) {
                        z3 = z5;
                        if (i8 != 2) {
                            if (i8 != 3 && i8 != 6) {
                                if (i8 != 7) {
                                    if (i8 == 8) {
                                        arrayList6.add(i7, new xz4(9, ey4Var, 0));
                                        xz4Var.c = true;
                                        i7++;
                                        ey4Var = xz4Var.b;
                                    }
                                } else {
                                    i10 = 1;
                                }
                            } else {
                                arrayList5.remove(xz4Var.b);
                                ey4 ey4Var2 = xz4Var.b;
                                if (ey4Var2 == ey4Var) {
                                    arrayList6.add(i7, new xz4(9, ey4Var2));
                                    i7++;
                                    ey4Var = null;
                                }
                            }
                            i10 = 1;
                        } else {
                            ey4 ey4Var3 = xz4Var.b;
                            int i11 = ey4Var3.S;
                            int size = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size >= 0) {
                                int i12 = size;
                                ey4 ey4Var4 = (ey4) arrayList5.get(size);
                                if (ey4Var4.S == i11) {
                                    if (ey4Var4 == ey4Var3) {
                                        i4 = i11;
                                        z7 = true;
                                    } else {
                                        if (ey4Var4 == ey4Var) {
                                            i4 = i11;
                                            arrayList6.add(i7, new xz4(9, ey4Var4, 0));
                                            i7++;
                                            i5 = 0;
                                            ey4Var = null;
                                        } else {
                                            i4 = i11;
                                            i5 = 0;
                                        }
                                        xz4 xz4Var2 = new xz4(3, ey4Var4, i5);
                                        xz4Var2.d = xz4Var.d;
                                        xz4Var2.f = xz4Var.f;
                                        xz4Var2.e = xz4Var.e;
                                        xz4Var2.g = xz4Var.g;
                                        arrayList6.add(i7, xz4Var2);
                                        arrayList5.remove(ey4Var4);
                                        i7++;
                                        ey4Var = ey4Var;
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
                                xz4Var.a = 1;
                                xz4Var.c = true;
                                arrayList5.add(ey4Var3);
                            }
                        }
                        i7 += i10;
                        z4 = z6;
                        i6 = i9;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(xz4Var.b);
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
                ArrayList arrayList7 = eg0Var.a;
                int size2 = arrayList7.size() - 1;
                while (size2 >= 0) {
                    xz4 xz4Var3 = (xz4) arrayList7.get(size2);
                    int i14 = xz4Var3.a;
                    if (i14 != i13) {
                        if (i14 != 3) {
                            switch (i14) {
                                case 8:
                                    ey4Var = null;
                                    break;
                                case 9:
                                    ey4Var = xz4Var3.b;
                                    break;
                                case 10:
                                    xz4Var3.i = xz4Var3.h;
                                    break;
                            }
                            size2--;
                            i13 = 1;
                        }
                        arrayList5.add(xz4Var3.b);
                        size2--;
                        i13 = 1;
                    }
                    arrayList5.remove(xz4Var3.b);
                    size2--;
                    i13 = 1;
                }
            }
            if (!z2 && !eg0Var.g) {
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
                ArrayList arrayList8 = ((eg0) arrayList.get(i15)).a;
                int size3 = arrayList8.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj = arrayList8.get(i16);
                    i16++;
                    ey4 ey4Var5 = ((xz4) obj).b;
                    if (ey4Var5 != null && ey4Var5.N != null) {
                        qraVar.N(g(ey4Var5));
                    }
                }
            }
        }
        String str2 = "Unknown cmd: ";
        int i17 = i;
        while (i17 < i2) {
            eg0 eg0Var2 = (eg0) arrayList.get(i17);
            if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                eg0Var2.c(-1);
                hz4 hz4Var = eg0Var2.q;
                ArrayList arrayList9 = eg0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    xz4 xz4Var4 = (xz4) arrayList9.get(size4);
                    ey4 ey4Var6 = xz4Var4.b;
                    if (ey4Var6 != null) {
                        if (ey4Var6.c0 != null) {
                            ey4Var6.j().a = z10;
                        }
                        int i18 = eg0Var2.f;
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
                        if (ey4Var6.c0 != null || c != 0) {
                            ey4Var6.j();
                            ey4Var6.c0.getClass();
                        }
                        ey4Var6.j();
                        ey4Var6.c0.getClass();
                    }
                    switch (xz4Var4.a) {
                        case 1:
                            ey4Var6.M(xz4Var4.d, xz4Var4.e, xz4Var4.f, xz4Var4.g);
                            z10 = true;
                            hz4Var.a0(ey4Var6, true);
                            hz4Var.V(ey4Var6);
                            break;
                        case 2:
                        default:
                            ft7.g(xz4Var4.a, str2);
                            return;
                        case 3:
                            ey4Var6.M(xz4Var4.d, xz4Var4.e, xz4Var4.f, xz4Var4.g);
                            hz4Var.a(ey4Var6);
                            z10 = true;
                            break;
                        case 4:
                            ey4Var6.M(xz4Var4.d, xz4Var4.e, xz4Var4.f, xz4Var4.g);
                            hz4Var.getClass();
                            e0(ey4Var6);
                            z10 = true;
                            break;
                        case 5:
                            ey4Var6.M(xz4Var4.d, xz4Var4.e, xz4Var4.f, xz4Var4.g);
                            hz4Var.a0(ey4Var6, true);
                            hz4Var.J(ey4Var6);
                            z10 = true;
                            break;
                        case 6:
                            ey4Var6.M(xz4Var4.d, xz4Var4.e, xz4Var4.f, xz4Var4.g);
                            hz4Var.c(ey4Var6);
                            z10 = true;
                            break;
                        case 7:
                            ey4Var6.M(xz4Var4.d, xz4Var4.e, xz4Var4.f, xz4Var4.g);
                            hz4Var.a0(ey4Var6, true);
                            hz4Var.h(ey4Var6);
                            z10 = true;
                            break;
                        case 8:
                            hz4Var.c0(null);
                            z10 = true;
                            break;
                        case 9:
                            hz4Var.c0(ey4Var6);
                            z10 = true;
                            break;
                        case 10:
                            xz4Var4.i = ey4Var6.g0;
                            hz4Var.b0(ey4Var6, xz4Var4.h);
                            z10 = true;
                            break;
                    }
                }
                continue;
            } else {
                eg0Var2.c(1);
                hz4 hz4Var2 = eg0Var2.q;
                ArrayList arrayList10 = eg0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    xz4 xz4Var5 = (xz4) arrayList10.get(i19);
                    ey4 ey4Var7 = xz4Var5.b;
                    if (ey4Var7 != null) {
                        if (ey4Var7.c0 != null) {
                            ey4Var7.j().a = false;
                        }
                        int i20 = eg0Var2.f;
                        if (ey4Var7.c0 != null || i20 != 0) {
                            ey4Var7.j();
                            ey4Var7.c0.getClass();
                        }
                        ey4Var7.j();
                        ey4Var7.c0.getClass();
                    }
                    switch (xz4Var5.a) {
                        case 1:
                            str = str2;
                            ey4Var7.M(xz4Var5.d, xz4Var5.e, xz4Var5.f, xz4Var5.g);
                            hz4Var2.a0(ey4Var7, false);
                            hz4Var2.a(ey4Var7);
                            break;
                        case 2:
                        default:
                            ft7.g(xz4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            ey4Var7.M(xz4Var5.d, xz4Var5.e, xz4Var5.f, xz4Var5.g);
                            hz4Var2.V(ey4Var7);
                            break;
                        case 4:
                            str = str2;
                            ey4Var7.M(xz4Var5.d, xz4Var5.e, xz4Var5.f, xz4Var5.g);
                            hz4Var2.J(ey4Var7);
                            break;
                        case 5:
                            str = str2;
                            ey4Var7.M(xz4Var5.d, xz4Var5.e, xz4Var5.f, xz4Var5.g);
                            hz4Var2.a0(ey4Var7, false);
                            e0(ey4Var7);
                            break;
                        case 6:
                            str = str2;
                            ey4Var7.M(xz4Var5.d, xz4Var5.e, xz4Var5.f, xz4Var5.g);
                            hz4Var2.h(ey4Var7);
                            break;
                        case 7:
                            str = str2;
                            ey4Var7.M(xz4Var5.d, xz4Var5.e, xz4Var5.f, xz4Var5.g);
                            hz4Var2.a0(ey4Var7, false);
                            hz4Var2.c(ey4Var7);
                            break;
                        case 8:
                            hz4Var2.c0(ey4Var7);
                            str = str2;
                            break;
                        case 9:
                            hz4Var2.c0(null);
                            str = str2;
                            break;
                        case 10:
                            xz4Var5.h = ey4Var7.g0;
                            hz4Var2.b0(ey4Var7, xz4Var5.i);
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
                linkedHashSet.addAll(F((eg0) obj2));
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
                            ey4 ey4Var8 = (ey4) it.next();
                            throw null;
                        }
                    } else {
                        w5c.o();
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
                            ey4 ey4Var9 = (ey4) it2.next();
                            throw null;
                        }
                    } else {
                        w5c.o();
                        return;
                    }
                }
            }
        }
        for (int i24 = i; i24 < i2; i24++) {
            eg0 eg0Var3 = (eg0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = eg0Var3.a.size() - 1; size9 >= 0; size9--) {
                    ey4 ey4Var10 = ((xz4) eg0Var3.a.get(size9)).b;
                    if (ey4Var10 != null) {
                        g(ey4Var10).j();
                    }
                }
            } else {
                ArrayList arrayList11 = eg0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    ey4 ey4Var11 = ((xz4) obj5).b;
                    if (ey4Var11 != null) {
                        g(ey4Var11).j();
                    }
                }
            }
        }
        Q(this.v, true);
        int i26 = i;
        Iterator it3 = f(i26, i2, arrayList).iterator();
        while (it3.hasNext()) {
            ri3 ri3Var = (ri3) it3.next();
            ri3Var.e = booleanValue2;
            synchronized (ri3Var.b) {
                ri3Var.e();
                ArrayList arrayList12 = ri3Var.b;
                ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                if (listIterator.hasPrevious()) {
                    a8b a8bVar = (a8b) listIterator.previous();
                    throw null;
                }
            }
            ri3Var.b();
        }
        while (i26 < i2) {
            eg0 eg0Var4 = (eg0) arrayList.get(i26);
            if (((Boolean) arrayList2.get(i26)).booleanValue() && eg0Var4.s >= 0) {
                eg0Var4.s = -1;
            }
            if (eg0Var4.p != null) {
                for (int i27 = 0; i27 < eg0Var4.p.size(); i27++) {
                    ((Runnable) eg0Var4.p.get(i27)).run();
                }
                eg0Var4.p = null;
            }
            i26++;
        }
        if (z9 && arrayList3.size() > 0) {
            arrayList3.get(0).getClass();
            w5c.o();
        }
    }

    public final ey4 C(int i) {
        qra qraVar = this.c;
        ArrayList arrayList = (ArrayList) qraVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ey4 ey4Var = (ey4) arrayList.get(size);
            if (ey4Var != null && ey4Var.R == i) {
                return ey4Var;
            }
        }
        for (uz4 uz4Var : ((HashMap) qraVar.c).values()) {
            if (uz4Var != null) {
                ey4 ey4Var2 = uz4Var.c;
                if (ey4Var2.R == i) {
                    return ey4Var2;
                }
            }
        }
        return null;
    }

    public final ey4 D(String str) {
        qra qraVar = this.c;
        ArrayList arrayList = (ArrayList) qraVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ey4 ey4Var = (ey4) arrayList.get(size);
            if (ey4Var != null && str.equals(ey4Var.T)) {
                return ey4Var;
            }
        }
        for (uz4 uz4Var : ((HashMap) qraVar.c).values()) {
            if (uz4Var != null) {
                ey4 ey4Var2 = uz4Var.c;
                if (str.equals(ey4Var2.T)) {
                    return ey4Var2;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((ri3) it.next()).getClass();
        }
    }

    public final ViewGroup G(ey4 ey4Var) {
        ViewGroup viewGroup = ey4Var.Z;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (ey4Var.S > 0 && this.x.c()) {
            View b = this.x.b(ey4Var.S);
            if (b instanceof ViewGroup) {
                return (ViewGroup) b;
            }
            return null;
        }
        return null;
    }

    public final bz4 H() {
        ey4 ey4Var = this.y;
        if (ey4Var != null) {
            return ey4Var.N.H();
        }
        return this.A;
    }

    public final bs5 I() {
        ey4 ey4Var = this.y;
        if (ey4Var != null) {
            return ey4Var.N.I();
        }
        return this.B;
    }

    public final void J(ey4 ey4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + ey4Var);
        }
        if (!ey4Var.U) {
            ey4Var.U = true;
            ey4Var.d0 = !ey4Var.d0;
            d0(ey4Var);
        }
    }

    public final boolean M() {
        ey4 ey4Var = this.y;
        if (ey4Var == null) {
            return true;
        }
        if (ey4Var.t() && this.y.p().M()) {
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
        gy4 gy4Var;
        if (this.w == null && i != -1) {
            w5c.h("No activity");
        } else if (z || i != this.v) {
            this.v = i;
            qra qraVar = this.c;
            HashMap hashMap = (HashMap) qraVar.c;
            ArrayList arrayList = (ArrayList) qraVar.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                uz4 uz4Var = (uz4) hashMap.get(((ey4) obj).e);
                if (uz4Var != null) {
                    uz4Var.j();
                }
            }
            for (uz4 uz4Var2 : hashMap.values()) {
                if (uz4Var2 != null) {
                    uz4Var2.j();
                    ey4 ey4Var = uz4Var2.c;
                    if (ey4Var.x && !ey4Var.v()) {
                        qraVar.O(uz4Var2);
                    }
                }
            }
            f0();
            if (this.G && (gy4Var = this.w) != null && this.v == 7) {
                gy4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (ey4 ey4Var : this.c.A()) {
                if (ey4Var != null) {
                    ey4Var.P.R();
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
        ey4 ey4Var = this.z;
        if (ey4Var != null && i < 0 && ey4Var.l().S()) {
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
                        eg0 eg0Var = (eg0) this.d.get(size);
                        if (i < 0 || i != eg0Var.s) {
                            size--;
                        } else if (z) {
                            i3 = size;
                            while (i3 > 0) {
                                eg0 eg0Var2 = (eg0) this.d.get(i3 - 1);
                                if (i < 0 || i != eg0Var2.s) {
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
            arrayList.add((eg0) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void V(ey4 ey4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + ey4Var + " nesting=" + ey4Var.M);
        }
        boolean v = ey4Var.v();
        if (ey4Var.V && v) {
            return;
        }
        qra qraVar = this.c;
        synchronized (((ArrayList) qraVar.b)) {
            ((ArrayList) qraVar.b).remove(ey4Var);
        }
        ey4Var.w = false;
        if (L(ey4Var)) {
            this.G = true;
        }
        ey4Var.x = true;
        d0(ey4Var);
    }

    public final void W(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    if (!((eg0) arrayList.get(i)).o) {
                        if (i2 != i) {
                            B(arrayList, arrayList2, i2, i);
                        }
                        i2 = i + 1;
                        if (((Boolean) arrayList2.get(i)).booleanValue()) {
                            while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((eg0) arrayList.get(i2)).o) {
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
            w5c.h("Internal error with the back stack records");
        }
    }

    public final void X(Bundle bundle) {
        ct4 ct4Var;
        int i;
        boolean z;
        int i2;
        Bundle bundle2;
        uz4 uz4Var;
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
        qra qraVar = this.c;
        HashMap hashMap2 = (HashMap) qraVar.d;
        HashMap hashMap3 = (HashMap) qraVar.c;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        jz4 jz4Var = (jz4) bundle.getParcelable("state");
        if (jz4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = jz4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            ct4Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle d0 = qraVar.d0((String) obj, null);
            if (d0 != null) {
                ey4 ey4Var = (ey4) this.O.b.get(((tz4) d0.getParcelable("state")).b);
                if (ey4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + ey4Var);
                    } else {
                        i2 = 2;
                    }
                    uz4Var = new uz4(ct4Var, qraVar, ey4Var, d0);
                    bundle2 = d0;
                } else {
                    i2 = 2;
                    bundle2 = d0;
                    uz4Var = new uz4(this.o, this.c, this.w.b.getClassLoader(), H(), d0);
                }
                ey4 ey4Var2 = uz4Var.c;
                ey4Var2.b = bundle2;
                ey4Var2.N = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + ey4Var2.e + "): " + ey4Var2);
                }
                uz4Var.l(this.w.b.getClassLoader());
                qraVar.N(uz4Var);
                uz4Var.e = this.v;
            }
        }
        kz4 kz4Var = this.O;
        kz4Var.getClass();
        ArrayList arrayList2 = new ArrayList(kz4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            ey4 ey4Var3 = (ey4) obj2;
            if (hashMap3.get(ey4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + ey4Var3 + " that was not found in the set of active Fragments " + jz4Var.a);
                }
                this.O.f(ey4Var3);
                ey4Var3.N = this;
                uz4 uz4Var2 = new uz4(ct4Var, qraVar, ey4Var3);
                uz4Var2.e = 1;
                uz4Var2.j();
                ey4Var3.x = true;
                uz4Var2.j();
            }
        }
        ArrayList arrayList3 = jz4Var.b;
        ((ArrayList) qraVar.b).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                ey4 r = qraVar.r(str3);
                if (r != null) {
                    if (K(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + r);
                    }
                    qraVar.c(r);
                } else {
                    w5c.h(yz6.m("No instantiated fragment for (", str3, ")"));
                    return;
                }
            }
        }
        if (jz4Var.c != null) {
            this.d = new ArrayList(jz4Var.c.length);
            int i6 = 0;
            while (true) {
                fg0[] fg0VarArr = jz4Var.c;
                if (i6 >= fg0VarArr.length) {
                    break;
                }
                fg0 fg0Var = fg0VarArr[i6];
                ArrayList arrayList4 = fg0Var.b;
                eg0 eg0Var = new eg0(this);
                int[] iArr = fg0Var.a;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    ?? obj4 = new Object();
                    int i9 = i7 + 1;
                    obj4.a = iArr[i7];
                    if (K(2)) {
                        Log.v("FragmentManager", "Instantiate " + eg0Var + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    obj4.h = eg6.values()[fg0Var.c[i8]];
                    obj4.i = eg6.values()[fg0Var.d[i8]];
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
                    eg0Var.b = i11;
                    eg0Var.c = i12;
                    eg0Var.d = i14;
                    eg0Var.e = i15;
                    eg0Var.b(obj4);
                    i8++;
                    iArr = iArr2;
                }
                eg0Var.f = fg0Var.e;
                eg0Var.h = fg0Var.f;
                eg0Var.g = true;
                eg0Var.i = fg0Var.n;
                eg0Var.j = fg0Var.r;
                eg0Var.k = fg0Var.s;
                eg0Var.l = fg0Var.w;
                eg0Var.m = fg0Var.x;
                eg0Var.n = fg0Var.y;
                eg0Var.o = fg0Var.H;
                eg0Var.s = fg0Var.h;
                for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                    String str4 = (String) arrayList4.get(i16);
                    if (str4 != null) {
                        ((xz4) eg0Var.a.get(i16)).b = qraVar.r(str4);
                    }
                }
                eg0Var.c(1);
                if (K(2)) {
                    StringBuilder k = xyb.k(i6, "restoreAllState: back stack #", " (index ");
                    k.append(eg0Var.s);
                    k.append("): ");
                    k.append(eg0Var);
                    Log.v("FragmentManager", k.toString());
                    PrintWriter printWriter = new PrintWriter(new qr6());
                    eg0Var.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(eg0Var);
                i6++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = new ArrayList();
        }
        this.k.set(jz4Var.d);
        String str5 = jz4Var.e;
        if (str5 != null) {
            ey4 r2 = qraVar.r(str5);
            this.z = r2;
            r(r2);
        }
        ArrayList arrayList5 = jz4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (gg0) jz4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(jz4Var.n);
    }

    public final Bundle Y() {
        int i;
        ArrayList arrayList;
        fg0[] fg0VarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        E();
        x();
        A(true);
        this.H = true;
        this.O.g = true;
        qra qraVar = this.c;
        qraVar.getClass();
        HashMap hashMap = (HashMap) qraVar.c;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            uz4 uz4Var = (uz4) it.next();
            if (uz4Var != null) {
                ey4 ey4Var = uz4Var.c;
                String str = ey4Var.e;
                Bundle bundle3 = new Bundle();
                ey4 ey4Var2 = uz4Var.c;
                if (ey4Var2.a == -1 && (bundle = ey4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new tz4(ey4Var2));
                if (ey4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    ey4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    uz4Var.a.T(ey4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    ey4Var2.k0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = ey4Var2.P.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = ey4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = ey4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = ey4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                qraVar.d0(str, bundle3);
                arrayList2.add(ey4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + ey4Var + ": " + ey4Var.b);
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
            qra qraVar2 = this.c;
            synchronized (((ArrayList) qraVar2.b)) {
                if (((ArrayList) qraVar2.b).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) qraVar2.b).size());
                    ArrayList arrayList3 = (ArrayList) qraVar2.b;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        ey4 ey4Var3 = (ey4) obj;
                        arrayList.add(ey4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + ey4Var3.e + "): " + ey4Var3);
                        }
                    }
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                fg0VarArr = new fg0[size2];
                for (i = 0; i < size2; i++) {
                    fg0VarArr[i] = new fg0((eg0) this.d.get(i));
                    if (K(2)) {
                        StringBuilder k = xyb.k(i, "saveAllState: adding back stack #", ": ");
                        k.append(this.d.get(i));
                        Log.v("FragmentManager", k.toString());
                    }
                }
            } else {
                fg0VarArr = null;
            }
            ?? obj2 = new Object();
            obj2.e = null;
            ArrayList arrayList4 = new ArrayList();
            obj2.f = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            obj2.h = arrayList5;
            obj2.a = arrayList2;
            obj2.b = arrayList;
            obj2.c = fg0VarArr;
            obj2.d = this.k.get();
            ey4 ey4Var4 = this.z;
            if (ey4Var4 != null) {
                obj2.e = ey4Var4.e;
            }
            arrayList4.addAll(this.l.keySet());
            arrayList5.addAll(this.l.values());
            obj2.n = new ArrayList(this.F);
            bundle2.putParcelable("state", obj2);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(y50.i("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(y50.i("fragment_", str3), (Bundle) hashMap2.get(str3));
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

    public final uz4 a(ey4 ey4Var) {
        String str = ey4Var.f0;
        if (str != null) {
            wz4.c(ey4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + ey4Var);
        }
        uz4 g = g(ey4Var);
        ey4Var.N = this;
        qra qraVar = this.c;
        qraVar.N(g);
        if (!ey4Var.V) {
            qraVar.c(ey4Var);
            ey4Var.x = false;
            ey4Var.d0 = false;
            if (L(ey4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(ey4 ey4Var, boolean z) {
        ViewGroup G = G(ey4Var);
        if (G != null && (G instanceof iy4)) {
            ((iy4) G).setDrawDisappearingViewsLast(!z);
        }
    }

    public final void b(gy4 gy4Var, vbf vbfVar, ey4 ey4Var) {
        kz4 kz4Var;
        String str;
        gy4 gy4Var2;
        if (this.w == null) {
            this.w = gy4Var;
            this.x = vbfVar;
            this.y = ey4Var;
            CopyOnWriteArrayList copyOnWriteArrayList = this.p;
            if (ey4Var != 0) {
                copyOnWriteArrayList.add(new cz4(ey4Var));
            } else if (gy4Var != null) {
                copyOnWriteArrayList.add(gy4Var);
            }
            if (this.y != null) {
                h0();
            }
            if (gy4Var != null) {
                f88 p = gy4Var.e.p();
                this.g = p;
                if (ey4Var != 0) {
                    gy4Var2 = ey4Var;
                } else {
                    gy4Var2 = gy4Var;
                }
                p.getClass();
                zy4 zy4Var = this.j;
                zy4Var.getClass();
                pg6 m = gy4Var2.m();
                if (m.b != eg6.a) {
                    zy4Var.b.add(new d88(p, m, zy4Var));
                    p.c();
                    zy4Var.c = new h53(0, p, f88.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
                }
            }
            if (ey4Var != 0) {
                kz4 kz4Var2 = ey4Var.N.O;
                HashMap hashMap = kz4Var2.c;
                kz4Var = (kz4) hashMap.get(ey4Var.e);
                if (kz4Var == null) {
                    kz4Var = new kz4(kz4Var2.e);
                    hashMap.put(ey4Var.e, kz4Var);
                }
                this.O = kz4Var;
            } else if (gy4Var != null) {
                kz4Var = (kz4) new r39(gy4Var.e.f(), kz4.h).x(kz4.class);
                this.O = kz4Var;
            } else {
                kz4Var = new kz4(false);
                this.O = kz4Var;
            }
            kz4Var.g = P();
            this.c.e = this.O;
            gy4 gy4Var3 = this.w;
            if (gy4Var3 != null && ey4Var == 0) {
                pq g = gy4Var3.g();
                g.f("android:support:fragments", new av2(this, (byte) 2));
                Bundle c = g.c("android:support:fragments");
                if (c != null) {
                    X(c);
                }
            }
            gy4 gy4Var4 = this.w;
            if (gy4Var4 != null) {
                cv2 cv2Var = gy4Var4.e.x;
                if (ey4Var != 0) {
                    str = y50.k(new StringBuilder(), ey4Var.e, ":");
                } else {
                    str = "";
                }
                String concat = "FragmentManager:".concat(str);
                this.C = cv2Var.c(concat.concat("StartActivityForResult"), new w9((byte) 1), new lo4(this, (byte) 4));
                this.D = cv2Var.c(concat.concat("StartIntentSenderForResult"), new w9((byte) 3), new oo4(this, (byte) 4));
                this.E = cv2Var.c(concat.concat("RequestPermissions"), new w9((byte) 0), new up4(this, (byte) 3));
            }
            gy4 gy4Var5 = this.w;
            if (gy4Var5 != null) {
                gy4Var5.e.o(this.q);
            }
            gy4 gy4Var6 = this.w;
            if (gy4Var6 != null) {
                gy4Var6.e.H.add(this.r);
            }
            gy4 gy4Var7 = this.w;
            if (gy4Var7 != null) {
                gy4Var7.e.J.add(this.s);
            }
            gy4 gy4Var8 = this.w;
            if (gy4Var8 != null) {
                gy4Var8.e.K.add(this.t);
            }
            gy4 gy4Var9 = this.w;
            if (gy4Var9 != null && ey4Var == 0) {
                b73 b73Var = gy4Var9.e.c;
                ((CopyOnWriteArrayList) b73Var.c).add(this.u);
                ((Runnable) b73Var.b).run();
                return;
            }
            return;
        }
        w5c.h("Already attached");
    }

    public final void b0(ey4 ey4Var, eg6 eg6Var) {
        if (ey4Var == this.c.r(ey4Var.e) && (ey4Var.O == null || ey4Var.N == this)) {
            ey4Var.g0 = eg6Var;
        } else {
            b02.e("Fragment ", ey4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(ey4 ey4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + ey4Var);
        }
        if (ey4Var.V) {
            ey4Var.V = false;
            if (!ey4Var.w) {
                this.c.c(ey4Var);
                if (K(2)) {
                    Log.v("FragmentManager", "add from attach: " + ey4Var);
                }
                if (L(ey4Var)) {
                    this.G = true;
                }
            }
        }
    }

    public final void c0(ey4 ey4Var) {
        if (ey4Var != null) {
            if (ey4Var != this.c.r(ey4Var.e) || (ey4Var.O != null && ey4Var.N != this)) {
                b02.e("Fragment ", ey4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        ey4 ey4Var2 = this.z;
        this.z = ey4Var;
        r(ey4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(ey4 ey4Var) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup G = G(ey4Var);
        if (G != null) {
            dy4 dy4Var = ey4Var.c0;
            boolean z = false;
            if (dy4Var == null) {
                i = 0;
            } else {
                i = dy4Var.b;
            }
            if (dy4Var == null) {
                i2 = 0;
            } else {
                i2 = dy4Var.c;
            }
            int i5 = i2 + i;
            if (dy4Var == null) {
                i3 = 0;
            } else {
                i3 = dy4Var.d;
            }
            int i6 = i3 + i5;
            if (dy4Var == null) {
                i4 = 0;
            } else {
                i4 = dy4Var.e;
            }
            if (i4 + i6 > 0) {
                if (G.getTag(2131296735) == null) {
                    G.setTag(2131296735, ey4Var);
                }
                ey4 ey4Var2 = (ey4) G.getTag(2131296735);
                dy4 dy4Var2 = ey4Var.c0;
                if (dy4Var2 != null) {
                    z = dy4Var2.a;
                }
                if (ey4Var2.c0 != null) {
                    ey4Var2.j().a = z;
                }
            }
        }
    }

    public final HashSet e() {
        ri3 ri3Var;
        HashSet hashSet = new HashSet();
        ArrayList w = this.c.w();
        int size = w.size();
        int i = 0;
        while (i < size) {
            Object obj = w.get(i);
            i++;
            ViewGroup viewGroup = ((uz4) obj).c.Z;
            if (viewGroup != null) {
                I().getClass();
                Object tag = viewGroup.getTag(2131296663);
                if (tag instanceof ri3) {
                    ri3Var = (ri3) tag;
                } else {
                    ri3Var = new ri3(viewGroup);
                    viewGroup.setTag(2131296663, ri3Var);
                }
                hashSet.add(ri3Var);
            }
        }
        return hashSet;
    }

    public final HashSet f(int i, int i2, ArrayList arrayList) {
        ViewGroup viewGroup;
        ri3 ri3Var;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((eg0) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                ey4 ey4Var = ((xz4) obj).b;
                if (ey4Var != null && (viewGroup = ey4Var.Z) != null) {
                    I().getClass();
                    Object tag = viewGroup.getTag(2131296663);
                    if (tag instanceof ri3) {
                        ri3Var = (ri3) tag;
                    } else {
                        ri3Var = new ri3(viewGroup);
                        viewGroup.setTag(2131296663, ri3Var);
                    }
                    hashSet.add(ri3Var);
                }
            }
            i++;
        }
        return hashSet;
    }

    public final void f0() {
        ArrayList w = this.c.w();
        int size = w.size();
        int i = 0;
        while (i < size) {
            Object obj = w.get(i);
            i++;
            uz4 uz4Var = (uz4) obj;
            ey4 ey4Var = uz4Var.c;
            if (ey4Var.a0) {
                if (this.b) {
                    this.K = true;
                } else {
                    ey4Var.a0 = false;
                    uz4Var.j();
                }
            }
        }
    }

    public final uz4 g(ey4 ey4Var) {
        String str = ey4Var.e;
        qra qraVar = this.c;
        uz4 uz4Var = (uz4) ((HashMap) qraVar.c).get(str);
        if (uz4Var != null) {
            return uz4Var;
        }
        uz4 uz4Var2 = new uz4(this.o, qraVar, ey4Var);
        uz4Var2.l(this.w.b.getClassLoader());
        uz4Var2.e = this.v;
        return uz4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new qr6());
        gy4 gy4Var = this.w;
        if (gy4Var != null) {
            try {
                gy4Var.e.dump("  ", null, printWriter, new String[0]);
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

    public final void h(ey4 ey4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + ey4Var);
        }
        if (!ey4Var.V) {
            ey4Var.V = true;
            if (ey4Var.w) {
                if (K(2)) {
                    Log.v("FragmentManager", "remove from detach: " + ey4Var);
                }
                qra qraVar = this.c;
                synchronized (((ArrayList) qraVar.b)) {
                    ((ArrayList) qraVar.b).remove(ey4Var);
                }
                ey4Var.w = false;
                if (L(ey4Var)) {
                    this.G = true;
                }
                d0(ey4Var);
            }
        }
    }

    public final void h0() {
        int i;
        synchronized (this.a) {
            boolean z = true;
            if (!this.a.isEmpty()) {
                zy4 zy4Var = this.j;
                zy4Var.a = true;
                a15 a15Var = zy4Var.c;
                if (a15Var != null) {
                    a15Var.invoke();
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
            zy4 zy4Var2 = this.j;
            zy4Var2.a = z;
            a15 a15Var2 = zy4Var2.c;
            if (a15Var2 != null) {
                a15Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (ey4 ey4Var : this.c.A()) {
            if (ey4Var != null) {
                ey4Var.onConfigurationChanged(configuration);
                if (z) {
                    ey4Var.P.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        boolean z;
        if (this.v >= 1) {
            for (ey4 ey4Var : this.c.A()) {
                if (ey4Var != null) {
                    if (!ey4Var.U) {
                        z = ey4Var.P.j();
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
        for (ey4 ey4Var : this.c.A()) {
            if (ey4Var != null && N(ey4Var)) {
                if (!ey4Var.U) {
                    z = ey4Var.P.k();
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(ey4Var);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                ey4 ey4Var2 = (ey4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(ey4Var2)) {
                    ey4Var2.getClass();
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
        gy4 gy4Var = this.w;
        qra qraVar = this.c;
        if (gy4Var != null) {
            z = ((kz4) qraVar.e).f;
        } else {
            Context context = gy4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z) {
            for (gg0 gg0Var : this.l.values()) {
                ArrayList arrayList = gg0Var.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((kz4) qraVar.e).d((String) obj, false);
                }
            }
        }
        u(-1);
        gy4 gy4Var2 = this.w;
        if (gy4Var2 != null) {
            gy4Var2.e.H.remove(this.r);
        }
        gy4 gy4Var3 = this.w;
        if (gy4Var3 != null) {
            gy4Var3.e.y.remove(this.q);
        }
        gy4 gy4Var4 = this.w;
        if (gy4Var4 != null) {
            gy4Var4.e.J.remove(this.s);
        }
        gy4 gy4Var5 = this.w;
        if (gy4Var5 != null) {
            gy4Var5.e.K.remove(this.t);
        }
        gy4 gy4Var6 = this.w;
        if (gy4Var6 != null && this.y == null) {
            b73 b73Var = gy4Var6.e.c;
            az4 az4Var = this.u;
            ((CopyOnWriteArrayList) b73Var.c).remove(az4Var);
            if (((HashMap) b73Var.d).remove(az4Var) == null) {
                ((Runnable) b73Var.b).run();
            } else {
                w5c.o();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it = this.j.b.iterator();
            while (it.hasNext()) {
                ((wd1) it.next()).cancel();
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
        for (ey4 ey4Var : this.c.A()) {
            if (ey4Var != null) {
                ey4Var.Y = true;
                if (z) {
                    ey4Var.P.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (ey4 ey4Var : this.c.A()) {
            if (ey4Var != null && z) {
                ey4Var.P.n(true);
            }
        }
    }

    public final void o() {
        ArrayList x = this.c.x();
        int size = x.size();
        int i = 0;
        while (i < size) {
            Object obj = x.get(i);
            i++;
            ey4 ey4Var = (ey4) obj;
            if (ey4Var != null) {
                ey4Var.u();
                ey4Var.P.o();
            }
        }
    }

    public final boolean p() {
        boolean z;
        if (this.v >= 1) {
            for (ey4 ey4Var : this.c.A()) {
                if (ey4Var != null) {
                    if (!ey4Var.U) {
                        z = ey4Var.P.p();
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
            for (ey4 ey4Var : this.c.A()) {
                if (ey4Var != null && !ey4Var.U) {
                    ey4Var.P.q();
                }
            }
        }
    }

    public final void r(ey4 ey4Var) {
        if (ey4Var != null) {
            if (ey4Var == this.c.r(ey4Var.e)) {
                ey4Var.N.getClass();
                boolean O = O(ey4Var);
                Boolean bool = ey4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    ey4Var.s = Boolean.valueOf(O);
                    iz4 iz4Var = ey4Var.P;
                    iz4Var.h0();
                    iz4Var.r(iz4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (ey4 ey4Var : this.c.A()) {
            if (ey4Var != null && z) {
                ey4Var.P.s(true);
            }
        }
    }

    public final boolean t() {
        boolean z;
        if (this.v < 1) {
            return false;
        }
        boolean z2 = false;
        for (ey4 ey4Var : this.c.A()) {
            if (ey4Var != null && N(ey4Var)) {
                if (!ey4Var.U) {
                    z = ey4Var.P.t();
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
        ey4 ey4Var = this.y;
        if (ey4Var != null) {
            sb.append(ey4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            gy4 gy4Var = this.w;
            if (gy4Var != null) {
                sb.append(gy4Var.getClass().getSimpleName());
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
            for (uz4 uz4Var : ((HashMap) this.c.c).values()) {
                if (uz4Var != null) {
                    uz4Var.e = i;
                }
            }
            Q(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((ri3) it.next()).c();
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
        String q = rl4.q(str, "    ");
        qra qraVar = this.c;
        ArrayList arrayList = (ArrayList) qraVar.b;
        String q2 = rl4.q(str, "    ");
        HashMap hashMap = (HashMap) qraVar.c;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (uz4 uz4Var : hashMap.values()) {
                printWriter.print(str);
                if (uz4Var != null) {
                    ey4 ey4Var = uz4Var.c;
                    printWriter.println(ey4Var);
                    ey4Var.i(q2, fileDescriptor, printWriter, strArr);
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
                printWriter.println(((ey4) arrayList.get(i)).toString());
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
                printWriter.println(((ey4) this.e.get(i2)).toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                eg0 eg0Var = (eg0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(eg0Var.toString());
                eg0Var.g(q, printWriter, true);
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
                    printWriter.println((ez4) this.a.get(i4));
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
            ((ri3) it.next()).c();
        }
    }

    public final void y(ez4 ez4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    w5c.h("FragmentManager has been destroyed");
                    return;
                } else {
                    w5c.h("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (P()) {
                w5c.h("Can not perform this action after onSaveInstanceState");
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
            this.a.add(ez4Var);
            Z();
        }
    }

    public final void z(boolean z) {
        if (!this.b) {
            if (this.w == null) {
                if (this.J) {
                    w5c.h("FragmentManager has been destroyed");
                    return;
                } else {
                    w5c.h("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (Looper.myLooper() == this.w.c.getLooper()) {
                if (!z && P()) {
                    w5c.h("Can not perform this action after onSaveInstanceState");
                    return;
                } else if (this.L == null) {
                    this.L = new ArrayList();
                    this.M = new ArrayList();
                    return;
                } else {
                    return;
                }
            } else {
                w5c.h("Must be called from main thread of fragment host");
                return;
            }
        }
        w5c.h("FragmentManager is already executing transactions");
    }
}
