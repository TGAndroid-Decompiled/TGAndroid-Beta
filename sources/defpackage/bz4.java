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
public abstract class bz4 {
    public final vy4 A;
    public final sr5 B;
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
    public ez4 O;
    public final u04 P;
    public boolean b;
    public ArrayList e;
    public a88 g;
    public final ArrayList n;
    public final us4 o;
    public final CopyOnWriteArrayList p;
    public final sy4 q;
    public final sy4 r;
    public final sy4 s;
    public final sy4 t;
    public final uy4 u;
    public int v;
    public ay4 w;
    public evg x;
    public yx4 y;
    public yx4 z;
    public final ArrayList a = new ArrayList();
    public final ira c = new ira((byte) 6);
    public ArrayList d = new ArrayList();
    public final ry4 f = new ry4(this);
    public cg0 h = null;
    public boolean i = false;
    public final ty4 j = new ty4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    public bz4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new us4(this);
        this.p = new CopyOnWriteArrayList();
        this.q = new gy2(this) {
            public final bz4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                bz4 bz4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (bz4Var.M()) {
                            bz4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (bz4Var.M() && num.intValue() == 80) {
                            bz4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        sw7 sw7Var = (sw7) obj;
                        if (bz4Var.M()) {
                            boolean z = sw7Var.a;
                            bz4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        mu8 mu8Var = (mu8) obj;
                        if (bz4Var.M()) {
                            boolean z2 = mu8Var.a;
                            bz4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.r = new gy2(this) {
            public final bz4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                bz4 bz4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (bz4Var.M()) {
                            bz4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (bz4Var.M() && num.intValue() == 80) {
                            bz4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        sw7 sw7Var = (sw7) obj;
                        if (bz4Var.M()) {
                            boolean z = sw7Var.a;
                            bz4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        mu8 mu8Var = (mu8) obj;
                        if (bz4Var.M()) {
                            boolean z2 = mu8Var.a;
                            bz4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.s = new gy2(this) {
            public final bz4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                bz4 bz4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (bz4Var.M()) {
                            bz4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (bz4Var.M() && num.intValue() == 80) {
                            bz4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        sw7 sw7Var = (sw7) obj;
                        if (bz4Var.M()) {
                            boolean z = sw7Var.a;
                            bz4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        mu8 mu8Var = (mu8) obj;
                        if (bz4Var.M()) {
                            boolean z2 = mu8Var.a;
                            bz4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.t = new gy2(this) {
            public final bz4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                bz4 bz4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (bz4Var.M()) {
                            bz4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (bz4Var.M() && num.intValue() == 80) {
                            bz4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        sw7 sw7Var = (sw7) obj;
                        if (bz4Var.M()) {
                            boolean z = sw7Var.a;
                            bz4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        mu8 mu8Var = (mu8) obj;
                        if (bz4Var.M()) {
                            boolean z2 = mu8Var.a;
                            bz4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.u = new uy4(this);
        this.v = -1;
        this.A = new vy4(this);
        this.B = new Object();
        this.F = new ArrayDeque();
        this.P = new u04(this, (byte) 10);
    }

    public static HashSet F(cg0 cg0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < cg0Var.a.size(); i++) {
            yx4 yx4Var = ((rz4) cg0Var.a.get(i)).b;
            if (yx4Var != null && cg0Var.g) {
                hashSet.add(yx4Var);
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

    public static boolean L(yx4 yx4Var) {
        ArrayList s = yx4Var.P.c.s();
        int size = s.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = s.get(i);
            i++;
            yx4 yx4Var2 = (yx4) obj;
            if (yx4Var2 != null) {
                z = L(yx4Var2);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(yx4 yx4Var) {
        if (yx4Var != null) {
            if (yx4Var.X) {
                if (yx4Var.N == null || N(yx4Var.Q)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean O(yx4 yx4Var) {
        if (yx4Var != null) {
            bz4 bz4Var = yx4Var.N;
            if (yx4Var == bz4Var.z && O(bz4Var.y)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void e0(yx4 yx4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + yx4Var);
        }
        if (yx4Var.U) {
            yx4Var.U = false;
            yx4Var.d0 = !yx4Var.d0;
        }
    }

    public final boolean A(boolean z) {
        boolean z2;
        cg0 cg0Var;
        z(z);
        if (!this.i && (cg0Var = this.h) != null) {
            cg0Var.r = false;
            cg0Var.d();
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
                yx4 yx4Var = ((rz4) obj).b;
                if (yx4Var != null) {
                    yx4Var.y = false;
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
                        z2 |= ((yy4) this.a.get(i2)).a(arrayList2, arrayList3);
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
        ira iraVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((cg0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(iraVar.t());
        yx4 yx4Var = this.z;
        int i6 = i;
        boolean z5 = false;
        while (i6 < i2) {
            cg0 cg0Var = (cg0) arrayList.get(i6);
            boolean booleanValue = ((Boolean) arrayList2.get(i6)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (!booleanValue) {
                ArrayList arrayList6 = cg0Var.a;
                int i7 = 0;
                while (i7 < arrayList6.size()) {
                    rz4 rz4Var = (rz4) arrayList6.get(i7);
                    boolean z6 = z4;
                    int i8 = rz4Var.a;
                    int i9 = i6;
                    int i10 = 1;
                    if (i8 != 1) {
                        z3 = z5;
                        if (i8 != 2) {
                            if (i8 != 3 && i8 != 6) {
                                if (i8 != 7) {
                                    if (i8 == 8) {
                                        arrayList6.add(i7, new rz4(9, yx4Var, 0));
                                        rz4Var.c = true;
                                        i7++;
                                        yx4Var = rz4Var.b;
                                    }
                                } else {
                                    i10 = 1;
                                }
                            } else {
                                arrayList5.remove(rz4Var.b);
                                yx4 yx4Var2 = rz4Var.b;
                                if (yx4Var2 == yx4Var) {
                                    arrayList6.add(i7, new rz4(9, yx4Var2));
                                    i7++;
                                    yx4Var = null;
                                }
                            }
                            i10 = 1;
                        } else {
                            yx4 yx4Var3 = rz4Var.b;
                            int i11 = yx4Var3.S;
                            int size = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size >= 0) {
                                int i12 = size;
                                yx4 yx4Var4 = (yx4) arrayList5.get(size);
                                if (yx4Var4.S == i11) {
                                    if (yx4Var4 == yx4Var3) {
                                        i4 = i11;
                                        z7 = true;
                                    } else {
                                        if (yx4Var4 == yx4Var) {
                                            i4 = i11;
                                            arrayList6.add(i7, new rz4(9, yx4Var4, 0));
                                            i7++;
                                            i5 = 0;
                                            yx4Var = null;
                                        } else {
                                            i4 = i11;
                                            i5 = 0;
                                        }
                                        rz4 rz4Var2 = new rz4(3, yx4Var4, i5);
                                        rz4Var2.d = rz4Var.d;
                                        rz4Var2.f = rz4Var.f;
                                        rz4Var2.e = rz4Var.e;
                                        rz4Var2.g = rz4Var.g;
                                        arrayList6.add(i7, rz4Var2);
                                        arrayList5.remove(yx4Var4);
                                        i7++;
                                        yx4Var = yx4Var;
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
                                rz4Var.a = 1;
                                rz4Var.c = true;
                                arrayList5.add(yx4Var3);
                            }
                        }
                        i7 += i10;
                        z4 = z6;
                        i6 = i9;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(rz4Var.b);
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
                ArrayList arrayList7 = cg0Var.a;
                int size2 = arrayList7.size() - 1;
                while (size2 >= 0) {
                    rz4 rz4Var3 = (rz4) arrayList7.get(size2);
                    int i14 = rz4Var3.a;
                    if (i14 != i13) {
                        if (i14 != 3) {
                            switch (i14) {
                                case 8:
                                    yx4Var = null;
                                    break;
                                case 9:
                                    yx4Var = rz4Var3.b;
                                    break;
                                case 10:
                                    rz4Var3.i = rz4Var3.h;
                                    break;
                            }
                            size2--;
                            i13 = 1;
                        }
                        arrayList5.add(rz4Var3.b);
                        size2--;
                        i13 = 1;
                    }
                    arrayList5.remove(rz4Var3.b);
                    size2--;
                    i13 = 1;
                }
            }
            if (!z2 && !cg0Var.g) {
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
                ArrayList arrayList8 = ((cg0) arrayList.get(i15)).a;
                int size3 = arrayList8.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj = arrayList8.get(i16);
                    i16++;
                    yx4 yx4Var5 = ((rz4) obj).b;
                    if (yx4Var5 != null && yx4Var5.N != null) {
                        iraVar.y(g(yx4Var5));
                    }
                }
            }
        }
        String str2 = "Unknown cmd: ";
        int i17 = i;
        while (i17 < i2) {
            cg0 cg0Var2 = (cg0) arrayList.get(i17);
            if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                cg0Var2.c(-1);
                bz4 bz4Var = cg0Var2.q;
                ArrayList arrayList9 = cg0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    rz4 rz4Var4 = (rz4) arrayList9.get(size4);
                    yx4 yx4Var6 = rz4Var4.b;
                    if (yx4Var6 != null) {
                        if (yx4Var6.c0 != null) {
                            yx4Var6.j().a = z10;
                        }
                        int i18 = cg0Var2.f;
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
                        if (yx4Var6.c0 != null || c != 0) {
                            yx4Var6.j();
                            yx4Var6.c0.getClass();
                        }
                        yx4Var6.j();
                        yx4Var6.c0.getClass();
                    }
                    switch (rz4Var4.a) {
                        case 1:
                            yx4Var6.M(rz4Var4.d, rz4Var4.e, rz4Var4.f, rz4Var4.g);
                            z10 = true;
                            bz4Var.a0(yx4Var6, true);
                            bz4Var.V(yx4Var6);
                            break;
                        case 2:
                        default:
                            bt7.i(rz4Var4.a, str2);
                            return;
                        case 3:
                            yx4Var6.M(rz4Var4.d, rz4Var4.e, rz4Var4.f, rz4Var4.g);
                            bz4Var.a(yx4Var6);
                            z10 = true;
                            break;
                        case 4:
                            yx4Var6.M(rz4Var4.d, rz4Var4.e, rz4Var4.f, rz4Var4.g);
                            bz4Var.getClass();
                            e0(yx4Var6);
                            z10 = true;
                            break;
                        case 5:
                            yx4Var6.M(rz4Var4.d, rz4Var4.e, rz4Var4.f, rz4Var4.g);
                            bz4Var.a0(yx4Var6, true);
                            bz4Var.J(yx4Var6);
                            z10 = true;
                            break;
                        case 6:
                            yx4Var6.M(rz4Var4.d, rz4Var4.e, rz4Var4.f, rz4Var4.g);
                            bz4Var.c(yx4Var6);
                            z10 = true;
                            break;
                        case 7:
                            yx4Var6.M(rz4Var4.d, rz4Var4.e, rz4Var4.f, rz4Var4.g);
                            bz4Var.a0(yx4Var6, true);
                            bz4Var.h(yx4Var6);
                            z10 = true;
                            break;
                        case 8:
                            bz4Var.c0(null);
                            z10 = true;
                            break;
                        case 9:
                            bz4Var.c0(yx4Var6);
                            z10 = true;
                            break;
                        case 10:
                            rz4Var4.i = yx4Var6.g0;
                            bz4Var.b0(yx4Var6, rz4Var4.h);
                            z10 = true;
                            break;
                    }
                }
                continue;
            } else {
                cg0Var2.c(1);
                bz4 bz4Var2 = cg0Var2.q;
                ArrayList arrayList10 = cg0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    rz4 rz4Var5 = (rz4) arrayList10.get(i19);
                    yx4 yx4Var7 = rz4Var5.b;
                    if (yx4Var7 != null) {
                        if (yx4Var7.c0 != null) {
                            yx4Var7.j().a = false;
                        }
                        int i20 = cg0Var2.f;
                        if (yx4Var7.c0 != null || i20 != 0) {
                            yx4Var7.j();
                            yx4Var7.c0.getClass();
                        }
                        yx4Var7.j();
                        yx4Var7.c0.getClass();
                    }
                    switch (rz4Var5.a) {
                        case 1:
                            str = str2;
                            yx4Var7.M(rz4Var5.d, rz4Var5.e, rz4Var5.f, rz4Var5.g);
                            bz4Var2.a0(yx4Var7, false);
                            bz4Var2.a(yx4Var7);
                            break;
                        case 2:
                        default:
                            bt7.i(rz4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            yx4Var7.M(rz4Var5.d, rz4Var5.e, rz4Var5.f, rz4Var5.g);
                            bz4Var2.V(yx4Var7);
                            break;
                        case 4:
                            str = str2;
                            yx4Var7.M(rz4Var5.d, rz4Var5.e, rz4Var5.f, rz4Var5.g);
                            bz4Var2.J(yx4Var7);
                            break;
                        case 5:
                            str = str2;
                            yx4Var7.M(rz4Var5.d, rz4Var5.e, rz4Var5.f, rz4Var5.g);
                            bz4Var2.a0(yx4Var7, false);
                            e0(yx4Var7);
                            break;
                        case 6:
                            str = str2;
                            yx4Var7.M(rz4Var5.d, rz4Var5.e, rz4Var5.f, rz4Var5.g);
                            bz4Var2.h(yx4Var7);
                            break;
                        case 7:
                            str = str2;
                            yx4Var7.M(rz4Var5.d, rz4Var5.e, rz4Var5.f, rz4Var5.g);
                            bz4Var2.a0(yx4Var7, false);
                            bz4Var2.c(yx4Var7);
                            break;
                        case 8:
                            bz4Var2.c0(yx4Var7);
                            str = str2;
                            break;
                        case 9:
                            bz4Var2.c0(null);
                            str = str2;
                            break;
                        case 10:
                            rz4Var5.h = yx4Var7.g0;
                            bz4Var2.b0(yx4Var7, rz4Var5.i);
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
                linkedHashSet.addAll(F((cg0) obj2));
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
                            yx4 yx4Var8 = (yx4) it.next();
                            throw null;
                        }
                    } else {
                        zwd.f();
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
                            yx4 yx4Var9 = (yx4) it2.next();
                            throw null;
                        }
                    } else {
                        zwd.f();
                        return;
                    }
                }
            }
        }
        for (int i24 = i; i24 < i2; i24++) {
            cg0 cg0Var3 = (cg0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = cg0Var3.a.size() - 1; size9 >= 0; size9--) {
                    yx4 yx4Var10 = ((rz4) cg0Var3.a.get(size9)).b;
                    if (yx4Var10 != null) {
                        g(yx4Var10).j();
                    }
                }
            } else {
                ArrayList arrayList11 = cg0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    yx4 yx4Var11 = ((rz4) obj5).b;
                    if (yx4Var11 != null) {
                        g(yx4Var11).j();
                    }
                }
            }
        }
        Q(this.v, true);
        int i26 = i;
        Iterator it3 = f(i26, i2, arrayList).iterator();
        while (it3.hasNext()) {
            ii3 ii3Var = (ii3) it3.next();
            ii3Var.e = booleanValue2;
            synchronized (ii3Var.b) {
                ii3Var.e();
                ArrayList arrayList12 = ii3Var.b;
                ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                if (listIterator.hasPrevious()) {
                    t7b t7bVar = (t7b) listIterator.previous();
                    throw null;
                }
            }
            ii3Var.b();
        }
        while (i26 < i2) {
            cg0 cg0Var4 = (cg0) arrayList.get(i26);
            if (((Boolean) arrayList2.get(i26)).booleanValue() && cg0Var4.s >= 0) {
                cg0Var4.s = -1;
            }
            if (cg0Var4.p != null) {
                for (int i27 = 0; i27 < cg0Var4.p.size(); i27++) {
                    ((Runnable) cg0Var4.p.get(i27)).run();
                }
                cg0Var4.p = null;
            }
            i26++;
        }
        if (z9 && arrayList3.size() > 0) {
            arrayList3.get(0).getClass();
            zwd.f();
        }
    }

    public final yx4 C(int i) {
        ira iraVar = this.c;
        ArrayList arrayList = (ArrayList) iraVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            yx4 yx4Var = (yx4) arrayList.get(size);
            if (yx4Var != null && yx4Var.R == i) {
                return yx4Var;
            }
        }
        for (oz4 oz4Var : ((HashMap) iraVar.c).values()) {
            if (oz4Var != null) {
                yx4 yx4Var2 = oz4Var.c;
                if (yx4Var2.R == i) {
                    return yx4Var2;
                }
            }
        }
        return null;
    }

    public final yx4 D(String str) {
        ira iraVar = this.c;
        ArrayList arrayList = (ArrayList) iraVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            yx4 yx4Var = (yx4) arrayList.get(size);
            if (yx4Var != null && str.equals(yx4Var.T)) {
                return yx4Var;
            }
        }
        for (oz4 oz4Var : ((HashMap) iraVar.c).values()) {
            if (oz4Var != null) {
                yx4 yx4Var2 = oz4Var.c;
                if (str.equals(yx4Var2.T)) {
                    return yx4Var2;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((ii3) it.next()).getClass();
        }
    }

    public final ViewGroup G(yx4 yx4Var) {
        ViewGroup viewGroup = yx4Var.Z;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (yx4Var.S > 0 && this.x.c()) {
            View b = this.x.b(yx4Var.S);
            if (b instanceof ViewGroup) {
                return (ViewGroup) b;
            }
            return null;
        }
        return null;
    }

    public final vy4 H() {
        yx4 yx4Var = this.y;
        if (yx4Var != null) {
            return yx4Var.N.H();
        }
        return this.A;
    }

    public final sr5 I() {
        yx4 yx4Var = this.y;
        if (yx4Var != null) {
            return yx4Var.N.I();
        }
        return this.B;
    }

    public final void J(yx4 yx4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + yx4Var);
        }
        if (!yx4Var.U) {
            yx4Var.U = true;
            yx4Var.d0 = !yx4Var.d0;
            d0(yx4Var);
        }
    }

    public final boolean M() {
        yx4 yx4Var = this.y;
        if (yx4Var == null) {
            return true;
        }
        if (yx4Var.t() && this.y.p().M()) {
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
        ay4 ay4Var;
        if (this.w == null && i != -1) {
            dld.b("No activity");
        } else if (z || i != this.v) {
            this.v = i;
            ira iraVar = this.c;
            HashMap hashMap = (HashMap) iraVar.c;
            ArrayList arrayList = (ArrayList) iraVar.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                oz4 oz4Var = (oz4) hashMap.get(((yx4) obj).e);
                if (oz4Var != null) {
                    oz4Var.j();
                }
            }
            for (oz4 oz4Var2 : hashMap.values()) {
                if (oz4Var2 != null) {
                    oz4Var2.j();
                    yx4 yx4Var = oz4Var2.c;
                    if (yx4Var.x && !yx4Var.v()) {
                        iraVar.z(oz4Var2);
                    }
                }
            }
            f0();
            if (this.G && (ay4Var = this.w) != null && this.v == 7) {
                ay4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (yx4 yx4Var : this.c.t()) {
                if (yx4Var != null) {
                    yx4Var.P.R();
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
        yx4 yx4Var = this.z;
        if (yx4Var != null && i < 0 && yx4Var.l().S()) {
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
                        cg0 cg0Var = (cg0) this.d.get(size);
                        if (i < 0 || i != cg0Var.s) {
                            size--;
                        } else if (z) {
                            i3 = size;
                            while (i3 > 0) {
                                cg0 cg0Var2 = (cg0) this.d.get(i3 - 1);
                                if (i < 0 || i != cg0Var2.s) {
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
            arrayList.add((cg0) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void V(yx4 yx4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + yx4Var + " nesting=" + yx4Var.M);
        }
        boolean v = yx4Var.v();
        if (yx4Var.V && v) {
            return;
        }
        ira iraVar = this.c;
        synchronized (((ArrayList) iraVar.b)) {
            ((ArrayList) iraVar.b).remove(yx4Var);
        }
        yx4Var.w = false;
        if (L(yx4Var)) {
            this.G = true;
        }
        yx4Var.x = true;
        d0(yx4Var);
    }

    public final void W(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    if (!((cg0) arrayList.get(i)).o) {
                        if (i2 != i) {
                            B(arrayList, arrayList2, i2, i);
                        }
                        i2 = i + 1;
                        if (((Boolean) arrayList2.get(i)).booleanValue()) {
                            while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((cg0) arrayList.get(i2)).o) {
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
            dld.b("Internal error with the back stack records");
        }
    }

    public final void X(Bundle bundle) {
        us4 us4Var;
        int i;
        boolean z;
        int i2;
        Bundle bundle2;
        oz4 oz4Var;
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
        ira iraVar = this.c;
        HashMap hashMap2 = (HashMap) iraVar.d;
        HashMap hashMap3 = (HashMap) iraVar.c;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        dz4 dz4Var = (dz4) bundle.getParcelable("state");
        if (dz4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = dz4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            us4Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle G = iraVar.G((String) obj, null);
            if (G != null) {
                yx4 yx4Var = (yx4) this.O.b.get(((nz4) G.getParcelable("state")).b);
                if (yx4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + yx4Var);
                    } else {
                        i2 = 2;
                    }
                    oz4Var = new oz4(us4Var, iraVar, yx4Var, G);
                    bundle2 = G;
                } else {
                    i2 = 2;
                    bundle2 = G;
                    oz4Var = new oz4(this.o, this.c, this.w.b.getClassLoader(), H(), G);
                }
                yx4 yx4Var2 = oz4Var.c;
                yx4Var2.b = bundle2;
                yx4Var2.N = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + yx4Var2.e + "): " + yx4Var2);
                }
                oz4Var.l(this.w.b.getClassLoader());
                iraVar.y(oz4Var);
                oz4Var.e = this.v;
            }
        }
        ez4 ez4Var = this.O;
        ez4Var.getClass();
        ArrayList arrayList2 = new ArrayList(ez4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            yx4 yx4Var3 = (yx4) obj2;
            if (hashMap3.get(yx4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + yx4Var3 + " that was not found in the set of active Fragments " + dz4Var.a);
                }
                this.O.f(yx4Var3);
                yx4Var3.N = this;
                oz4 oz4Var2 = new oz4(us4Var, iraVar, yx4Var3);
                oz4Var2.e = 1;
                oz4Var2.j();
                yx4Var3.x = true;
                oz4Var2.j();
            }
        }
        ArrayList arrayList3 = dz4Var.b;
        ((ArrayList) iraVar.b).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                yx4 p = iraVar.p(str3);
                if (p != null) {
                    if (K(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + p);
                    }
                    iraVar.b(p);
                } else {
                    dld.b(qz6.n("No instantiated fragment for (", str3, ")"));
                    return;
                }
            }
        }
        if (dz4Var.c != null) {
            this.d = new ArrayList(dz4Var.c.length);
            int i6 = 0;
            while (true) {
                dg0[] dg0VarArr = dz4Var.c;
                if (i6 >= dg0VarArr.length) {
                    break;
                }
                dg0 dg0Var = dg0VarArr[i6];
                ArrayList arrayList4 = dg0Var.b;
                cg0 cg0Var = new cg0(this);
                int[] iArr = dg0Var.a;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    ?? obj4 = new Object();
                    int i9 = i7 + 1;
                    obj4.a = iArr[i7];
                    if (K(2)) {
                        Log.v("FragmentManager", "Instantiate " + cg0Var + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    obj4.h = wf6.values()[dg0Var.c[i8]];
                    obj4.i = wf6.values()[dg0Var.d[i8]];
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
                    cg0Var.b = i11;
                    cg0Var.c = i12;
                    cg0Var.d = i14;
                    cg0Var.e = i15;
                    cg0Var.b(obj4);
                    i8++;
                    iArr = iArr2;
                }
                cg0Var.f = dg0Var.e;
                cg0Var.h = dg0Var.f;
                cg0Var.g = true;
                cg0Var.i = dg0Var.n;
                cg0Var.j = dg0Var.r;
                cg0Var.k = dg0Var.s;
                cg0Var.l = dg0Var.w;
                cg0Var.m = dg0Var.x;
                cg0Var.n = dg0Var.y;
                cg0Var.o = dg0Var.H;
                cg0Var.s = dg0Var.h;
                for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                    String str4 = (String) arrayList4.get(i16);
                    if (str4 != null) {
                        ((rz4) cg0Var.a.get(i16)).b = iraVar.p(str4);
                    }
                }
                cg0Var.c(1);
                if (K(2)) {
                    StringBuilder l = ayb.l(i6, "restoreAllState: back stack #", " (index ");
                    l.append(cg0Var.s);
                    l.append("): ");
                    l.append(cg0Var);
                    Log.v("FragmentManager", l.toString());
                    PrintWriter printWriter = new PrintWriter(new jr6());
                    cg0Var.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(cg0Var);
                i6++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = new ArrayList();
        }
        this.k.set(dz4Var.d);
        String str5 = dz4Var.e;
        if (str5 != null) {
            yx4 p2 = iraVar.p(str5);
            this.z = p2;
            r(p2);
        }
        ArrayList arrayList5 = dz4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (eg0) dz4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(dz4Var.n);
    }

    public final Bundle Y() {
        int i;
        ArrayList arrayList;
        dg0[] dg0VarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        E();
        x();
        A(true);
        this.H = true;
        this.O.g = true;
        ira iraVar = this.c;
        iraVar.getClass();
        HashMap hashMap = (HashMap) iraVar.c;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            oz4 oz4Var = (oz4) it.next();
            if (oz4Var != null) {
                yx4 yx4Var = oz4Var.c;
                String str = yx4Var.e;
                Bundle bundle3 = new Bundle();
                yx4 yx4Var2 = oz4Var.c;
                if (yx4Var2.a == -1 && (bundle = yx4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new nz4(yx4Var2));
                if (yx4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    yx4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    oz4Var.a.L(yx4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    yx4Var2.k0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = yx4Var2.P.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = yx4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = yx4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = yx4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                iraVar.G(str, bundle3);
                arrayList2.add(yx4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + yx4Var + ": " + yx4Var.b);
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
            ira iraVar2 = this.c;
            synchronized (((ArrayList) iraVar2.b)) {
                if (((ArrayList) iraVar2.b).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) iraVar2.b).size());
                    ArrayList arrayList3 = (ArrayList) iraVar2.b;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        yx4 yx4Var3 = (yx4) obj;
                        arrayList.add(yx4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + yx4Var3.e + "): " + yx4Var3);
                        }
                    }
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                dg0VarArr = new dg0[size2];
                for (i = 0; i < size2; i++) {
                    dg0VarArr[i] = new dg0((cg0) this.d.get(i));
                    if (K(2)) {
                        StringBuilder l = ayb.l(i, "saveAllState: adding back stack #", ": ");
                        l.append(this.d.get(i));
                        Log.v("FragmentManager", l.toString());
                    }
                }
            } else {
                dg0VarArr = null;
            }
            ?? obj2 = new Object();
            obj2.e = null;
            ArrayList arrayList4 = new ArrayList();
            obj2.f = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            obj2.h = arrayList5;
            obj2.a = arrayList2;
            obj2.b = arrayList;
            obj2.c = dg0VarArr;
            obj2.d = this.k.get();
            yx4 yx4Var4 = this.z;
            if (yx4Var4 != null) {
                obj2.e = yx4Var4.e;
            }
            arrayList4.addAll(this.l.keySet());
            arrayList5.addAll(this.l.values());
            obj2.n = new ArrayList(this.F);
            bundle2.putParcelable("state", obj2);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(w50.i("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(w50.i("fragment_", str3), (Bundle) hashMap2.get(str3));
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

    public final oz4 a(yx4 yx4Var) {
        String str = yx4Var.f0;
        if (str != null) {
            qz4.c(yx4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + yx4Var);
        }
        oz4 g = g(yx4Var);
        yx4Var.N = this;
        ira iraVar = this.c;
        iraVar.y(g);
        if (!yx4Var.V) {
            iraVar.b(yx4Var);
            yx4Var.x = false;
            yx4Var.d0 = false;
            if (L(yx4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(yx4 yx4Var, boolean z) {
        ViewGroup G = G(yx4Var);
        if (G != null && (G instanceof cy4)) {
            ((cy4) G).setDrawDisappearingViewsLast(!z);
        }
    }

    public final void b(ay4 ay4Var, evg evgVar, yx4 yx4Var) {
        ez4 ez4Var;
        String str;
        ay4 ay4Var2;
        if (this.w == null) {
            this.w = ay4Var;
            this.x = evgVar;
            this.y = yx4Var;
            CopyOnWriteArrayList copyOnWriteArrayList = this.p;
            if (yx4Var != 0) {
                copyOnWriteArrayList.add(new wy4(yx4Var));
            } else if (ay4Var != null) {
                copyOnWriteArrayList.add(ay4Var);
            }
            if (this.y != null) {
                h0();
            }
            if (ay4Var != null) {
                a88 p = ay4Var.e.p();
                this.g = p;
                if (yx4Var != 0) {
                    ay4Var2 = yx4Var;
                } else {
                    ay4Var2 = ay4Var;
                }
                p.getClass();
                ty4 ty4Var = this.j;
                ty4Var.getClass();
                hg6 m = ay4Var2.m();
                if (m.b != wf6.a) {
                    ty4Var.b.add(new y78(p, m, ty4Var));
                    p.c();
                    ty4Var.c = new z43(0, p, a88.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
                }
            }
            if (yx4Var != 0) {
                ez4 ez4Var2 = yx4Var.N.O;
                HashMap hashMap = ez4Var2.c;
                ez4Var = (ez4) hashMap.get(yx4Var.e);
                if (ez4Var == null) {
                    ez4Var = new ez4(ez4Var2.e);
                    hashMap.put(yx4Var.e, ez4Var);
                }
                this.O = ez4Var;
            } else if (ay4Var != null) {
                ez4Var = (ez4) new qs8(ay4Var.e.f(), ez4.h).V0(ez4.class);
                this.O = ez4Var;
            } else {
                ez4Var = new ez4(false);
                this.O = ez4Var;
            }
            ez4Var.g = P();
            this.c.e = this.O;
            ay4 ay4Var3 = this.w;
            if (ay4Var3 != null && yx4Var == 0) {
                nq g = ay4Var3.g();
                g.f("android:support:fragments", new su2(this, (byte) 2));
                Bundle c = g.c("android:support:fragments");
                if (c != null) {
                    X(c);
                }
            }
            ay4 ay4Var4 = this.w;
            if (ay4Var4 != null) {
                uu2 uu2Var = ay4Var4.e.x;
                if (yx4Var != 0) {
                    str = w50.k(new StringBuilder(), yx4Var.e, ":");
                } else {
                    str = "";
                }
                String concat = "FragmentManager:".concat(str);
                this.C = uu2Var.c(concat.concat("StartActivityForResult"), new w9((byte) 1), new hk3(this, (byte) 9));
                this.D = uu2Var.c(concat.concat("StartIntentSenderForResult"), new w9((byte) 3), new bl3(this, (byte) 6));
                this.E = uu2Var.c(concat.concat("RequestPermissions"), new w9((byte) 0), new xv6(this));
            }
            ay4 ay4Var5 = this.w;
            if (ay4Var5 != null) {
                ay4Var5.e.o(this.q);
            }
            ay4 ay4Var6 = this.w;
            if (ay4Var6 != null) {
                ay4Var6.e.H.add(this.r);
            }
            ay4 ay4Var7 = this.w;
            if (ay4Var7 != null) {
                ay4Var7.e.J.add(this.s);
            }
            ay4 ay4Var8 = this.w;
            if (ay4Var8 != null) {
                ay4Var8.e.K.add(this.t);
            }
            ay4 ay4Var9 = this.w;
            if (ay4Var9 != null && yx4Var == 0) {
                t63 t63Var = ay4Var9.e.c;
                ((CopyOnWriteArrayList) t63Var.c).add(this.u);
                ((Runnable) t63Var.b).run();
                return;
            }
            return;
        }
        dld.b("Already attached");
    }

    public final void b0(yx4 yx4Var, wf6 wf6Var) {
        if (yx4Var == this.c.p(yx4Var.e) && (yx4Var.O == null || yx4Var.N == this)) {
            yx4Var.g0 = wf6Var;
        } else {
            uz1.e("Fragment ", yx4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(yx4 yx4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + yx4Var);
        }
        if (yx4Var.V) {
            yx4Var.V = false;
            if (!yx4Var.w) {
                this.c.b(yx4Var);
                if (K(2)) {
                    Log.v("FragmentManager", "add from attach: " + yx4Var);
                }
                if (L(yx4Var)) {
                    this.G = true;
                }
            }
        }
    }

    public final void c0(yx4 yx4Var) {
        if (yx4Var != null) {
            if (yx4Var != this.c.p(yx4Var.e) || (yx4Var.O != null && yx4Var.N != this)) {
                uz1.e("Fragment ", yx4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        yx4 yx4Var2 = this.z;
        this.z = yx4Var;
        r(yx4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(yx4 yx4Var) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup G = G(yx4Var);
        if (G != null) {
            xx4 xx4Var = yx4Var.c0;
            boolean z = false;
            if (xx4Var == null) {
                i = 0;
            } else {
                i = xx4Var.b;
            }
            if (xx4Var == null) {
                i2 = 0;
            } else {
                i2 = xx4Var.c;
            }
            int i5 = i2 + i;
            if (xx4Var == null) {
                i3 = 0;
            } else {
                i3 = xx4Var.d;
            }
            int i6 = i3 + i5;
            if (xx4Var == null) {
                i4 = 0;
            } else {
                i4 = xx4Var.e;
            }
            if (i4 + i6 > 0) {
                if (G.getTag(2131296735) == null) {
                    G.setTag(2131296735, yx4Var);
                }
                yx4 yx4Var2 = (yx4) G.getTag(2131296735);
                xx4 xx4Var2 = yx4Var.c0;
                if (xx4Var2 != null) {
                    z = xx4Var2.a;
                }
                if (yx4Var2.c0 != null) {
                    yx4Var2.j().a = z;
                }
            }
        }
    }

    public final HashSet e() {
        ii3 ii3Var;
        HashSet hashSet = new HashSet();
        ArrayList r = this.c.r();
        int size = r.size();
        int i = 0;
        while (i < size) {
            Object obj = r.get(i);
            i++;
            ViewGroup viewGroup = ((oz4) obj).c.Z;
            if (viewGroup != null) {
                I().getClass();
                Object tag = viewGroup.getTag(2131296663);
                if (tag instanceof ii3) {
                    ii3Var = (ii3) tag;
                } else {
                    ii3Var = new ii3(viewGroup);
                    viewGroup.setTag(2131296663, ii3Var);
                }
                hashSet.add(ii3Var);
            }
        }
        return hashSet;
    }

    public final HashSet f(int i, int i2, ArrayList arrayList) {
        ViewGroup viewGroup;
        ii3 ii3Var;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((cg0) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                yx4 yx4Var = ((rz4) obj).b;
                if (yx4Var != null && (viewGroup = yx4Var.Z) != null) {
                    I().getClass();
                    Object tag = viewGroup.getTag(2131296663);
                    if (tag instanceof ii3) {
                        ii3Var = (ii3) tag;
                    } else {
                        ii3Var = new ii3(viewGroup);
                        viewGroup.setTag(2131296663, ii3Var);
                    }
                    hashSet.add(ii3Var);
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
            oz4 oz4Var = (oz4) obj;
            yx4 yx4Var = oz4Var.c;
            if (yx4Var.a0) {
                if (this.b) {
                    this.K = true;
                } else {
                    yx4Var.a0 = false;
                    oz4Var.j();
                }
            }
        }
    }

    public final oz4 g(yx4 yx4Var) {
        String str = yx4Var.e;
        ira iraVar = this.c;
        oz4 oz4Var = (oz4) ((HashMap) iraVar.c).get(str);
        if (oz4Var != null) {
            return oz4Var;
        }
        oz4 oz4Var2 = new oz4(this.o, iraVar, yx4Var);
        oz4Var2.l(this.w.b.getClassLoader());
        oz4Var2.e = this.v;
        return oz4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new jr6());
        ay4 ay4Var = this.w;
        if (ay4Var != null) {
            try {
                ay4Var.e.dump("  ", null, printWriter, new String[0]);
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

    public final void h(yx4 yx4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + yx4Var);
        }
        if (!yx4Var.V) {
            yx4Var.V = true;
            if (yx4Var.w) {
                if (K(2)) {
                    Log.v("FragmentManager", "remove from detach: " + yx4Var);
                }
                ira iraVar = this.c;
                synchronized (((ArrayList) iraVar.b)) {
                    ((ArrayList) iraVar.b).remove(yx4Var);
                }
                yx4Var.w = false;
                if (L(yx4Var)) {
                    this.G = true;
                }
                d0(yx4Var);
            }
        }
    }

    public final void h0() {
        int i;
        synchronized (this.a) {
            boolean z = true;
            if (!this.a.isEmpty()) {
                ty4 ty4Var = this.j;
                ty4Var.a = true;
                u05 u05Var = ty4Var.c;
                if (u05Var != null) {
                    u05Var.invoke();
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
            ty4 ty4Var2 = this.j;
            ty4Var2.a = z;
            u05 u05Var2 = ty4Var2.c;
            if (u05Var2 != null) {
                u05Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (yx4 yx4Var : this.c.t()) {
            if (yx4Var != null) {
                yx4Var.onConfigurationChanged(configuration);
                if (z) {
                    yx4Var.P.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        boolean z;
        if (this.v >= 1) {
            for (yx4 yx4Var : this.c.t()) {
                if (yx4Var != null) {
                    if (!yx4Var.U) {
                        z = yx4Var.P.j();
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
        for (yx4 yx4Var : this.c.t()) {
            if (yx4Var != null && N(yx4Var)) {
                if (!yx4Var.U) {
                    z = yx4Var.P.k();
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(yx4Var);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                yx4 yx4Var2 = (yx4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(yx4Var2)) {
                    yx4Var2.getClass();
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
        ay4 ay4Var = this.w;
        ira iraVar = this.c;
        if (ay4Var != null) {
            z = ((ez4) iraVar.e).f;
        } else {
            Context context = ay4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z) {
            for (eg0 eg0Var : this.l.values()) {
                ArrayList arrayList = eg0Var.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ez4) iraVar.e).d((String) obj, false);
                }
            }
        }
        u(-1);
        ay4 ay4Var2 = this.w;
        if (ay4Var2 != null) {
            ay4Var2.e.H.remove(this.r);
        }
        ay4 ay4Var3 = this.w;
        if (ay4Var3 != null) {
            ay4Var3.e.y.remove(this.q);
        }
        ay4 ay4Var4 = this.w;
        if (ay4Var4 != null) {
            ay4Var4.e.J.remove(this.s);
        }
        ay4 ay4Var5 = this.w;
        if (ay4Var5 != null) {
            ay4Var5.e.K.remove(this.t);
        }
        ay4 ay4Var6 = this.w;
        if (ay4Var6 != null && this.y == null) {
            t63 t63Var = ay4Var6.e.c;
            uy4 uy4Var = this.u;
            ((CopyOnWriteArrayList) t63Var.c).remove(uy4Var);
            if (((HashMap) t63Var.d).remove(uy4Var) == null) {
                ((Runnable) t63Var.b).run();
            } else {
                zwd.f();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it = this.j.b.iterator();
            while (it.hasNext()) {
                ((qd1) it.next()).cancel();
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
        for (yx4 yx4Var : this.c.t()) {
            if (yx4Var != null) {
                yx4Var.Y = true;
                if (z) {
                    yx4Var.P.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (yx4 yx4Var : this.c.t()) {
            if (yx4Var != null && z) {
                yx4Var.P.n(true);
            }
        }
    }

    public final void o() {
        ArrayList s = this.c.s();
        int size = s.size();
        int i = 0;
        while (i < size) {
            Object obj = s.get(i);
            i++;
            yx4 yx4Var = (yx4) obj;
            if (yx4Var != null) {
                yx4Var.u();
                yx4Var.P.o();
            }
        }
    }

    public final boolean p() {
        boolean z;
        if (this.v >= 1) {
            for (yx4 yx4Var : this.c.t()) {
                if (yx4Var != null) {
                    if (!yx4Var.U) {
                        z = yx4Var.P.p();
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
            for (yx4 yx4Var : this.c.t()) {
                if (yx4Var != null && !yx4Var.U) {
                    yx4Var.P.q();
                }
            }
        }
    }

    public final void r(yx4 yx4Var) {
        if (yx4Var != null) {
            if (yx4Var == this.c.p(yx4Var.e)) {
                yx4Var.N.getClass();
                boolean O = O(yx4Var);
                Boolean bool = yx4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    yx4Var.s = Boolean.valueOf(O);
                    cz4 cz4Var = yx4Var.P;
                    cz4Var.h0();
                    cz4Var.r(cz4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (yx4 yx4Var : this.c.t()) {
            if (yx4Var != null && z) {
                yx4Var.P.s(true);
            }
        }
    }

    public final boolean t() {
        boolean z;
        if (this.v < 1) {
            return false;
        }
        boolean z2 = false;
        for (yx4 yx4Var : this.c.t()) {
            if (yx4Var != null && N(yx4Var)) {
                if (!yx4Var.U) {
                    z = yx4Var.P.t();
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
        yx4 yx4Var = this.y;
        if (yx4Var != null) {
            sb.append(yx4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            ay4 ay4Var = this.w;
            if (ay4Var != null) {
                sb.append(ay4Var.getClass().getSimpleName());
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
            for (oz4 oz4Var : ((HashMap) this.c.c).values()) {
                if (oz4Var != null) {
                    oz4Var.e = i;
                }
            }
            Q(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((ii3) it.next()).c();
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
        String q = kl4.q(str, "    ");
        ira iraVar = this.c;
        ArrayList arrayList = (ArrayList) iraVar.b;
        String q2 = kl4.q(str, "    ");
        HashMap hashMap = (HashMap) iraVar.c;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (oz4 oz4Var : hashMap.values()) {
                printWriter.print(str);
                if (oz4Var != null) {
                    yx4 yx4Var = oz4Var.c;
                    printWriter.println(yx4Var);
                    yx4Var.i(q2, fileDescriptor, printWriter, strArr);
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
                printWriter.println(((yx4) arrayList.get(i)).toString());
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
                printWriter.println(((yx4) this.e.get(i2)).toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                cg0 cg0Var = (cg0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(cg0Var.toString());
                cg0Var.g(q, printWriter, true);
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
                    printWriter.println((yy4) this.a.get(i4));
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
            ((ii3) it.next()).c();
        }
    }

    public final void y(yy4 yy4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    dld.b("FragmentManager has been destroyed");
                    return;
                } else {
                    dld.b("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (P()) {
                dld.b("Can not perform this action after onSaveInstanceState");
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
            this.a.add(yy4Var);
            Z();
        }
    }

    public final void z(boolean z) {
        if (!this.b) {
            if (this.w == null) {
                if (this.J) {
                    dld.b("FragmentManager has been destroyed");
                    return;
                } else {
                    dld.b("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (Looper.myLooper() == this.w.c.getLooper()) {
                if (!z && P()) {
                    dld.b("Can not perform this action after onSaveInstanceState");
                    return;
                } else if (this.L == null) {
                    this.L = new ArrayList();
                    this.M = new ArrayList();
                    return;
                } else {
                    return;
                }
            } else {
                dld.b("Must be called from main thread of fragment host");
                return;
            }
        }
        dld.b("FragmentManager is already executing transactions");
    }
}
