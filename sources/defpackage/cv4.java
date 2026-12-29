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
public abstract class cv4 {
    public final wu4 A;
    public final d5i B;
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
    public fv4 O;
    public final ru3 P;
    public boolean b;
    public ArrayList e;
    public b28 g;
    public final ArrayList n;
    public final kf4 o;
    public final CopyOnWriteArrayList p;
    public final tu4 q;
    public final tu4 r;
    public final tu4 s;
    public final tu4 t;
    public final vu4 u;
    public int v;
    public cu4 w;
    public rph x;
    public au4 y;
    public au4 z;
    public final ArrayList a = new ArrayList();
    public final zzf c = new zzf((byte) 6);
    public ArrayList d = new ArrayList();
    public final su4 f = new su4(this);
    public jf0 h = null;
    public boolean i = false;
    public final uu4 j = new uu4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    public cv4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new kf4(this);
        this.p = new CopyOnWriteArrayList();
        this.q = new pv2(this) {
            public final cv4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                cv4 cv4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (cv4Var.M()) {
                            cv4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (cv4Var.M() && num.intValue() == 80) {
                            cv4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        tq7 tq7Var = (tq7) obj;
                        if (cv4Var.M()) {
                            boolean z = tq7Var.a;
                            cv4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        un8 un8Var = (un8) obj;
                        if (cv4Var.M()) {
                            boolean z2 = un8Var.a;
                            cv4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.r = new pv2(this) {
            public final cv4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                cv4 cv4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (cv4Var.M()) {
                            cv4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (cv4Var.M() && num.intValue() == 80) {
                            cv4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        tq7 tq7Var = (tq7) obj;
                        if (cv4Var.M()) {
                            boolean z = tq7Var.a;
                            cv4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        un8 un8Var = (un8) obj;
                        if (cv4Var.M()) {
                            boolean z2 = un8Var.a;
                            cv4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.s = new pv2(this) {
            public final cv4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                cv4 cv4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (cv4Var.M()) {
                            cv4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (cv4Var.M() && num.intValue() == 80) {
                            cv4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        tq7 tq7Var = (tq7) obj;
                        if (cv4Var.M()) {
                            boolean z = tq7Var.a;
                            cv4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        un8 un8Var = (un8) obj;
                        if (cv4Var.M()) {
                            boolean z2 = un8Var.a;
                            cv4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.t = new pv2(this) {
            public final cv4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                cv4 cv4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (cv4Var.M()) {
                            cv4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (cv4Var.M() && num.intValue() == 80) {
                            cv4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        tq7 tq7Var = (tq7) obj;
                        if (cv4Var.M()) {
                            boolean z = tq7Var.a;
                            cv4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        un8 un8Var = (un8) obj;
                        if (cv4Var.M()) {
                            boolean z2 = un8Var.a;
                            cv4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.u = new vu4(this);
        this.v = -1;
        this.A = new wu4(this);
        this.B = new d5i((byte) 21);
        this.F = new ArrayDeque();
        this.P = new ru3(this, (byte) 11);
    }

    public static HashSet F(jf0 jf0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < jf0Var.a.size(); i++) {
            au4 au4Var = ((sv4) jf0Var.a.get(i)).b;
            if (au4Var != null && jf0Var.g) {
                hashSet.add(au4Var);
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

    public static boolean L(au4 au4Var) {
        ArrayList r = au4Var.P.c.r();
        int size = r.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = r.get(i);
            i++;
            au4 au4Var2 = (au4) obj;
            if (au4Var2 != null) {
                z = L(au4Var2);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(au4 au4Var) {
        if (au4Var != null) {
            if (au4Var.X) {
                if (au4Var.N == null || N(au4Var.Q)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean O(au4 au4Var) {
        if (au4Var != null) {
            cv4 cv4Var = au4Var.N;
            if (au4Var == cv4Var.z && O(cv4Var.y)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void e0(au4 au4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + au4Var);
        }
        if (au4Var.U) {
            au4Var.U = false;
            au4Var.d0 = !au4Var.d0;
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
                au4 au4Var = ((sv4) obj).b;
                if (au4Var != null) {
                    au4Var.y = false;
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
                        z2 |= ((zu4) this.a.get(i2)).a(arrayList2, arrayList3);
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
        zzf zzfVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((jf0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(zzfVar.s());
        au4 au4Var = this.z;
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
                    sv4 sv4Var = (sv4) arrayList6.get(i7);
                    boolean z6 = z4;
                    int i8 = sv4Var.a;
                    int i9 = i6;
                    int i10 = 1;
                    if (i8 != 1) {
                        z3 = z5;
                        if (i8 != 2) {
                            if (i8 != 3 && i8 != 6) {
                                if (i8 != 7) {
                                    if (i8 == 8) {
                                        arrayList6.add(i7, new sv4(9, au4Var, 0));
                                        sv4Var.c = true;
                                        i7++;
                                        au4Var = sv4Var.b;
                                    }
                                } else {
                                    i10 = 1;
                                }
                            } else {
                                arrayList5.remove(sv4Var.b);
                                au4 au4Var2 = sv4Var.b;
                                if (au4Var2 == au4Var) {
                                    arrayList6.add(i7, new sv4(9, au4Var2));
                                    i7++;
                                    au4Var = null;
                                }
                            }
                            i10 = 1;
                        } else {
                            au4 au4Var3 = sv4Var.b;
                            int i11 = au4Var3.S;
                            int size = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size >= 0) {
                                int i12 = size;
                                au4 au4Var4 = (au4) arrayList5.get(size);
                                if (au4Var4.S == i11) {
                                    if (au4Var4 == au4Var3) {
                                        i4 = i11;
                                        z7 = true;
                                    } else {
                                        if (au4Var4 == au4Var) {
                                            i4 = i11;
                                            arrayList6.add(i7, new sv4(9, au4Var4, 0));
                                            i7++;
                                            i5 = 0;
                                            au4Var = null;
                                        } else {
                                            i4 = i11;
                                            i5 = 0;
                                        }
                                        sv4 sv4Var2 = new sv4(3, au4Var4, i5);
                                        sv4Var2.d = sv4Var.d;
                                        sv4Var2.f = sv4Var.f;
                                        sv4Var2.e = sv4Var.e;
                                        sv4Var2.g = sv4Var.g;
                                        arrayList6.add(i7, sv4Var2);
                                        arrayList5.remove(au4Var4);
                                        i7++;
                                        au4Var = au4Var;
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
                                sv4Var.a = 1;
                                sv4Var.c = true;
                                arrayList5.add(au4Var3);
                            }
                        }
                        i7 += i10;
                        z4 = z6;
                        i6 = i9;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(sv4Var.b);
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
                    sv4 sv4Var3 = (sv4) arrayList7.get(size2);
                    int i14 = sv4Var3.a;
                    if (i14 != i13) {
                        if (i14 != 3) {
                            switch (i14) {
                                case 8:
                                    au4Var = null;
                                    break;
                                case 9:
                                    au4Var = sv4Var3.b;
                                    break;
                                case 10:
                                    sv4Var3.i = sv4Var3.h;
                                    break;
                            }
                            size2--;
                            i13 = 1;
                        }
                        arrayList5.add(sv4Var3.b);
                        size2--;
                        i13 = 1;
                    }
                    arrayList5.remove(sv4Var3.b);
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
                    au4 au4Var5 = ((sv4) obj).b;
                    if (au4Var5 != null && au4Var5.N != null) {
                        zzfVar.u(g(au4Var5));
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
                cv4 cv4Var = jf0Var2.q;
                ArrayList arrayList9 = jf0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    sv4 sv4Var4 = (sv4) arrayList9.get(size4);
                    au4 au4Var6 = sv4Var4.b;
                    if (au4Var6 != null) {
                        if (au4Var6.c0 != null) {
                            au4Var6.j().a = z10;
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
                        if (au4Var6.c0 != null || c != 0) {
                            au4Var6.j();
                            au4Var6.c0.getClass();
                        }
                        au4Var6.j();
                        au4Var6.c0.getClass();
                    }
                    switch (sv4Var4.a) {
                        case 1:
                            au4Var6.M(sv4Var4.d, sv4Var4.e, sv4Var4.f, sv4Var4.g);
                            z10 = true;
                            cv4Var.a0(au4Var6, true);
                            cv4Var.V(au4Var6);
                            break;
                        case 2:
                        default:
                            dn7.i(sv4Var4.a, str2);
                            return;
                        case 3:
                            au4Var6.M(sv4Var4.d, sv4Var4.e, sv4Var4.f, sv4Var4.g);
                            cv4Var.a(au4Var6);
                            z10 = true;
                            break;
                        case 4:
                            au4Var6.M(sv4Var4.d, sv4Var4.e, sv4Var4.f, sv4Var4.g);
                            cv4Var.getClass();
                            e0(au4Var6);
                            z10 = true;
                            break;
                        case 5:
                            au4Var6.M(sv4Var4.d, sv4Var4.e, sv4Var4.f, sv4Var4.g);
                            cv4Var.a0(au4Var6, true);
                            cv4Var.J(au4Var6);
                            z10 = true;
                            break;
                        case 6:
                            au4Var6.M(sv4Var4.d, sv4Var4.e, sv4Var4.f, sv4Var4.g);
                            cv4Var.c(au4Var6);
                            z10 = true;
                            break;
                        case 7:
                            au4Var6.M(sv4Var4.d, sv4Var4.e, sv4Var4.f, sv4Var4.g);
                            cv4Var.a0(au4Var6, true);
                            cv4Var.h(au4Var6);
                            z10 = true;
                            break;
                        case 8:
                            cv4Var.c0(null);
                            z10 = true;
                            break;
                        case 9:
                            cv4Var.c0(au4Var6);
                            z10 = true;
                            break;
                        case 10:
                            sv4Var4.i = au4Var6.g0;
                            cv4Var.b0(au4Var6, sv4Var4.h);
                            z10 = true;
                            break;
                    }
                }
                continue;
            } else {
                jf0Var2.c(1);
                cv4 cv4Var2 = jf0Var2.q;
                ArrayList arrayList10 = jf0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    sv4 sv4Var5 = (sv4) arrayList10.get(i19);
                    au4 au4Var7 = sv4Var5.b;
                    if (au4Var7 != null) {
                        if (au4Var7.c0 != null) {
                            au4Var7.j().a = false;
                        }
                        int i20 = jf0Var2.f;
                        if (au4Var7.c0 != null || i20 != 0) {
                            au4Var7.j();
                            au4Var7.c0.getClass();
                        }
                        au4Var7.j();
                        au4Var7.c0.getClass();
                    }
                    switch (sv4Var5.a) {
                        case 1:
                            str = str2;
                            au4Var7.M(sv4Var5.d, sv4Var5.e, sv4Var5.f, sv4Var5.g);
                            cv4Var2.a0(au4Var7, false);
                            cv4Var2.a(au4Var7);
                            break;
                        case 2:
                        default:
                            dn7.i(sv4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            au4Var7.M(sv4Var5.d, sv4Var5.e, sv4Var5.f, sv4Var5.g);
                            cv4Var2.V(au4Var7);
                            break;
                        case 4:
                            str = str2;
                            au4Var7.M(sv4Var5.d, sv4Var5.e, sv4Var5.f, sv4Var5.g);
                            cv4Var2.J(au4Var7);
                            break;
                        case 5:
                            str = str2;
                            au4Var7.M(sv4Var5.d, sv4Var5.e, sv4Var5.f, sv4Var5.g);
                            cv4Var2.a0(au4Var7, false);
                            e0(au4Var7);
                            break;
                        case 6:
                            str = str2;
                            au4Var7.M(sv4Var5.d, sv4Var5.e, sv4Var5.f, sv4Var5.g);
                            cv4Var2.h(au4Var7);
                            break;
                        case 7:
                            str = str2;
                            au4Var7.M(sv4Var5.d, sv4Var5.e, sv4Var5.f, sv4Var5.g);
                            cv4Var2.a0(au4Var7, false);
                            cv4Var2.c(au4Var7);
                            break;
                        case 8:
                            cv4Var2.c0(au4Var7);
                            str = str2;
                            break;
                        case 9:
                            cv4Var2.c0(null);
                            str = str2;
                            break;
                        case 10:
                            sv4Var5.h = au4Var7.g0;
                            cv4Var2.b0(au4Var7, sv4Var5.i);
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
                            au4 au4Var8 = (au4) it.next();
                            throw null;
                        }
                    } else {
                        cze.e();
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
                            au4 au4Var9 = (au4) it2.next();
                            throw null;
                        }
                    } else {
                        cze.e();
                        return;
                    }
                }
            }
        }
        for (int i24 = i; i24 < i2; i24++) {
            jf0 jf0Var3 = (jf0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = jf0Var3.a.size() - 1; size9 >= 0; size9--) {
                    au4 au4Var10 = ((sv4) jf0Var3.a.get(size9)).b;
                    if (au4Var10 != null) {
                        g(au4Var10).j();
                    }
                }
            } else {
                ArrayList arrayList11 = jf0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    au4 au4Var11 = ((sv4) obj5).b;
                    if (au4Var11 != null) {
                        g(au4Var11).j();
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
                    mya myaVar = (mya) listIterator.previous();
                    throw null;
                }
            }
            of3Var.b();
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
            cze.e();
        }
    }

    public final au4 C(int i) {
        zzf zzfVar = this.c;
        ArrayList arrayList = (ArrayList) zzfVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            au4 au4Var = (au4) arrayList.get(size);
            if (au4Var != null && au4Var.R == i) {
                return au4Var;
            }
        }
        for (pv4 pv4Var : ((HashMap) zzfVar.c).values()) {
            if (pv4Var != null) {
                au4 au4Var2 = pv4Var.c;
                if (au4Var2.R == i) {
                    return au4Var2;
                }
            }
        }
        return null;
    }

    public final au4 D(String str) {
        zzf zzfVar = this.c;
        ArrayList arrayList = (ArrayList) zzfVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            au4 au4Var = (au4) arrayList.get(size);
            if (au4Var != null && str.equals(au4Var.T)) {
                return au4Var;
            }
        }
        for (pv4 pv4Var : ((HashMap) zzfVar.c).values()) {
            if (pv4Var != null) {
                au4 au4Var2 = pv4Var.c;
                if (str.equals(au4Var2.T)) {
                    return au4Var2;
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

    public final ViewGroup G(au4 au4Var) {
        ViewGroup viewGroup = au4Var.Z;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (au4Var.S > 0 && this.x.c()) {
            View b = this.x.b(au4Var.S);
            if (b instanceof ViewGroup) {
                return (ViewGroup) b;
            }
            return null;
        }
        return null;
    }

    public final wu4 H() {
        au4 au4Var = this.y;
        if (au4Var != null) {
            return au4Var.N.H();
        }
        return this.A;
    }

    public final d5i I() {
        au4 au4Var = this.y;
        if (au4Var != null) {
            return au4Var.N.I();
        }
        return this.B;
    }

    public final void J(au4 au4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + au4Var);
        }
        if (!au4Var.U) {
            au4Var.U = true;
            au4Var.d0 = !au4Var.d0;
            d0(au4Var);
        }
    }

    public final boolean M() {
        au4 au4Var = this.y;
        if (au4Var == null) {
            return true;
        }
        if (au4Var.t() && this.y.p().M()) {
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
        cu4 cu4Var;
        if (this.w == null && i != -1) {
            rfe.b("No activity");
        } else if (z || i != this.v) {
            this.v = i;
            zzf zzfVar = this.c;
            HashMap hashMap = (HashMap) zzfVar.c;
            ArrayList arrayList = (ArrayList) zzfVar.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                pv4 pv4Var = (pv4) hashMap.get(((au4) obj).e);
                if (pv4Var != null) {
                    pv4Var.j();
                }
            }
            for (pv4 pv4Var2 : hashMap.values()) {
                if (pv4Var2 != null) {
                    pv4Var2.j();
                    au4 au4Var = pv4Var2.c;
                    if (au4Var.x && !au4Var.v()) {
                        zzfVar.v(pv4Var2);
                    }
                }
            }
            f0();
            if (this.G && (cu4Var = this.w) != null && this.v == 7) {
                cu4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (au4 au4Var : this.c.s()) {
                if (au4Var != null) {
                    au4Var.P.R();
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
        au4 au4Var = this.z;
        if (au4Var != null && i < 0 && au4Var.l().S()) {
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

    public final void V(au4 au4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + au4Var + " nesting=" + au4Var.M);
        }
        boolean v = au4Var.v();
        if (au4Var.V && v) {
            return;
        }
        zzf zzfVar = this.c;
        synchronized (((ArrayList) zzfVar.b)) {
            ((ArrayList) zzfVar.b).remove(au4Var);
        }
        au4Var.w = false;
        if (L(au4Var)) {
            this.G = true;
        }
        au4Var.x = true;
        d0(au4Var);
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
            rfe.b("Internal error with the back stack records");
        }
    }

    public final void X(Bundle bundle) {
        kf4 kf4Var;
        int i;
        boolean z;
        int i2;
        Bundle bundle2;
        pv4 pv4Var;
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
        zzf zzfVar = this.c;
        HashMap hashMap2 = (HashMap) zzfVar.d;
        HashMap hashMap3 = (HashMap) zzfVar.c;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ev4 ev4Var = (ev4) bundle.getParcelable("state");
        if (ev4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = ev4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            kf4Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle E = zzfVar.E((String) obj, null);
            if (E != null) {
                au4 au4Var = (au4) this.O.b.get(((ov4) E.getParcelable("state")).b);
                if (au4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + au4Var);
                    } else {
                        i2 = 2;
                    }
                    pv4Var = new pv4(kf4Var, zzfVar, au4Var, E);
                    bundle2 = E;
                } else {
                    i2 = 2;
                    bundle2 = E;
                    pv4Var = new pv4(this.o, this.c, this.w.b.getClassLoader(), H(), E);
                }
                au4 au4Var2 = pv4Var.c;
                au4Var2.b = bundle2;
                au4Var2.N = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + au4Var2.e + "): " + au4Var2);
                }
                pv4Var.l(this.w.b.getClassLoader());
                zzfVar.u(pv4Var);
                pv4Var.e = this.v;
            }
        }
        fv4 fv4Var = this.O;
        fv4Var.getClass();
        ArrayList arrayList2 = new ArrayList(fv4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            au4 au4Var3 = (au4) obj2;
            if (hashMap3.get(au4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + au4Var3 + " that was not found in the set of active Fragments " + ev4Var.a);
                }
                this.O.f(au4Var3);
                au4Var3.N = this;
                pv4 pv4Var2 = new pv4(kf4Var, zzfVar, au4Var3);
                pv4Var2.e = 1;
                pv4Var2.j();
                au4Var3.x = true;
                pv4Var2.j();
            }
        }
        ArrayList arrayList3 = ev4Var.b;
        ((ArrayList) zzfVar.b).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                au4 m = zzfVar.m(str3);
                if (m != null) {
                    if (K(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + m);
                    }
                    zzfVar.b(m);
                } else {
                    rfe.b(zt6.o("No instantiated fragment for (", str3, ")"));
                    return;
                }
            }
        }
        if (ev4Var.c != null) {
            this.d = new ArrayList(ev4Var.c.length);
            int i6 = 0;
            while (true) {
                kf0[] kf0VarArr = ev4Var.c;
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
                    obj4.h = y96.values()[kf0Var.c[i8]];
                    obj4.i = y96.values()[kf0Var.d[i8]];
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
                        ((sv4) jf0Var.a.get(i16)).b = zzfVar.m(str4);
                    }
                }
                jf0Var.c(1);
                if (K(2)) {
                    StringBuilder m2 = mob.m(i6, "restoreAllState: back stack #", " (index ");
                    m2.append(jf0Var.s);
                    m2.append("): ");
                    m2.append(jf0Var);
                    Log.v("FragmentManager", m2.toString());
                    PrintWriter printWriter = new PrintWriter(new xl6());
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
        this.k.set(ev4Var.d);
        String str5 = ev4Var.e;
        if (str5 != null) {
            au4 m3 = zzfVar.m(str5);
            this.z = m3;
            r(m3);
        }
        ArrayList arrayList5 = ev4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (lf0) ev4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(ev4Var.n);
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
        zzf zzfVar = this.c;
        zzfVar.getClass();
        HashMap hashMap = (HashMap) zzfVar.c;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            pv4 pv4Var = (pv4) it.next();
            if (pv4Var != null) {
                au4 au4Var = pv4Var.c;
                String str = au4Var.e;
                Bundle bundle3 = new Bundle();
                au4 au4Var2 = pv4Var.c;
                if (au4Var2.a == -1 && (bundle = au4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new ov4(au4Var2));
                if (au4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    au4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    pv4Var.a.C(au4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    au4Var2.k0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = au4Var2.P.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = au4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = au4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = au4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                zzfVar.E(str, bundle3);
                arrayList2.add(au4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + au4Var + ": " + au4Var.b);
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
            zzf zzfVar2 = this.c;
            synchronized (((ArrayList) zzfVar2.b)) {
                if (((ArrayList) zzfVar2.b).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) zzfVar2.b).size());
                    ArrayList arrayList3 = (ArrayList) zzfVar2.b;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        au4 au4Var3 = (au4) obj;
                        arrayList.add(au4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + au4Var3.e + "): " + au4Var3);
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
                        StringBuilder m = mob.m(i, "saveAllState: adding back stack #", ": ");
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
            au4 au4Var4 = this.z;
            if (au4Var4 != null) {
                obj2.e = au4Var4.e;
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

    public final pv4 a(au4 au4Var) {
        String str = au4Var.f0;
        if (str != null) {
            rv4.c(au4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + au4Var);
        }
        pv4 g = g(au4Var);
        au4Var.N = this;
        zzf zzfVar = this.c;
        zzfVar.u(g);
        if (!au4Var.V) {
            zzfVar.b(au4Var);
            au4Var.x = false;
            au4Var.d0 = false;
            if (L(au4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(au4 au4Var, boolean z) {
        ViewGroup G = G(au4Var);
        if (G != null && (G instanceof eu4)) {
            ((eu4) G).setDrawDisappearingViewsLast(!z);
        }
    }

    public final void b(cu4 cu4Var, rph rphVar, au4 au4Var) {
        fv4 fv4Var;
        String str;
        cu4 cu4Var2;
        if (this.w == null) {
            this.w = cu4Var;
            this.x = rphVar;
            this.y = au4Var;
            CopyOnWriteArrayList copyOnWriteArrayList = this.p;
            if (au4Var != 0) {
                copyOnWriteArrayList.add(new xu4(au4Var));
            } else if (cu4Var != null) {
                copyOnWriteArrayList.add(cu4Var);
            }
            if (this.y != null) {
                h0();
            }
            if (cu4Var != null) {
                b28 p = cu4Var.e.p();
                this.g = p;
                if (au4Var != 0) {
                    cu4Var2 = au4Var;
                } else {
                    cu4Var2 = cu4Var;
                }
                p.getClass();
                uu4 uu4Var = this.j;
                uu4Var.getClass();
                ja6 m = cu4Var2.m();
                if (m.b != y96.a) {
                    uu4Var.b.add(new z18(p, m, uu4Var));
                    p.c();
                    uu4Var.c = new f23(0, p, b28.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
                }
            }
            if (au4Var != 0) {
                fv4 fv4Var2 = au4Var.N.O;
                HashMap hashMap = fv4Var2.c;
                fv4Var = (fv4) hashMap.get(au4Var.e);
                if (fv4Var == null) {
                    fv4Var = new fv4(fv4Var2.e);
                    hashMap.put(au4Var.e, fv4Var);
                }
                this.O = fv4Var;
            } else if (cu4Var != null) {
                fv4Var = (fv4) new hj8(cu4Var.e.f(), fv4.h).L1(fv4.class);
                this.O = fv4Var;
            } else {
                fv4Var = new fv4(false);
                this.O = fv4Var;
            }
            fv4Var.g = P();
            this.c.e = this.O;
            cu4 cu4Var3 = this.w;
            if (cu4Var3 != null && au4Var == 0) {
                aq g = cu4Var3.g();
                g.f("android:support:fragments", new es2(this, (byte) 2));
                Bundle c = g.c("android:support:fragments");
                if (c != null) {
                    X(c);
                }
            }
            cu4 cu4Var4 = this.w;
            if (cu4Var4 != null) {
                gs2 gs2Var = cu4Var4.e.x;
                if (au4Var != 0) {
                    str = h50.k(new StringBuilder(), au4Var.e, ":");
                } else {
                    str = "";
                }
                String concat = "FragmentManager:".concat(str);
                this.C = gs2Var.c(concat.concat("StartActivityForResult"), new u9((byte) 1), new cf3(this, (byte) 7));
                this.D = gs2Var.c(concat.concat("StartIntentSenderForResult"), new u9((byte) 3), new zd3(this, (byte) 10));
                this.E = gs2Var.c(concat.concat("RequestPermissions"), new u9((byte) 0), new nk4(this));
            }
            cu4 cu4Var5 = this.w;
            if (cu4Var5 != null) {
                cu4Var5.e.o(this.q);
            }
            cu4 cu4Var6 = this.w;
            if (cu4Var6 != null) {
                cu4Var6.e.H.add(this.r);
            }
            cu4 cu4Var7 = this.w;
            if (cu4Var7 != null) {
                cu4Var7.e.J.add(this.s);
            }
            cu4 cu4Var8 = this.w;
            if (cu4Var8 != null) {
                cu4Var8.e.K.add(this.t);
            }
            cu4 cu4Var9 = this.w;
            if (cu4Var9 != null && au4Var == 0) {
                cl2 cl2Var = cu4Var9.e.c;
                ((CopyOnWriteArrayList) cl2Var.c).add(this.u);
                ((Runnable) cl2Var.b).run();
                return;
            }
            return;
        }
        rfe.b("Already attached");
    }

    public final void b0(au4 au4Var, y96 y96Var) {
        if (au4Var == this.c.m(au4Var.e) && (au4Var.O == null || au4Var.N == this)) {
            au4Var.g0 = y96Var;
        } else {
            ay1.f("Fragment ", au4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(au4 au4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + au4Var);
        }
        if (au4Var.V) {
            au4Var.V = false;
            if (!au4Var.w) {
                this.c.b(au4Var);
                if (K(2)) {
                    Log.v("FragmentManager", "add from attach: " + au4Var);
                }
                if (L(au4Var)) {
                    this.G = true;
                }
            }
        }
    }

    public final void c0(au4 au4Var) {
        if (au4Var != null) {
            if (au4Var != this.c.m(au4Var.e) || (au4Var.O != null && au4Var.N != this)) {
                ay1.f("Fragment ", au4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        au4 au4Var2 = this.z;
        this.z = au4Var;
        r(au4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(au4 au4Var) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup G = G(au4Var);
        if (G != null) {
            zt4 zt4Var = au4Var.c0;
            boolean z = false;
            if (zt4Var == null) {
                i = 0;
            } else {
                i = zt4Var.b;
            }
            if (zt4Var == null) {
                i2 = 0;
            } else {
                i2 = zt4Var.c;
            }
            int i5 = i2 + i;
            if (zt4Var == null) {
                i3 = 0;
            } else {
                i3 = zt4Var.d;
            }
            int i6 = i3 + i5;
            if (zt4Var == null) {
                i4 = 0;
            } else {
                i4 = zt4Var.e;
            }
            if (i4 + i6 > 0) {
                if (G.getTag(2131296735) == null) {
                    G.setTag(2131296735, au4Var);
                }
                au4 au4Var2 = (au4) G.getTag(2131296735);
                zt4 zt4Var2 = au4Var.c0;
                if (zt4Var2 != null) {
                    z = zt4Var2.a;
                }
                if (au4Var2.c0 != null) {
                    au4Var2.j().a = z;
                }
            }
        }
    }

    public final HashSet e() {
        of3 of3Var;
        HashSet hashSet = new HashSet();
        ArrayList q = this.c.q();
        int size = q.size();
        int i = 0;
        while (i < size) {
            Object obj = q.get(i);
            i++;
            ViewGroup viewGroup = ((pv4) obj).c.Z;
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
            ArrayList arrayList2 = ((jf0) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                au4 au4Var = ((sv4) obj).b;
                if (au4Var != null && (viewGroup = au4Var.Z) != null) {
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
        ArrayList q = this.c.q();
        int size = q.size();
        int i = 0;
        while (i < size) {
            Object obj = q.get(i);
            i++;
            pv4 pv4Var = (pv4) obj;
            au4 au4Var = pv4Var.c;
            if (au4Var.a0) {
                if (this.b) {
                    this.K = true;
                } else {
                    au4Var.a0 = false;
                    pv4Var.j();
                }
            }
        }
    }

    public final pv4 g(au4 au4Var) {
        String str = au4Var.e;
        zzf zzfVar = this.c;
        pv4 pv4Var = (pv4) ((HashMap) zzfVar.c).get(str);
        if (pv4Var != null) {
            return pv4Var;
        }
        pv4 pv4Var2 = new pv4(this.o, zzfVar, au4Var);
        pv4Var2.l(this.w.b.getClassLoader());
        pv4Var2.e = this.v;
        return pv4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new xl6());
        cu4 cu4Var = this.w;
        if (cu4Var != null) {
            try {
                cu4Var.e.dump("  ", null, printWriter, new String[0]);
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

    public final void h(au4 au4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + au4Var);
        }
        if (!au4Var.V) {
            au4Var.V = true;
            if (au4Var.w) {
                if (K(2)) {
                    Log.v("FragmentManager", "remove from detach: " + au4Var);
                }
                zzf zzfVar = this.c;
                synchronized (((ArrayList) zzfVar.b)) {
                    ((ArrayList) zzfVar.b).remove(au4Var);
                }
                au4Var.w = false;
                if (L(au4Var)) {
                    this.G = true;
                }
                d0(au4Var);
            }
        }
    }

    public final void h0() {
        int i;
        synchronized (this.a) {
            boolean z = true;
            if (!this.a.isEmpty()) {
                uu4 uu4Var = this.j;
                uu4Var.a = true;
                vw4 vw4Var = uu4Var.c;
                if (vw4Var != null) {
                    vw4Var.invoke();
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
            uu4 uu4Var2 = this.j;
            uu4Var2.a = z;
            vw4 vw4Var2 = uu4Var2.c;
            if (vw4Var2 != null) {
                vw4Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (au4 au4Var : this.c.s()) {
            if (au4Var != null) {
                au4Var.onConfigurationChanged(configuration);
                if (z) {
                    au4Var.P.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        boolean z;
        if (this.v >= 1) {
            for (au4 au4Var : this.c.s()) {
                if (au4Var != null) {
                    if (!au4Var.U) {
                        z = au4Var.P.j();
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
        for (au4 au4Var : this.c.s()) {
            if (au4Var != null && N(au4Var)) {
                if (!au4Var.U) {
                    z = au4Var.P.k();
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(au4Var);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                au4 au4Var2 = (au4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(au4Var2)) {
                    au4Var2.getClass();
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
        cu4 cu4Var = this.w;
        zzf zzfVar = this.c;
        if (cu4Var != null) {
            z = ((fv4) zzfVar.e).f;
        } else {
            Context context = cu4Var.b;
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
                    ((fv4) zzfVar.e).d((String) obj, false);
                }
            }
        }
        u(-1);
        cu4 cu4Var2 = this.w;
        if (cu4Var2 != null) {
            cu4Var2.e.H.remove(this.r);
        }
        cu4 cu4Var3 = this.w;
        if (cu4Var3 != null) {
            cu4Var3.e.y.remove(this.q);
        }
        cu4 cu4Var4 = this.w;
        if (cu4Var4 != null) {
            cu4Var4.e.J.remove(this.s);
        }
        cu4 cu4Var5 = this.w;
        if (cu4Var5 != null) {
            cu4Var5.e.K.remove(this.t);
        }
        cu4 cu4Var6 = this.w;
        if (cu4Var6 != null && this.y == null) {
            cl2 cl2Var = cu4Var6.e.c;
            vu4 vu4Var = this.u;
            ((CopyOnWriteArrayList) cl2Var.c).remove(vu4Var);
            if (((HashMap) cl2Var.d).remove(vu4Var) == null) {
                ((Runnable) cl2Var.b).run();
            } else {
                cze.e();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it = this.j.b.iterator();
            while (it.hasNext()) {
                ((jc1) it.next()).cancel();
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
        for (au4 au4Var : this.c.s()) {
            if (au4Var != null) {
                au4Var.Y = true;
                if (z) {
                    au4Var.P.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (au4 au4Var : this.c.s()) {
            if (au4Var != null && z) {
                au4Var.P.n(true);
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
            au4 au4Var = (au4) obj;
            if (au4Var != null) {
                au4Var.u();
                au4Var.P.o();
            }
        }
    }

    public final boolean p() {
        boolean z;
        if (this.v >= 1) {
            for (au4 au4Var : this.c.s()) {
                if (au4Var != null) {
                    if (!au4Var.U) {
                        z = au4Var.P.p();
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
            for (au4 au4Var : this.c.s()) {
                if (au4Var != null && !au4Var.U) {
                    au4Var.P.q();
                }
            }
        }
    }

    public final void r(au4 au4Var) {
        if (au4Var != null) {
            if (au4Var == this.c.m(au4Var.e)) {
                au4Var.N.getClass();
                boolean O = O(au4Var);
                Boolean bool = au4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    au4Var.s = Boolean.valueOf(O);
                    dv4 dv4Var = au4Var.P;
                    dv4Var.h0();
                    dv4Var.r(dv4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (au4 au4Var : this.c.s()) {
            if (au4Var != null && z) {
                au4Var.P.s(true);
            }
        }
    }

    public final boolean t() {
        boolean z;
        if (this.v < 1) {
            return false;
        }
        boolean z2 = false;
        for (au4 au4Var : this.c.s()) {
            if (au4Var != null && N(au4Var)) {
                if (!au4Var.U) {
                    z = au4Var.P.t();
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
        au4 au4Var = this.y;
        if (au4Var != null) {
            sb.append(au4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            cu4 cu4Var = this.w;
            if (cu4Var != null) {
                sb.append(cu4Var.getClass().getSimpleName());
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
            for (pv4 pv4Var : ((HashMap) this.c.c).values()) {
                if (pv4Var != null) {
                    pv4Var.e = i;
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
        String q = sh4.q(str, "    ");
        zzf zzfVar = this.c;
        ArrayList arrayList = (ArrayList) zzfVar.b;
        String q2 = sh4.q(str, "    ");
        HashMap hashMap = (HashMap) zzfVar.c;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (pv4 pv4Var : hashMap.values()) {
                printWriter.print(str);
                if (pv4Var != null) {
                    au4 au4Var = pv4Var.c;
                    printWriter.println(au4Var);
                    au4Var.i(q2, fileDescriptor, printWriter, strArr);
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
                printWriter.println(((au4) arrayList.get(i)).toString());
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
                printWriter.println(((au4) this.e.get(i2)).toString());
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
                    printWriter.println((zu4) this.a.get(i4));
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

    public final void y(zu4 zu4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    rfe.b("FragmentManager has been destroyed");
                    return;
                } else {
                    rfe.b("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (P()) {
                rfe.b("Can not perform this action after onSaveInstanceState");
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
            this.a.add(zu4Var);
            Z();
        }
    }

    public final void z(boolean z) {
        if (!this.b) {
            if (this.w == null) {
                if (this.J) {
                    rfe.b("FragmentManager has been destroyed");
                    return;
                } else {
                    rfe.b("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (Looper.myLooper() == this.w.c.getLooper()) {
                if (!z && P()) {
                    rfe.b("Can not perform this action after onSaveInstanceState");
                    return;
                } else if (this.L == null) {
                    this.L = new ArrayList();
                    this.M = new ArrayList();
                    return;
                } else {
                    return;
                }
            } else {
                rfe.b("Must be called from main thread of fragment host");
                return;
            }
        }
        rfe.b("FragmentManager is already executing transactions");
    }
}
