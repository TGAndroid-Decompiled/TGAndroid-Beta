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
public abstract class bv4 {
    public final vu4 A;
    public final k1i B;
    public w9 C;
    public w9 D;
    public w9 E;
    public ArrayDeque F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ArrayList L;
    public ArrayList M;
    public ArrayList N;
    public ev4 O;
    public final qu3 P;
    public boolean b;
    public ArrayList e;
    public k08 g;
    public final ArrayList n;
    public final jf4 o;
    public final CopyOnWriteArrayList p;
    public final su4 q;
    public final su4 r;
    public final su4 s;
    public final su4 t;
    public final uu4 u;
    public int v;
    public bu4 w;
    public amh x;
    public zt4 y;
    public zt4 z;
    public final ArrayList a = new ArrayList();
    public final ewf c = new ewf((byte) 6);
    public ArrayList d = new ArrayList();
    public final ru4 f = new ru4(this);
    public jf0 h = null;
    public boolean i = false;
    public final tu4 j = new tu4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    public bv4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new jf4(this);
        this.p = new CopyOnWriteArrayList();
        this.q = new ov2(this) {
            public final bv4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                bv4 bv4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (bv4Var.M()) {
                            bv4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (bv4Var.M() && num.intValue() == 80) {
                            bv4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        op7 op7Var = (op7) obj;
                        if (bv4Var.M()) {
                            boolean z = op7Var.a;
                            bv4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        cm8 cm8Var = (cm8) obj;
                        if (bv4Var.M()) {
                            boolean z2 = cm8Var.a;
                            bv4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.r = new ov2(this) {
            public final bv4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                bv4 bv4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (bv4Var.M()) {
                            bv4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (bv4Var.M() && num.intValue() == 80) {
                            bv4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        op7 op7Var = (op7) obj;
                        if (bv4Var.M()) {
                            boolean z = op7Var.a;
                            bv4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        cm8 cm8Var = (cm8) obj;
                        if (bv4Var.M()) {
                            boolean z2 = cm8Var.a;
                            bv4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.s = new ov2(this) {
            public final bv4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                bv4 bv4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (bv4Var.M()) {
                            bv4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (bv4Var.M() && num.intValue() == 80) {
                            bv4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        op7 op7Var = (op7) obj;
                        if (bv4Var.M()) {
                            boolean z = op7Var.a;
                            bv4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        cm8 cm8Var = (cm8) obj;
                        if (bv4Var.M()) {
                            boolean z2 = cm8Var.a;
                            bv4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.t = new ov2(this) {
            public final bv4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                bv4 bv4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (bv4Var.M()) {
                            bv4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (bv4Var.M() && num.intValue() == 80) {
                            bv4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        op7 op7Var = (op7) obj;
                        if (bv4Var.M()) {
                            boolean z = op7Var.a;
                            bv4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        cm8 cm8Var = (cm8) obj;
                        if (bv4Var.M()) {
                            boolean z2 = cm8Var.a;
                            bv4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.u = new uu4(this);
        this.v = -1;
        this.A = new vu4(this);
        this.B = new k1i((byte) 21);
        this.F = new ArrayDeque();
        this.P = new qu3(this, (byte) 11);
    }

    public static HashSet F(jf0 jf0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < jf0Var.a.size(); i++) {
            zt4 zt4Var = ((rv4) jf0Var.a.get(i)).b;
            if (zt4Var != null && jf0Var.g) {
                hashSet.add(zt4Var);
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

    public static boolean L(zt4 zt4Var) {
        ArrayList r = zt4Var.P.c.r();
        int size = r.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = r.get(i);
            i++;
            zt4 zt4Var2 = (zt4) obj;
            if (zt4Var2 != null) {
                z = L(zt4Var2);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(zt4 zt4Var) {
        if (zt4Var != null) {
            if (zt4Var.X) {
                if (zt4Var.N == null || N(zt4Var.Q)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean O(zt4 zt4Var) {
        if (zt4Var != null) {
            bv4 bv4Var = zt4Var.N;
            if (zt4Var == bv4Var.z && O(bv4Var.y)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void e0(zt4 zt4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + zt4Var);
        }
        if (zt4Var.U) {
            zt4Var.U = false;
            zt4Var.d0 = !zt4Var.d0;
        }
    }

    public final boolean A(boolean z) {
        boolean z2;
        jf0 jf0Var;
        z(z);
        if (!this.i && (jf0Var = this.h) != null) {
            jf0Var.r = false;
            jf0Var.d();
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
                zt4 zt4Var = ((rv4) obj).b;
                if (zt4Var != null) {
                    zt4Var.y = false;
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
                        z2 |= ((yu4) this.a.get(i2)).a(arrayList2, arrayList3);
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
        ewf ewfVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((jf0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(ewfVar.s());
        zt4 zt4Var = this.z;
        int i6 = i;
        boolean z5 = false;
        while (i6 < i2) {
            jf0 jf0Var = (jf0) arrayList.get(i6);
            boolean booleanValue = ((Boolean) arrayList2.get(i6)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (!booleanValue) {
                ArrayList arrayList6 = jf0Var.a;
                int i7 = 0;
                while (i7 < arrayList6.size()) {
                    rv4 rv4Var = (rv4) arrayList6.get(i7);
                    boolean z6 = z4;
                    int i8 = rv4Var.a;
                    int i9 = i6;
                    int i10 = 1;
                    if (i8 != 1) {
                        z3 = z5;
                        if (i8 != 2) {
                            if (i8 != 3 && i8 != 6) {
                                if (i8 != 7) {
                                    if (i8 == 8) {
                                        arrayList6.add(i7, new rv4(9, zt4Var, 0));
                                        rv4Var.c = true;
                                        i7++;
                                        zt4Var = rv4Var.b;
                                    }
                                } else {
                                    i10 = 1;
                                }
                            } else {
                                arrayList5.remove(rv4Var.b);
                                zt4 zt4Var2 = rv4Var.b;
                                if (zt4Var2 == zt4Var) {
                                    arrayList6.add(i7, new rv4(9, zt4Var2));
                                    i7++;
                                    zt4Var = null;
                                }
                            }
                            i10 = 1;
                        } else {
                            zt4 zt4Var3 = rv4Var.b;
                            int i11 = zt4Var3.S;
                            int size = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size >= 0) {
                                int i12 = size;
                                zt4 zt4Var4 = (zt4) arrayList5.get(size);
                                if (zt4Var4.S == i11) {
                                    if (zt4Var4 == zt4Var3) {
                                        i4 = i11;
                                        z7 = true;
                                    } else {
                                        if (zt4Var4 == zt4Var) {
                                            i4 = i11;
                                            arrayList6.add(i7, new rv4(9, zt4Var4, 0));
                                            i7++;
                                            i5 = 0;
                                            zt4Var = null;
                                        } else {
                                            i4 = i11;
                                            i5 = 0;
                                        }
                                        rv4 rv4Var2 = new rv4(3, zt4Var4, i5);
                                        rv4Var2.d = rv4Var.d;
                                        rv4Var2.f = rv4Var.f;
                                        rv4Var2.e = rv4Var.e;
                                        rv4Var2.g = rv4Var.g;
                                        arrayList6.add(i7, rv4Var2);
                                        arrayList5.remove(zt4Var4);
                                        i7++;
                                        zt4Var = zt4Var;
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
                                rv4Var.a = 1;
                                rv4Var.c = true;
                                arrayList5.add(zt4Var3);
                            }
                        }
                        i7 += i10;
                        z4 = z6;
                        i6 = i9;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(rv4Var.b);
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
                ArrayList arrayList7 = jf0Var.a;
                int size2 = arrayList7.size() - 1;
                while (size2 >= 0) {
                    rv4 rv4Var3 = (rv4) arrayList7.get(size2);
                    int i14 = rv4Var3.a;
                    if (i14 != i13) {
                        if (i14 != 3) {
                            switch (i14) {
                                case 8:
                                    zt4Var = null;
                                    break;
                                case 9:
                                    zt4Var = rv4Var3.b;
                                    break;
                                case 10:
                                    rv4Var3.i = rv4Var3.h;
                                    break;
                            }
                            size2--;
                            i13 = 1;
                        }
                        arrayList5.add(rv4Var3.b);
                        size2--;
                        i13 = 1;
                    }
                    arrayList5.remove(rv4Var3.b);
                    size2--;
                    i13 = 1;
                }
            }
            if (!z2 && !jf0Var.g) {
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
                ArrayList arrayList8 = ((jf0) arrayList.get(i15)).a;
                int size3 = arrayList8.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj = arrayList8.get(i16);
                    i16++;
                    zt4 zt4Var5 = ((rv4) obj).b;
                    if (zt4Var5 != null && zt4Var5.N != null) {
                        ewfVar.u(g(zt4Var5));
                    }
                }
            }
        }
        String str2 = "Unknown cmd: ";
        int i17 = i;
        while (i17 < i2) {
            jf0 jf0Var2 = (jf0) arrayList.get(i17);
            if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                jf0Var2.c(-1);
                bv4 bv4Var = jf0Var2.q;
                ArrayList arrayList9 = jf0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    rv4 rv4Var4 = (rv4) arrayList9.get(size4);
                    zt4 zt4Var6 = rv4Var4.b;
                    if (zt4Var6 != null) {
                        if (zt4Var6.c0 != null) {
                            zt4Var6.j().a = z10;
                        }
                        int i18 = jf0Var2.f;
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
                        if (zt4Var6.c0 != null || c != 0) {
                            zt4Var6.j();
                            zt4Var6.c0.getClass();
                        }
                        zt4Var6.j();
                        zt4Var6.c0.getClass();
                    }
                    switch (rv4Var4.a) {
                        case 1:
                            zt4Var6.M(rv4Var4.d, rv4Var4.e, rv4Var4.f, rv4Var4.g);
                            z10 = true;
                            bv4Var.a0(zt4Var6, true);
                            bv4Var.V(zt4Var6);
                            break;
                        case 2:
                        default:
                            yl7.i(rv4Var4.a, str2);
                            return;
                        case 3:
                            zt4Var6.M(rv4Var4.d, rv4Var4.e, rv4Var4.f, rv4Var4.g);
                            bv4Var.a(zt4Var6);
                            z10 = true;
                            break;
                        case 4:
                            zt4Var6.M(rv4Var4.d, rv4Var4.e, rv4Var4.f, rv4Var4.g);
                            bv4Var.getClass();
                            e0(zt4Var6);
                            z10 = true;
                            break;
                        case 5:
                            zt4Var6.M(rv4Var4.d, rv4Var4.e, rv4Var4.f, rv4Var4.g);
                            bv4Var.a0(zt4Var6, true);
                            bv4Var.J(zt4Var6);
                            z10 = true;
                            break;
                        case 6:
                            zt4Var6.M(rv4Var4.d, rv4Var4.e, rv4Var4.f, rv4Var4.g);
                            bv4Var.c(zt4Var6);
                            z10 = true;
                            break;
                        case 7:
                            zt4Var6.M(rv4Var4.d, rv4Var4.e, rv4Var4.f, rv4Var4.g);
                            bv4Var.a0(zt4Var6, true);
                            bv4Var.h(zt4Var6);
                            z10 = true;
                            break;
                        case 8:
                            bv4Var.c0(null);
                            z10 = true;
                            break;
                        case 9:
                            bv4Var.c0(zt4Var6);
                            z10 = true;
                            break;
                        case 10:
                            rv4Var4.i = zt4Var6.g0;
                            bv4Var.b0(zt4Var6, rv4Var4.h);
                            z10 = true;
                            break;
                    }
                }
                continue;
            } else {
                jf0Var2.c(1);
                bv4 bv4Var2 = jf0Var2.q;
                ArrayList arrayList10 = jf0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    rv4 rv4Var5 = (rv4) arrayList10.get(i19);
                    zt4 zt4Var7 = rv4Var5.b;
                    if (zt4Var7 != null) {
                        if (zt4Var7.c0 != null) {
                            zt4Var7.j().a = false;
                        }
                        int i20 = jf0Var2.f;
                        if (zt4Var7.c0 != null || i20 != 0) {
                            zt4Var7.j();
                            zt4Var7.c0.getClass();
                        }
                        zt4Var7.j();
                        zt4Var7.c0.getClass();
                    }
                    switch (rv4Var5.a) {
                        case 1:
                            str = str2;
                            zt4Var7.M(rv4Var5.d, rv4Var5.e, rv4Var5.f, rv4Var5.g);
                            bv4Var2.a0(zt4Var7, false);
                            bv4Var2.a(zt4Var7);
                            break;
                        case 2:
                        default:
                            yl7.i(rv4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            zt4Var7.M(rv4Var5.d, rv4Var5.e, rv4Var5.f, rv4Var5.g);
                            bv4Var2.V(zt4Var7);
                            break;
                        case 4:
                            str = str2;
                            zt4Var7.M(rv4Var5.d, rv4Var5.e, rv4Var5.f, rv4Var5.g);
                            bv4Var2.J(zt4Var7);
                            break;
                        case 5:
                            str = str2;
                            zt4Var7.M(rv4Var5.d, rv4Var5.e, rv4Var5.f, rv4Var5.g);
                            bv4Var2.a0(zt4Var7, false);
                            e0(zt4Var7);
                            break;
                        case 6:
                            str = str2;
                            zt4Var7.M(rv4Var5.d, rv4Var5.e, rv4Var5.f, rv4Var5.g);
                            bv4Var2.h(zt4Var7);
                            break;
                        case 7:
                            str = str2;
                            zt4Var7.M(rv4Var5.d, rv4Var5.e, rv4Var5.f, rv4Var5.g);
                            bv4Var2.a0(zt4Var7, false);
                            bv4Var2.c(zt4Var7);
                            break;
                        case 8:
                            bv4Var2.c0(zt4Var7);
                            str = str2;
                            break;
                        case 9:
                            bv4Var2.c0(null);
                            str = str2;
                            break;
                        case 10:
                            rv4Var5.h = zt4Var7.g0;
                            bv4Var2.b0(zt4Var7, rv4Var5.i);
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
                linkedHashSet.addAll(F((jf0) obj2));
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
                            zt4 zt4Var8 = (zt4) it.next();
                            throw null;
                        }
                    } else {
                        wte.g();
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
                            zt4 zt4Var9 = (zt4) it2.next();
                            throw null;
                        }
                    } else {
                        wte.g();
                        return;
                    }
                }
            }
        }
        for (int i24 = i; i24 < i2; i24++) {
            jf0 jf0Var3 = (jf0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = jf0Var3.a.size() - 1; size9 >= 0; size9--) {
                    zt4 zt4Var10 = ((rv4) jf0Var3.a.get(size9)).b;
                    if (zt4Var10 != null) {
                        g(zt4Var10).j();
                    }
                }
            } else {
                ArrayList arrayList11 = jf0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    zt4 zt4Var11 = ((rv4) obj5).b;
                    if (zt4Var11 != null) {
                        g(zt4Var11).j();
                    }
                }
            }
        }
        Q(this.v, true);
        int i26 = i;
        Iterator it3 = f(i26, i2, arrayList).iterator();
        while (it3.hasNext()) {
            nf3 nf3Var = (nf3) it3.next();
            nf3Var.e = booleanValue2;
            synchronized (nf3Var.b) {
                nf3Var.e();
                ArrayList arrayList12 = nf3Var.b;
                ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                if (listIterator.hasPrevious()) {
                    rwa rwaVar = (rwa) listIterator.previous();
                    throw null;
                }
            }
            nf3Var.b();
        }
        while (i26 < i2) {
            jf0 jf0Var4 = (jf0) arrayList.get(i26);
            if (((Boolean) arrayList2.get(i26)).booleanValue() && jf0Var4.s >= 0) {
                jf0Var4.s = -1;
            }
            if (jf0Var4.p != null) {
                for (int i27 = 0; i27 < jf0Var4.p.size(); i27++) {
                    ((Runnable) jf0Var4.p.get(i27)).run();
                }
                jf0Var4.p = null;
            }
            i26++;
        }
        if (z9 && arrayList3.size() > 0) {
            arrayList3.get(0).getClass();
            wte.g();
        }
    }

    public final zt4 C(int i) {
        ewf ewfVar = this.c;
        ArrayList arrayList = (ArrayList) ewfVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            zt4 zt4Var = (zt4) arrayList.get(size);
            if (zt4Var != null && zt4Var.R == i) {
                return zt4Var;
            }
        }
        for (ov4 ov4Var : ((HashMap) ewfVar.c).values()) {
            if (ov4Var != null) {
                zt4 zt4Var2 = ov4Var.c;
                if (zt4Var2.R == i) {
                    return zt4Var2;
                }
            }
        }
        return null;
    }

    public final zt4 D(String str) {
        ewf ewfVar = this.c;
        ArrayList arrayList = (ArrayList) ewfVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            zt4 zt4Var = (zt4) arrayList.get(size);
            if (zt4Var != null && str.equals(zt4Var.T)) {
                return zt4Var;
            }
        }
        for (ov4 ov4Var : ((HashMap) ewfVar.c).values()) {
            if (ov4Var != null) {
                zt4 zt4Var2 = ov4Var.c;
                if (str.equals(zt4Var2.T)) {
                    return zt4Var2;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((nf3) it.next()).getClass();
        }
    }

    public final ViewGroup G(zt4 zt4Var) {
        ViewGroup viewGroup = zt4Var.Z;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (zt4Var.S > 0 && this.x.c()) {
            View b = this.x.b(zt4Var.S);
            if (b instanceof ViewGroup) {
                return (ViewGroup) b;
            }
            return null;
        }
        return null;
    }

    public final vu4 H() {
        zt4 zt4Var = this.y;
        if (zt4Var != null) {
            return zt4Var.N.H();
        }
        return this.A;
    }

    public final k1i I() {
        zt4 zt4Var = this.y;
        if (zt4Var != null) {
            return zt4Var.N.I();
        }
        return this.B;
    }

    public final void J(zt4 zt4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + zt4Var);
        }
        if (!zt4Var.U) {
            zt4Var.U = true;
            zt4Var.d0 = !zt4Var.d0;
            d0(zt4Var);
        }
    }

    public final boolean M() {
        zt4 zt4Var = this.y;
        if (zt4Var == null) {
            return true;
        }
        if (zt4Var.t() && this.y.p().M()) {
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
        bu4 bu4Var;
        if (this.w == null && i != -1) {
            vce.b("No activity");
        } else if (z || i != this.v) {
            this.v = i;
            ewf ewfVar = this.c;
            HashMap hashMap = (HashMap) ewfVar.c;
            ArrayList arrayList = (ArrayList) ewfVar.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ov4 ov4Var = (ov4) hashMap.get(((zt4) obj).e);
                if (ov4Var != null) {
                    ov4Var.j();
                }
            }
            for (ov4 ov4Var2 : hashMap.values()) {
                if (ov4Var2 != null) {
                    ov4Var2.j();
                    zt4 zt4Var = ov4Var2.c;
                    if (zt4Var.x && !zt4Var.v()) {
                        ewfVar.v(ov4Var2);
                    }
                }
            }
            f0();
            if (this.G && (bu4Var = this.w) != null && this.v == 7) {
                bu4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (zt4 zt4Var : this.c.s()) {
                if (zt4Var != null) {
                    zt4Var.P.R();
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
        zt4 zt4Var = this.z;
        if (zt4Var != null && i < 0 && zt4Var.l().S()) {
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
                        jf0 jf0Var = (jf0) this.d.get(size);
                        if (i < 0 || i != jf0Var.s) {
                            size--;
                        } else if (z) {
                            i3 = size;
                            while (i3 > 0) {
                                jf0 jf0Var2 = (jf0) this.d.get(i3 - 1);
                                if (i < 0 || i != jf0Var2.s) {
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
            arrayList.add((jf0) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void V(zt4 zt4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + zt4Var + " nesting=" + zt4Var.M);
        }
        boolean v = zt4Var.v();
        if (zt4Var.V && v) {
            return;
        }
        ewf ewfVar = this.c;
        synchronized (((ArrayList) ewfVar.b)) {
            ((ArrayList) ewfVar.b).remove(zt4Var);
        }
        zt4Var.w = false;
        if (L(zt4Var)) {
            this.G = true;
        }
        zt4Var.x = true;
        d0(zt4Var);
    }

    public final void W(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    if (!((jf0) arrayList.get(i)).o) {
                        if (i2 != i) {
                            B(arrayList, arrayList2, i2, i);
                        }
                        i2 = i + 1;
                        if (((Boolean) arrayList2.get(i)).booleanValue()) {
                            while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((jf0) arrayList.get(i2)).o) {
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
            vce.b("Internal error with the back stack records");
        }
    }

    public final void X(Bundle bundle) {
        jf4 jf4Var;
        int i;
        boolean z;
        int i2;
        Bundle bundle2;
        ov4 ov4Var;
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
        ewf ewfVar = this.c;
        HashMap hashMap2 = (HashMap) ewfVar.d;
        HashMap hashMap3 = (HashMap) ewfVar.c;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        dv4 dv4Var = (dv4) bundle.getParcelable("state");
        if (dv4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = dv4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            jf4Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle E = ewfVar.E((String) obj, null);
            if (E != null) {
                zt4 zt4Var = (zt4) this.O.b.get(((nv4) E.getParcelable("state")).b);
                if (zt4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + zt4Var);
                    } else {
                        i2 = 2;
                    }
                    ov4Var = new ov4(jf4Var, ewfVar, zt4Var, E);
                    bundle2 = E;
                } else {
                    i2 = 2;
                    bundle2 = E;
                    ov4Var = new ov4(this.o, this.c, this.w.b.getClassLoader(), H(), E);
                }
                zt4 zt4Var2 = ov4Var.c;
                zt4Var2.b = bundle2;
                zt4Var2.N = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + zt4Var2.e + "): " + zt4Var2);
                }
                ov4Var.l(this.w.b.getClassLoader());
                ewfVar.u(ov4Var);
                ov4Var.e = this.v;
            }
        }
        ev4 ev4Var = this.O;
        ev4Var.getClass();
        ArrayList arrayList2 = new ArrayList(ev4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            zt4 zt4Var3 = (zt4) obj2;
            if (hashMap3.get(zt4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + zt4Var3 + " that was not found in the set of active Fragments " + dv4Var.a);
                }
                this.O.f(zt4Var3);
                zt4Var3.N = this;
                ov4 ov4Var2 = new ov4(jf4Var, ewfVar, zt4Var3);
                ov4Var2.e = 1;
                ov4Var2.j();
                zt4Var3.x = true;
                ov4Var2.j();
            }
        }
        ArrayList arrayList3 = dv4Var.b;
        ((ArrayList) ewfVar.b).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                zt4 m = ewfVar.m(str3);
                if (m != null) {
                    if (K(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + m);
                    }
                    ewfVar.b(m);
                } else {
                    vce.b(ss6.o("No instantiated fragment for (", str3, ")"));
                    return;
                }
            }
        }
        if (dv4Var.c != null) {
            this.d = new ArrayList(dv4Var.c.length);
            int i6 = 0;
            while (true) {
                kf0[] kf0VarArr = dv4Var.c;
                if (i6 >= kf0VarArr.length) {
                    break;
                }
                kf0 kf0Var = kf0VarArr[i6];
                ArrayList arrayList4 = kf0Var.b;
                jf0 jf0Var = new jf0(this);
                int[] iArr = kf0Var.a;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    ?? obj4 = new Object();
                    int i9 = i7 + 1;
                    obj4.a = iArr[i7];
                    if (K(2)) {
                        Log.v("FragmentManager", "Instantiate " + jf0Var + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    obj4.h = u96.values()[kf0Var.c[i8]];
                    obj4.i = u96.values()[kf0Var.d[i8]];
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
                    jf0Var.b = i11;
                    jf0Var.c = i12;
                    jf0Var.d = i14;
                    jf0Var.e = i15;
                    jf0Var.b(obj4);
                    i8++;
                    iArr = iArr2;
                }
                jf0Var.f = kf0Var.e;
                jf0Var.h = kf0Var.f;
                jf0Var.g = true;
                jf0Var.i = kf0Var.n;
                jf0Var.j = kf0Var.r;
                jf0Var.k = kf0Var.s;
                jf0Var.l = kf0Var.w;
                jf0Var.m = kf0Var.x;
                jf0Var.n = kf0Var.y;
                jf0Var.o = kf0Var.H;
                jf0Var.s = kf0Var.h;
                for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                    String str4 = (String) arrayList4.get(i16);
                    if (str4 != null) {
                        ((rv4) jf0Var.a.get(i16)).b = ewfVar.m(str4);
                    }
                }
                jf0Var.c(1);
                if (K(2)) {
                    StringBuilder m2 = emb.m(i6, "restoreAllState: back stack #", " (index ");
                    m2.append(jf0Var.s);
                    m2.append("): ");
                    m2.append(jf0Var);
                    Log.v("FragmentManager", m2.toString());
                    PrintWriter printWriter = new PrintWriter(new cl6());
                    jf0Var.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(jf0Var);
                i6++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = new ArrayList();
        }
        this.k.set(dv4Var.d);
        String str5 = dv4Var.e;
        if (str5 != null) {
            zt4 m3 = ewfVar.m(str5);
            this.z = m3;
            r(m3);
        }
        ArrayList arrayList5 = dv4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (lf0) dv4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(dv4Var.n);
    }

    public final Bundle Y() {
        int i;
        ArrayList arrayList;
        kf0[] kf0VarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        E();
        x();
        A(true);
        this.H = true;
        this.O.g = true;
        ewf ewfVar = this.c;
        ewfVar.getClass();
        HashMap hashMap = (HashMap) ewfVar.c;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ov4 ov4Var = (ov4) it.next();
            if (ov4Var != null) {
                zt4 zt4Var = ov4Var.c;
                String str = zt4Var.e;
                Bundle bundle3 = new Bundle();
                zt4 zt4Var2 = ov4Var.c;
                if (zt4Var2.a == -1 && (bundle = zt4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new nv4(zt4Var2));
                if (zt4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    zt4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    ov4Var.a.C(zt4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    zt4Var2.k0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = zt4Var2.P.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = zt4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = zt4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = zt4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                ewfVar.E(str, bundle3);
                arrayList2.add(zt4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + zt4Var + ": " + zt4Var.b);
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
            ewf ewfVar2 = this.c;
            synchronized (((ArrayList) ewfVar2.b)) {
                if (((ArrayList) ewfVar2.b).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) ewfVar2.b).size());
                    ArrayList arrayList3 = (ArrayList) ewfVar2.b;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        zt4 zt4Var3 = (zt4) obj;
                        arrayList.add(zt4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + zt4Var3.e + "): " + zt4Var3);
                        }
                    }
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                kf0VarArr = new kf0[size2];
                for (i = 0; i < size2; i++) {
                    kf0VarArr[i] = new kf0((jf0) this.d.get(i));
                    if (K(2)) {
                        StringBuilder m = emb.m(i, "saveAllState: adding back stack #", ": ");
                        m.append(this.d.get(i));
                        Log.v("FragmentManager", m.toString());
                    }
                }
            } else {
                kf0VarArr = null;
            }
            ?? obj2 = new Object();
            obj2.e = null;
            ArrayList arrayList4 = new ArrayList();
            obj2.f = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            obj2.h = arrayList5;
            obj2.a = arrayList2;
            obj2.b = arrayList;
            obj2.c = kf0VarArr;
            obj2.d = this.k.get();
            zt4 zt4Var4 = this.z;
            if (zt4Var4 != null) {
                obj2.e = zt4Var4.e;
            }
            arrayList4.addAll(this.l.keySet());
            arrayList5.addAll(this.l.values());
            obj2.n = new ArrayList(this.F);
            bundle2.putParcelable("state", obj2);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(h50.i("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(h50.i("fragment_", str3), (Bundle) hashMap2.get(str3));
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

    public final ov4 a(zt4 zt4Var) {
        String str = zt4Var.f0;
        if (str != null) {
            qv4.c(zt4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + zt4Var);
        }
        ov4 g = g(zt4Var);
        zt4Var.N = this;
        ewf ewfVar = this.c;
        ewfVar.u(g);
        if (!zt4Var.V) {
            ewfVar.b(zt4Var);
            zt4Var.x = false;
            zt4Var.d0 = false;
            if (L(zt4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(zt4 zt4Var, boolean z) {
        ViewGroup G = G(zt4Var);
        if (G != null && (G instanceof du4)) {
            ((du4) G).setDrawDisappearingViewsLast(!z);
        }
    }

    public final void b(bu4 bu4Var, amh amhVar, zt4 zt4Var) {
        ev4 ev4Var;
        String str;
        bu4 bu4Var2;
        if (this.w == null) {
            this.w = bu4Var;
            this.x = amhVar;
            this.y = zt4Var;
            CopyOnWriteArrayList copyOnWriteArrayList = this.p;
            if (zt4Var != 0) {
                copyOnWriteArrayList.add(new wu4(zt4Var));
            } else if (bu4Var != null) {
                copyOnWriteArrayList.add(bu4Var);
            }
            if (this.y != null) {
                h0();
            }
            if (bu4Var != null) {
                k08 p = bu4Var.e.p();
                this.g = p;
                if (zt4Var != 0) {
                    bu4Var2 = zt4Var;
                } else {
                    bu4Var2 = bu4Var;
                }
                p.getClass();
                tu4 tu4Var = this.j;
                tu4Var.getClass();
                fa6 m = bu4Var2.m();
                if (m.b != u96.a) {
                    tu4Var.b.add(new i08(p, m, tu4Var));
                    p.c();
                    tu4Var.c = new e23(0, p, k08.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
                }
            }
            if (zt4Var != 0) {
                ev4 ev4Var2 = zt4Var.N.O;
                HashMap hashMap = ev4Var2.c;
                ev4Var = (ev4) hashMap.get(zt4Var.e);
                if (ev4Var == null) {
                    ev4Var = new ev4(ev4Var2.e);
                    hashMap.put(zt4Var.e, ev4Var);
                }
                this.O = ev4Var;
            } else if (bu4Var != null) {
                ev4Var = (ev4) new ph8(bu4Var.e.f(), ev4.h).K1(ev4.class);
                this.O = ev4Var;
            } else {
                ev4Var = new ev4(false);
                this.O = ev4Var;
            }
            ev4Var.g = P();
            this.c.e = this.O;
            bu4 bu4Var3 = this.w;
            if (bu4Var3 != null && zt4Var == 0) {
                aq g = bu4Var3.g();
                g.f("android:support:fragments", new ds2(this, (byte) 2));
                Bundle c = g.c("android:support:fragments");
                if (c != null) {
                    X(c);
                }
            }
            bu4 bu4Var4 = this.w;
            if (bu4Var4 != null) {
                fs2 fs2Var = bu4Var4.e.x;
                if (zt4Var != 0) {
                    str = h50.k(new StringBuilder(), zt4Var.e, ":");
                } else {
                    str = "";
                }
                String concat = "FragmentManager:".concat(str);
                this.C = fs2Var.c(concat.concat("StartActivityForResult"), new u9((byte) 1), new bf3(this, (byte) 7));
                this.D = fs2Var.c(concat.concat("StartIntentSenderForResult"), new u9((byte) 3), new yd3(this, (byte) 10));
                this.E = fs2Var.c(concat.concat("RequestPermissions"), new u9((byte) 0), new mk4(this));
            }
            bu4 bu4Var5 = this.w;
            if (bu4Var5 != null) {
                bu4Var5.e.o(this.q);
            }
            bu4 bu4Var6 = this.w;
            if (bu4Var6 != null) {
                bu4Var6.e.H.add(this.r);
            }
            bu4 bu4Var7 = this.w;
            if (bu4Var7 != null) {
                bu4Var7.e.J.add(this.s);
            }
            bu4 bu4Var8 = this.w;
            if (bu4Var8 != null) {
                bu4Var8.e.K.add(this.t);
            }
            bu4 bu4Var9 = this.w;
            if (bu4Var9 != null && zt4Var == 0) {
                bl2 bl2Var = bu4Var9.e.c;
                ((CopyOnWriteArrayList) bl2Var.c).add(this.u);
                ((Runnable) bl2Var.b).run();
                return;
            }
            return;
        }
        vce.b("Already attached");
    }

    public final void b0(zt4 zt4Var, u96 u96Var) {
        if (zt4Var == this.c.m(zt4Var.e) && (zt4Var.O == null || zt4Var.N == this)) {
            zt4Var.g0 = u96Var;
        } else {
            zx1.f("Fragment ", zt4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(zt4 zt4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + zt4Var);
        }
        if (zt4Var.V) {
            zt4Var.V = false;
            if (!zt4Var.w) {
                this.c.b(zt4Var);
                if (K(2)) {
                    Log.v("FragmentManager", "add from attach: " + zt4Var);
                }
                if (L(zt4Var)) {
                    this.G = true;
                }
            }
        }
    }

    public final void c0(zt4 zt4Var) {
        if (zt4Var != null) {
            if (zt4Var != this.c.m(zt4Var.e) || (zt4Var.O != null && zt4Var.N != this)) {
                zx1.f("Fragment ", zt4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        zt4 zt4Var2 = this.z;
        this.z = zt4Var;
        r(zt4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(zt4 zt4Var) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup G = G(zt4Var);
        if (G != null) {
            yt4 yt4Var = zt4Var.c0;
            boolean z = false;
            if (yt4Var == null) {
                i = 0;
            } else {
                i = yt4Var.b;
            }
            if (yt4Var == null) {
                i2 = 0;
            } else {
                i2 = yt4Var.c;
            }
            int i5 = i2 + i;
            if (yt4Var == null) {
                i3 = 0;
            } else {
                i3 = yt4Var.d;
            }
            int i6 = i3 + i5;
            if (yt4Var == null) {
                i4 = 0;
            } else {
                i4 = yt4Var.e;
            }
            if (i4 + i6 > 0) {
                if (G.getTag(2131296735) == null) {
                    G.setTag(2131296735, zt4Var);
                }
                zt4 zt4Var2 = (zt4) G.getTag(2131296735);
                yt4 yt4Var2 = zt4Var.c0;
                if (yt4Var2 != null) {
                    z = yt4Var2.a;
                }
                if (zt4Var2.c0 != null) {
                    zt4Var2.j().a = z;
                }
            }
        }
    }

    public final HashSet e() {
        nf3 nf3Var;
        HashSet hashSet = new HashSet();
        ArrayList q = this.c.q();
        int size = q.size();
        int i = 0;
        while (i < size) {
            Object obj = q.get(i);
            i++;
            ViewGroup viewGroup = ((ov4) obj).c.Z;
            if (viewGroup != null) {
                I().getClass();
                Object tag = viewGroup.getTag(2131296663);
                if (tag instanceof nf3) {
                    nf3Var = (nf3) tag;
                } else {
                    nf3Var = new nf3(viewGroup);
                    viewGroup.setTag(2131296663, nf3Var);
                }
                hashSet.add(nf3Var);
            }
        }
        return hashSet;
    }

    public final HashSet f(int i, int i2, ArrayList arrayList) {
        ViewGroup viewGroup;
        nf3 nf3Var;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((jf0) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                zt4 zt4Var = ((rv4) obj).b;
                if (zt4Var != null && (viewGroup = zt4Var.Z) != null) {
                    I().getClass();
                    Object tag = viewGroup.getTag(2131296663);
                    if (tag instanceof nf3) {
                        nf3Var = (nf3) tag;
                    } else {
                        nf3Var = new nf3(viewGroup);
                        viewGroup.setTag(2131296663, nf3Var);
                    }
                    hashSet.add(nf3Var);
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
            ov4 ov4Var = (ov4) obj;
            zt4 zt4Var = ov4Var.c;
            if (zt4Var.a0) {
                if (this.b) {
                    this.K = true;
                } else {
                    zt4Var.a0 = false;
                    ov4Var.j();
                }
            }
        }
    }

    public final ov4 g(zt4 zt4Var) {
        String str = zt4Var.e;
        ewf ewfVar = this.c;
        ov4 ov4Var = (ov4) ((HashMap) ewfVar.c).get(str);
        if (ov4Var != null) {
            return ov4Var;
        }
        ov4 ov4Var2 = new ov4(this.o, ewfVar, zt4Var);
        ov4Var2.l(this.w.b.getClassLoader());
        ov4Var2.e = this.v;
        return ov4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new cl6());
        bu4 bu4Var = this.w;
        if (bu4Var != null) {
            try {
                bu4Var.e.dump("  ", null, printWriter, new String[0]);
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

    public final void h(zt4 zt4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + zt4Var);
        }
        if (!zt4Var.V) {
            zt4Var.V = true;
            if (zt4Var.w) {
                if (K(2)) {
                    Log.v("FragmentManager", "remove from detach: " + zt4Var);
                }
                ewf ewfVar = this.c;
                synchronized (((ArrayList) ewfVar.b)) {
                    ((ArrayList) ewfVar.b).remove(zt4Var);
                }
                zt4Var.w = false;
                if (L(zt4Var)) {
                    this.G = true;
                }
                d0(zt4Var);
            }
        }
    }

    public final void h0() {
        int i;
        synchronized (this.a) {
            boolean z = true;
            if (!this.a.isEmpty()) {
                tu4 tu4Var = this.j;
                tu4Var.a = true;
                uw4 uw4Var = tu4Var.c;
                if (uw4Var != null) {
                    uw4Var.invoke();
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
            tu4 tu4Var2 = this.j;
            tu4Var2.a = z;
            uw4 uw4Var2 = tu4Var2.c;
            if (uw4Var2 != null) {
                uw4Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (zt4 zt4Var : this.c.s()) {
            if (zt4Var != null) {
                zt4Var.onConfigurationChanged(configuration);
                if (z) {
                    zt4Var.P.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        boolean z;
        if (this.v >= 1) {
            for (zt4 zt4Var : this.c.s()) {
                if (zt4Var != null) {
                    if (!zt4Var.U) {
                        z = zt4Var.P.j();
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
        for (zt4 zt4Var : this.c.s()) {
            if (zt4Var != null && N(zt4Var)) {
                if (!zt4Var.U) {
                    z = zt4Var.P.k();
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(zt4Var);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                zt4 zt4Var2 = (zt4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(zt4Var2)) {
                    zt4Var2.getClass();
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
        bu4 bu4Var = this.w;
        ewf ewfVar = this.c;
        if (bu4Var != null) {
            z = ((ev4) ewfVar.e).f;
        } else {
            Context context = bu4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z) {
            for (lf0 lf0Var : this.l.values()) {
                ArrayList arrayList = lf0Var.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ev4) ewfVar.e).d((String) obj, false);
                }
            }
        }
        u(-1);
        bu4 bu4Var2 = this.w;
        if (bu4Var2 != null) {
            bu4Var2.e.H.remove(this.r);
        }
        bu4 bu4Var3 = this.w;
        if (bu4Var3 != null) {
            bu4Var3.e.y.remove(this.q);
        }
        bu4 bu4Var4 = this.w;
        if (bu4Var4 != null) {
            bu4Var4.e.J.remove(this.s);
        }
        bu4 bu4Var5 = this.w;
        if (bu4Var5 != null) {
            bu4Var5.e.K.remove(this.t);
        }
        bu4 bu4Var6 = this.w;
        if (bu4Var6 != null && this.y == null) {
            bl2 bl2Var = bu4Var6.e.c;
            uu4 uu4Var = this.u;
            ((CopyOnWriteArrayList) bl2Var.c).remove(uu4Var);
            if (((HashMap) bl2Var.d).remove(uu4Var) == null) {
                ((Runnable) bl2Var.b).run();
            } else {
                wte.g();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it = this.j.b.iterator();
            while (it.hasNext()) {
                ((ic1) it.next()).cancel();
            }
            this.g = null;
        }
        w9 w9Var = this.C;
        if (w9Var != null) {
            w9Var.d.e(w9Var.b);
            w9 w9Var2 = this.D;
            w9Var2.d.e(w9Var2.b);
            w9 w9Var3 = this.E;
            w9Var3.d.e(w9Var3.b);
        }
    }

    public final void m(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (zt4 zt4Var : this.c.s()) {
            if (zt4Var != null) {
                zt4Var.Y = true;
                if (z) {
                    zt4Var.P.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (zt4 zt4Var : this.c.s()) {
            if (zt4Var != null && z) {
                zt4Var.P.n(true);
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
            zt4 zt4Var = (zt4) obj;
            if (zt4Var != null) {
                zt4Var.u();
                zt4Var.P.o();
            }
        }
    }

    public final boolean p() {
        boolean z;
        if (this.v >= 1) {
            for (zt4 zt4Var : this.c.s()) {
                if (zt4Var != null) {
                    if (!zt4Var.U) {
                        z = zt4Var.P.p();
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
            for (zt4 zt4Var : this.c.s()) {
                if (zt4Var != null && !zt4Var.U) {
                    zt4Var.P.q();
                }
            }
        }
    }

    public final void r(zt4 zt4Var) {
        if (zt4Var != null) {
            if (zt4Var == this.c.m(zt4Var.e)) {
                zt4Var.N.getClass();
                boolean O = O(zt4Var);
                Boolean bool = zt4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    zt4Var.s = Boolean.valueOf(O);
                    cv4 cv4Var = zt4Var.P;
                    cv4Var.h0();
                    cv4Var.r(cv4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (zt4 zt4Var : this.c.s()) {
            if (zt4Var != null && z) {
                zt4Var.P.s(true);
            }
        }
    }

    public final boolean t() {
        boolean z;
        if (this.v < 1) {
            return false;
        }
        boolean z2 = false;
        for (zt4 zt4Var : this.c.s()) {
            if (zt4Var != null && N(zt4Var)) {
                if (!zt4Var.U) {
                    z = zt4Var.P.t();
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
        zt4 zt4Var = this.y;
        if (zt4Var != null) {
            sb.append(zt4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            bu4 bu4Var = this.w;
            if (bu4Var != null) {
                sb.append(bu4Var.getClass().getSimpleName());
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
            for (ov4 ov4Var : ((HashMap) this.c.c).values()) {
                if (ov4Var != null) {
                    ov4Var.e = i;
                }
            }
            Q(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((nf3) it.next()).c();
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
        String q = rh4.q(str, "    ");
        ewf ewfVar = this.c;
        ArrayList arrayList = (ArrayList) ewfVar.b;
        String q2 = rh4.q(str, "    ");
        HashMap hashMap = (HashMap) ewfVar.c;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (ov4 ov4Var : hashMap.values()) {
                printWriter.print(str);
                if (ov4Var != null) {
                    zt4 zt4Var = ov4Var.c;
                    printWriter.println(zt4Var);
                    zt4Var.i(q2, fileDescriptor, printWriter, strArr);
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
                printWriter.println(((zt4) arrayList.get(i)).toString());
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
                printWriter.println(((zt4) this.e.get(i2)).toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                jf0 jf0Var = (jf0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(jf0Var.toString());
                jf0Var.g(q, printWriter, true);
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
                    printWriter.println((yu4) this.a.get(i4));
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
            ((nf3) it.next()).c();
        }
    }

    public final void y(yu4 yu4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    vce.b("FragmentManager has been destroyed");
                    return;
                } else {
                    vce.b("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (P()) {
                vce.b("Can not perform this action after onSaveInstanceState");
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
            this.a.add(yu4Var);
            Z();
        }
    }

    public final void z(boolean z) {
        if (!this.b) {
            if (this.w == null) {
                if (this.J) {
                    vce.b("FragmentManager has been destroyed");
                    return;
                } else {
                    vce.b("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (Looper.myLooper() == this.w.c.getLooper()) {
                if (!z && P()) {
                    vce.b("Can not perform this action after onSaveInstanceState");
                    return;
                } else if (this.L == null) {
                    this.L = new ArrayList();
                    this.M = new ArrayList();
                    return;
                } else {
                    return;
                }
            } else {
                vce.b("Must be called from main thread of fragment host");
                return;
            }
        }
        vce.b("FragmentManager is already executing transactions");
    }
}
