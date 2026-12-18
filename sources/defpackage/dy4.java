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
public abstract class dy4 {
    public final xx4 A;
    public final uq5 B;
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
    public gy4 O;
    public final rz3 P;
    public boolean b;
    public ArrayList e;
    public q68 g;
    public final ArrayList n;
    public final lu4 o;
    public final CopyOnWriteArrayList p;
    public final ux4 q;
    public final ux4 r;
    public final ux4 s;
    public final ux4 t;
    public final wx4 u;
    public int v;
    public cx4 w;
    public i9f x;
    public ax4 y;
    public ax4 z;
    public final ArrayList a = new ArrayList();
    public final zpa c = new zpa((byte) 6);
    public ArrayList d = new ArrayList();
    public final tx4 f = new tx4(this);
    public ef0 h = null;
    public boolean i = false;
    public final vx4 j = new vx4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    public dy4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new lu4(this);
        this.p = new CopyOnWriteArrayList();
        this.q = new lx2(this) {
            public final dy4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                dy4 dy4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (dy4Var.M()) {
                            dy4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (dy4Var.M() && num.intValue() == 80) {
                            dy4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        lv7 lv7Var = (lv7) obj;
                        if (dy4Var.M()) {
                            boolean z = lv7Var.a;
                            dy4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        dt8 dt8Var = (dt8) obj;
                        if (dy4Var.M()) {
                            boolean z2 = dt8Var.a;
                            dy4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.r = new lx2(this) {
            public final dy4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                dy4 dy4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (dy4Var.M()) {
                            dy4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (dy4Var.M() && num.intValue() == 80) {
                            dy4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        lv7 lv7Var = (lv7) obj;
                        if (dy4Var.M()) {
                            boolean z = lv7Var.a;
                            dy4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        dt8 dt8Var = (dt8) obj;
                        if (dy4Var.M()) {
                            boolean z2 = dt8Var.a;
                            dy4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.s = new lx2(this) {
            public final dy4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                dy4 dy4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (dy4Var.M()) {
                            dy4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (dy4Var.M() && num.intValue() == 80) {
                            dy4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        lv7 lv7Var = (lv7) obj;
                        if (dy4Var.M()) {
                            boolean z = lv7Var.a;
                            dy4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        dt8 dt8Var = (dt8) obj;
                        if (dy4Var.M()) {
                            boolean z2 = dt8Var.a;
                            dy4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.t = new lx2(this) {
            public final dy4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                dy4 dy4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (dy4Var.M()) {
                            dy4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (dy4Var.M() && num.intValue() == 80) {
                            dy4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        lv7 lv7Var = (lv7) obj;
                        if (dy4Var.M()) {
                            boolean z = lv7Var.a;
                            dy4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        dt8 dt8Var = (dt8) obj;
                        if (dy4Var.M()) {
                            boolean z2 = dt8Var.a;
                            dy4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.u = new wx4(this);
        this.v = -1;
        this.A = new xx4(this);
        this.B = new Object();
        this.F = new ArrayDeque();
        this.P = new rz3(this, (byte) 10);
    }

    public static HashSet F(ef0 ef0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < ef0Var.a.size(); i++) {
            ax4 ax4Var = ((ty4) ef0Var.a.get(i)).b;
            if (ax4Var != null && ef0Var.g) {
                hashSet.add(ax4Var);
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

    public static boolean L(ax4 ax4Var) {
        ArrayList x = ax4Var.P.c.x();
        int size = x.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = x.get(i);
            i++;
            ax4 ax4Var2 = (ax4) obj;
            if (ax4Var2 != null) {
                z = L(ax4Var2);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(ax4 ax4Var) {
        if (ax4Var != null) {
            if (ax4Var.X) {
                if (ax4Var.N == null || N(ax4Var.Q)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean O(ax4 ax4Var) {
        if (ax4Var != null) {
            dy4 dy4Var = ax4Var.N;
            if (ax4Var == dy4Var.z && O(dy4Var.y)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void e0(ax4 ax4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + ax4Var);
        }
        if (ax4Var.U) {
            ax4Var.U = false;
            ax4Var.d0 = !ax4Var.d0;
        }
    }

    public final boolean A(boolean z) {
        boolean z2;
        ef0 ef0Var;
        z(z);
        if (!this.i && (ef0Var = this.h) != null) {
            ef0Var.r = false;
            ef0Var.d();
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
                ax4 ax4Var = ((ty4) obj).b;
                if (ax4Var != null) {
                    ax4Var.y = false;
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
                        z2 |= ((ay4) this.a.get(i2)).a(arrayList2, arrayList3);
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
        zpa zpaVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((ef0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(zpaVar.A());
        ax4 ax4Var = this.z;
        int i6 = i;
        boolean z5 = false;
        while (i6 < i2) {
            ef0 ef0Var = (ef0) arrayList.get(i6);
            boolean booleanValue = ((Boolean) arrayList2.get(i6)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (!booleanValue) {
                ArrayList arrayList6 = ef0Var.a;
                int i7 = 0;
                while (i7 < arrayList6.size()) {
                    ty4 ty4Var = (ty4) arrayList6.get(i7);
                    boolean z6 = z4;
                    int i8 = ty4Var.a;
                    int i9 = i6;
                    int i10 = 1;
                    if (i8 != 1) {
                        z3 = z5;
                        if (i8 != 2) {
                            if (i8 != 3 && i8 != 6) {
                                if (i8 != 7) {
                                    if (i8 == 8) {
                                        arrayList6.add(i7, new ty4(9, ax4Var, 0));
                                        ty4Var.c = true;
                                        i7++;
                                        ax4Var = ty4Var.b;
                                    }
                                } else {
                                    i10 = 1;
                                }
                            } else {
                                arrayList5.remove(ty4Var.b);
                                ax4 ax4Var2 = ty4Var.b;
                                if (ax4Var2 == ax4Var) {
                                    arrayList6.add(i7, new ty4(9, ax4Var2));
                                    i7++;
                                    ax4Var = null;
                                }
                            }
                            i10 = 1;
                        } else {
                            ax4 ax4Var3 = ty4Var.b;
                            int i11 = ax4Var3.S;
                            int size = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size >= 0) {
                                int i12 = size;
                                ax4 ax4Var4 = (ax4) arrayList5.get(size);
                                if (ax4Var4.S == i11) {
                                    if (ax4Var4 == ax4Var3) {
                                        i4 = i11;
                                        z7 = true;
                                    } else {
                                        if (ax4Var4 == ax4Var) {
                                            i4 = i11;
                                            arrayList6.add(i7, new ty4(9, ax4Var4, 0));
                                            i7++;
                                            i5 = 0;
                                            ax4Var = null;
                                        } else {
                                            i4 = i11;
                                            i5 = 0;
                                        }
                                        ty4 ty4Var2 = new ty4(3, ax4Var4, i5);
                                        ty4Var2.d = ty4Var.d;
                                        ty4Var2.f = ty4Var.f;
                                        ty4Var2.e = ty4Var.e;
                                        ty4Var2.g = ty4Var.g;
                                        arrayList6.add(i7, ty4Var2);
                                        arrayList5.remove(ax4Var4);
                                        i7++;
                                        ax4Var = ax4Var;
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
                                ty4Var.a = 1;
                                ty4Var.c = true;
                                arrayList5.add(ax4Var3);
                            }
                        }
                        i7 += i10;
                        z4 = z6;
                        i6 = i9;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(ty4Var.b);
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
                ArrayList arrayList7 = ef0Var.a;
                int size2 = arrayList7.size() - 1;
                while (size2 >= 0) {
                    ty4 ty4Var3 = (ty4) arrayList7.get(size2);
                    int i14 = ty4Var3.a;
                    if (i14 != i13) {
                        if (i14 != 3) {
                            switch (i14) {
                                case 8:
                                    ax4Var = null;
                                    break;
                                case 9:
                                    ax4Var = ty4Var3.b;
                                    break;
                                case 10:
                                    ty4Var3.i = ty4Var3.h;
                                    break;
                            }
                            size2--;
                            i13 = 1;
                        }
                        arrayList5.add(ty4Var3.b);
                        size2--;
                        i13 = 1;
                    }
                    arrayList5.remove(ty4Var3.b);
                    size2--;
                    i13 = 1;
                }
            }
            if (!z2 && !ef0Var.g) {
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
                ArrayList arrayList8 = ((ef0) arrayList.get(i15)).a;
                int size3 = arrayList8.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj = arrayList8.get(i16);
                    i16++;
                    ax4 ax4Var5 = ((ty4) obj).b;
                    if (ax4Var5 != null && ax4Var5.N != null) {
                        zpaVar.N(g(ax4Var5));
                    }
                }
            }
        }
        String str2 = "Unknown cmd: ";
        int i17 = i;
        while (i17 < i2) {
            ef0 ef0Var2 = (ef0) arrayList.get(i17);
            if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                ef0Var2.c(-1);
                dy4 dy4Var = ef0Var2.q;
                ArrayList arrayList9 = ef0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    ty4 ty4Var4 = (ty4) arrayList9.get(size4);
                    ax4 ax4Var6 = ty4Var4.b;
                    if (ax4Var6 != null) {
                        if (ax4Var6.c0 != null) {
                            ax4Var6.j().a = z10;
                        }
                        int i18 = ef0Var2.f;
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
                        if (ax4Var6.c0 != null || c != 0) {
                            ax4Var6.j();
                            ax4Var6.c0.getClass();
                        }
                        ax4Var6.j();
                        ax4Var6.c0.getClass();
                    }
                    switch (ty4Var4.a) {
                        case 1:
                            ax4Var6.M(ty4Var4.d, ty4Var4.e, ty4Var4.f, ty4Var4.g);
                            z10 = true;
                            dy4Var.a0(ax4Var6, true);
                            dy4Var.V(ax4Var6);
                            break;
                        case 2:
                        default:
                            tr7.h(ty4Var4.a, str2);
                            return;
                        case 3:
                            ax4Var6.M(ty4Var4.d, ty4Var4.e, ty4Var4.f, ty4Var4.g);
                            dy4Var.a(ax4Var6);
                            z10 = true;
                            break;
                        case 4:
                            ax4Var6.M(ty4Var4.d, ty4Var4.e, ty4Var4.f, ty4Var4.g);
                            dy4Var.getClass();
                            e0(ax4Var6);
                            z10 = true;
                            break;
                        case 5:
                            ax4Var6.M(ty4Var4.d, ty4Var4.e, ty4Var4.f, ty4Var4.g);
                            dy4Var.a0(ax4Var6, true);
                            dy4Var.J(ax4Var6);
                            z10 = true;
                            break;
                        case 6:
                            ax4Var6.M(ty4Var4.d, ty4Var4.e, ty4Var4.f, ty4Var4.g);
                            dy4Var.c(ax4Var6);
                            z10 = true;
                            break;
                        case 7:
                            ax4Var6.M(ty4Var4.d, ty4Var4.e, ty4Var4.f, ty4Var4.g);
                            dy4Var.a0(ax4Var6, true);
                            dy4Var.h(ax4Var6);
                            z10 = true;
                            break;
                        case 8:
                            dy4Var.c0(null);
                            z10 = true;
                            break;
                        case 9:
                            dy4Var.c0(ax4Var6);
                            z10 = true;
                            break;
                        case 10:
                            ty4Var4.i = ax4Var6.g0;
                            dy4Var.b0(ax4Var6, ty4Var4.h);
                            z10 = true;
                            break;
                    }
                }
                continue;
            } else {
                ef0Var2.c(1);
                dy4 dy4Var2 = ef0Var2.q;
                ArrayList arrayList10 = ef0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    ty4 ty4Var5 = (ty4) arrayList10.get(i19);
                    ax4 ax4Var7 = ty4Var5.b;
                    if (ax4Var7 != null) {
                        if (ax4Var7.c0 != null) {
                            ax4Var7.j().a = false;
                        }
                        int i20 = ef0Var2.f;
                        if (ax4Var7.c0 != null || i20 != 0) {
                            ax4Var7.j();
                            ax4Var7.c0.getClass();
                        }
                        ax4Var7.j();
                        ax4Var7.c0.getClass();
                    }
                    switch (ty4Var5.a) {
                        case 1:
                            str = str2;
                            ax4Var7.M(ty4Var5.d, ty4Var5.e, ty4Var5.f, ty4Var5.g);
                            dy4Var2.a0(ax4Var7, false);
                            dy4Var2.a(ax4Var7);
                            break;
                        case 2:
                        default:
                            tr7.h(ty4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            ax4Var7.M(ty4Var5.d, ty4Var5.e, ty4Var5.f, ty4Var5.g);
                            dy4Var2.V(ax4Var7);
                            break;
                        case 4:
                            str = str2;
                            ax4Var7.M(ty4Var5.d, ty4Var5.e, ty4Var5.f, ty4Var5.g);
                            dy4Var2.J(ax4Var7);
                            break;
                        case 5:
                            str = str2;
                            ax4Var7.M(ty4Var5.d, ty4Var5.e, ty4Var5.f, ty4Var5.g);
                            dy4Var2.a0(ax4Var7, false);
                            e0(ax4Var7);
                            break;
                        case 6:
                            str = str2;
                            ax4Var7.M(ty4Var5.d, ty4Var5.e, ty4Var5.f, ty4Var5.g);
                            dy4Var2.h(ax4Var7);
                            break;
                        case 7:
                            str = str2;
                            ax4Var7.M(ty4Var5.d, ty4Var5.e, ty4Var5.f, ty4Var5.g);
                            dy4Var2.a0(ax4Var7, false);
                            dy4Var2.c(ax4Var7);
                            break;
                        case 8:
                            dy4Var2.c0(ax4Var7);
                            str = str2;
                            break;
                        case 9:
                            dy4Var2.c0(null);
                            str = str2;
                            break;
                        case 10:
                            ty4Var5.h = ax4Var7.g0;
                            dy4Var2.b0(ax4Var7, ty4Var5.i);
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
                linkedHashSet.addAll(F((ef0) obj2));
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
                            ax4 ax4Var8 = (ax4) it.next();
                            throw null;
                        }
                    } else {
                        nhc.g();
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
                            ax4 ax4Var9 = (ax4) it2.next();
                            throw null;
                        }
                    } else {
                        nhc.g();
                        return;
                    }
                }
            }
        }
        for (int i24 = i; i24 < i2; i24++) {
            ef0 ef0Var3 = (ef0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = ef0Var3.a.size() - 1; size9 >= 0; size9--) {
                    ax4 ax4Var10 = ((ty4) ef0Var3.a.get(size9)).b;
                    if (ax4Var10 != null) {
                        g(ax4Var10).j();
                    }
                }
            } else {
                ArrayList arrayList11 = ef0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    ax4 ax4Var11 = ((ty4) obj5).b;
                    if (ax4Var11 != null) {
                        g(ax4Var11).j();
                    }
                }
            }
        }
        Q(this.v, true);
        int i26 = i;
        Iterator it3 = f(i26, i2, arrayList).iterator();
        while (it3.hasNext()) {
            mh3 mh3Var = (mh3) it3.next();
            mh3Var.e = booleanValue2;
            synchronized (mh3Var.b) {
                mh3Var.e();
                ArrayList arrayList12 = mh3Var.b;
                ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                if (listIterator.hasPrevious()) {
                    e6b e6bVar = (e6b) listIterator.previous();
                    throw null;
                }
            }
            mh3Var.b();
        }
        while (i26 < i2) {
            ef0 ef0Var4 = (ef0) arrayList.get(i26);
            if (((Boolean) arrayList2.get(i26)).booleanValue() && ef0Var4.s >= 0) {
                ef0Var4.s = -1;
            }
            if (ef0Var4.p != null) {
                for (int i27 = 0; i27 < ef0Var4.p.size(); i27++) {
                    ((Runnable) ef0Var4.p.get(i27)).run();
                }
                ef0Var4.p = null;
            }
            i26++;
        }
        if (z9 && arrayList3.size() > 0) {
            arrayList3.get(0).getClass();
            nhc.g();
        }
    }

    public final ax4 C(int i) {
        zpa zpaVar = this.c;
        ArrayList arrayList = (ArrayList) zpaVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ax4 ax4Var = (ax4) arrayList.get(size);
            if (ax4Var != null && ax4Var.R == i) {
                return ax4Var;
            }
        }
        for (qy4 qy4Var : ((HashMap) zpaVar.c).values()) {
            if (qy4Var != null) {
                ax4 ax4Var2 = qy4Var.c;
                if (ax4Var2.R == i) {
                    return ax4Var2;
                }
            }
        }
        return null;
    }

    public final ax4 D(String str) {
        zpa zpaVar = this.c;
        ArrayList arrayList = (ArrayList) zpaVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ax4 ax4Var = (ax4) arrayList.get(size);
            if (ax4Var != null && str.equals(ax4Var.T)) {
                return ax4Var;
            }
        }
        for (qy4 qy4Var : ((HashMap) zpaVar.c).values()) {
            if (qy4Var != null) {
                ax4 ax4Var2 = qy4Var.c;
                if (str.equals(ax4Var2.T)) {
                    return ax4Var2;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((mh3) it.next()).getClass();
        }
    }

    public final ViewGroup G(ax4 ax4Var) {
        ViewGroup viewGroup = ax4Var.Z;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (ax4Var.S > 0 && this.x.c()) {
            View b = this.x.b(ax4Var.S);
            if (b instanceof ViewGroup) {
                return (ViewGroup) b;
            }
            return null;
        }
        return null;
    }

    public final xx4 H() {
        ax4 ax4Var = this.y;
        if (ax4Var != null) {
            return ax4Var.N.H();
        }
        return this.A;
    }

    public final uq5 I() {
        ax4 ax4Var = this.y;
        if (ax4Var != null) {
            return ax4Var.N.I();
        }
        return this.B;
    }

    public final void J(ax4 ax4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + ax4Var);
        }
        if (!ax4Var.U) {
            ax4Var.U = true;
            ax4Var.d0 = !ax4Var.d0;
            d0(ax4Var);
        }
    }

    public final boolean M() {
        ax4 ax4Var = this.y;
        if (ax4Var == null) {
            return true;
        }
        if (ax4Var.t() && this.y.p().M()) {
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
        cx4 cx4Var;
        if (this.w == null && i != -1) {
            wzb.b("No activity");
        } else if (z || i != this.v) {
            this.v = i;
            zpa zpaVar = this.c;
            HashMap hashMap = (HashMap) zpaVar.c;
            ArrayList arrayList = (ArrayList) zpaVar.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                qy4 qy4Var = (qy4) hashMap.get(((ax4) obj).e);
                if (qy4Var != null) {
                    qy4Var.j();
                }
            }
            for (qy4 qy4Var2 : hashMap.values()) {
                if (qy4Var2 != null) {
                    qy4Var2.j();
                    ax4 ax4Var = qy4Var2.c;
                    if (ax4Var.x && !ax4Var.v()) {
                        zpaVar.O(qy4Var2);
                    }
                }
            }
            f0();
            if (this.G && (cx4Var = this.w) != null && this.v == 7) {
                cx4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (ax4 ax4Var : this.c.A()) {
                if (ax4Var != null) {
                    ax4Var.P.R();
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
        ax4 ax4Var = this.z;
        if (ax4Var != null && i < 0 && ax4Var.l().S()) {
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
                        ef0 ef0Var = (ef0) this.d.get(size);
                        if (i < 0 || i != ef0Var.s) {
                            size--;
                        } else if (z) {
                            i3 = size;
                            while (i3 > 0) {
                                ef0 ef0Var2 = (ef0) this.d.get(i3 - 1);
                                if (i < 0 || i != ef0Var2.s) {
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
            arrayList.add((ef0) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void V(ax4 ax4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + ax4Var + " nesting=" + ax4Var.M);
        }
        boolean v = ax4Var.v();
        if (ax4Var.V && v) {
            return;
        }
        zpa zpaVar = this.c;
        synchronized (((ArrayList) zpaVar.b)) {
            ((ArrayList) zpaVar.b).remove(ax4Var);
        }
        ax4Var.w = false;
        if (L(ax4Var)) {
            this.G = true;
        }
        ax4Var.x = true;
        d0(ax4Var);
    }

    public final void W(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    if (!((ef0) arrayList.get(i)).o) {
                        if (i2 != i) {
                            B(arrayList, arrayList2, i2, i);
                        }
                        i2 = i + 1;
                        if (((Boolean) arrayList2.get(i)).booleanValue()) {
                            while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((ef0) arrayList.get(i2)).o) {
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
            wzb.b("Internal error with the back stack records");
        }
    }

    public final void X(Bundle bundle) {
        lu4 lu4Var;
        int i;
        boolean z;
        int i2;
        Bundle bundle2;
        qy4 qy4Var;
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
        zpa zpaVar = this.c;
        HashMap hashMap2 = (HashMap) zpaVar.d;
        HashMap hashMap3 = (HashMap) zpaVar.c;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        fy4 fy4Var = (fy4) bundle.getParcelable("state");
        if (fy4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = fy4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            lu4Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle d0 = zpaVar.d0((String) obj, null);
            if (d0 != null) {
                ax4 ax4Var = (ax4) this.O.b.get(((py4) d0.getParcelable("state")).b);
                if (ax4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + ax4Var);
                    } else {
                        i2 = 2;
                    }
                    qy4Var = new qy4(lu4Var, zpaVar, ax4Var, d0);
                    bundle2 = d0;
                } else {
                    i2 = 2;
                    bundle2 = d0;
                    qy4Var = new qy4(this.o, this.c, this.w.b.getClassLoader(), H(), d0);
                }
                ax4 ax4Var2 = qy4Var.c;
                ax4Var2.b = bundle2;
                ax4Var2.N = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + ax4Var2.e + "): " + ax4Var2);
                }
                qy4Var.l(this.w.b.getClassLoader());
                zpaVar.N(qy4Var);
                qy4Var.e = this.v;
            }
        }
        gy4 gy4Var = this.O;
        gy4Var.getClass();
        ArrayList arrayList2 = new ArrayList(gy4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            ax4 ax4Var3 = (ax4) obj2;
            if (hashMap3.get(ax4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + ax4Var3 + " that was not found in the set of active Fragments " + fy4Var.a);
                }
                this.O.f(ax4Var3);
                ax4Var3.N = this;
                qy4 qy4Var2 = new qy4(lu4Var, zpaVar, ax4Var3);
                qy4Var2.e = 1;
                qy4Var2.j();
                ax4Var3.x = true;
                qy4Var2.j();
            }
        }
        ArrayList arrayList3 = fy4Var.b;
        ((ArrayList) zpaVar.b).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                ax4 t = zpaVar.t(str3);
                if (t != null) {
                    if (K(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + t);
                    }
                    zpaVar.d(t);
                } else {
                    wzb.b(ny6.m("No instantiated fragment for (", str3, ")"));
                    return;
                }
            }
        }
        if (fy4Var.c != null) {
            this.d = new ArrayList(fy4Var.c.length);
            int i6 = 0;
            while (true) {
                ff0[] ff0VarArr = fy4Var.c;
                if (i6 >= ff0VarArr.length) {
                    break;
                }
                ff0 ff0Var = ff0VarArr[i6];
                ArrayList arrayList4 = ff0Var.b;
                ef0 ef0Var = new ef0(this);
                int[] iArr = ff0Var.a;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    ?? obj4 = new Object();
                    int i9 = i7 + 1;
                    obj4.a = iArr[i7];
                    if (K(2)) {
                        Log.v("FragmentManager", "Instantiate " + ef0Var + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    obj4.h = ve6.values()[ff0Var.c[i8]];
                    obj4.i = ve6.values()[ff0Var.d[i8]];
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
                    ef0Var.b = i11;
                    ef0Var.c = i12;
                    ef0Var.d = i14;
                    ef0Var.e = i15;
                    ef0Var.b(obj4);
                    i8++;
                    iArr = iArr2;
                }
                ef0Var.f = ff0Var.e;
                ef0Var.h = ff0Var.f;
                ef0Var.g = true;
                ef0Var.i = ff0Var.n;
                ef0Var.j = ff0Var.r;
                ef0Var.k = ff0Var.s;
                ef0Var.l = ff0Var.w;
                ef0Var.m = ff0Var.x;
                ef0Var.n = ff0Var.y;
                ef0Var.o = ff0Var.H;
                ef0Var.s = ff0Var.h;
                for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                    String str4 = (String) arrayList4.get(i16);
                    if (str4 != null) {
                        ((ty4) ef0Var.a.get(i16)).b = zpaVar.t(str4);
                    }
                }
                ef0Var.c(1);
                if (K(2)) {
                    StringBuilder m = le9.m(i6, "restoreAllState: back stack #", " (index ");
                    m.append(ef0Var.s);
                    m.append("): ");
                    m.append(ef0Var);
                    Log.v("FragmentManager", m.toString());
                    PrintWriter printWriter = new PrintWriter(new hq6());
                    ef0Var.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(ef0Var);
                i6++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = new ArrayList();
        }
        this.k.set(fy4Var.d);
        String str5 = fy4Var.e;
        if (str5 != null) {
            ax4 t2 = zpaVar.t(str5);
            this.z = t2;
            r(t2);
        }
        ArrayList arrayList5 = fy4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (gf0) fy4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(fy4Var.n);
    }

    public final Bundle Y() {
        int i;
        ArrayList arrayList;
        ff0[] ff0VarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        E();
        x();
        A(true);
        this.H = true;
        this.O.g = true;
        zpa zpaVar = this.c;
        zpaVar.getClass();
        HashMap hashMap = (HashMap) zpaVar.c;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            qy4 qy4Var = (qy4) it.next();
            if (qy4Var != null) {
                ax4 ax4Var = qy4Var.c;
                String str = ax4Var.e;
                Bundle bundle3 = new Bundle();
                ax4 ax4Var2 = qy4Var.c;
                if (ax4Var2.a == -1 && (bundle = ax4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new py4(ax4Var2));
                if (ax4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    ax4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    qy4Var.a.D(ax4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    ax4Var2.k0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = ax4Var2.P.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = ax4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = ax4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = ax4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                zpaVar.d0(str, bundle3);
                arrayList2.add(ax4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + ax4Var + ": " + ax4Var.b);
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
            zpa zpaVar2 = this.c;
            synchronized (((ArrayList) zpaVar2.b)) {
                if (((ArrayList) zpaVar2.b).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) zpaVar2.b).size());
                    ArrayList arrayList3 = (ArrayList) zpaVar2.b;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        ax4 ax4Var3 = (ax4) obj;
                        arrayList.add(ax4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + ax4Var3.e + "): " + ax4Var3);
                        }
                    }
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                ff0VarArr = new ff0[size2];
                for (i = 0; i < size2; i++) {
                    ff0VarArr[i] = new ff0((ef0) this.d.get(i));
                    if (K(2)) {
                        StringBuilder m = le9.m(i, "saveAllState: adding back stack #", ": ");
                        m.append(this.d.get(i));
                        Log.v("FragmentManager", m.toString());
                    }
                }
            } else {
                ff0VarArr = null;
            }
            ?? obj2 = new Object();
            obj2.e = null;
            ArrayList arrayList4 = new ArrayList();
            obj2.f = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            obj2.h = arrayList5;
            obj2.a = arrayList2;
            obj2.b = arrayList;
            obj2.c = ff0VarArr;
            obj2.d = this.k.get();
            ax4 ax4Var4 = this.z;
            if (ax4Var4 != null) {
                obj2.e = ax4Var4.e;
            }
            arrayList4.addAll(this.l.keySet());
            arrayList5.addAll(this.l.values());
            obj2.n = new ArrayList(this.F);
            bundle2.putParcelable("state", obj2);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(y40.i("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(y40.i("fragment_", str3), (Bundle) hashMap2.get(str3));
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

    public final qy4 a(ax4 ax4Var) {
        String str = ax4Var.f0;
        if (str != null) {
            sy4.c(ax4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + ax4Var);
        }
        qy4 g = g(ax4Var);
        ax4Var.N = this;
        zpa zpaVar = this.c;
        zpaVar.N(g);
        if (!ax4Var.V) {
            zpaVar.d(ax4Var);
            ax4Var.x = false;
            ax4Var.d0 = false;
            if (L(ax4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(ax4 ax4Var, boolean z) {
        ViewGroup G = G(ax4Var);
        if (G != null && (G instanceof ex4)) {
            ((ex4) G).setDrawDisappearingViewsLast(!z);
        }
    }

    public final void b(cx4 cx4Var, i9f i9fVar, ax4 ax4Var) {
        gy4 gy4Var;
        String str;
        cx4 cx4Var2;
        if (this.w == null) {
            this.w = cx4Var;
            this.x = i9fVar;
            this.y = ax4Var;
            CopyOnWriteArrayList copyOnWriteArrayList = this.p;
            if (ax4Var != 0) {
                copyOnWriteArrayList.add(new yx4(ax4Var));
            } else if (cx4Var != null) {
                copyOnWriteArrayList.add(cx4Var);
            }
            if (this.y != null) {
                h0();
            }
            if (cx4Var != null) {
                q68 p = cx4Var.e.p();
                this.g = p;
                if (ax4Var != 0) {
                    cx4Var2 = ax4Var;
                } else {
                    cx4Var2 = cx4Var;
                }
                p.getClass();
                vx4 vx4Var = this.j;
                vx4Var.getClass();
                gf6 m = cx4Var2.m();
                if (m.b != ve6.a) {
                    vx4Var.b.add(new o68(p, m, vx4Var));
                    p.c();
                    vx4Var.c = new e43(0, p, q68.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
                }
            }
            if (ax4Var != 0) {
                gy4 gy4Var2 = ax4Var.N.O;
                HashMap hashMap = gy4Var2.c;
                gy4Var = (gy4) hashMap.get(ax4Var.e);
                if (gy4Var == null) {
                    gy4Var = new gy4(gy4Var2.e);
                    hashMap.put(ax4Var.e, gy4Var);
                }
                this.O = gy4Var;
            } else if (cx4Var != null) {
                gy4Var = (gy4) new d99(cx4Var.e.f(), gy4.h).t(gy4.class);
                this.O = gy4Var;
            } else {
                gy4Var = new gy4(false);
                this.O = gy4Var;
            }
            gy4Var.g = P();
            this.c.e = this.O;
            cx4 cx4Var3 = this.w;
            if (cx4Var3 != null && ax4Var == 0) {
                pp g = cx4Var3.g();
                g.f("android:support:fragments", new xt2(this, (byte) 2));
                Bundle c = g.c("android:support:fragments");
                if (c != null) {
                    X(c);
                }
            }
            cx4 cx4Var4 = this.w;
            if (cx4Var4 != null) {
                zt2 zt2Var = cx4Var4.e.x;
                if (ax4Var != 0) {
                    str = y40.k(new StringBuilder(), ax4Var.e, ":");
                } else {
                    str = "";
                }
                String concat = "FragmentManager:".concat(str);
                this.C = zt2Var.c(concat.concat("StartActivityForResult"), new w9((byte) 1), new hn4(this, (byte) 3));
                this.D = zt2Var.c(concat.concat("StartIntentSenderForResult"), new w9((byte) 3), new kn4(this));
                this.E = zt2Var.c(concat.concat("RequestPermissions"), new w9((byte) 0), new br4(this, (byte) 1));
            }
            cx4 cx4Var5 = this.w;
            if (cx4Var5 != null) {
                cx4Var5.e.o(this.q);
            }
            cx4 cx4Var6 = this.w;
            if (cx4Var6 != null) {
                cx4Var6.e.H.add(this.r);
            }
            cx4 cx4Var7 = this.w;
            if (cx4Var7 != null) {
                cx4Var7.e.J.add(this.s);
            }
            cx4 cx4Var8 = this.w;
            if (cx4Var8 != null) {
                cx4Var8.e.K.add(this.t);
            }
            cx4 cx4Var9 = this.w;
            if (cx4Var9 != null && ax4Var == 0) {
                re3 re3Var = cx4Var9.e.c;
                ((CopyOnWriteArrayList) re3Var.c).add(this.u);
                ((Runnable) re3Var.b).run();
                return;
            }
            return;
        }
        wzb.b("Already attached");
    }

    public final void b0(ax4 ax4Var, ve6 ve6Var) {
        if (ax4Var == this.c.t(ax4Var.e) && (ax4Var.O == null || ax4Var.N == this)) {
            ax4Var.g0 = ve6Var;
        } else {
            dz1.e("Fragment ", ax4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(ax4 ax4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + ax4Var);
        }
        if (ax4Var.V) {
            ax4Var.V = false;
            if (!ax4Var.w) {
                this.c.d(ax4Var);
                if (K(2)) {
                    Log.v("FragmentManager", "add from attach: " + ax4Var);
                }
                if (L(ax4Var)) {
                    this.G = true;
                }
            }
        }
    }

    public final void c0(ax4 ax4Var) {
        if (ax4Var != null) {
            if (ax4Var != this.c.t(ax4Var.e) || (ax4Var.O != null && ax4Var.N != this)) {
                dz1.e("Fragment ", ax4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        ax4 ax4Var2 = this.z;
        this.z = ax4Var;
        r(ax4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(ax4 ax4Var) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup G = G(ax4Var);
        if (G != null) {
            zw4 zw4Var = ax4Var.c0;
            boolean z = false;
            if (zw4Var == null) {
                i = 0;
            } else {
                i = zw4Var.b;
            }
            if (zw4Var == null) {
                i2 = 0;
            } else {
                i2 = zw4Var.c;
            }
            int i5 = i2 + i;
            if (zw4Var == null) {
                i3 = 0;
            } else {
                i3 = zw4Var.d;
            }
            int i6 = i3 + i5;
            if (zw4Var == null) {
                i4 = 0;
            } else {
                i4 = zw4Var.e;
            }
            if (i4 + i6 > 0) {
                if (G.getTag(2131296735) == null) {
                    G.setTag(2131296735, ax4Var);
                }
                ax4 ax4Var2 = (ax4) G.getTag(2131296735);
                zw4 zw4Var2 = ax4Var.c0;
                if (zw4Var2 != null) {
                    z = zw4Var2.a;
                }
                if (ax4Var2.c0 != null) {
                    ax4Var2.j().a = z;
                }
            }
        }
    }

    public final HashSet e() {
        mh3 mh3Var;
        HashSet hashSet = new HashSet();
        ArrayList w = this.c.w();
        int size = w.size();
        int i = 0;
        while (i < size) {
            Object obj = w.get(i);
            i++;
            ViewGroup viewGroup = ((qy4) obj).c.Z;
            if (viewGroup != null) {
                I().getClass();
                Object tag = viewGroup.getTag(2131296663);
                if (tag instanceof mh3) {
                    mh3Var = (mh3) tag;
                } else {
                    mh3Var = new mh3(viewGroup);
                    viewGroup.setTag(2131296663, mh3Var);
                }
                hashSet.add(mh3Var);
            }
        }
        return hashSet;
    }

    public final HashSet f(int i, int i2, ArrayList arrayList) {
        ViewGroup viewGroup;
        mh3 mh3Var;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((ef0) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                ax4 ax4Var = ((ty4) obj).b;
                if (ax4Var != null && (viewGroup = ax4Var.Z) != null) {
                    I().getClass();
                    Object tag = viewGroup.getTag(2131296663);
                    if (tag instanceof mh3) {
                        mh3Var = (mh3) tag;
                    } else {
                        mh3Var = new mh3(viewGroup);
                        viewGroup.setTag(2131296663, mh3Var);
                    }
                    hashSet.add(mh3Var);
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
            qy4 qy4Var = (qy4) obj;
            ax4 ax4Var = qy4Var.c;
            if (ax4Var.a0) {
                if (this.b) {
                    this.K = true;
                } else {
                    ax4Var.a0 = false;
                    qy4Var.j();
                }
            }
        }
    }

    public final qy4 g(ax4 ax4Var) {
        String str = ax4Var.e;
        zpa zpaVar = this.c;
        qy4 qy4Var = (qy4) ((HashMap) zpaVar.c).get(str);
        if (qy4Var != null) {
            return qy4Var;
        }
        qy4 qy4Var2 = new qy4(this.o, zpaVar, ax4Var);
        qy4Var2.l(this.w.b.getClassLoader());
        qy4Var2.e = this.v;
        return qy4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new hq6());
        cx4 cx4Var = this.w;
        if (cx4Var != null) {
            try {
                cx4Var.e.dump("  ", null, printWriter, new String[0]);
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

    public final void h(ax4 ax4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + ax4Var);
        }
        if (!ax4Var.V) {
            ax4Var.V = true;
            if (ax4Var.w) {
                if (K(2)) {
                    Log.v("FragmentManager", "remove from detach: " + ax4Var);
                }
                zpa zpaVar = this.c;
                synchronized (((ArrayList) zpaVar.b)) {
                    ((ArrayList) zpaVar.b).remove(ax4Var);
                }
                ax4Var.w = false;
                if (L(ax4Var)) {
                    this.G = true;
                }
                d0(ax4Var);
            }
        }
    }

    public final void h0() {
        int i;
        synchronized (this.a) {
            boolean z = true;
            if (!this.a.isEmpty()) {
                vx4 vx4Var = this.j;
                vx4Var.a = true;
                vz4 vz4Var = vx4Var.c;
                if (vz4Var != null) {
                    vz4Var.invoke();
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
            vx4 vx4Var2 = this.j;
            vx4Var2.a = z;
            vz4 vz4Var2 = vx4Var2.c;
            if (vz4Var2 != null) {
                vz4Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (ax4 ax4Var : this.c.A()) {
            if (ax4Var != null) {
                ax4Var.onConfigurationChanged(configuration);
                if (z) {
                    ax4Var.P.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        boolean z;
        if (this.v >= 1) {
            for (ax4 ax4Var : this.c.A()) {
                if (ax4Var != null) {
                    if (!ax4Var.U) {
                        z = ax4Var.P.j();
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
        for (ax4 ax4Var : this.c.A()) {
            if (ax4Var != null && N(ax4Var)) {
                if (!ax4Var.U) {
                    z = ax4Var.P.k();
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(ax4Var);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                ax4 ax4Var2 = (ax4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(ax4Var2)) {
                    ax4Var2.getClass();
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
        cx4 cx4Var = this.w;
        zpa zpaVar = this.c;
        if (cx4Var != null) {
            z = ((gy4) zpaVar.e).f;
        } else {
            Context context = cx4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z) {
            for (gf0 gf0Var : this.l.values()) {
                ArrayList arrayList = gf0Var.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((gy4) zpaVar.e).d((String) obj, false);
                }
            }
        }
        u(-1);
        cx4 cx4Var2 = this.w;
        if (cx4Var2 != null) {
            cx4Var2.e.H.remove(this.r);
        }
        cx4 cx4Var3 = this.w;
        if (cx4Var3 != null) {
            cx4Var3.e.y.remove(this.q);
        }
        cx4 cx4Var4 = this.w;
        if (cx4Var4 != null) {
            cx4Var4.e.J.remove(this.s);
        }
        cx4 cx4Var5 = this.w;
        if (cx4Var5 != null) {
            cx4Var5.e.K.remove(this.t);
        }
        cx4 cx4Var6 = this.w;
        if (cx4Var6 != null && this.y == null) {
            re3 re3Var = cx4Var6.e.c;
            wx4 wx4Var = this.u;
            ((CopyOnWriteArrayList) re3Var.c).remove(wx4Var);
            if (((HashMap) re3Var.d).remove(wx4Var) == null) {
                ((Runnable) re3Var.b).run();
            } else {
                nhc.g();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it = this.j.b.iterator();
            while (it.hasNext()) {
                ((xc1) it.next()).cancel();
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
        for (ax4 ax4Var : this.c.A()) {
            if (ax4Var != null) {
                ax4Var.Y = true;
                if (z) {
                    ax4Var.P.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (ax4 ax4Var : this.c.A()) {
            if (ax4Var != null && z) {
                ax4Var.P.n(true);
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
            ax4 ax4Var = (ax4) obj;
            if (ax4Var != null) {
                ax4Var.u();
                ax4Var.P.o();
            }
        }
    }

    public final boolean p() {
        boolean z;
        if (this.v >= 1) {
            for (ax4 ax4Var : this.c.A()) {
                if (ax4Var != null) {
                    if (!ax4Var.U) {
                        z = ax4Var.P.p();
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
            for (ax4 ax4Var : this.c.A()) {
                if (ax4Var != null && !ax4Var.U) {
                    ax4Var.P.q();
                }
            }
        }
    }

    public final void r(ax4 ax4Var) {
        if (ax4Var != null) {
            if (ax4Var == this.c.t(ax4Var.e)) {
                ax4Var.N.getClass();
                boolean O = O(ax4Var);
                Boolean bool = ax4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    ax4Var.s = Boolean.valueOf(O);
                    ey4 ey4Var = ax4Var.P;
                    ey4Var.h0();
                    ey4Var.r(ey4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (ax4 ax4Var : this.c.A()) {
            if (ax4Var != null && z) {
                ax4Var.P.s(true);
            }
        }
    }

    public final boolean t() {
        boolean z;
        if (this.v < 1) {
            return false;
        }
        boolean z2 = false;
        for (ax4 ax4Var : this.c.A()) {
            if (ax4Var != null && N(ax4Var)) {
                if (!ax4Var.U) {
                    z = ax4Var.P.t();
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
        ax4 ax4Var = this.y;
        if (ax4Var != null) {
            sb.append(ax4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            cx4 cx4Var = this.w;
            if (cx4Var != null) {
                sb.append(cx4Var.getClass().getSimpleName());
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
            for (qy4 qy4Var : ((HashMap) this.c.c).values()) {
                if (qy4Var != null) {
                    qy4Var.e = i;
                }
            }
            Q(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((mh3) it.next()).c();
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
        String q = nk4.q(str, "    ");
        zpa zpaVar = this.c;
        ArrayList arrayList = (ArrayList) zpaVar.b;
        String q2 = nk4.q(str, "    ");
        HashMap hashMap = (HashMap) zpaVar.c;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (qy4 qy4Var : hashMap.values()) {
                printWriter.print(str);
                if (qy4Var != null) {
                    ax4 ax4Var = qy4Var.c;
                    printWriter.println(ax4Var);
                    ax4Var.i(q2, fileDescriptor, printWriter, strArr);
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
                printWriter.println(((ax4) arrayList.get(i)).toString());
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
                printWriter.println(((ax4) this.e.get(i2)).toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                ef0 ef0Var = (ef0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(ef0Var.toString());
                ef0Var.g(q, printWriter, true);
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
                    printWriter.println((ay4) this.a.get(i4));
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
            ((mh3) it.next()).c();
        }
    }

    public final void y(ay4 ay4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    wzb.b("FragmentManager has been destroyed");
                    return;
                } else {
                    wzb.b("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (P()) {
                wzb.b("Can not perform this action after onSaveInstanceState");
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
            this.a.add(ay4Var);
            Z();
        }
    }

    public final void z(boolean z) {
        if (!this.b) {
            if (this.w == null) {
                if (this.J) {
                    wzb.b("FragmentManager has been destroyed");
                    return;
                } else {
                    wzb.b("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (Looper.myLooper() == this.w.c.getLooper()) {
                if (!z && P()) {
                    wzb.b("Can not perform this action after onSaveInstanceState");
                    return;
                } else if (this.L == null) {
                    this.L = new ArrayList();
                    this.M = new ArrayList();
                    return;
                } else {
                    return;
                }
            } else {
                wzb.b("Must be called from main thread of fragment host");
                return;
            }
        }
        wzb.b("FragmentManager is already executing transactions");
    }
}
