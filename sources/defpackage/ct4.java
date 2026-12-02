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
public abstract class ct4 {
    public final ws4 A;
    public final xk7 B;
    public v9 C;
    public v9 D;
    public v9 E;
    public ArrayDeque F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ArrayList L;
    public ArrayList M;
    public ArrayList N;
    public ft4 O;
    public final fw3 P;
    public boolean b;
    public ArrayList e;
    public tw7 g;
    public final ArrayList n;
    public final tp4 o;
    public final CopyOnWriteArrayList p;
    public final ts4 q;
    public final ts4 r;
    public final ts4 s;
    public final ts4 t;
    public final vs4 u;
    public int v;
    public bs4 w;
    public bue x;
    public zr4 y;
    public zr4 z;
    public final ArrayList a = new ArrayList();
    public final hea c = new hea((byte) 6);
    public ArrayList d = new ArrayList();
    public final ss4 f = new ss4(this);
    public he0 h = null;
    public boolean i = false;
    public final us4 j = new us4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    public ct4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new tp4(this);
        this.p = new CopyOnWriteArrayList();
        this.q = new lv2(this) {
            public final ct4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                ct4 ct4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (ct4Var.M()) {
                            ct4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (ct4Var.M() && num.intValue() == 80) {
                            ct4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        dn7 dn7Var = (dn7) obj;
                        if (ct4Var.M()) {
                            boolean z = dn7Var.a;
                            ct4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        vi8 vi8Var = (vi8) obj;
                        if (ct4Var.M()) {
                            boolean z2 = vi8Var.a;
                            ct4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.r = new lv2(this) {
            public final ct4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                ct4 ct4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (ct4Var.M()) {
                            ct4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (ct4Var.M() && num.intValue() == 80) {
                            ct4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        dn7 dn7Var = (dn7) obj;
                        if (ct4Var.M()) {
                            boolean z = dn7Var.a;
                            ct4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        vi8 vi8Var = (vi8) obj;
                        if (ct4Var.M()) {
                            boolean z2 = vi8Var.a;
                            ct4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.s = new lv2(this) {
            public final ct4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                ct4 ct4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (ct4Var.M()) {
                            ct4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (ct4Var.M() && num.intValue() == 80) {
                            ct4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        dn7 dn7Var = (dn7) obj;
                        if (ct4Var.M()) {
                            boolean z = dn7Var.a;
                            ct4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        vi8 vi8Var = (vi8) obj;
                        if (ct4Var.M()) {
                            boolean z2 = vi8Var.a;
                            ct4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.t = new lv2(this) {
            public final ct4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                ct4 ct4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (ct4Var.M()) {
                            ct4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (ct4Var.M() && num.intValue() == 80) {
                            ct4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        dn7 dn7Var = (dn7) obj;
                        if (ct4Var.M()) {
                            boolean z = dn7Var.a;
                            ct4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        vi8 vi8Var = (vi8) obj;
                        if (ct4Var.M()) {
                            boolean z2 = vi8Var.a;
                            ct4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.u = new vs4(this);
        this.v = -1;
        this.A = new ws4(this);
        this.B = new xk7((byte) 20);
        this.F = new ArrayDeque();
        this.P = new fw3(this, (byte) 10);
    }

    public static HashSet F(he0 he0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < he0Var.a.size(); i++) {
            zr4 zr4Var = ((st4) he0Var.a.get(i)).b;
            if (zr4Var != null && he0Var.g) {
                hashSet.add(zr4Var);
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

    public static boolean L(zr4 zr4Var) {
        ArrayList q = zr4Var.M.c.q();
        int size = q.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = q.get(i);
            i++;
            zr4 zr4Var2 = (zr4) obj;
            if (zr4Var2 != null) {
                z = L(zr4Var2);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(zr4 zr4Var) {
        if (zr4Var != null) {
            if (zr4Var.U) {
                if (zr4Var.K == null || N(zr4Var.N)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean O(zr4 zr4Var) {
        if (zr4Var != null) {
            ct4 ct4Var = zr4Var.K;
            if (zr4Var == ct4Var.z && O(ct4Var.y)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void e0(zr4 zr4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + zr4Var);
        }
        if (zr4Var.R) {
            zr4Var.R = false;
            zr4Var.a0 = !zr4Var.a0;
        }
    }

    public final boolean A(boolean z) {
        boolean z2;
        he0 he0Var;
        z(z);
        if (!this.i && (he0Var = this.h) != null) {
            he0Var.r = false;
            he0Var.d();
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
                zr4 zr4Var = ((st4) obj).b;
                if (zr4Var != null) {
                    zr4Var.y = false;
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
                        z2 |= ((zs4) this.a.get(i2)).a(arrayList2, arrayList3);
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
        hea heaVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((he0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(heaVar.r());
        zr4 zr4Var = this.z;
        int i6 = i;
        boolean z5 = false;
        while (i6 < i2) {
            he0 he0Var = (he0) arrayList.get(i6);
            boolean booleanValue = ((Boolean) arrayList2.get(i6)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (!booleanValue) {
                ArrayList arrayList6 = he0Var.a;
                int i7 = 0;
                while (i7 < arrayList6.size()) {
                    st4 st4Var = (st4) arrayList6.get(i7);
                    boolean z6 = z4;
                    int i8 = st4Var.a;
                    int i9 = i6;
                    int i10 = 1;
                    if (i8 != 1) {
                        z3 = z5;
                        if (i8 != 2) {
                            if (i8 != 3 && i8 != 6) {
                                if (i8 != 7) {
                                    if (i8 == 8) {
                                        arrayList6.add(i7, new st4(9, zr4Var, 0));
                                        st4Var.c = true;
                                        i7++;
                                        zr4Var = st4Var.b;
                                    }
                                } else {
                                    i10 = 1;
                                }
                            } else {
                                arrayList5.remove(st4Var.b);
                                zr4 zr4Var2 = st4Var.b;
                                if (zr4Var2 == zr4Var) {
                                    arrayList6.add(i7, new st4(9, zr4Var2));
                                    i7++;
                                    zr4Var = null;
                                }
                            }
                            i10 = 1;
                        } else {
                            zr4 zr4Var3 = st4Var.b;
                            int i11 = zr4Var3.P;
                            int size = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size >= 0) {
                                int i12 = size;
                                zr4 zr4Var4 = (zr4) arrayList5.get(size);
                                if (zr4Var4.P == i11) {
                                    if (zr4Var4 == zr4Var3) {
                                        i4 = i11;
                                        z7 = true;
                                    } else {
                                        if (zr4Var4 == zr4Var) {
                                            i4 = i11;
                                            arrayList6.add(i7, new st4(9, zr4Var4, 0));
                                            i7++;
                                            i5 = 0;
                                            zr4Var = null;
                                        } else {
                                            i4 = i11;
                                            i5 = 0;
                                        }
                                        st4 st4Var2 = new st4(3, zr4Var4, i5);
                                        st4Var2.d = st4Var.d;
                                        st4Var2.f = st4Var.f;
                                        st4Var2.e = st4Var.e;
                                        st4Var2.g = st4Var.g;
                                        arrayList6.add(i7, st4Var2);
                                        arrayList5.remove(zr4Var4);
                                        i7++;
                                        zr4Var = zr4Var;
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
                                st4Var.a = 1;
                                st4Var.c = true;
                                arrayList5.add(zr4Var3);
                            }
                        }
                        i7 += i10;
                        z4 = z6;
                        i6 = i9;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(st4Var.b);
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
                ArrayList arrayList7 = he0Var.a;
                int size2 = arrayList7.size() - 1;
                while (size2 >= 0) {
                    st4 st4Var3 = (st4) arrayList7.get(size2);
                    int i14 = st4Var3.a;
                    if (i14 != i13) {
                        if (i14 != 3) {
                            switch (i14) {
                                case 8:
                                    zr4Var = null;
                                    break;
                                case 9:
                                    zr4Var = st4Var3.b;
                                    break;
                                case 10:
                                    st4Var3.i = st4Var3.h;
                                    break;
                            }
                            size2--;
                            i13 = 1;
                        }
                        arrayList5.add(st4Var3.b);
                        size2--;
                        i13 = 1;
                    }
                    arrayList5.remove(st4Var3.b);
                    size2--;
                    i13 = 1;
                }
            }
            if (!z2 && !he0Var.g) {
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
                ArrayList arrayList8 = ((he0) arrayList.get(i15)).a;
                int size3 = arrayList8.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj = arrayList8.get(i16);
                    i16++;
                    zr4 zr4Var5 = ((st4) obj).b;
                    if (zr4Var5 != null && zr4Var5.K != null) {
                        heaVar.w(g(zr4Var5));
                    }
                }
            }
        }
        String str2 = "Unknown cmd: ";
        int i17 = i;
        while (i17 < i2) {
            he0 he0Var2 = (he0) arrayList.get(i17);
            if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                he0Var2.c(-1);
                ct4 ct4Var = he0Var2.q;
                ArrayList arrayList9 = he0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    st4 st4Var4 = (st4) arrayList9.get(size4);
                    zr4 zr4Var6 = st4Var4.b;
                    if (zr4Var6 != null) {
                        if (zr4Var6.Z != null) {
                            zr4Var6.j().a = z10;
                        }
                        int i18 = he0Var2.f;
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
                        if (zr4Var6.Z != null || c != 0) {
                            zr4Var6.j();
                            zr4Var6.Z.getClass();
                        }
                        zr4Var6.j();
                        zr4Var6.Z.getClass();
                    }
                    switch (st4Var4.a) {
                        case 1:
                            zr4Var6.M(st4Var4.d, st4Var4.e, st4Var4.f, st4Var4.g);
                            z10 = true;
                            ct4Var.a0(zr4Var6, true);
                            ct4Var.V(zr4Var6);
                            break;
                        case 2:
                        default:
                            el4.e(st4Var4.a, str2);
                            return;
                        case 3:
                            zr4Var6.M(st4Var4.d, st4Var4.e, st4Var4.f, st4Var4.g);
                            ct4Var.a(zr4Var6);
                            z10 = true;
                            break;
                        case 4:
                            zr4Var6.M(st4Var4.d, st4Var4.e, st4Var4.f, st4Var4.g);
                            ct4Var.getClass();
                            e0(zr4Var6);
                            z10 = true;
                            break;
                        case 5:
                            zr4Var6.M(st4Var4.d, st4Var4.e, st4Var4.f, st4Var4.g);
                            ct4Var.a0(zr4Var6, true);
                            ct4Var.J(zr4Var6);
                            z10 = true;
                            break;
                        case 6:
                            zr4Var6.M(st4Var4.d, st4Var4.e, st4Var4.f, st4Var4.g);
                            ct4Var.c(zr4Var6);
                            z10 = true;
                            break;
                        case 7:
                            zr4Var6.M(st4Var4.d, st4Var4.e, st4Var4.f, st4Var4.g);
                            ct4Var.a0(zr4Var6, true);
                            ct4Var.h(zr4Var6);
                            z10 = true;
                            break;
                        case 8:
                            ct4Var.c0(null);
                            z10 = true;
                            break;
                        case 9:
                            ct4Var.c0(zr4Var6);
                            z10 = true;
                            break;
                        case 10:
                            st4Var4.i = zr4Var6.d0;
                            ct4Var.b0(zr4Var6, st4Var4.h);
                            z10 = true;
                            break;
                    }
                }
                continue;
            } else {
                he0Var2.c(1);
                ct4 ct4Var2 = he0Var2.q;
                ArrayList arrayList10 = he0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    st4 st4Var5 = (st4) arrayList10.get(i19);
                    zr4 zr4Var7 = st4Var5.b;
                    if (zr4Var7 != null) {
                        if (zr4Var7.Z != null) {
                            zr4Var7.j().a = false;
                        }
                        int i20 = he0Var2.f;
                        if (zr4Var7.Z != null || i20 != 0) {
                            zr4Var7.j();
                            zr4Var7.Z.getClass();
                        }
                        zr4Var7.j();
                        zr4Var7.Z.getClass();
                    }
                    switch (st4Var5.a) {
                        case 1:
                            str = str2;
                            zr4Var7.M(st4Var5.d, st4Var5.e, st4Var5.f, st4Var5.g);
                            ct4Var2.a0(zr4Var7, false);
                            ct4Var2.a(zr4Var7);
                            break;
                        case 2:
                        default:
                            el4.e(st4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            zr4Var7.M(st4Var5.d, st4Var5.e, st4Var5.f, st4Var5.g);
                            ct4Var2.V(zr4Var7);
                            break;
                        case 4:
                            str = str2;
                            zr4Var7.M(st4Var5.d, st4Var5.e, st4Var5.f, st4Var5.g);
                            ct4Var2.J(zr4Var7);
                            break;
                        case 5:
                            str = str2;
                            zr4Var7.M(st4Var5.d, st4Var5.e, st4Var5.f, st4Var5.g);
                            ct4Var2.a0(zr4Var7, false);
                            e0(zr4Var7);
                            break;
                        case 6:
                            str = str2;
                            zr4Var7.M(st4Var5.d, st4Var5.e, st4Var5.f, st4Var5.g);
                            ct4Var2.h(zr4Var7);
                            break;
                        case 7:
                            str = str2;
                            zr4Var7.M(st4Var5.d, st4Var5.e, st4Var5.f, st4Var5.g);
                            ct4Var2.a0(zr4Var7, false);
                            ct4Var2.c(zr4Var7);
                            break;
                        case 8:
                            ct4Var2.c0(zr4Var7);
                            str = str2;
                            break;
                        case 9:
                            ct4Var2.c0(null);
                            str = str2;
                            break;
                        case 10:
                            st4Var5.h = zr4Var7.d0;
                            ct4Var2.b0(zr4Var7, st4Var5.i);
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
                linkedHashSet.addAll(F((he0) obj2));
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
                            zr4 zr4Var8 = (zr4) it.next();
                            throw null;
                        }
                    } else {
                        rkc.c();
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
                            zr4 zr4Var9 = (zr4) it2.next();
                            throw null;
                        }
                    } else {
                        rkc.c();
                        return;
                    }
                }
            }
        }
        for (int i24 = i; i24 < i2; i24++) {
            he0 he0Var3 = (he0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = he0Var3.a.size() - 1; size9 >= 0; size9--) {
                    zr4 zr4Var10 = ((st4) he0Var3.a.get(size9)).b;
                    if (zr4Var10 != null) {
                        g(zr4Var10).j();
                    }
                }
            } else {
                ArrayList arrayList11 = he0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    zr4 zr4Var11 = ((st4) obj5).b;
                    if (zr4Var11 != null) {
                        g(zr4Var11).j();
                    }
                }
            }
        }
        Q(this.v, true);
        int i26 = i;
        Iterator it3 = f(i26, i2, arrayList).iterator();
        while (it3.hasNext()) {
            se3 se3Var = (se3) it3.next();
            se3Var.e = booleanValue2;
            synchronized (se3Var.b) {
                se3Var.e();
                ArrayList arrayList12 = se3Var.b;
                ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                if (listIterator.hasPrevious()) {
                    iua iuaVar = (iua) listIterator.previous();
                    throw null;
                }
            }
            se3Var.b();
        }
        while (i26 < i2) {
            he0 he0Var4 = (he0) arrayList.get(i26);
            if (((Boolean) arrayList2.get(i26)).booleanValue() && he0Var4.s >= 0) {
                he0Var4.s = -1;
            }
            if (he0Var4.p != null) {
                for (int i27 = 0; i27 < he0Var4.p.size(); i27++) {
                    ((Runnable) he0Var4.p.get(i27)).run();
                }
                he0Var4.p = null;
            }
            i26++;
        }
        if (z9 && arrayList3.size() > 0) {
            arrayList3.get(0).getClass();
            rkc.c();
        }
    }

    public final zr4 C(int i) {
        hea heaVar = this.c;
        ArrayList arrayList = (ArrayList) heaVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            zr4 zr4Var = (zr4) arrayList.get(size);
            if (zr4Var != null && zr4Var.O == i) {
                return zr4Var;
            }
        }
        for (pt4 pt4Var : ((HashMap) heaVar.b).values()) {
            if (pt4Var != null) {
                zr4 zr4Var2 = pt4Var.c;
                if (zr4Var2.O == i) {
                    return zr4Var2;
                }
            }
        }
        return null;
    }

    public final zr4 D(String str) {
        hea heaVar = this.c;
        ArrayList arrayList = (ArrayList) heaVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            zr4 zr4Var = (zr4) arrayList.get(size);
            if (zr4Var != null && str.equals(zr4Var.Q)) {
                return zr4Var;
            }
        }
        for (pt4 pt4Var : ((HashMap) heaVar.b).values()) {
            if (pt4Var != null) {
                zr4 zr4Var2 = pt4Var.c;
                if (str.equals(zr4Var2.Q)) {
                    return zr4Var2;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((se3) it.next()).getClass();
        }
    }

    public final ViewGroup G(zr4 zr4Var) {
        ViewGroup viewGroup = zr4Var.W;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (zr4Var.P > 0 && this.x.c()) {
            View b = this.x.b(zr4Var.P);
            if (b instanceof ViewGroup) {
                return (ViewGroup) b;
            }
            return null;
        }
        return null;
    }

    public final ws4 H() {
        zr4 zr4Var = this.y;
        if (zr4Var != null) {
            return zr4Var.K.H();
        }
        return this.A;
    }

    public final xk7 I() {
        zr4 zr4Var = this.y;
        if (zr4Var != null) {
            return zr4Var.K.I();
        }
        return this.B;
    }

    public final void J(zr4 zr4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + zr4Var);
        }
        if (!zr4Var.R) {
            zr4Var.R = true;
            zr4Var.a0 = !zr4Var.a0;
            d0(zr4Var);
        }
    }

    public final boolean M() {
        zr4 zr4Var = this.y;
        if (zr4Var == null) {
            return true;
        }
        if (zr4Var.t() && this.y.p().M()) {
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
        bs4 bs4Var;
        if (this.w == null && i != -1) {
            knb.g("No activity");
        } else if (z || i != this.v) {
            this.v = i;
            hea heaVar = this.c;
            HashMap hashMap = (HashMap) heaVar.b;
            ArrayList arrayList = (ArrayList) heaVar.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                pt4 pt4Var = (pt4) hashMap.get(((zr4) obj).e);
                if (pt4Var != null) {
                    pt4Var.j();
                }
            }
            for (pt4 pt4Var2 : hashMap.values()) {
                if (pt4Var2 != null) {
                    pt4Var2.j();
                    zr4 zr4Var = pt4Var2.c;
                    if (zr4Var.x && !zr4Var.v()) {
                        heaVar.x(pt4Var2);
                    }
                }
            }
            f0();
            if (this.G && (bs4Var = this.w) != null && this.v == 7) {
                bs4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (zr4 zr4Var : this.c.r()) {
                if (zr4Var != null) {
                    zr4Var.M.R();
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
        zr4 zr4Var = this.z;
        if (zr4Var != null && i < 0 && zr4Var.l().S()) {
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
                        he0 he0Var = (he0) this.d.get(size);
                        if (i < 0 || i != he0Var.s) {
                            size--;
                        } else if (z) {
                            i3 = size;
                            while (i3 > 0) {
                                he0 he0Var2 = (he0) this.d.get(i3 - 1);
                                if (i < 0 || i != he0Var2.s) {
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
            arrayList.add((he0) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void V(zr4 zr4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + zr4Var + " nesting=" + zr4Var.J);
        }
        boolean v = zr4Var.v();
        if (zr4Var.S && v) {
            return;
        }
        hea heaVar = this.c;
        synchronized (((ArrayList) heaVar.a)) {
            ((ArrayList) heaVar.a).remove(zr4Var);
        }
        zr4Var.w = false;
        if (L(zr4Var)) {
            this.G = true;
        }
        zr4Var.x = true;
        d0(zr4Var);
    }

    public final void W(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    if (!((he0) arrayList.get(i)).o) {
                        if (i2 != i) {
                            B(arrayList, arrayList2, i2, i);
                        }
                        i2 = i + 1;
                        if (((Boolean) arrayList2.get(i)).booleanValue()) {
                            while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((he0) arrayList.get(i2)).o) {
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
            knb.g("Internal error with the back stack records");
        }
    }

    public final void X(Bundle bundle) {
        tp4 tp4Var;
        int i;
        boolean z;
        int i2;
        Bundle bundle2;
        pt4 pt4Var;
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
        hea heaVar = this.c;
        HashMap hashMap2 = (HashMap) heaVar.c;
        HashMap hashMap3 = (HashMap) heaVar.b;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        et4 et4Var = (et4) bundle.getParcelable("state");
        if (et4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = et4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            tp4Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle H = heaVar.H((String) obj, null);
            if (H != null) {
                zr4 zr4Var = (zr4) this.O.b.get(((ot4) H.getParcelable("state")).b);
                if (zr4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + zr4Var);
                    } else {
                        i2 = 2;
                    }
                    pt4Var = new pt4(tp4Var, heaVar, zr4Var, H);
                    bundle2 = H;
                } else {
                    i2 = 2;
                    bundle2 = H;
                    pt4Var = new pt4(this.o, this.c, this.w.b.getClassLoader(), H(), H);
                }
                zr4 zr4Var2 = pt4Var.c;
                zr4Var2.b = bundle2;
                zr4Var2.K = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + zr4Var2.e + "): " + zr4Var2);
                }
                pt4Var.l(this.w.b.getClassLoader());
                heaVar.w(pt4Var);
                pt4Var.e = this.v;
            }
        }
        ft4 ft4Var = this.O;
        ft4Var.getClass();
        ArrayList arrayList2 = new ArrayList(ft4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            zr4 zr4Var3 = (zr4) obj2;
            if (hashMap3.get(zr4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + zr4Var3 + " that was not found in the set of active Fragments " + et4Var.a);
                }
                this.O.f(zr4Var3);
                zr4Var3.K = this;
                pt4 pt4Var2 = new pt4(tp4Var, heaVar, zr4Var3);
                pt4Var2.e = 1;
                pt4Var2.j();
                zr4Var3.x = true;
                pt4Var2.j();
            }
        }
        ArrayList arrayList3 = et4Var.b;
        ((ArrayList) heaVar.a).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                zr4 m = heaVar.m(str3);
                if (m != null) {
                    if (K(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + m);
                    }
                    heaVar.c(m);
                } else {
                    knb.g(jg4.y("No instantiated fragment for (", str3, ")"));
                    return;
                }
            }
        }
        if (et4Var.c != null) {
            this.d = new ArrayList(et4Var.c.length);
            int i6 = 0;
            while (true) {
                ie0[] ie0VarArr = et4Var.c;
                if (i6 >= ie0VarArr.length) {
                    break;
                }
                ie0 ie0Var = ie0VarArr[i6];
                ArrayList arrayList4 = ie0Var.b;
                he0 he0Var = new he0(this);
                int[] iArr = ie0Var.a;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    ?? obj4 = new Object();
                    int i9 = i7 + 1;
                    obj4.a = iArr[i7];
                    if (K(2)) {
                        Log.v("FragmentManager", "Instantiate " + he0Var + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    obj4.h = w66.values()[ie0Var.c[i8]];
                    obj4.i = w66.values()[ie0Var.d[i8]];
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
                    he0Var.b = i11;
                    he0Var.c = i12;
                    he0Var.d = i14;
                    he0Var.e = i15;
                    he0Var.b(obj4);
                    i8++;
                    iArr = iArr2;
                }
                he0Var.f = ie0Var.e;
                he0Var.h = ie0Var.f;
                he0Var.g = true;
                he0Var.i = ie0Var.n;
                he0Var.j = ie0Var.r;
                he0Var.k = ie0Var.s;
                he0Var.l = ie0Var.w;
                he0Var.m = ie0Var.x;
                he0Var.n = ie0Var.y;
                he0Var.o = ie0Var.E;
                he0Var.s = ie0Var.h;
                for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                    String str4 = (String) arrayList4.get(i16);
                    if (str4 != null) {
                        ((st4) he0Var.a.get(i16)).b = heaVar.m(str4);
                    }
                }
                he0Var.c(1);
                if (K(2)) {
                    StringBuilder m2 = dn9.m(i6, "restoreAllState: back stack #", " (index ");
                    m2.append(he0Var.s);
                    m2.append("): ");
                    m2.append(he0Var);
                    Log.v("FragmentManager", m2.toString());
                    PrintWriter printWriter = new PrintWriter(new hi6());
                    he0Var.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(he0Var);
                i6++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = new ArrayList();
        }
        this.k.set(et4Var.d);
        String str5 = et4Var.e;
        if (str5 != null) {
            zr4 m3 = heaVar.m(str5);
            this.z = m3;
            r(m3);
        }
        ArrayList arrayList5 = et4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (je0) et4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(et4Var.n);
    }

    public final Bundle Y() {
        int i;
        ArrayList arrayList;
        ie0[] ie0VarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        E();
        x();
        A(true);
        this.H = true;
        this.O.g = true;
        hea heaVar = this.c;
        heaVar.getClass();
        HashMap hashMap = (HashMap) heaVar.b;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            pt4 pt4Var = (pt4) it.next();
            if (pt4Var != null) {
                zr4 zr4Var = pt4Var.c;
                String str = zr4Var.e;
                Bundle bundle3 = new Bundle();
                zr4 zr4Var2 = pt4Var.c;
                if (zr4Var2.a == -1 && (bundle = zr4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new ot4(zr4Var2));
                if (zr4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    zr4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    pt4Var.a.Q(zr4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    zr4Var2.h0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = zr4Var2.M.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = zr4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = zr4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = zr4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                heaVar.H(str, bundle3);
                arrayList2.add(zr4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + zr4Var + ": " + zr4Var.b);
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
            hea heaVar2 = this.c;
            synchronized (((ArrayList) heaVar2.a)) {
                if (((ArrayList) heaVar2.a).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) heaVar2.a).size());
                    ArrayList arrayList3 = (ArrayList) heaVar2.a;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        zr4 zr4Var3 = (zr4) obj;
                        arrayList.add(zr4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + zr4Var3.e + "): " + zr4Var3);
                        }
                    }
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                ie0VarArr = new ie0[size2];
                for (i = 0; i < size2; i++) {
                    ie0VarArr[i] = new ie0((he0) this.d.get(i));
                    if (K(2)) {
                        StringBuilder m = dn9.m(i, "saveAllState: adding back stack #", ": ");
                        m.append(this.d.get(i));
                        Log.v("FragmentManager", m.toString());
                    }
                }
            } else {
                ie0VarArr = null;
            }
            ?? obj2 = new Object();
            obj2.e = null;
            ArrayList arrayList4 = new ArrayList();
            obj2.f = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            obj2.h = arrayList5;
            obj2.a = arrayList2;
            obj2.b = arrayList;
            obj2.c = ie0VarArr;
            obj2.d = this.k.get();
            zr4 zr4Var4 = this.z;
            if (zr4Var4 != null) {
                obj2.e = zr4Var4.e;
            }
            arrayList4.addAll(this.l.keySet());
            arrayList5.addAll(this.l.values());
            obj2.n = new ArrayList(this.F);
            bundle2.putParcelable("state", obj2);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(z00.i("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(z00.i("fragment_", str3), (Bundle) hashMap2.get(str3));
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

    public final pt4 a(zr4 zr4Var) {
        String str = zr4Var.c0;
        if (str != null) {
            rt4.c(zr4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + zr4Var);
        }
        pt4 g = g(zr4Var);
        zr4Var.K = this;
        hea heaVar = this.c;
        heaVar.w(g);
        if (!zr4Var.S) {
            heaVar.c(zr4Var);
            zr4Var.x = false;
            zr4Var.a0 = false;
            if (L(zr4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(zr4 zr4Var, boolean z) {
        ViewGroup G = G(zr4Var);
        if (G != null && (G instanceof ds4)) {
            ((ds4) G).setDrawDisappearingViewsLast(!z);
        }
    }

    public final void b(bs4 bs4Var, bue bueVar, zr4 zr4Var) {
        ft4 ft4Var;
        String str;
        bs4 bs4Var2;
        if (this.w == null) {
            this.w = bs4Var;
            this.x = bueVar;
            this.y = zr4Var;
            CopyOnWriteArrayList copyOnWriteArrayList = this.p;
            if (zr4Var != 0) {
                copyOnWriteArrayList.add(new xs4(zr4Var));
            } else if (bs4Var != null) {
                copyOnWriteArrayList.add(bs4Var);
            }
            if (this.y != null) {
                h0();
            }
            if (bs4Var != null) {
                tw7 p = bs4Var.e.p();
                this.g = p;
                if (zr4Var != 0) {
                    bs4Var2 = zr4Var;
                } else {
                    bs4Var2 = bs4Var;
                }
                p.getClass();
                us4 us4Var = this.j;
                us4Var.getClass();
                h76 m = bs4Var2.m();
                if (m.b != w66.a) {
                    us4Var.b.add(new rw7(p, m, us4Var));
                    p.c();
                    us4Var.c = new f23(0, p, tw7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
                }
            }
            if (zr4Var != 0) {
                ft4 ft4Var2 = zr4Var.K.O;
                HashMap hashMap = ft4Var2.c;
                ft4Var = (ft4) hashMap.get(zr4Var.e);
                if (ft4Var == null) {
                    ft4Var = new ft4(ft4Var2.e);
                    hashMap.put(zr4Var.e, ft4Var);
                }
                this.O = ft4Var;
            } else if (bs4Var != null) {
                ft4Var = (ft4) new yc9(bs4Var.e.f(), ft4.h).m(ft4.class);
                this.O = ft4Var;
            } else {
                ft4Var = new ft4(false);
                this.O = ft4Var;
            }
            ft4Var.g = P();
            this.c.d = this.O;
            bs4 bs4Var3 = this.w;
            if (bs4Var3 != null && zr4Var == 0) {
                ap g = bs4Var3.g();
                g.f("android:support:fragments", new xr2(this, (byte) 2));
                Bundle c = g.c("android:support:fragments");
                if (c != null) {
                    X(c);
                }
            }
            bs4 bs4Var4 = this.w;
            if (bs4Var4 != null) {
                zr2 zr2Var = bs4Var4.e.x;
                if (zr4Var != 0) {
                    str = z00.k(new StringBuilder(), zr4Var.e, ":");
                } else {
                    str = "";
                }
                String concat = "FragmentManager:".concat(str);
                this.C = zr2Var.c(concat.concat("StartActivityForResult"), new t9((byte) 1), new nz3(this, (byte) 6));
                this.D = zr2Var.c(concat.concat("StartIntentSenderForResult"), new t9((byte) 3), new co4(this, (byte) 2));
                this.E = zr2Var.c(concat.concat("RequestPermissions"), new t9((byte) 0), new zo3(this, (byte) 5));
            }
            bs4 bs4Var5 = this.w;
            if (bs4Var5 != null) {
                bs4Var5.e.o(this.q);
            }
            bs4 bs4Var6 = this.w;
            if (bs4Var6 != null) {
                bs4Var6.e.E.add(this.r);
            }
            bs4 bs4Var7 = this.w;
            if (bs4Var7 != null) {
                bs4Var7.e.G.add(this.s);
            }
            bs4 bs4Var8 = this.w;
            if (bs4Var8 != null) {
                bs4Var8.e.H.add(this.t);
            }
            bs4 bs4Var9 = this.w;
            if (bs4Var9 != null && zr4Var == 0) {
                no3 no3Var = bs4Var9.e.c;
                ((CopyOnWriteArrayList) no3Var.c).add(this.u);
                ((Runnable) no3Var.b).run();
                return;
            }
            return;
        }
        knb.g("Already attached");
    }

    public final void b0(zr4 zr4Var, w66 w66Var) {
        if (zr4Var == this.c.m(zr4Var.e) && (zr4Var.L == null || zr4Var.K == this)) {
            zr4Var.d0 = w66Var;
        } else {
            k32.h("Fragment ", zr4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(zr4 zr4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + zr4Var);
        }
        if (zr4Var.S) {
            zr4Var.S = false;
            if (!zr4Var.w) {
                this.c.c(zr4Var);
                if (K(2)) {
                    Log.v("FragmentManager", "add from attach: " + zr4Var);
                }
                if (L(zr4Var)) {
                    this.G = true;
                }
            }
        }
    }

    public final void c0(zr4 zr4Var) {
        if (zr4Var != null) {
            if (zr4Var != this.c.m(zr4Var.e) || (zr4Var.L != null && zr4Var.K != this)) {
                k32.h("Fragment ", zr4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        zr4 zr4Var2 = this.z;
        this.z = zr4Var;
        r(zr4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(zr4 zr4Var) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup G = G(zr4Var);
        if (G != null) {
            yr4 yr4Var = zr4Var.Z;
            boolean z = false;
            if (yr4Var == null) {
                i = 0;
            } else {
                i = yr4Var.b;
            }
            if (yr4Var == null) {
                i2 = 0;
            } else {
                i2 = yr4Var.c;
            }
            int i5 = i2 + i;
            if (yr4Var == null) {
                i3 = 0;
            } else {
                i3 = yr4Var.d;
            }
            int i6 = i3 + i5;
            if (yr4Var == null) {
                i4 = 0;
            } else {
                i4 = yr4Var.e;
            }
            if (i4 + i6 > 0) {
                if (G.getTag(2131296735) == null) {
                    G.setTag(2131296735, zr4Var);
                }
                zr4 zr4Var2 = (zr4) G.getTag(2131296735);
                yr4 yr4Var2 = zr4Var.Z;
                if (yr4Var2 != null) {
                    z = yr4Var2.a;
                }
                if (zr4Var2.Z != null) {
                    zr4Var2.j().a = z;
                }
            }
        }
    }

    public final HashSet e() {
        se3 se3Var;
        HashSet hashSet = new HashSet();
        ArrayList p = this.c.p();
        int size = p.size();
        int i = 0;
        while (i < size) {
            Object obj = p.get(i);
            i++;
            ViewGroup viewGroup = ((pt4) obj).c.W;
            if (viewGroup != null) {
                I().getClass();
                Object tag = viewGroup.getTag(2131296663);
                if (tag instanceof se3) {
                    se3Var = (se3) tag;
                } else {
                    se3Var = new se3(viewGroup);
                    viewGroup.setTag(2131296663, se3Var);
                }
                hashSet.add(se3Var);
            }
        }
        return hashSet;
    }

    public final HashSet f(int i, int i2, ArrayList arrayList) {
        ViewGroup viewGroup;
        se3 se3Var;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((he0) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                zr4 zr4Var = ((st4) obj).b;
                if (zr4Var != null && (viewGroup = zr4Var.W) != null) {
                    I().getClass();
                    Object tag = viewGroup.getTag(2131296663);
                    if (tag instanceof se3) {
                        se3Var = (se3) tag;
                    } else {
                        se3Var = new se3(viewGroup);
                        viewGroup.setTag(2131296663, se3Var);
                    }
                    hashSet.add(se3Var);
                }
            }
            i++;
        }
        return hashSet;
    }

    public final void f0() {
        ArrayList p = this.c.p();
        int size = p.size();
        int i = 0;
        while (i < size) {
            Object obj = p.get(i);
            i++;
            pt4 pt4Var = (pt4) obj;
            zr4 zr4Var = pt4Var.c;
            if (zr4Var.X) {
                if (this.b) {
                    this.K = true;
                } else {
                    zr4Var.X = false;
                    pt4Var.j();
                }
            }
        }
    }

    public final pt4 g(zr4 zr4Var) {
        String str = zr4Var.e;
        hea heaVar = this.c;
        pt4 pt4Var = (pt4) ((HashMap) heaVar.b).get(str);
        if (pt4Var != null) {
            return pt4Var;
        }
        pt4 pt4Var2 = new pt4(this.o, heaVar, zr4Var);
        pt4Var2.l(this.w.b.getClassLoader());
        pt4Var2.e = this.v;
        return pt4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new hi6());
        bs4 bs4Var = this.w;
        if (bs4Var != null) {
            try {
                bs4Var.e.dump("  ", null, printWriter, new String[0]);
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

    public final void h(zr4 zr4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + zr4Var);
        }
        if (!zr4Var.S) {
            zr4Var.S = true;
            if (zr4Var.w) {
                if (K(2)) {
                    Log.v("FragmentManager", "remove from detach: " + zr4Var);
                }
                hea heaVar = this.c;
                synchronized (((ArrayList) heaVar.a)) {
                    ((ArrayList) heaVar.a).remove(zr4Var);
                }
                zr4Var.w = false;
                if (L(zr4Var)) {
                    this.G = true;
                }
                d0(zr4Var);
            }
        }
    }

    public final void h0() {
        int i;
        synchronized (this.a) {
            boolean z = true;
            if (!this.a.isEmpty()) {
                us4 us4Var = this.j;
                us4Var.a = true;
                ku4 ku4Var = us4Var.c;
                if (ku4Var != null) {
                    ku4Var.invoke();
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
            us4 us4Var2 = this.j;
            us4Var2.a = z;
            ku4 ku4Var2 = us4Var2.c;
            if (ku4Var2 != null) {
                ku4Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (zr4 zr4Var : this.c.r()) {
            if (zr4Var != null) {
                zr4Var.onConfigurationChanged(configuration);
                if (z) {
                    zr4Var.M.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        boolean z;
        if (this.v >= 1) {
            for (zr4 zr4Var : this.c.r()) {
                if (zr4Var != null) {
                    if (!zr4Var.R) {
                        z = zr4Var.M.j();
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
        for (zr4 zr4Var : this.c.r()) {
            if (zr4Var != null && N(zr4Var)) {
                if (!zr4Var.R) {
                    z = zr4Var.M.k();
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(zr4Var);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                zr4 zr4Var2 = (zr4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(zr4Var2)) {
                    zr4Var2.getClass();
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
        bs4 bs4Var = this.w;
        hea heaVar = this.c;
        if (bs4Var != null) {
            z = ((ft4) heaVar.d).f;
        } else {
            Context context = bs4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z) {
            for (je0 je0Var : this.l.values()) {
                ArrayList arrayList = je0Var.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ft4) heaVar.d).d((String) obj, false);
                }
            }
        }
        u(-1);
        bs4 bs4Var2 = this.w;
        if (bs4Var2 != null) {
            bs4Var2.e.E.remove(this.r);
        }
        bs4 bs4Var3 = this.w;
        if (bs4Var3 != null) {
            bs4Var3.e.y.remove(this.q);
        }
        bs4 bs4Var4 = this.w;
        if (bs4Var4 != null) {
            bs4Var4.e.G.remove(this.s);
        }
        bs4 bs4Var5 = this.w;
        if (bs4Var5 != null) {
            bs4Var5.e.H.remove(this.t);
        }
        bs4 bs4Var6 = this.w;
        if (bs4Var6 != null && this.y == null) {
            no3 no3Var = bs4Var6.e.c;
            vs4 vs4Var = this.u;
            ((CopyOnWriteArrayList) no3Var.c).remove(vs4Var);
            if (((HashMap) no3Var.d).remove(vs4Var) == null) {
                ((Runnable) no3Var.b).run();
            } else {
                rkc.c();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it = this.j.b.iterator();
            while (it.hasNext()) {
                ((sb1) it.next()).cancel();
            }
            this.g = null;
        }
        v9 v9Var = this.C;
        if (v9Var != null) {
            v9Var.d.e(v9Var.b);
            v9 v9Var2 = this.D;
            v9Var2.d.e(v9Var2.b);
            v9 v9Var3 = this.E;
            v9Var3.d.e(v9Var3.b);
        }
    }

    public final void m(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (zr4 zr4Var : this.c.r()) {
            if (zr4Var != null) {
                zr4Var.V = true;
                if (z) {
                    zr4Var.M.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (zr4 zr4Var : this.c.r()) {
            if (zr4Var != null && z) {
                zr4Var.M.n(true);
            }
        }
    }

    public final void o() {
        ArrayList q = this.c.q();
        int size = q.size();
        int i = 0;
        while (i < size) {
            Object obj = q.get(i);
            i++;
            zr4 zr4Var = (zr4) obj;
            if (zr4Var != null) {
                zr4Var.u();
                zr4Var.M.o();
            }
        }
    }

    public final boolean p() {
        boolean z;
        if (this.v >= 1) {
            for (zr4 zr4Var : this.c.r()) {
                if (zr4Var != null) {
                    if (!zr4Var.R) {
                        z = zr4Var.M.p();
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
            for (zr4 zr4Var : this.c.r()) {
                if (zr4Var != null && !zr4Var.R) {
                    zr4Var.M.q();
                }
            }
        }
    }

    public final void r(zr4 zr4Var) {
        if (zr4Var != null) {
            if (zr4Var == this.c.m(zr4Var.e)) {
                zr4Var.K.getClass();
                boolean O = O(zr4Var);
                Boolean bool = zr4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    zr4Var.s = Boolean.valueOf(O);
                    dt4 dt4Var = zr4Var.M;
                    dt4Var.h0();
                    dt4Var.r(dt4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (zr4 zr4Var : this.c.r()) {
            if (zr4Var != null && z) {
                zr4Var.M.s(true);
            }
        }
    }

    public final boolean t() {
        boolean z;
        if (this.v < 1) {
            return false;
        }
        boolean z2 = false;
        for (zr4 zr4Var : this.c.r()) {
            if (zr4Var != null && N(zr4Var)) {
                if (!zr4Var.R) {
                    z = zr4Var.M.t();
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
        zr4 zr4Var = this.y;
        if (zr4Var != null) {
            sb.append(zr4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            bs4 bs4Var = this.w;
            if (bs4Var != null) {
                sb.append(bs4Var.getClass().getSimpleName());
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
            for (pt4 pt4Var : ((HashMap) this.c.b).values()) {
                if (pt4Var != null) {
                    pt4Var.e = i;
                }
            }
            Q(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((se3) it.next()).c();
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
        String o = jg4.o(str, "    ");
        hea heaVar = this.c;
        ArrayList arrayList = (ArrayList) heaVar.a;
        String o2 = jg4.o(str, "    ");
        HashMap hashMap = (HashMap) heaVar.b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (pt4 pt4Var : hashMap.values()) {
                printWriter.print(str);
                if (pt4Var != null) {
                    zr4 zr4Var = pt4Var.c;
                    printWriter.println(zr4Var);
                    zr4Var.i(o2, fileDescriptor, printWriter, strArr);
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
                printWriter.println(((zr4) arrayList.get(i)).toString());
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
                printWriter.println(((zr4) this.e.get(i2)).toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                he0 he0Var = (he0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(he0Var.toString());
                he0Var.g(o, printWriter, true);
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
                    printWriter.println((zs4) this.a.get(i4));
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
            ((se3) it.next()).c();
        }
    }

    public final void y(zs4 zs4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    knb.g("FragmentManager has been destroyed");
                    return;
                } else {
                    knb.g("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (P()) {
                knb.g("Can not perform this action after onSaveInstanceState");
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
            this.a.add(zs4Var);
            Z();
        }
    }

    public final void z(boolean z) {
        if (!this.b) {
            if (this.w == null) {
                if (this.J) {
                    knb.g("FragmentManager has been destroyed");
                    return;
                } else {
                    knb.g("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (Looper.myLooper() == this.w.c.getLooper()) {
                if (!z && P()) {
                    knb.g("Can not perform this action after onSaveInstanceState");
                    return;
                } else if (this.L == null) {
                    this.L = new ArrayList();
                    this.M = new ArrayList();
                    return;
                } else {
                    return;
                }
            } else {
                knb.g("Must be called from main thread of fragment host");
                return;
            }
        }
        knb.g("FragmentManager is already executing transactions");
    }
}
