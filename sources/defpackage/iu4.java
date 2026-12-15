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
public abstract class iu4 {
    public final cu4 A;
    public final in7 B;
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
    public lu4 O;
    public final ex3 P;
    public boolean b;
    public ArrayList e;
    public e08 g;
    public final ArrayList n;
    public final yt4 o;
    public final CopyOnWriteArrayList p;
    public final zt4 q;
    public final zt4 r;
    public final zt4 s;
    public final zt4 t;
    public final bu4 u;
    public int v;
    public gt4 w;
    public oye x;
    public et4 y;
    public et4 z;
    public final ArrayList a = new ArrayList();
    public final aia c = new aia((byte) 6);
    public ArrayList d = new ArrayList();
    public final xt4 f = new xt4(this);
    public te0 h = null;
    public boolean i = false;
    public final au4 j = new au4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    public iu4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new yt4(this);
        this.p = new CopyOnWriteArrayList();
        this.q = new fw2(this) {
            public final iu4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                iu4 iu4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (iu4Var.M()) {
                            iu4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (iu4Var.M() && num.intValue() == 80) {
                            iu4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        op7 op7Var = (op7) obj;
                        if (iu4Var.M()) {
                            boolean z = op7Var.a;
                            iu4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        mm8 mm8Var = (mm8) obj;
                        if (iu4Var.M()) {
                            boolean z2 = mm8Var.a;
                            iu4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.r = new fw2(this) {
            public final iu4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                iu4 iu4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (iu4Var.M()) {
                            iu4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (iu4Var.M() && num.intValue() == 80) {
                            iu4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        op7 op7Var = (op7) obj;
                        if (iu4Var.M()) {
                            boolean z = op7Var.a;
                            iu4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        mm8 mm8Var = (mm8) obj;
                        if (iu4Var.M()) {
                            boolean z2 = mm8Var.a;
                            iu4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.s = new fw2(this) {
            public final iu4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                iu4 iu4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (iu4Var.M()) {
                            iu4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (iu4Var.M() && num.intValue() == 80) {
                            iu4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        op7 op7Var = (op7) obj;
                        if (iu4Var.M()) {
                            boolean z = op7Var.a;
                            iu4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        mm8 mm8Var = (mm8) obj;
                        if (iu4Var.M()) {
                            boolean z2 = mm8Var.a;
                            iu4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.t = new fw2(this) {
            public final iu4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                iu4 iu4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (iu4Var.M()) {
                            iu4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (iu4Var.M() && num.intValue() == 80) {
                            iu4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        op7 op7Var = (op7) obj;
                        if (iu4Var.M()) {
                            boolean z = op7Var.a;
                            iu4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        mm8 mm8Var = (mm8) obj;
                        if (iu4Var.M()) {
                            boolean z2 = mm8Var.a;
                            iu4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.u = new bu4(this);
        this.v = -1;
        this.A = new cu4(this);
        this.B = new in7((byte) 20);
        this.F = new ArrayDeque();
        this.P = new ex3(this, (byte) 10);
    }

    public static HashSet F(te0 te0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < te0Var.a.size(); i++) {
            et4 et4Var = ((yu4) te0Var.a.get(i)).b;
            if (et4Var != null && te0Var.g) {
                hashSet.add(et4Var);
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

    public static boolean L(et4 et4Var) {
        ArrayList A = et4Var.M.c.A();
        int size = A.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = A.get(i);
            i++;
            et4 et4Var2 = (et4) obj;
            if (et4Var2 != null) {
                z = L(et4Var2);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(et4 et4Var) {
        if (et4Var != null) {
            if (et4Var.U) {
                if (et4Var.K == null || N(et4Var.N)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean O(et4 et4Var) {
        if (et4Var != null) {
            iu4 iu4Var = et4Var.K;
            if (et4Var == iu4Var.z && O(iu4Var.y)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void e0(et4 et4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + et4Var);
        }
        if (et4Var.R) {
            et4Var.R = false;
            et4Var.a0 = !et4Var.a0;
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
                et4 et4Var = ((yu4) obj).b;
                if (et4Var != null) {
                    et4Var.y = false;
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
                        z2 |= ((fu4) this.a.get(i2)).a(arrayList2, arrayList3);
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
        aia aiaVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((te0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(aiaVar.D());
        et4 et4Var = this.z;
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
                    yu4 yu4Var = (yu4) arrayList6.get(i7);
                    boolean z6 = z4;
                    int i8 = yu4Var.a;
                    int i9 = i6;
                    int i10 = 1;
                    if (i8 != 1) {
                        z3 = z5;
                        if (i8 != 2) {
                            if (i8 != 3 && i8 != 6) {
                                if (i8 != 7) {
                                    if (i8 == 8) {
                                        arrayList6.add(i7, new yu4(9, et4Var, 0));
                                        yu4Var.c = true;
                                        i7++;
                                        et4Var = yu4Var.b;
                                    }
                                } else {
                                    i10 = 1;
                                }
                            } else {
                                arrayList5.remove(yu4Var.b);
                                et4 et4Var2 = yu4Var.b;
                                if (et4Var2 == et4Var) {
                                    arrayList6.add(i7, new yu4(9, et4Var2));
                                    i7++;
                                    et4Var = null;
                                }
                            }
                            i10 = 1;
                        } else {
                            et4 et4Var3 = yu4Var.b;
                            int i11 = et4Var3.P;
                            int size = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size >= 0) {
                                int i12 = size;
                                et4 et4Var4 = (et4) arrayList5.get(size);
                                if (et4Var4.P == i11) {
                                    if (et4Var4 == et4Var3) {
                                        i4 = i11;
                                        z7 = true;
                                    } else {
                                        if (et4Var4 == et4Var) {
                                            i4 = i11;
                                            arrayList6.add(i7, new yu4(9, et4Var4, 0));
                                            i7++;
                                            i5 = 0;
                                            et4Var = null;
                                        } else {
                                            i4 = i11;
                                            i5 = 0;
                                        }
                                        yu4 yu4Var2 = new yu4(3, et4Var4, i5);
                                        yu4Var2.d = yu4Var.d;
                                        yu4Var2.f = yu4Var.f;
                                        yu4Var2.e = yu4Var.e;
                                        yu4Var2.g = yu4Var.g;
                                        arrayList6.add(i7, yu4Var2);
                                        arrayList5.remove(et4Var4);
                                        i7++;
                                        et4Var = et4Var;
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
                                yu4Var.a = 1;
                                yu4Var.c = true;
                                arrayList5.add(et4Var3);
                            }
                        }
                        i7 += i10;
                        z4 = z6;
                        i6 = i9;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(yu4Var.b);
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
                    yu4 yu4Var3 = (yu4) arrayList7.get(size2);
                    int i14 = yu4Var3.a;
                    if (i14 != i13) {
                        if (i14 != 3) {
                            switch (i14) {
                                case 8:
                                    et4Var = null;
                                    break;
                                case 9:
                                    et4Var = yu4Var3.b;
                                    break;
                                case 10:
                                    yu4Var3.i = yu4Var3.h;
                                    break;
                            }
                            size2--;
                            i13 = 1;
                        }
                        arrayList5.add(yu4Var3.b);
                        size2--;
                        i13 = 1;
                    }
                    arrayList5.remove(yu4Var3.b);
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
                    et4 et4Var5 = ((yu4) obj).b;
                    if (et4Var5 != null && et4Var5.K != null) {
                        aiaVar.P(g(et4Var5));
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
                iu4 iu4Var = te0Var2.q;
                ArrayList arrayList9 = te0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    yu4 yu4Var4 = (yu4) arrayList9.get(size4);
                    et4 et4Var6 = yu4Var4.b;
                    if (et4Var6 != null) {
                        if (et4Var6.Z != null) {
                            et4Var6.j().a = z10;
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
                        if (et4Var6.Z != null || c != 0) {
                            et4Var6.j();
                            et4Var6.Z.getClass();
                        }
                        et4Var6.j();
                        et4Var6.Z.getClass();
                    }
                    switch (yu4Var4.a) {
                        case 1:
                            et4Var6.M(yu4Var4.d, yu4Var4.e, yu4Var4.f, yu4Var4.g);
                            z10 = true;
                            iu4Var.a0(et4Var6, true);
                            iu4Var.V(et4Var6);
                            break;
                        case 2:
                        default:
                            lm4.f(yu4Var4.a, str2);
                            return;
                        case 3:
                            et4Var6.M(yu4Var4.d, yu4Var4.e, yu4Var4.f, yu4Var4.g);
                            iu4Var.a(et4Var6);
                            z10 = true;
                            break;
                        case 4:
                            et4Var6.M(yu4Var4.d, yu4Var4.e, yu4Var4.f, yu4Var4.g);
                            iu4Var.getClass();
                            e0(et4Var6);
                            z10 = true;
                            break;
                        case 5:
                            et4Var6.M(yu4Var4.d, yu4Var4.e, yu4Var4.f, yu4Var4.g);
                            iu4Var.a0(et4Var6, true);
                            iu4Var.J(et4Var6);
                            z10 = true;
                            break;
                        case 6:
                            et4Var6.M(yu4Var4.d, yu4Var4.e, yu4Var4.f, yu4Var4.g);
                            iu4Var.c(et4Var6);
                            z10 = true;
                            break;
                        case 7:
                            et4Var6.M(yu4Var4.d, yu4Var4.e, yu4Var4.f, yu4Var4.g);
                            iu4Var.a0(et4Var6, true);
                            iu4Var.h(et4Var6);
                            z10 = true;
                            break;
                        case 8:
                            iu4Var.c0(null);
                            z10 = true;
                            break;
                        case 9:
                            iu4Var.c0(et4Var6);
                            z10 = true;
                            break;
                        case 10:
                            yu4Var4.i = et4Var6.d0;
                            iu4Var.b0(et4Var6, yu4Var4.h);
                            z10 = true;
                            break;
                    }
                }
                continue;
            } else {
                te0Var2.c(1);
                iu4 iu4Var2 = te0Var2.q;
                ArrayList arrayList10 = te0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    yu4 yu4Var5 = (yu4) arrayList10.get(i19);
                    et4 et4Var7 = yu4Var5.b;
                    if (et4Var7 != null) {
                        if (et4Var7.Z != null) {
                            et4Var7.j().a = false;
                        }
                        int i20 = te0Var2.f;
                        if (et4Var7.Z != null || i20 != 0) {
                            et4Var7.j();
                            et4Var7.Z.getClass();
                        }
                        et4Var7.j();
                        et4Var7.Z.getClass();
                    }
                    switch (yu4Var5.a) {
                        case 1:
                            str = str2;
                            et4Var7.M(yu4Var5.d, yu4Var5.e, yu4Var5.f, yu4Var5.g);
                            iu4Var2.a0(et4Var7, false);
                            iu4Var2.a(et4Var7);
                            break;
                        case 2:
                        default:
                            lm4.f(yu4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            et4Var7.M(yu4Var5.d, yu4Var5.e, yu4Var5.f, yu4Var5.g);
                            iu4Var2.V(et4Var7);
                            break;
                        case 4:
                            str = str2;
                            et4Var7.M(yu4Var5.d, yu4Var5.e, yu4Var5.f, yu4Var5.g);
                            iu4Var2.J(et4Var7);
                            break;
                        case 5:
                            str = str2;
                            et4Var7.M(yu4Var5.d, yu4Var5.e, yu4Var5.f, yu4Var5.g);
                            iu4Var2.a0(et4Var7, false);
                            e0(et4Var7);
                            break;
                        case 6:
                            str = str2;
                            et4Var7.M(yu4Var5.d, yu4Var5.e, yu4Var5.f, yu4Var5.g);
                            iu4Var2.h(et4Var7);
                            break;
                        case 7:
                            str = str2;
                            et4Var7.M(yu4Var5.d, yu4Var5.e, yu4Var5.f, yu4Var5.g);
                            iu4Var2.a0(et4Var7, false);
                            iu4Var2.c(et4Var7);
                            break;
                        case 8:
                            iu4Var2.c0(et4Var7);
                            str = str2;
                            break;
                        case 9:
                            iu4Var2.c0(null);
                            str = str2;
                            break;
                        case 10:
                            yu4Var5.h = et4Var7.d0;
                            iu4Var2.b0(et4Var7, yu4Var5.i);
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
                            et4 et4Var8 = (et4) it.next();
                            throw null;
                        }
                    } else {
                        pfc.e();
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
                            et4 et4Var9 = (et4) it2.next();
                            throw null;
                        }
                    } else {
                        pfc.e();
                        return;
                    }
                }
            }
        }
        for (int i24 = i; i24 < i2; i24++) {
            te0 te0Var3 = (te0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = te0Var3.a.size() - 1; size9 >= 0; size9--) {
                    et4 et4Var10 = ((yu4) te0Var3.a.get(size9)).b;
                    if (et4Var10 != null) {
                        g(et4Var10).j();
                    }
                }
            } else {
                ArrayList arrayList11 = te0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    et4 et4Var11 = ((yu4) obj5).b;
                    if (et4Var11 != null) {
                        g(et4Var11).j();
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
                    gya gyaVar = (gya) listIterator.previous();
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
            pfc.e();
        }
    }

    public final et4 C(int i) {
        aia aiaVar = this.c;
        ArrayList arrayList = (ArrayList) aiaVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            et4 et4Var = (et4) arrayList.get(size);
            if (et4Var != null && et4Var.O == i) {
                return et4Var;
            }
        }
        for (vu4 vu4Var : ((HashMap) aiaVar.c).values()) {
            if (vu4Var != null) {
                et4 et4Var2 = vu4Var.c;
                if (et4Var2.O == i) {
                    return et4Var2;
                }
            }
        }
        return null;
    }

    public final et4 D(String str) {
        aia aiaVar = this.c;
        ArrayList arrayList = (ArrayList) aiaVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            et4 et4Var = (et4) arrayList.get(size);
            if (et4Var != null && str.equals(et4Var.Q)) {
                return et4Var;
            }
        }
        for (vu4 vu4Var : ((HashMap) aiaVar.c).values()) {
            if (vu4Var != null) {
                et4 et4Var2 = vu4Var.c;
                if (str.equals(et4Var2.Q)) {
                    return et4Var2;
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

    public final ViewGroup G(et4 et4Var) {
        ViewGroup viewGroup = et4Var.W;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (et4Var.P > 0 && this.x.c()) {
            View b = this.x.b(et4Var.P);
            if (b instanceof ViewGroup) {
                return (ViewGroup) b;
            }
            return null;
        }
        return null;
    }

    public final cu4 H() {
        et4 et4Var = this.y;
        if (et4Var != null) {
            return et4Var.K.H();
        }
        return this.A;
    }

    public final in7 I() {
        et4 et4Var = this.y;
        if (et4Var != null) {
            return et4Var.K.I();
        }
        return this.B;
    }

    public final void J(et4 et4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + et4Var);
        }
        if (!et4Var.R) {
            et4Var.R = true;
            et4Var.a0 = !et4Var.a0;
            d0(et4Var);
        }
    }

    public final boolean M() {
        et4 et4Var = this.y;
        if (et4Var == null) {
            return true;
        }
        if (et4Var.t() && this.y.p().M()) {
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
        gt4 gt4Var;
        if (this.w == null && i != -1) {
            trb.b("No activity");
        } else if (z || i != this.v) {
            this.v = i;
            aia aiaVar = this.c;
            HashMap hashMap = (HashMap) aiaVar.c;
            ArrayList arrayList = (ArrayList) aiaVar.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                vu4 vu4Var = (vu4) hashMap.get(((et4) obj).e);
                if (vu4Var != null) {
                    vu4Var.j();
                }
            }
            for (vu4 vu4Var2 : hashMap.values()) {
                if (vu4Var2 != null) {
                    vu4Var2.j();
                    et4 et4Var = vu4Var2.c;
                    if (et4Var.x && !et4Var.v()) {
                        aiaVar.Q(vu4Var2);
                    }
                }
            }
            f0();
            if (this.G && (gt4Var = this.w) != null && this.v == 7) {
                gt4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (et4 et4Var : this.c.D()) {
                if (et4Var != null) {
                    et4Var.M.R();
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
        et4 et4Var = this.z;
        if (et4Var != null && i < 0 && et4Var.l().S()) {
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

    public final void V(et4 et4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + et4Var + " nesting=" + et4Var.J);
        }
        boolean v = et4Var.v();
        if (et4Var.S && v) {
            return;
        }
        aia aiaVar = this.c;
        synchronized (((ArrayList) aiaVar.b)) {
            ((ArrayList) aiaVar.b).remove(et4Var);
        }
        et4Var.w = false;
        if (L(et4Var)) {
            this.G = true;
        }
        et4Var.x = true;
        d0(et4Var);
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
            trb.b("Internal error with the back stack records");
        }
    }

    public final void X(Bundle bundle) {
        yt4 yt4Var;
        int i;
        boolean z;
        int i2;
        Bundle bundle2;
        vu4 vu4Var;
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
        aia aiaVar = this.c;
        HashMap hashMap2 = (HashMap) aiaVar.d;
        HashMap hashMap3 = (HashMap) aiaVar.c;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ku4 ku4Var = (ku4) bundle.getParcelable("state");
        if (ku4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = ku4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            yt4Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle c0 = aiaVar.c0((String) obj, null);
            if (c0 != null) {
                et4 et4Var = (et4) this.O.b.get(((uu4) c0.getParcelable("state")).b);
                if (et4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + et4Var);
                    } else {
                        i2 = 2;
                    }
                    vu4Var = new vu4(yt4Var, aiaVar, et4Var, c0);
                    bundle2 = c0;
                } else {
                    i2 = 2;
                    bundle2 = c0;
                    vu4Var = new vu4(this.o, this.c, this.w.b.getClassLoader(), H(), c0);
                }
                et4 et4Var2 = vu4Var.c;
                et4Var2.b = bundle2;
                et4Var2.K = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + et4Var2.e + "): " + et4Var2);
                }
                vu4Var.l(this.w.b.getClassLoader());
                aiaVar.P(vu4Var);
                vu4Var.e = this.v;
            }
        }
        lu4 lu4Var = this.O;
        lu4Var.getClass();
        ArrayList arrayList2 = new ArrayList(lu4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            et4 et4Var3 = (et4) obj2;
            if (hashMap3.get(et4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + et4Var3 + " that was not found in the set of active Fragments " + ku4Var.a);
                }
                this.O.f(et4Var3);
                et4Var3.K = this;
                vu4 vu4Var2 = new vu4(yt4Var, aiaVar, et4Var3);
                vu4Var2.e = 1;
                vu4Var2.j();
                et4Var3.x = true;
                vu4Var2.j();
            }
        }
        ArrayList arrayList3 = ku4Var.b;
        ((ArrayList) aiaVar.b).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                et4 w = aiaVar.w(str3);
                if (w != null) {
                    if (K(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + w);
                    }
                    aiaVar.b(w);
                } else {
                    trb.b(jo4.x("No instantiated fragment for (", str3, ")"));
                    return;
                }
            }
        }
        if (ku4Var.c != null) {
            this.d = new ArrayList(ku4Var.c.length);
            int i6 = 0;
            while (true) {
                ue0[] ue0VarArr = ku4Var.c;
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
                    obj4.h = p96.values()[ue0Var.c[i8]];
                    obj4.i = p96.values()[ue0Var.d[i8]];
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
                        ((yu4) te0Var.a.get(i16)).b = aiaVar.w(str4);
                    }
                }
                te0Var.c(1);
                if (K(2)) {
                    StringBuilder l = qs9.l(i6, "restoreAllState: back stack #", " (index ");
                    l.append(te0Var.s);
                    l.append("): ");
                    l.append(te0Var);
                    Log.v("FragmentManager", l.toString());
                    PrintWriter printWriter = new PrintWriter(new al6());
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
        this.k.set(ku4Var.d);
        String str5 = ku4Var.e;
        if (str5 != null) {
            et4 w2 = aiaVar.w(str5);
            this.z = w2;
            r(w2);
        }
        ArrayList arrayList5 = ku4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (ve0) ku4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(ku4Var.n);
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
        aia aiaVar = this.c;
        aiaVar.getClass();
        HashMap hashMap = (HashMap) aiaVar.c;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            vu4 vu4Var = (vu4) it.next();
            if (vu4Var != null) {
                et4 et4Var = vu4Var.c;
                String str = et4Var.e;
                Bundle bundle3 = new Bundle();
                et4 et4Var2 = vu4Var.c;
                if (et4Var2.a == -1 && (bundle = et4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new uu4(et4Var2));
                if (et4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    et4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    vu4Var.a.x(et4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    et4Var2.h0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = et4Var2.M.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = et4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = et4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = et4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                aiaVar.c0(str, bundle3);
                arrayList2.add(et4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + et4Var + ": " + et4Var.b);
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
            aia aiaVar2 = this.c;
            synchronized (((ArrayList) aiaVar2.b)) {
                if (((ArrayList) aiaVar2.b).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) aiaVar2.b).size());
                    ArrayList arrayList3 = (ArrayList) aiaVar2.b;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        et4 et4Var3 = (et4) obj;
                        arrayList.add(et4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + et4Var3.e + "): " + et4Var3);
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
                        StringBuilder l = qs9.l(i, "saveAllState: adding back stack #", ": ");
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
            et4 et4Var4 = this.z;
            if (et4Var4 != null) {
                obj2.e = et4Var4.e;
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

    public final vu4 a(et4 et4Var) {
        String str = et4Var.c0;
        if (str != null) {
            xu4.c(et4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + et4Var);
        }
        vu4 g = g(et4Var);
        et4Var.K = this;
        aia aiaVar = this.c;
        aiaVar.P(g);
        if (!et4Var.S) {
            aiaVar.b(et4Var);
            et4Var.x = false;
            et4Var.a0 = false;
            if (L(et4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(et4 et4Var, boolean z) {
        ViewGroup G = G(et4Var);
        if (G != null && (G instanceof it4)) {
            ((it4) G).setDrawDisappearingViewsLast(!z);
        }
    }

    public final void b(gt4 gt4Var, oye oyeVar, et4 et4Var) {
        lu4 lu4Var;
        String str;
        gt4 gt4Var2;
        if (this.w == null) {
            this.w = gt4Var;
            this.x = oyeVar;
            this.y = et4Var;
            CopyOnWriteArrayList copyOnWriteArrayList = this.p;
            if (et4Var != 0) {
                copyOnWriteArrayList.add(new du4(et4Var));
            } else if (gt4Var != null) {
                copyOnWriteArrayList.add(gt4Var);
            }
            if (this.y != null) {
                h0();
            }
            if (gt4Var != null) {
                e08 p = gt4Var.e.p();
                this.g = p;
                if (et4Var != 0) {
                    gt4Var2 = et4Var;
                } else {
                    gt4Var2 = gt4Var;
                }
                p.getClass();
                au4 au4Var = this.j;
                au4Var.getClass();
                aa6 m = gt4Var2.m();
                if (m.b != p96.a) {
                    au4Var.b.add(new c08(p, m, au4Var));
                    p.c();
                    au4Var.c = new z23(0, p, e08.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
                }
            }
            if (et4Var != 0) {
                lu4 lu4Var2 = et4Var.K.O;
                HashMap hashMap = lu4Var2.c;
                lu4Var = (lu4) hashMap.get(et4Var.e);
                if (lu4Var == null) {
                    lu4Var = new lu4(lu4Var2.e);
                    hashMap.put(et4Var.e, lu4Var);
                }
                this.O = lu4Var;
            } else if (gt4Var != null) {
                lu4Var = (lu4) new lx8(gt4Var.e.f(), lu4.h).g(lu4.class);
                this.O = lu4Var;
            } else {
                lu4Var = new lu4(false);
                this.O = lu4Var;
            }
            lu4Var.g = P();
            this.c.e = this.O;
            gt4 gt4Var3 = this.w;
            if (gt4Var3 != null && et4Var == 0) {
                op g = gt4Var3.g();
                g.f("android:support:fragments", new ss2(this, (byte) 2));
                Bundle c = g.c("android:support:fragments");
                if (c != null) {
                    X(c);
                }
            }
            gt4 gt4Var4 = this.w;
            if (gt4Var4 != null) {
                us2 us2Var = gt4Var4.e.x;
                if (et4Var != 0) {
                    str = o40.l(new StringBuilder(), et4Var.e, ":");
                } else {
                    str = "";
                }
                String concat = "FragmentManager:".concat(str);
                this.C = us2Var.c(concat.concat("StartActivityForResult"), new w9((byte) 1), new xl4(this, (byte) 3));
                this.D = us2Var.c(concat.concat("StartIntentSenderForResult"), new w9((byte) 3), new yl4(this, (byte) 3));
                this.E = us2Var.c(concat.concat("RequestPermissions"), new w9((byte) 0), new pd3(this, (byte) 8));
            }
            gt4 gt4Var5 = this.w;
            if (gt4Var5 != null) {
                gt4Var5.e.o(this.q);
            }
            gt4 gt4Var6 = this.w;
            if (gt4Var6 != null) {
                gt4Var6.e.E.add(this.r);
            }
            gt4 gt4Var7 = this.w;
            if (gt4Var7 != null) {
                gt4Var7.e.G.add(this.s);
            }
            gt4 gt4Var8 = this.w;
            if (gt4Var8 != null) {
                gt4Var8.e.H.add(this.t);
            }
            gt4 gt4Var9 = this.w;
            if (gt4Var9 != null && et4Var == 0) {
                lp3 lp3Var = gt4Var9.e.c;
                ((CopyOnWriteArrayList) lp3Var.c).add(this.u);
                ((Runnable) lp3Var.b).run();
                return;
            }
            return;
        }
        trb.b("Already attached");
    }

    public final void b0(et4 et4Var, p96 p96Var) {
        if (et4Var == this.c.w(et4Var.e) && (et4Var.L == null || et4Var.K == this)) {
            et4Var.d0 = p96Var;
        } else {
            p32.g("Fragment ", et4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(et4 et4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + et4Var);
        }
        if (et4Var.S) {
            et4Var.S = false;
            if (!et4Var.w) {
                this.c.b(et4Var);
                if (K(2)) {
                    Log.v("FragmentManager", "add from attach: " + et4Var);
                }
                if (L(et4Var)) {
                    this.G = true;
                }
            }
        }
    }

    public final void c0(et4 et4Var) {
        if (et4Var != null) {
            if (et4Var != this.c.w(et4Var.e) || (et4Var.L != null && et4Var.K != this)) {
                p32.g("Fragment ", et4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        et4 et4Var2 = this.z;
        this.z = et4Var;
        r(et4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(et4 et4Var) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup G = G(et4Var);
        if (G != null) {
            dt4 dt4Var = et4Var.Z;
            boolean z = false;
            if (dt4Var == null) {
                i = 0;
            } else {
                i = dt4Var.b;
            }
            if (dt4Var == null) {
                i2 = 0;
            } else {
                i2 = dt4Var.c;
            }
            int i5 = i2 + i;
            if (dt4Var == null) {
                i3 = 0;
            } else {
                i3 = dt4Var.d;
            }
            int i6 = i3 + i5;
            if (dt4Var == null) {
                i4 = 0;
            } else {
                i4 = dt4Var.e;
            }
            if (i4 + i6 > 0) {
                if (G.getTag(2131296735) == null) {
                    G.setTag(2131296735, et4Var);
                }
                et4 et4Var2 = (et4) G.getTag(2131296735);
                dt4 dt4Var2 = et4Var.Z;
                if (dt4Var2 != null) {
                    z = dt4Var2.a;
                }
                if (et4Var2.Z != null) {
                    et4Var2.j().a = z;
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
            ViewGroup viewGroup = ((vu4) obj).c.W;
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
                et4 et4Var = ((yu4) obj).b;
                if (et4Var != null && (viewGroup = et4Var.W) != null) {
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
            vu4 vu4Var = (vu4) obj;
            et4 et4Var = vu4Var.c;
            if (et4Var.X) {
                if (this.b) {
                    this.K = true;
                } else {
                    et4Var.X = false;
                    vu4Var.j();
                }
            }
        }
    }

    public final vu4 g(et4 et4Var) {
        String str = et4Var.e;
        aia aiaVar = this.c;
        vu4 vu4Var = (vu4) ((HashMap) aiaVar.c).get(str);
        if (vu4Var != null) {
            return vu4Var;
        }
        vu4 vu4Var2 = new vu4(this.o, aiaVar, et4Var);
        vu4Var2.l(this.w.b.getClassLoader());
        vu4Var2.e = this.v;
        return vu4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new al6());
        gt4 gt4Var = this.w;
        if (gt4Var != null) {
            try {
                gt4Var.e.dump("  ", null, printWriter, new String[0]);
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

    public final void h(et4 et4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + et4Var);
        }
        if (!et4Var.S) {
            et4Var.S = true;
            if (et4Var.w) {
                if (K(2)) {
                    Log.v("FragmentManager", "remove from detach: " + et4Var);
                }
                aia aiaVar = this.c;
                synchronized (((ArrayList) aiaVar.b)) {
                    ((ArrayList) aiaVar.b).remove(et4Var);
                }
                et4Var.w = false;
                if (L(et4Var)) {
                    this.G = true;
                }
                d0(et4Var);
            }
        }
    }

    public final void h0() {
        int i;
        synchronized (this.a) {
            boolean z = true;
            if (!this.a.isEmpty()) {
                au4 au4Var = this.j;
                au4Var.a = true;
                rv4 rv4Var = au4Var.c;
                if (rv4Var != null) {
                    rv4Var.invoke();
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
            au4 au4Var2 = this.j;
            au4Var2.a = z;
            rv4 rv4Var2 = au4Var2.c;
            if (rv4Var2 != null) {
                rv4Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (et4 et4Var : this.c.D()) {
            if (et4Var != null) {
                et4Var.onConfigurationChanged(configuration);
                if (z) {
                    et4Var.M.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        boolean z;
        if (this.v >= 1) {
            for (et4 et4Var : this.c.D()) {
                if (et4Var != null) {
                    if (!et4Var.R) {
                        z = et4Var.M.j();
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
        for (et4 et4Var : this.c.D()) {
            if (et4Var != null && N(et4Var)) {
                if (!et4Var.R) {
                    z = et4Var.M.k();
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(et4Var);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                et4 et4Var2 = (et4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(et4Var2)) {
                    et4Var2.getClass();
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
        gt4 gt4Var = this.w;
        aia aiaVar = this.c;
        if (gt4Var != null) {
            z = ((lu4) aiaVar.e).f;
        } else {
            Context context = gt4Var.b;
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
                    ((lu4) aiaVar.e).d((String) obj, false);
                }
            }
        }
        u(-1);
        gt4 gt4Var2 = this.w;
        if (gt4Var2 != null) {
            gt4Var2.e.E.remove(this.r);
        }
        gt4 gt4Var3 = this.w;
        if (gt4Var3 != null) {
            gt4Var3.e.y.remove(this.q);
        }
        gt4 gt4Var4 = this.w;
        if (gt4Var4 != null) {
            gt4Var4.e.G.remove(this.s);
        }
        gt4 gt4Var5 = this.w;
        if (gt4Var5 != null) {
            gt4Var5.e.H.remove(this.t);
        }
        gt4 gt4Var6 = this.w;
        if (gt4Var6 != null && this.y == null) {
            lp3 lp3Var = gt4Var6.e.c;
            bu4 bu4Var = this.u;
            ((CopyOnWriteArrayList) lp3Var.c).remove(bu4Var);
            if (((HashMap) lp3Var.d).remove(bu4Var) == null) {
                ((Runnable) lp3Var.b).run();
            } else {
                pfc.e();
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
        for (et4 et4Var : this.c.D()) {
            if (et4Var != null) {
                et4Var.V = true;
                if (z) {
                    et4Var.M.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (et4 et4Var : this.c.D()) {
            if (et4Var != null && z) {
                et4Var.M.n(true);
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
            et4 et4Var = (et4) obj;
            if (et4Var != null) {
                et4Var.u();
                et4Var.M.o();
            }
        }
    }

    public final boolean p() {
        boolean z;
        if (this.v >= 1) {
            for (et4 et4Var : this.c.D()) {
                if (et4Var != null) {
                    if (!et4Var.R) {
                        z = et4Var.M.p();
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
            for (et4 et4Var : this.c.D()) {
                if (et4Var != null && !et4Var.R) {
                    et4Var.M.q();
                }
            }
        }
    }

    public final void r(et4 et4Var) {
        if (et4Var != null) {
            if (et4Var == this.c.w(et4Var.e)) {
                et4Var.K.getClass();
                boolean O = O(et4Var);
                Boolean bool = et4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    et4Var.s = Boolean.valueOf(O);
                    ju4 ju4Var = et4Var.M;
                    ju4Var.h0();
                    ju4Var.r(ju4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (et4 et4Var : this.c.D()) {
            if (et4Var != null && z) {
                et4Var.M.s(true);
            }
        }
    }

    public final boolean t() {
        boolean z;
        if (this.v < 1) {
            return false;
        }
        boolean z2 = false;
        for (et4 et4Var : this.c.D()) {
            if (et4Var != null && N(et4Var)) {
                if (!et4Var.R) {
                    z = et4Var.M.t();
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
        et4 et4Var = this.y;
        if (et4Var != null) {
            sb.append(et4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            gt4 gt4Var = this.w;
            if (gt4Var != null) {
                sb.append(gt4Var.getClass().getSimpleName());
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
            for (vu4 vu4Var : ((HashMap) this.c.c).values()) {
                if (vu4Var != null) {
                    vu4Var.e = i;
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
        String o = jo4.o(str, "    ");
        aia aiaVar = this.c;
        ArrayList arrayList = (ArrayList) aiaVar.b;
        String o2 = jo4.o(str, "    ");
        HashMap hashMap = (HashMap) aiaVar.c;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (vu4 vu4Var : hashMap.values()) {
                printWriter.print(str);
                if (vu4Var != null) {
                    et4 et4Var = vu4Var.c;
                    printWriter.println(et4Var);
                    et4Var.i(o2, fileDescriptor, printWriter, strArr);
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
                printWriter.println(((et4) arrayList.get(i)).toString());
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
                printWriter.println(((et4) this.e.get(i2)).toString());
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
                    printWriter.println((fu4) this.a.get(i4));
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

    public final void y(fu4 fu4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    trb.b("FragmentManager has been destroyed");
                    return;
                } else {
                    trb.b("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (P()) {
                trb.b("Can not perform this action after onSaveInstanceState");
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
            this.a.add(fu4Var);
            Z();
        }
    }

    public final void z(boolean z) {
        if (!this.b) {
            if (this.w == null) {
                if (this.J) {
                    trb.b("FragmentManager has been destroyed");
                    return;
                } else {
                    trb.b("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (Looper.myLooper() == this.w.c.getLooper()) {
                if (!z && P()) {
                    trb.b("Can not perform this action after onSaveInstanceState");
                    return;
                } else if (this.L == null) {
                    this.L = new ArrayList();
                    this.M = new ArrayList();
                    return;
                } else {
                    return;
                }
            } else {
                trb.b("Must be called from main thread of fragment host");
                return;
            }
        }
        trb.b("FragmentManager is already executing transactions");
    }
}
