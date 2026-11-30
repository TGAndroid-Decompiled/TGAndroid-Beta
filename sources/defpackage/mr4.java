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
public abstract class mr4 {
    public final gr4 A;
    public final cj7 B;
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
    public pr4 O;
    public final l04 P;
    public boolean b;
    public ArrayList e;
    public yu7 g;
    public final ArrayList n;
    public final wn4 o;
    public final CopyOnWriteArrayList p;
    public final dr4 q;
    public final dr4 r;
    public final dr4 s;
    public final dr4 t;
    public final fr4 u;
    public int v;
    public lq4 w;
    public vre x;
    public jq4 y;
    public jq4 z;
    public final ArrayList a = new ArrayList();
    public final nca c = new nca((byte) 6);
    public ArrayList d = new ArrayList();
    public final cr4 f = new cr4(this);
    public kd0 h = null;
    public boolean i = false;
    public final er4 j = new er4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    public mr4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new wn4(this);
        this.p = new CopyOnWriteArrayList();
        this.q = new yt2(this) {
            public final mr4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                mr4 mr4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (mr4Var.M()) {
                            mr4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (mr4Var.M() && num.intValue() == 80) {
                            mr4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        nl7 nl7Var = (nl7) obj;
                        if (mr4Var.M()) {
                            boolean z = nl7Var.a;
                            mr4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        ah8 ah8Var = (ah8) obj;
                        if (mr4Var.M()) {
                            boolean z2 = ah8Var.a;
                            mr4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.r = new yt2(this) {
            public final mr4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                mr4 mr4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (mr4Var.M()) {
                            mr4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (mr4Var.M() && num.intValue() == 80) {
                            mr4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        nl7 nl7Var = (nl7) obj;
                        if (mr4Var.M()) {
                            boolean z = nl7Var.a;
                            mr4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        ah8 ah8Var = (ah8) obj;
                        if (mr4Var.M()) {
                            boolean z2 = ah8Var.a;
                            mr4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.s = new yt2(this) {
            public final mr4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                mr4 mr4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (mr4Var.M()) {
                            mr4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (mr4Var.M() && num.intValue() == 80) {
                            mr4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        nl7 nl7Var = (nl7) obj;
                        if (mr4Var.M()) {
                            boolean z = nl7Var.a;
                            mr4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        ah8 ah8Var = (ah8) obj;
                        if (mr4Var.M()) {
                            boolean z2 = ah8Var.a;
                            mr4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.t = new yt2(this) {
            public final mr4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                mr4 mr4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (mr4Var.M()) {
                            mr4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (mr4Var.M() && num.intValue() == 80) {
                            mr4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        nl7 nl7Var = (nl7) obj;
                        if (mr4Var.M()) {
                            boolean z = nl7Var.a;
                            mr4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        ah8 ah8Var = (ah8) obj;
                        if (mr4Var.M()) {
                            boolean z2 = ah8Var.a;
                            mr4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.u = new fr4(this);
        this.v = -1;
        this.A = new gr4(this);
        this.B = new cj7((byte) 20);
        this.F = new ArrayDeque();
        this.P = new l04(this, (byte) 8);
    }

    public static HashSet F(kd0 kd0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < kd0Var.a.size(); i++) {
            jq4 jq4Var = ((cs4) kd0Var.a.get(i)).b;
            if (jq4Var != null && kd0Var.g) {
                hashSet.add(jq4Var);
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

    public static boolean L(jq4 jq4Var) {
        ArrayList t = jq4Var.M.c.t();
        int size = t.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = t.get(i);
            i++;
            jq4 jq4Var2 = (jq4) obj;
            if (jq4Var2 != null) {
                z = L(jq4Var2);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(jq4 jq4Var) {
        if (jq4Var != null) {
            if (jq4Var.U) {
                if (jq4Var.K == null || N(jq4Var.N)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean O(jq4 jq4Var) {
        if (jq4Var != null) {
            mr4 mr4Var = jq4Var.K;
            if (jq4Var == mr4Var.z && O(mr4Var.y)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void e0(jq4 jq4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + jq4Var);
        }
        if (jq4Var.R) {
            jq4Var.R = false;
            jq4Var.a0 = !jq4Var.a0;
        }
    }

    public final boolean A(boolean z) {
        boolean z2;
        kd0 kd0Var;
        z(z);
        if (!this.i && (kd0Var = this.h) != null) {
            kd0Var.r = false;
            kd0Var.d();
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
                jq4 jq4Var = ((cs4) obj).b;
                if (jq4Var != null) {
                    jq4Var.y = false;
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
                        z2 |= ((jr4) this.a.get(i2)).a(arrayList2, arrayList3);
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
        nca ncaVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((kd0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(ncaVar.u());
        jq4 jq4Var = this.z;
        int i6 = i;
        boolean z5 = false;
        while (i6 < i2) {
            kd0 kd0Var = (kd0) arrayList.get(i6);
            boolean booleanValue = ((Boolean) arrayList2.get(i6)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (!booleanValue) {
                ArrayList arrayList6 = kd0Var.a;
                int i7 = 0;
                while (i7 < arrayList6.size()) {
                    cs4 cs4Var = (cs4) arrayList6.get(i7);
                    boolean z6 = z4;
                    int i8 = cs4Var.a;
                    int i9 = i6;
                    int i10 = 1;
                    if (i8 != 1) {
                        z3 = z5;
                        if (i8 != 2) {
                            if (i8 != 3 && i8 != 6) {
                                if (i8 != 7) {
                                    if (i8 == 8) {
                                        arrayList6.add(i7, new cs4(9, jq4Var, 0));
                                        cs4Var.c = true;
                                        i7++;
                                        jq4Var = cs4Var.b;
                                    }
                                } else {
                                    i10 = 1;
                                }
                            } else {
                                arrayList5.remove(cs4Var.b);
                                jq4 jq4Var2 = cs4Var.b;
                                if (jq4Var2 == jq4Var) {
                                    arrayList6.add(i7, new cs4(9, jq4Var2));
                                    i7++;
                                    jq4Var = null;
                                }
                            }
                            i10 = 1;
                        } else {
                            jq4 jq4Var3 = cs4Var.b;
                            int i11 = jq4Var3.P;
                            int size = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size >= 0) {
                                int i12 = size;
                                jq4 jq4Var4 = (jq4) arrayList5.get(size);
                                if (jq4Var4.P == i11) {
                                    if (jq4Var4 == jq4Var3) {
                                        i4 = i11;
                                        z7 = true;
                                    } else {
                                        if (jq4Var4 == jq4Var) {
                                            i4 = i11;
                                            arrayList6.add(i7, new cs4(9, jq4Var4, 0));
                                            i7++;
                                            i5 = 0;
                                            jq4Var = null;
                                        } else {
                                            i4 = i11;
                                            i5 = 0;
                                        }
                                        cs4 cs4Var2 = new cs4(3, jq4Var4, i5);
                                        cs4Var2.d = cs4Var.d;
                                        cs4Var2.f = cs4Var.f;
                                        cs4Var2.e = cs4Var.e;
                                        cs4Var2.g = cs4Var.g;
                                        arrayList6.add(i7, cs4Var2);
                                        arrayList5.remove(jq4Var4);
                                        i7++;
                                        jq4Var = jq4Var;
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
                                cs4Var.a = 1;
                                cs4Var.c = true;
                                arrayList5.add(jq4Var3);
                            }
                        }
                        i7 += i10;
                        z4 = z6;
                        i6 = i9;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(cs4Var.b);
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
                ArrayList arrayList7 = kd0Var.a;
                int size2 = arrayList7.size() - 1;
                while (size2 >= 0) {
                    cs4 cs4Var3 = (cs4) arrayList7.get(size2);
                    int i14 = cs4Var3.a;
                    if (i14 != i13) {
                        if (i14 != 3) {
                            switch (i14) {
                                case 8:
                                    jq4Var = null;
                                    break;
                                case 9:
                                    jq4Var = cs4Var3.b;
                                    break;
                                case 10:
                                    cs4Var3.i = cs4Var3.h;
                                    break;
                            }
                            size2--;
                            i13 = 1;
                        }
                        arrayList5.add(cs4Var3.b);
                        size2--;
                        i13 = 1;
                    }
                    arrayList5.remove(cs4Var3.b);
                    size2--;
                    i13 = 1;
                }
            }
            if (!z2 && !kd0Var.g) {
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
                ArrayList arrayList8 = ((kd0) arrayList.get(i15)).a;
                int size3 = arrayList8.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj = arrayList8.get(i16);
                    i16++;
                    jq4 jq4Var5 = ((cs4) obj).b;
                    if (jq4Var5 != null && jq4Var5.K != null) {
                        ncaVar.y(g(jq4Var5));
                    }
                }
            }
        }
        String str2 = "Unknown cmd: ";
        int i17 = i;
        while (i17 < i2) {
            kd0 kd0Var2 = (kd0) arrayList.get(i17);
            if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                kd0Var2.c(-1);
                mr4 mr4Var = kd0Var2.q;
                ArrayList arrayList9 = kd0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    cs4 cs4Var4 = (cs4) arrayList9.get(size4);
                    jq4 jq4Var6 = cs4Var4.b;
                    if (jq4Var6 != null) {
                        if (jq4Var6.Z != null) {
                            jq4Var6.j().a = z10;
                        }
                        int i18 = kd0Var2.f;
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
                        if (jq4Var6.Z != null || c != 0) {
                            jq4Var6.j();
                            jq4Var6.Z.getClass();
                        }
                        jq4Var6.j();
                        jq4Var6.Z.getClass();
                    }
                    switch (cs4Var4.a) {
                        case 1:
                            jq4Var6.M(cs4Var4.d, cs4Var4.e, cs4Var4.f, cs4Var4.g);
                            z10 = true;
                            mr4Var.a0(jq4Var6, true);
                            mr4Var.V(jq4Var6);
                            break;
                        case 2:
                        default:
                            oj4.e(cs4Var4.a, str2);
                            return;
                        case 3:
                            jq4Var6.M(cs4Var4.d, cs4Var4.e, cs4Var4.f, cs4Var4.g);
                            mr4Var.a(jq4Var6);
                            z10 = true;
                            break;
                        case 4:
                            jq4Var6.M(cs4Var4.d, cs4Var4.e, cs4Var4.f, cs4Var4.g);
                            mr4Var.getClass();
                            e0(jq4Var6);
                            z10 = true;
                            break;
                        case 5:
                            jq4Var6.M(cs4Var4.d, cs4Var4.e, cs4Var4.f, cs4Var4.g);
                            mr4Var.a0(jq4Var6, true);
                            mr4Var.J(jq4Var6);
                            z10 = true;
                            break;
                        case 6:
                            jq4Var6.M(cs4Var4.d, cs4Var4.e, cs4Var4.f, cs4Var4.g);
                            mr4Var.c(jq4Var6);
                            z10 = true;
                            break;
                        case 7:
                            jq4Var6.M(cs4Var4.d, cs4Var4.e, cs4Var4.f, cs4Var4.g);
                            mr4Var.a0(jq4Var6, true);
                            mr4Var.h(jq4Var6);
                            z10 = true;
                            break;
                        case 8:
                            mr4Var.c0(null);
                            z10 = true;
                            break;
                        case 9:
                            mr4Var.c0(jq4Var6);
                            z10 = true;
                            break;
                        case 10:
                            cs4Var4.i = jq4Var6.d0;
                            mr4Var.b0(jq4Var6, cs4Var4.h);
                            z10 = true;
                            break;
                    }
                }
                continue;
            } else {
                kd0Var2.c(1);
                mr4 mr4Var2 = kd0Var2.q;
                ArrayList arrayList10 = kd0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    cs4 cs4Var5 = (cs4) arrayList10.get(i19);
                    jq4 jq4Var7 = cs4Var5.b;
                    if (jq4Var7 != null) {
                        if (jq4Var7.Z != null) {
                            jq4Var7.j().a = false;
                        }
                        int i20 = kd0Var2.f;
                        if (jq4Var7.Z != null || i20 != 0) {
                            jq4Var7.j();
                            jq4Var7.Z.getClass();
                        }
                        jq4Var7.j();
                        jq4Var7.Z.getClass();
                    }
                    switch (cs4Var5.a) {
                        case 1:
                            str = str2;
                            jq4Var7.M(cs4Var5.d, cs4Var5.e, cs4Var5.f, cs4Var5.g);
                            mr4Var2.a0(jq4Var7, false);
                            mr4Var2.a(jq4Var7);
                            break;
                        case 2:
                        default:
                            oj4.e(cs4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            jq4Var7.M(cs4Var5.d, cs4Var5.e, cs4Var5.f, cs4Var5.g);
                            mr4Var2.V(jq4Var7);
                            break;
                        case 4:
                            str = str2;
                            jq4Var7.M(cs4Var5.d, cs4Var5.e, cs4Var5.f, cs4Var5.g);
                            mr4Var2.J(jq4Var7);
                            break;
                        case 5:
                            str = str2;
                            jq4Var7.M(cs4Var5.d, cs4Var5.e, cs4Var5.f, cs4Var5.g);
                            mr4Var2.a0(jq4Var7, false);
                            e0(jq4Var7);
                            break;
                        case 6:
                            str = str2;
                            jq4Var7.M(cs4Var5.d, cs4Var5.e, cs4Var5.f, cs4Var5.g);
                            mr4Var2.h(jq4Var7);
                            break;
                        case 7:
                            str = str2;
                            jq4Var7.M(cs4Var5.d, cs4Var5.e, cs4Var5.f, cs4Var5.g);
                            mr4Var2.a0(jq4Var7, false);
                            mr4Var2.c(jq4Var7);
                            break;
                        case 8:
                            mr4Var2.c0(jq4Var7);
                            str = str2;
                            break;
                        case 9:
                            mr4Var2.c0(null);
                            str = str2;
                            break;
                        case 10:
                            cs4Var5.h = jq4Var7.d0;
                            mr4Var2.b0(jq4Var7, cs4Var5.i);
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
                linkedHashSet.addAll(F((kd0) obj2));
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
                            jq4 jq4Var8 = (jq4) it.next();
                            throw null;
                        }
                    } else {
                        fhc.d();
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
                            jq4 jq4Var9 = (jq4) it2.next();
                            throw null;
                        }
                    } else {
                        fhc.d();
                        return;
                    }
                }
            }
        }
        for (int i24 = i; i24 < i2; i24++) {
            kd0 kd0Var3 = (kd0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = kd0Var3.a.size() - 1; size9 >= 0; size9--) {
                    jq4 jq4Var10 = ((cs4) kd0Var3.a.get(size9)).b;
                    if (jq4Var10 != null) {
                        g(jq4Var10).j();
                    }
                }
            } else {
                ArrayList arrayList11 = kd0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    jq4 jq4Var11 = ((cs4) obj5).b;
                    if (jq4Var11 != null) {
                        g(jq4Var11).j();
                    }
                }
            }
        }
        Q(this.v, true);
        int i26 = i;
        Iterator it3 = f(i26, i2, arrayList).iterator();
        while (it3.hasNext()) {
            fd3 fd3Var = (fd3) it3.next();
            fd3Var.e = booleanValue2;
            synchronized (fd3Var.b) {
                fd3Var.e();
                ArrayList arrayList12 = fd3Var.b;
                ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                if (listIterator.hasPrevious()) {
                    ksa ksaVar = (ksa) listIterator.previous();
                    throw null;
                }
            }
            fd3Var.b();
        }
        while (i26 < i2) {
            kd0 kd0Var4 = (kd0) arrayList.get(i26);
            if (((Boolean) arrayList2.get(i26)).booleanValue() && kd0Var4.s >= 0) {
                kd0Var4.s = -1;
            }
            if (kd0Var4.p != null) {
                for (int i27 = 0; i27 < kd0Var4.p.size(); i27++) {
                    ((Runnable) kd0Var4.p.get(i27)).run();
                }
                kd0Var4.p = null;
            }
            i26++;
        }
        if (z9 && arrayList3.size() > 0) {
            arrayList3.get(0).getClass();
            fhc.d();
        }
    }

    public final jq4 C(int i) {
        nca ncaVar = this.c;
        ArrayList arrayList = (ArrayList) ncaVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            jq4 jq4Var = (jq4) arrayList.get(size);
            if (jq4Var != null && jq4Var.O == i) {
                return jq4Var;
            }
        }
        for (zr4 zr4Var : ((HashMap) ncaVar.b).values()) {
            if (zr4Var != null) {
                jq4 jq4Var2 = zr4Var.c;
                if (jq4Var2.O == i) {
                    return jq4Var2;
                }
            }
        }
        return null;
    }

    public final jq4 D(String str) {
        nca ncaVar = this.c;
        ArrayList arrayList = (ArrayList) ncaVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            jq4 jq4Var = (jq4) arrayList.get(size);
            if (jq4Var != null && str.equals(jq4Var.Q)) {
                return jq4Var;
            }
        }
        for (zr4 zr4Var : ((HashMap) ncaVar.b).values()) {
            if (zr4Var != null) {
                jq4 jq4Var2 = zr4Var.c;
                if (str.equals(jq4Var2.Q)) {
                    return jq4Var2;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((fd3) it.next()).getClass();
        }
    }

    public final ViewGroup G(jq4 jq4Var) {
        ViewGroup viewGroup = jq4Var.W;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (jq4Var.P > 0 && this.x.c()) {
            View b = this.x.b(jq4Var.P);
            if (b instanceof ViewGroup) {
                return (ViewGroup) b;
            }
            return null;
        }
        return null;
    }

    public final gr4 H() {
        jq4 jq4Var = this.y;
        if (jq4Var != null) {
            return jq4Var.K.H();
        }
        return this.A;
    }

    public final cj7 I() {
        jq4 jq4Var = this.y;
        if (jq4Var != null) {
            return jq4Var.K.I();
        }
        return this.B;
    }

    public final void J(jq4 jq4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + jq4Var);
        }
        if (!jq4Var.R) {
            jq4Var.R = true;
            jq4Var.a0 = !jq4Var.a0;
            d0(jq4Var);
        }
    }

    public final boolean M() {
        jq4 jq4Var = this.y;
        if (jq4Var == null) {
            return true;
        }
        if (jq4Var.t() && this.y.p().M()) {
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
        lq4 lq4Var;
        if (this.w == null && i != -1) {
            llb.g("No activity");
        } else if (z || i != this.v) {
            this.v = i;
            nca ncaVar = this.c;
            HashMap hashMap = (HashMap) ncaVar.b;
            ArrayList arrayList = (ArrayList) ncaVar.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                zr4 zr4Var = (zr4) hashMap.get(((jq4) obj).e);
                if (zr4Var != null) {
                    zr4Var.j();
                }
            }
            for (zr4 zr4Var2 : hashMap.values()) {
                if (zr4Var2 != null) {
                    zr4Var2.j();
                    jq4 jq4Var = zr4Var2.c;
                    if (jq4Var.x && !jq4Var.v()) {
                        ncaVar.z(zr4Var2);
                    }
                }
            }
            f0();
            if (this.G && (lq4Var = this.w) != null && this.v == 7) {
                lq4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (jq4 jq4Var : this.c.u()) {
                if (jq4Var != null) {
                    jq4Var.M.R();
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
        jq4 jq4Var = this.z;
        if (jq4Var != null && i < 0 && jq4Var.l().S()) {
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
                        kd0 kd0Var = (kd0) this.d.get(size);
                        if (i < 0 || i != kd0Var.s) {
                            size--;
                        } else if (z) {
                            i3 = size;
                            while (i3 > 0) {
                                kd0 kd0Var2 = (kd0) this.d.get(i3 - 1);
                                if (i < 0 || i != kd0Var2.s) {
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
            arrayList.add((kd0) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void V(jq4 jq4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + jq4Var + " nesting=" + jq4Var.J);
        }
        boolean v = jq4Var.v();
        if (jq4Var.S && v) {
            return;
        }
        nca ncaVar = this.c;
        synchronized (((ArrayList) ncaVar.a)) {
            ((ArrayList) ncaVar.a).remove(jq4Var);
        }
        jq4Var.w = false;
        if (L(jq4Var)) {
            this.G = true;
        }
        jq4Var.x = true;
        d0(jq4Var);
    }

    public final void W(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    if (!((kd0) arrayList.get(i)).o) {
                        if (i2 != i) {
                            B(arrayList, arrayList2, i2, i);
                        }
                        i2 = i + 1;
                        if (((Boolean) arrayList2.get(i)).booleanValue()) {
                            while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((kd0) arrayList.get(i2)).o) {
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
            llb.g("Internal error with the back stack records");
        }
    }

    public final void X(Bundle bundle) {
        wn4 wn4Var;
        int i;
        boolean z;
        int i2;
        Bundle bundle2;
        zr4 zr4Var;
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
        nca ncaVar = this.c;
        HashMap hashMap2 = (HashMap) ncaVar.c;
        HashMap hashMap3 = (HashMap) ncaVar.b;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        or4 or4Var = (or4) bundle.getParcelable("state");
        if (or4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = or4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            wn4Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle I = ncaVar.I((String) obj, null);
            if (I != null) {
                jq4 jq4Var = (jq4) this.O.b.get(((yr4) I.getParcelable("state")).b);
                if (jq4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + jq4Var);
                    } else {
                        i2 = 2;
                    }
                    zr4Var = new zr4(wn4Var, ncaVar, jq4Var, I);
                    bundle2 = I;
                } else {
                    i2 = 2;
                    bundle2 = I;
                    zr4Var = new zr4(this.o, this.c, this.w.b.getClassLoader(), H(), I);
                }
                jq4 jq4Var2 = zr4Var.c;
                jq4Var2.b = bundle2;
                jq4Var2.K = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + jq4Var2.e + "): " + jq4Var2);
                }
                zr4Var.l(this.w.b.getClassLoader());
                ncaVar.y(zr4Var);
                zr4Var.e = this.v;
            }
        }
        pr4 pr4Var = this.O;
        pr4Var.getClass();
        ArrayList arrayList2 = new ArrayList(pr4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            jq4 jq4Var3 = (jq4) obj2;
            if (hashMap3.get(jq4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + jq4Var3 + " that was not found in the set of active Fragments " + or4Var.a);
                }
                this.O.f(jq4Var3);
                jq4Var3.K = this;
                zr4 zr4Var2 = new zr4(wn4Var, ncaVar, jq4Var3);
                zr4Var2.e = 1;
                zr4Var2.j();
                jq4Var3.x = true;
                zr4Var2.j();
            }
        }
        ArrayList arrayList3 = or4Var.b;
        ((ArrayList) ncaVar.a).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                jq4 o = ncaVar.o(str3);
                if (o != null) {
                    if (K(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + o);
                    }
                    ncaVar.c(o);
                } else {
                    llb.g(uv6.o("No instantiated fragment for (", str3, ")"));
                    return;
                }
            }
        }
        if (or4Var.c != null) {
            this.d = new ArrayList(or4Var.c.length);
            int i6 = 0;
            while (true) {
                ld0[] ld0VarArr = or4Var.c;
                if (i6 >= ld0VarArr.length) {
                    break;
                }
                ld0 ld0Var = ld0VarArr[i6];
                ArrayList arrayList4 = ld0Var.b;
                kd0 kd0Var = new kd0(this);
                int[] iArr = ld0Var.a;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    ?? obj4 = new Object();
                    int i9 = i7 + 1;
                    obj4.a = iArr[i7];
                    if (K(2)) {
                        Log.v("FragmentManager", "Instantiate " + kd0Var + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    obj4.h = e56.values()[ld0Var.c[i8]];
                    obj4.i = e56.values()[ld0Var.d[i8]];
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
                    kd0Var.b = i11;
                    kd0Var.c = i12;
                    kd0Var.d = i14;
                    kd0Var.e = i15;
                    kd0Var.b(obj4);
                    i8++;
                    iArr = iArr2;
                }
                kd0Var.f = ld0Var.e;
                kd0Var.h = ld0Var.f;
                kd0Var.g = true;
                kd0Var.i = ld0Var.n;
                kd0Var.j = ld0Var.r;
                kd0Var.k = ld0Var.s;
                kd0Var.l = ld0Var.w;
                kd0Var.m = ld0Var.x;
                kd0Var.n = ld0Var.y;
                kd0Var.o = ld0Var.E;
                kd0Var.s = ld0Var.h;
                for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                    String str4 = (String) arrayList4.get(i16);
                    if (str4 != null) {
                        ((cs4) kd0Var.a.get(i16)).b = ncaVar.o(str4);
                    }
                }
                kd0Var.c(1);
                if (K(2)) {
                    StringBuilder l = jl9.l(i6, "restoreAllState: back stack #", " (index ");
                    l.append(kd0Var.s);
                    l.append("): ");
                    l.append(kd0Var);
                    Log.v("FragmentManager", l.toString());
                    PrintWriter printWriter = new PrintWriter(new pg6());
                    kd0Var.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(kd0Var);
                i6++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = new ArrayList();
        }
        this.k.set(or4Var.d);
        String str5 = or4Var.e;
        if (str5 != null) {
            jq4 o2 = ncaVar.o(str5);
            this.z = o2;
            r(o2);
        }
        ArrayList arrayList5 = or4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (md0) or4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(or4Var.n);
    }

    public final Bundle Y() {
        int i;
        ArrayList arrayList;
        ld0[] ld0VarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        E();
        x();
        A(true);
        this.H = true;
        this.O.g = true;
        nca ncaVar = this.c;
        ncaVar.getClass();
        HashMap hashMap = (HashMap) ncaVar.b;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zr4 zr4Var = (zr4) it.next();
            if (zr4Var != null) {
                jq4 jq4Var = zr4Var.c;
                String str = jq4Var.e;
                Bundle bundle3 = new Bundle();
                jq4 jq4Var2 = zr4Var.c;
                if (jq4Var2.a == -1 && (bundle = jq4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new yr4(jq4Var2));
                if (jq4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    jq4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    zr4Var.a.N(jq4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    jq4Var2.h0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = jq4Var2.M.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = jq4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = jq4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = jq4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                ncaVar.I(str, bundle3);
                arrayList2.add(jq4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + jq4Var + ": " + jq4Var.b);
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
            nca ncaVar2 = this.c;
            synchronized (((ArrayList) ncaVar2.a)) {
                if (((ArrayList) ncaVar2.a).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) ncaVar2.a).size());
                    ArrayList arrayList3 = (ArrayList) ncaVar2.a;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        jq4 jq4Var3 = (jq4) obj;
                        arrayList.add(jq4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + jq4Var3.e + "): " + jq4Var3);
                        }
                    }
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                ld0VarArr = new ld0[size2];
                for (i = 0; i < size2; i++) {
                    ld0VarArr[i] = new ld0((kd0) this.d.get(i));
                    if (K(2)) {
                        StringBuilder l = jl9.l(i, "saveAllState: adding back stack #", ": ");
                        l.append(this.d.get(i));
                        Log.v("FragmentManager", l.toString());
                    }
                }
            } else {
                ld0VarArr = null;
            }
            ?? obj2 = new Object();
            obj2.e = null;
            ArrayList arrayList4 = new ArrayList();
            obj2.f = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            obj2.h = arrayList5;
            obj2.a = arrayList2;
            obj2.b = arrayList;
            obj2.c = ld0VarArr;
            obj2.d = this.k.get();
            jq4 jq4Var4 = this.z;
            if (jq4Var4 != null) {
                obj2.e = jq4Var4.e;
            }
            arrayList4.addAll(this.l.keySet());
            arrayList5.addAll(this.l.values());
            obj2.n = new ArrayList(this.F);
            bundle2.putParcelable("state", obj2);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(b00.i("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(b00.i("fragment_", str3), (Bundle) hashMap2.get(str3));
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

    public final zr4 a(jq4 jq4Var) {
        String str = jq4Var.c0;
        if (str != null) {
            bs4.c(jq4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + jq4Var);
        }
        zr4 g = g(jq4Var);
        jq4Var.K = this;
        nca ncaVar = this.c;
        ncaVar.y(g);
        if (!jq4Var.S) {
            ncaVar.c(jq4Var);
            jq4Var.x = false;
            jq4Var.a0 = false;
            if (L(jq4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(jq4 jq4Var, boolean z) {
        ViewGroup G = G(jq4Var);
        if (G != null && (G instanceof nq4)) {
            ((nq4) G).setDrawDisappearingViewsLast(!z);
        }
    }

    public final void b(lq4 lq4Var, vre vreVar, jq4 jq4Var) {
        pr4 pr4Var;
        String str;
        lq4 lq4Var2;
        if (this.w == null) {
            this.w = lq4Var;
            this.x = vreVar;
            this.y = jq4Var;
            CopyOnWriteArrayList copyOnWriteArrayList = this.p;
            if (jq4Var != 0) {
                copyOnWriteArrayList.add(new hr4(jq4Var));
            } else if (lq4Var != null) {
                copyOnWriteArrayList.add(lq4Var);
            }
            if (this.y != null) {
                h0();
            }
            if (lq4Var != null) {
                yu7 p = lq4Var.e.p();
                this.g = p;
                if (jq4Var != 0) {
                    lq4Var2 = jq4Var;
                } else {
                    lq4Var2 = lq4Var;
                }
                p.getClass();
                er4 er4Var = this.j;
                er4Var.getClass();
                p56 m = lq4Var2.m();
                if (m.b != e56.a) {
                    er4Var.b.add(new wu7(p, m, er4Var));
                    p.c();
                    er4Var.c = new t03(0, p, yu7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
                }
            }
            if (jq4Var != 0) {
                pr4 pr4Var2 = jq4Var.K.O;
                HashMap hashMap = pr4Var2.c;
                pr4Var = (pr4) hashMap.get(jq4Var.e);
                if (pr4Var == null) {
                    pr4Var = new pr4(pr4Var2.e);
                    hashMap.put(jq4Var.e, pr4Var);
                }
                this.O = pr4Var;
            } else if (lq4Var != null) {
                pr4Var = (pr4) new du8(lq4Var.e.f(), pr4.h).j(pr4.class);
                this.O = pr4Var;
            } else {
                pr4Var = new pr4(false);
                this.O = pr4Var;
            }
            pr4Var.g = P();
            this.c.d = this.O;
            lq4 lq4Var3 = this.w;
            if (lq4Var3 != null && jq4Var == 0) {
                oo g = lq4Var3.g();
                g.f("android:support:fragments", new rq2(this, (byte) 2));
                Bundle c = g.c("android:support:fragments");
                if (c != null) {
                    X(c);
                }
            }
            lq4 lq4Var4 = this.w;
            if (lq4Var4 != null) {
                tq2 tq2Var = lq4Var4.e.x;
                if (jq4Var != 0) {
                    str = b00.k(new StringBuilder(), jq4Var.e, ":");
                } else {
                    str = "";
                }
                String concat = "FragmentManager:".concat(str);
                this.C = tq2Var.c(concat.concat("StartActivityForResult"), new t9((byte) 1), new bj4(this, (byte) 2));
                this.D = tq2Var.c(concat.concat("StartIntentSenderForResult"), new t9((byte) 3), new yj3(this, (byte) 6));
                this.E = tq2Var.c(concat.concat("RequestPermissions"), new t9((byte) 0), new zh4(this, (byte) 3));
            }
            lq4 lq4Var5 = this.w;
            if (lq4Var5 != null) {
                lq4Var5.e.o(this.q);
            }
            lq4 lq4Var6 = this.w;
            if (lq4Var6 != null) {
                lq4Var6.e.E.add(this.r);
            }
            lq4 lq4Var7 = this.w;
            if (lq4Var7 != null) {
                lq4Var7.e.G.add(this.s);
            }
            lq4 lq4Var8 = this.w;
            if (lq4Var8 != null) {
                lq4Var8.e.H.add(this.t);
            }
            lq4 lq4Var9 = this.w;
            if (lq4Var9 != null && jq4Var == 0) {
                cn3 cn3Var = lq4Var9.e.c;
                ((CopyOnWriteArrayList) cn3Var.c).add(this.u);
                ((Runnable) cn3Var.b).run();
                return;
            }
            return;
        }
        llb.g("Already attached");
    }

    public final void b0(jq4 jq4Var, e56 e56Var) {
        if (jq4Var == this.c.o(jq4Var.e) && (jq4Var.L == null || jq4Var.K == this)) {
            jq4Var.d0 = e56Var;
        } else {
            h22.h("Fragment ", jq4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(jq4 jq4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + jq4Var);
        }
        if (jq4Var.S) {
            jq4Var.S = false;
            if (!jq4Var.w) {
                this.c.c(jq4Var);
                if (K(2)) {
                    Log.v("FragmentManager", "add from attach: " + jq4Var);
                }
                if (L(jq4Var)) {
                    this.G = true;
                }
            }
        }
    }

    public final void c0(jq4 jq4Var) {
        if (jq4Var != null) {
            if (jq4Var != this.c.o(jq4Var.e) || (jq4Var.L != null && jq4Var.K != this)) {
                h22.h("Fragment ", jq4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        jq4 jq4Var2 = this.z;
        this.z = jq4Var;
        r(jq4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(jq4 jq4Var) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup G = G(jq4Var);
        if (G != null) {
            iq4 iq4Var = jq4Var.Z;
            boolean z = false;
            if (iq4Var == null) {
                i = 0;
            } else {
                i = iq4Var.b;
            }
            if (iq4Var == null) {
                i2 = 0;
            } else {
                i2 = iq4Var.c;
            }
            int i5 = i2 + i;
            if (iq4Var == null) {
                i3 = 0;
            } else {
                i3 = iq4Var.d;
            }
            int i6 = i3 + i5;
            if (iq4Var == null) {
                i4 = 0;
            } else {
                i4 = iq4Var.e;
            }
            if (i4 + i6 > 0) {
                if (G.getTag(2131296735) == null) {
                    G.setTag(2131296735, jq4Var);
                }
                jq4 jq4Var2 = (jq4) G.getTag(2131296735);
                iq4 iq4Var2 = jq4Var.Z;
                if (iq4Var2 != null) {
                    z = iq4Var2.a;
                }
                if (jq4Var2.Z != null) {
                    jq4Var2.j().a = z;
                }
            }
        }
    }

    public final HashSet e() {
        fd3 fd3Var;
        HashSet hashSet = new HashSet();
        ArrayList s = this.c.s();
        int size = s.size();
        int i = 0;
        while (i < size) {
            Object obj = s.get(i);
            i++;
            ViewGroup viewGroup = ((zr4) obj).c.W;
            if (viewGroup != null) {
                I().getClass();
                Object tag = viewGroup.getTag(2131296663);
                if (tag instanceof fd3) {
                    fd3Var = (fd3) tag;
                } else {
                    fd3Var = new fd3(viewGroup);
                    viewGroup.setTag(2131296663, fd3Var);
                }
                hashSet.add(fd3Var);
            }
        }
        return hashSet;
    }

    public final HashSet f(int i, int i2, ArrayList arrayList) {
        ViewGroup viewGroup;
        fd3 fd3Var;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((kd0) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                jq4 jq4Var = ((cs4) obj).b;
                if (jq4Var != null && (viewGroup = jq4Var.W) != null) {
                    I().getClass();
                    Object tag = viewGroup.getTag(2131296663);
                    if (tag instanceof fd3) {
                        fd3Var = (fd3) tag;
                    } else {
                        fd3Var = new fd3(viewGroup);
                        viewGroup.setTag(2131296663, fd3Var);
                    }
                    hashSet.add(fd3Var);
                }
            }
            i++;
        }
        return hashSet;
    }

    public final void f0() {
        ArrayList s = this.c.s();
        int size = s.size();
        int i = 0;
        while (i < size) {
            Object obj = s.get(i);
            i++;
            zr4 zr4Var = (zr4) obj;
            jq4 jq4Var = zr4Var.c;
            if (jq4Var.X) {
                if (this.b) {
                    this.K = true;
                } else {
                    jq4Var.X = false;
                    zr4Var.j();
                }
            }
        }
    }

    public final zr4 g(jq4 jq4Var) {
        String str = jq4Var.e;
        nca ncaVar = this.c;
        zr4 zr4Var = (zr4) ((HashMap) ncaVar.b).get(str);
        if (zr4Var != null) {
            return zr4Var;
        }
        zr4 zr4Var2 = new zr4(this.o, ncaVar, jq4Var);
        zr4Var2.l(this.w.b.getClassLoader());
        zr4Var2.e = this.v;
        return zr4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new pg6());
        lq4 lq4Var = this.w;
        if (lq4Var != null) {
            try {
                lq4Var.e.dump("  ", null, printWriter, new String[0]);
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

    public final void h(jq4 jq4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + jq4Var);
        }
        if (!jq4Var.S) {
            jq4Var.S = true;
            if (jq4Var.w) {
                if (K(2)) {
                    Log.v("FragmentManager", "remove from detach: " + jq4Var);
                }
                nca ncaVar = this.c;
                synchronized (((ArrayList) ncaVar.a)) {
                    ((ArrayList) ncaVar.a).remove(jq4Var);
                }
                jq4Var.w = false;
                if (L(jq4Var)) {
                    this.G = true;
                }
                d0(jq4Var);
            }
        }
    }

    public final void h0() {
        int i;
        synchronized (this.a) {
            boolean z = true;
            if (!this.a.isEmpty()) {
                er4 er4Var = this.j;
                er4Var.a = true;
                us4 us4Var = er4Var.c;
                if (us4Var != null) {
                    us4Var.invoke();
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
            er4 er4Var2 = this.j;
            er4Var2.a = z;
            us4 us4Var2 = er4Var2.c;
            if (us4Var2 != null) {
                us4Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (jq4 jq4Var : this.c.u()) {
            if (jq4Var != null) {
                jq4Var.onConfigurationChanged(configuration);
                if (z) {
                    jq4Var.M.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        boolean z;
        if (this.v >= 1) {
            for (jq4 jq4Var : this.c.u()) {
                if (jq4Var != null) {
                    if (!jq4Var.R) {
                        z = jq4Var.M.j();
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
        for (jq4 jq4Var : this.c.u()) {
            if (jq4Var != null && N(jq4Var)) {
                if (!jq4Var.R) {
                    z = jq4Var.M.k();
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(jq4Var);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                jq4 jq4Var2 = (jq4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(jq4Var2)) {
                    jq4Var2.getClass();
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
        lq4 lq4Var = this.w;
        nca ncaVar = this.c;
        if (lq4Var != null) {
            z = ((pr4) ncaVar.d).f;
        } else {
            Context context = lq4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z) {
            for (md0 md0Var : this.l.values()) {
                ArrayList arrayList = md0Var.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((pr4) ncaVar.d).d((String) obj, false);
                }
            }
        }
        u(-1);
        lq4 lq4Var2 = this.w;
        if (lq4Var2 != null) {
            lq4Var2.e.E.remove(this.r);
        }
        lq4 lq4Var3 = this.w;
        if (lq4Var3 != null) {
            lq4Var3.e.y.remove(this.q);
        }
        lq4 lq4Var4 = this.w;
        if (lq4Var4 != null) {
            lq4Var4.e.G.remove(this.s);
        }
        lq4 lq4Var5 = this.w;
        if (lq4Var5 != null) {
            lq4Var5.e.H.remove(this.t);
        }
        lq4 lq4Var6 = this.w;
        if (lq4Var6 != null && this.y == null) {
            cn3 cn3Var = lq4Var6.e.c;
            fr4 fr4Var = this.u;
            ((CopyOnWriteArrayList) cn3Var.c).remove(fr4Var);
            if (((HashMap) cn3Var.d).remove(fr4Var) == null) {
                ((Runnable) cn3Var.b).run();
            } else {
                fhc.d();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it = this.j.b.iterator();
            while (it.hasNext()) {
                ((ua1) it.next()).cancel();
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
        for (jq4 jq4Var : this.c.u()) {
            if (jq4Var != null) {
                jq4Var.V = true;
                if (z) {
                    jq4Var.M.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (jq4 jq4Var : this.c.u()) {
            if (jq4Var != null && z) {
                jq4Var.M.n(true);
            }
        }
    }

    public final void o() {
        ArrayList t = this.c.t();
        int size = t.size();
        int i = 0;
        while (i < size) {
            Object obj = t.get(i);
            i++;
            jq4 jq4Var = (jq4) obj;
            if (jq4Var != null) {
                jq4Var.u();
                jq4Var.M.o();
            }
        }
    }

    public final boolean p() {
        boolean z;
        if (this.v >= 1) {
            for (jq4 jq4Var : this.c.u()) {
                if (jq4Var != null) {
                    if (!jq4Var.R) {
                        z = jq4Var.M.p();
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
            for (jq4 jq4Var : this.c.u()) {
                if (jq4Var != null && !jq4Var.R) {
                    jq4Var.M.q();
                }
            }
        }
    }

    public final void r(jq4 jq4Var) {
        if (jq4Var != null) {
            if (jq4Var == this.c.o(jq4Var.e)) {
                jq4Var.K.getClass();
                boolean O = O(jq4Var);
                Boolean bool = jq4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    jq4Var.s = Boolean.valueOf(O);
                    nr4 nr4Var = jq4Var.M;
                    nr4Var.h0();
                    nr4Var.r(nr4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (jq4 jq4Var : this.c.u()) {
            if (jq4Var != null && z) {
                jq4Var.M.s(true);
            }
        }
    }

    public final boolean t() {
        boolean z;
        if (this.v < 1) {
            return false;
        }
        boolean z2 = false;
        for (jq4 jq4Var : this.c.u()) {
            if (jq4Var != null && N(jq4Var)) {
                if (!jq4Var.R) {
                    z = jq4Var.M.t();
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
        jq4 jq4Var = this.y;
        if (jq4Var != null) {
            sb.append(jq4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            lq4 lq4Var = this.w;
            if (lq4Var != null) {
                sb.append(lq4Var.getClass().getSimpleName());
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
            for (zr4 zr4Var : ((HashMap) this.c.b).values()) {
                if (zr4Var != null) {
                    zr4Var.e = i;
                }
            }
            Q(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((fd3) it.next()).c();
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
        String p = se4.p(str, "    ");
        nca ncaVar = this.c;
        ArrayList arrayList = (ArrayList) ncaVar.a;
        String p2 = se4.p(str, "    ");
        HashMap hashMap = (HashMap) ncaVar.b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (zr4 zr4Var : hashMap.values()) {
                printWriter.print(str);
                if (zr4Var != null) {
                    jq4 jq4Var = zr4Var.c;
                    printWriter.println(jq4Var);
                    jq4Var.i(p2, fileDescriptor, printWriter, strArr);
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
                printWriter.println(((jq4) arrayList.get(i)).toString());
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
                printWriter.println(((jq4) this.e.get(i2)).toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                kd0 kd0Var = (kd0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(kd0Var.toString());
                kd0Var.g(p, printWriter, true);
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
                    printWriter.println((jr4) this.a.get(i4));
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
            ((fd3) it.next()).c();
        }
    }

    public final void y(jr4 jr4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    llb.g("FragmentManager has been destroyed");
                    return;
                } else {
                    llb.g("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (P()) {
                llb.g("Can not perform this action after onSaveInstanceState");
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
            this.a.add(jr4Var);
            Z();
        }
    }

    public final void z(boolean z) {
        if (!this.b) {
            if (this.w == null) {
                if (this.J) {
                    llb.g("FragmentManager has been destroyed");
                    return;
                } else {
                    llb.g("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (Looper.myLooper() == this.w.c.getLooper()) {
                if (!z && P()) {
                    llb.g("Can not perform this action after onSaveInstanceState");
                    return;
                } else if (this.L == null) {
                    this.L = new ArrayList();
                    this.M = new ArrayList();
                    return;
                } else {
                    return;
                }
            } else {
                llb.g("Must be called from main thread of fragment host");
                return;
            }
        }
        llb.g("FragmentManager is already executing transactions");
    }
}
