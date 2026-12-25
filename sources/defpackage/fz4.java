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
public abstract class fz4 {
    public final zy4 A;
    public final xr5 B;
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
    public iz4 O;
    public final x04 P;
    public boolean b;
    public ArrayList e;
    public i78 g;
    public final ArrayList n;
    public final at4 o;
    public final CopyOnWriteArrayList p;
    public final wy4 q;
    public final wy4 r;
    public final wy4 s;
    public final wy4 t;
    public final yy4 u;
    public int v;
    public ey4 w;
    public paf x;
    public cy4 y;
    public cy4 z;
    public final ArrayList a = new ArrayList();
    public final qqa c = new qqa((byte) 6);
    public ArrayList d = new ArrayList();
    public final vy4 f = new vy4(this);
    public eg0 h = null;
    public boolean i = false;
    public final xy4 j = new xy4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    public fz4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new at4(this);
        this.p = new CopyOnWriteArrayList();
        this.q = new my2(this) {
            public final fz4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                fz4 fz4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (fz4Var.M()) {
                            fz4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (fz4Var.M() && num.intValue() == 80) {
                            fz4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        iw7 iw7Var = (iw7) obj;
                        if (fz4Var.M()) {
                            boolean z = iw7Var.a;
                            fz4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        qt8 qt8Var = (qt8) obj;
                        if (fz4Var.M()) {
                            boolean z2 = qt8Var.a;
                            fz4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.r = new my2(this) {
            public final fz4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                fz4 fz4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (fz4Var.M()) {
                            fz4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (fz4Var.M() && num.intValue() == 80) {
                            fz4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        iw7 iw7Var = (iw7) obj;
                        if (fz4Var.M()) {
                            boolean z = iw7Var.a;
                            fz4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        qt8 qt8Var = (qt8) obj;
                        if (fz4Var.M()) {
                            boolean z2 = qt8Var.a;
                            fz4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.s = new my2(this) {
            public final fz4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                fz4 fz4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (fz4Var.M()) {
                            fz4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (fz4Var.M() && num.intValue() == 80) {
                            fz4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        iw7 iw7Var = (iw7) obj;
                        if (fz4Var.M()) {
                            boolean z = iw7Var.a;
                            fz4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        qt8 qt8Var = (qt8) obj;
                        if (fz4Var.M()) {
                            boolean z2 = qt8Var.a;
                            fz4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.t = new my2(this) {
            public final fz4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                fz4 fz4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (fz4Var.M()) {
                            fz4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (fz4Var.M() && num.intValue() == 80) {
                            fz4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        iw7 iw7Var = (iw7) obj;
                        if (fz4Var.M()) {
                            boolean z = iw7Var.a;
                            fz4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        qt8 qt8Var = (qt8) obj;
                        if (fz4Var.M()) {
                            boolean z2 = qt8Var.a;
                            fz4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.u = new yy4(this);
        this.v = -1;
        this.A = new zy4(this);
        this.B = new Object();
        this.F = new ArrayDeque();
        this.P = new x04(this, (byte) 10);
    }

    public static HashSet F(eg0 eg0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < eg0Var.a.size(); i++) {
            cy4 cy4Var = ((vz4) eg0Var.a.get(i)).b;
            if (cy4Var != null && eg0Var.g) {
                hashSet.add(cy4Var);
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

    public static boolean L(cy4 cy4Var) {
        ArrayList x = cy4Var.P.c.x();
        int size = x.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = x.get(i);
            i++;
            cy4 cy4Var2 = (cy4) obj;
            if (cy4Var2 != null) {
                z = L(cy4Var2);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(cy4 cy4Var) {
        if (cy4Var != null) {
            if (cy4Var.X) {
                if (cy4Var.N == null || N(cy4Var.Q)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean O(cy4 cy4Var) {
        if (cy4Var != null) {
            fz4 fz4Var = cy4Var.N;
            if (cy4Var == fz4Var.z && O(fz4Var.y)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void e0(cy4 cy4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + cy4Var);
        }
        if (cy4Var.U) {
            cy4Var.U = false;
            cy4Var.d0 = !cy4Var.d0;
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
                cy4 cy4Var = ((vz4) obj).b;
                if (cy4Var != null) {
                    cy4Var.y = false;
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
                        z2 |= ((cz4) this.a.get(i2)).a(arrayList2, arrayList3);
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
        qqa qqaVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((eg0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(qqaVar.A());
        cy4 cy4Var = this.z;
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
                    vz4 vz4Var = (vz4) arrayList6.get(i7);
                    boolean z6 = z4;
                    int i8 = vz4Var.a;
                    int i9 = i6;
                    int i10 = 1;
                    if (i8 != 1) {
                        z3 = z5;
                        if (i8 != 2) {
                            if (i8 != 3 && i8 != 6) {
                                if (i8 != 7) {
                                    if (i8 == 8) {
                                        arrayList6.add(i7, new vz4(9, cy4Var, 0));
                                        vz4Var.c = true;
                                        i7++;
                                        cy4Var = vz4Var.b;
                                    }
                                } else {
                                    i10 = 1;
                                }
                            } else {
                                arrayList5.remove(vz4Var.b);
                                cy4 cy4Var2 = vz4Var.b;
                                if (cy4Var2 == cy4Var) {
                                    arrayList6.add(i7, new vz4(9, cy4Var2));
                                    i7++;
                                    cy4Var = null;
                                }
                            }
                            i10 = 1;
                        } else {
                            cy4 cy4Var3 = vz4Var.b;
                            int i11 = cy4Var3.S;
                            int size = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size >= 0) {
                                int i12 = size;
                                cy4 cy4Var4 = (cy4) arrayList5.get(size);
                                if (cy4Var4.S == i11) {
                                    if (cy4Var4 == cy4Var3) {
                                        i4 = i11;
                                        z7 = true;
                                    } else {
                                        if (cy4Var4 == cy4Var) {
                                            i4 = i11;
                                            arrayList6.add(i7, new vz4(9, cy4Var4, 0));
                                            i7++;
                                            i5 = 0;
                                            cy4Var = null;
                                        } else {
                                            i4 = i11;
                                            i5 = 0;
                                        }
                                        vz4 vz4Var2 = new vz4(3, cy4Var4, i5);
                                        vz4Var2.d = vz4Var.d;
                                        vz4Var2.f = vz4Var.f;
                                        vz4Var2.e = vz4Var.e;
                                        vz4Var2.g = vz4Var.g;
                                        arrayList6.add(i7, vz4Var2);
                                        arrayList5.remove(cy4Var4);
                                        i7++;
                                        cy4Var = cy4Var;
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
                                vz4Var.a = 1;
                                vz4Var.c = true;
                                arrayList5.add(cy4Var3);
                            }
                        }
                        i7 += i10;
                        z4 = z6;
                        i6 = i9;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(vz4Var.b);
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
                    vz4 vz4Var3 = (vz4) arrayList7.get(size2);
                    int i14 = vz4Var3.a;
                    if (i14 != i13) {
                        if (i14 != 3) {
                            switch (i14) {
                                case 8:
                                    cy4Var = null;
                                    break;
                                case 9:
                                    cy4Var = vz4Var3.b;
                                    break;
                                case 10:
                                    vz4Var3.i = vz4Var3.h;
                                    break;
                            }
                            size2--;
                            i13 = 1;
                        }
                        arrayList5.add(vz4Var3.b);
                        size2--;
                        i13 = 1;
                    }
                    arrayList5.remove(vz4Var3.b);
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
                    cy4 cy4Var5 = ((vz4) obj).b;
                    if (cy4Var5 != null && cy4Var5.N != null) {
                        qqaVar.N(g(cy4Var5));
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
                fz4 fz4Var = eg0Var2.q;
                ArrayList arrayList9 = eg0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    vz4 vz4Var4 = (vz4) arrayList9.get(size4);
                    cy4 cy4Var6 = vz4Var4.b;
                    if (cy4Var6 != null) {
                        if (cy4Var6.c0 != null) {
                            cy4Var6.j().a = z10;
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
                        if (cy4Var6.c0 != null || c != 0) {
                            cy4Var6.j();
                            cy4Var6.c0.getClass();
                        }
                        cy4Var6.j();
                        cy4Var6.c0.getClass();
                    }
                    switch (vz4Var4.a) {
                        case 1:
                            cy4Var6.M(vz4Var4.d, vz4Var4.e, vz4Var4.f, vz4Var4.g);
                            z10 = true;
                            fz4Var.a0(cy4Var6, true);
                            fz4Var.V(cy4Var6);
                            break;
                        case 2:
                        default:
                            rs7.g(vz4Var4.a, str2);
                            return;
                        case 3:
                            cy4Var6.M(vz4Var4.d, vz4Var4.e, vz4Var4.f, vz4Var4.g);
                            fz4Var.a(cy4Var6);
                            z10 = true;
                            break;
                        case 4:
                            cy4Var6.M(vz4Var4.d, vz4Var4.e, vz4Var4.f, vz4Var4.g);
                            fz4Var.getClass();
                            e0(cy4Var6);
                            z10 = true;
                            break;
                        case 5:
                            cy4Var6.M(vz4Var4.d, vz4Var4.e, vz4Var4.f, vz4Var4.g);
                            fz4Var.a0(cy4Var6, true);
                            fz4Var.J(cy4Var6);
                            z10 = true;
                            break;
                        case 6:
                            cy4Var6.M(vz4Var4.d, vz4Var4.e, vz4Var4.f, vz4Var4.g);
                            fz4Var.c(cy4Var6);
                            z10 = true;
                            break;
                        case 7:
                            cy4Var6.M(vz4Var4.d, vz4Var4.e, vz4Var4.f, vz4Var4.g);
                            fz4Var.a0(cy4Var6, true);
                            fz4Var.h(cy4Var6);
                            z10 = true;
                            break;
                        case 8:
                            fz4Var.c0(null);
                            z10 = true;
                            break;
                        case 9:
                            fz4Var.c0(cy4Var6);
                            z10 = true;
                            break;
                        case 10:
                            vz4Var4.i = cy4Var6.g0;
                            fz4Var.b0(cy4Var6, vz4Var4.h);
                            z10 = true;
                            break;
                    }
                }
                continue;
            } else {
                eg0Var2.c(1);
                fz4 fz4Var2 = eg0Var2.q;
                ArrayList arrayList10 = eg0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    vz4 vz4Var5 = (vz4) arrayList10.get(i19);
                    cy4 cy4Var7 = vz4Var5.b;
                    if (cy4Var7 != null) {
                        if (cy4Var7.c0 != null) {
                            cy4Var7.j().a = false;
                        }
                        int i20 = eg0Var2.f;
                        if (cy4Var7.c0 != null || i20 != 0) {
                            cy4Var7.j();
                            cy4Var7.c0.getClass();
                        }
                        cy4Var7.j();
                        cy4Var7.c0.getClass();
                    }
                    switch (vz4Var5.a) {
                        case 1:
                            str = str2;
                            cy4Var7.M(vz4Var5.d, vz4Var5.e, vz4Var5.f, vz4Var5.g);
                            fz4Var2.a0(cy4Var7, false);
                            fz4Var2.a(cy4Var7);
                            break;
                        case 2:
                        default:
                            rs7.g(vz4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            cy4Var7.M(vz4Var5.d, vz4Var5.e, vz4Var5.f, vz4Var5.g);
                            fz4Var2.V(cy4Var7);
                            break;
                        case 4:
                            str = str2;
                            cy4Var7.M(vz4Var5.d, vz4Var5.e, vz4Var5.f, vz4Var5.g);
                            fz4Var2.J(cy4Var7);
                            break;
                        case 5:
                            str = str2;
                            cy4Var7.M(vz4Var5.d, vz4Var5.e, vz4Var5.f, vz4Var5.g);
                            fz4Var2.a0(cy4Var7, false);
                            e0(cy4Var7);
                            break;
                        case 6:
                            str = str2;
                            cy4Var7.M(vz4Var5.d, vz4Var5.e, vz4Var5.f, vz4Var5.g);
                            fz4Var2.h(cy4Var7);
                            break;
                        case 7:
                            str = str2;
                            cy4Var7.M(vz4Var5.d, vz4Var5.e, vz4Var5.f, vz4Var5.g);
                            fz4Var2.a0(cy4Var7, false);
                            fz4Var2.c(cy4Var7);
                            break;
                        case 8:
                            fz4Var2.c0(cy4Var7);
                            str = str2;
                            break;
                        case 9:
                            fz4Var2.c0(null);
                            str = str2;
                            break;
                        case 10:
                            vz4Var5.h = cy4Var7.g0;
                            fz4Var2.b0(cy4Var7, vz4Var5.i);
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
                            cy4 cy4Var8 = (cy4) it.next();
                            throw null;
                        }
                    } else {
                        qac.n();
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
                            cy4 cy4Var9 = (cy4) it2.next();
                            throw null;
                        }
                    } else {
                        qac.n();
                        return;
                    }
                }
            }
        }
        for (int i24 = i; i24 < i2; i24++) {
            eg0 eg0Var3 = (eg0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = eg0Var3.a.size() - 1; size9 >= 0; size9--) {
                    cy4 cy4Var10 = ((vz4) eg0Var3.a.get(size9)).b;
                    if (cy4Var10 != null) {
                        g(cy4Var10).j();
                    }
                }
            } else {
                ArrayList arrayList11 = eg0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    cy4 cy4Var11 = ((vz4) obj5).b;
                    if (cy4Var11 != null) {
                        g(cy4Var11).j();
                    }
                }
            }
        }
        Q(this.v, true);
        int i26 = i;
        Iterator it3 = f(i26, i2, arrayList).iterator();
        while (it3.hasNext()) {
            pi3 pi3Var = (pi3) it3.next();
            pi3Var.e = booleanValue2;
            synchronized (pi3Var.b) {
                pi3Var.e();
                ArrayList arrayList12 = pi3Var.b;
                ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                if (listIterator.hasPrevious()) {
                    b7b b7bVar = (b7b) listIterator.previous();
                    throw null;
                }
            }
            pi3Var.b();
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
            qac.n();
        }
    }

    public final cy4 C(int i) {
        qqa qqaVar = this.c;
        ArrayList arrayList = (ArrayList) qqaVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            cy4 cy4Var = (cy4) arrayList.get(size);
            if (cy4Var != null && cy4Var.R == i) {
                return cy4Var;
            }
        }
        for (sz4 sz4Var : ((HashMap) qqaVar.c).values()) {
            if (sz4Var != null) {
                cy4 cy4Var2 = sz4Var.c;
                if (cy4Var2.R == i) {
                    return cy4Var2;
                }
            }
        }
        return null;
    }

    public final cy4 D(String str) {
        qqa qqaVar = this.c;
        ArrayList arrayList = (ArrayList) qqaVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            cy4 cy4Var = (cy4) arrayList.get(size);
            if (cy4Var != null && str.equals(cy4Var.T)) {
                return cy4Var;
            }
        }
        for (sz4 sz4Var : ((HashMap) qqaVar.c).values()) {
            if (sz4Var != null) {
                cy4 cy4Var2 = sz4Var.c;
                if (str.equals(cy4Var2.T)) {
                    return cy4Var2;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((pi3) it.next()).getClass();
        }
    }

    public final ViewGroup G(cy4 cy4Var) {
        ViewGroup viewGroup = cy4Var.Z;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (cy4Var.S > 0 && this.x.c()) {
            View b = this.x.b(cy4Var.S);
            if (b instanceof ViewGroup) {
                return (ViewGroup) b;
            }
            return null;
        }
        return null;
    }

    public final zy4 H() {
        cy4 cy4Var = this.y;
        if (cy4Var != null) {
            return cy4Var.N.H();
        }
        return this.A;
    }

    public final xr5 I() {
        cy4 cy4Var = this.y;
        if (cy4Var != null) {
            return cy4Var.N.I();
        }
        return this.B;
    }

    public final void J(cy4 cy4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + cy4Var);
        }
        if (!cy4Var.U) {
            cy4Var.U = true;
            cy4Var.d0 = !cy4Var.d0;
            d0(cy4Var);
        }
    }

    public final boolean M() {
        cy4 cy4Var = this.y;
        if (cy4Var == null) {
            return true;
        }
        if (cy4Var.t() && this.y.p().M()) {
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
        ey4 ey4Var;
        if (this.w == null && i != -1) {
            qac.g("No activity");
        } else if (z || i != this.v) {
            this.v = i;
            qqa qqaVar = this.c;
            HashMap hashMap = (HashMap) qqaVar.c;
            ArrayList arrayList = (ArrayList) qqaVar.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                sz4 sz4Var = (sz4) hashMap.get(((cy4) obj).e);
                if (sz4Var != null) {
                    sz4Var.j();
                }
            }
            for (sz4 sz4Var2 : hashMap.values()) {
                if (sz4Var2 != null) {
                    sz4Var2.j();
                    cy4 cy4Var = sz4Var2.c;
                    if (cy4Var.x && !cy4Var.v()) {
                        qqaVar.O(sz4Var2);
                    }
                }
            }
            f0();
            if (this.G && (ey4Var = this.w) != null && this.v == 7) {
                ey4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (cy4 cy4Var : this.c.A()) {
                if (cy4Var != null) {
                    cy4Var.P.R();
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
        cy4 cy4Var = this.z;
        if (cy4Var != null && i < 0 && cy4Var.l().S()) {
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

    public final void V(cy4 cy4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + cy4Var + " nesting=" + cy4Var.M);
        }
        boolean v = cy4Var.v();
        if (cy4Var.V && v) {
            return;
        }
        qqa qqaVar = this.c;
        synchronized (((ArrayList) qqaVar.b)) {
            ((ArrayList) qqaVar.b).remove(cy4Var);
        }
        cy4Var.w = false;
        if (L(cy4Var)) {
            this.G = true;
        }
        cy4Var.x = true;
        d0(cy4Var);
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
            qac.g("Internal error with the back stack records");
        }
    }

    public final void X(Bundle bundle) {
        at4 at4Var;
        int i;
        boolean z;
        int i2;
        Bundle bundle2;
        sz4 sz4Var;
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
        qqa qqaVar = this.c;
        HashMap hashMap2 = (HashMap) qqaVar.d;
        HashMap hashMap3 = (HashMap) qqaVar.c;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        hz4 hz4Var = (hz4) bundle.getParcelable("state");
        if (hz4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = hz4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            at4Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle d0 = qqaVar.d0((String) obj, null);
            if (d0 != null) {
                cy4 cy4Var = (cy4) this.O.b.get(((rz4) d0.getParcelable("state")).b);
                if (cy4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + cy4Var);
                    } else {
                        i2 = 2;
                    }
                    sz4Var = new sz4(at4Var, qqaVar, cy4Var, d0);
                    bundle2 = d0;
                } else {
                    i2 = 2;
                    bundle2 = d0;
                    sz4Var = new sz4(this.o, this.c, this.w.b.getClassLoader(), H(), d0);
                }
                cy4 cy4Var2 = sz4Var.c;
                cy4Var2.b = bundle2;
                cy4Var2.N = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + cy4Var2.e + "): " + cy4Var2);
                }
                sz4Var.l(this.w.b.getClassLoader());
                qqaVar.N(sz4Var);
                sz4Var.e = this.v;
            }
        }
        iz4 iz4Var = this.O;
        iz4Var.getClass();
        ArrayList arrayList2 = new ArrayList(iz4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            cy4 cy4Var3 = (cy4) obj2;
            if (hashMap3.get(cy4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + cy4Var3 + " that was not found in the set of active Fragments " + hz4Var.a);
                }
                this.O.f(cy4Var3);
                cy4Var3.N = this;
                sz4 sz4Var2 = new sz4(at4Var, qqaVar, cy4Var3);
                sz4Var2.e = 1;
                sz4Var2.j();
                cy4Var3.x = true;
                sz4Var2.j();
            }
        }
        ArrayList arrayList3 = hz4Var.b;
        ((ArrayList) qqaVar.b).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                cy4 r = qqaVar.r(str3);
                if (r != null) {
                    if (K(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + r);
                    }
                    qqaVar.c(r);
                } else {
                    qac.g(jz6.n("No instantiated fragment for (", str3, ")"));
                    return;
                }
            }
        }
        if (hz4Var.c != null) {
            this.d = new ArrayList(hz4Var.c.length);
            int i6 = 0;
            while (true) {
                fg0[] fg0VarArr = hz4Var.c;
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
                    obj4.h = bg6.values()[fg0Var.c[i8]];
                    obj4.i = bg6.values()[fg0Var.d[i8]];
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
                        ((vz4) eg0Var.a.get(i16)).b = qqaVar.r(str4);
                    }
                }
                eg0Var.c(1);
                if (K(2)) {
                    StringBuilder l = bxb.l(i6, "restoreAllState: back stack #", " (index ");
                    l.append(eg0Var.s);
                    l.append("): ");
                    l.append(eg0Var);
                    Log.v("FragmentManager", l.toString());
                    PrintWriter printWriter = new PrintWriter(new nr6());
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
        this.k.set(hz4Var.d);
        String str5 = hz4Var.e;
        if (str5 != null) {
            cy4 r2 = qqaVar.r(str5);
            this.z = r2;
            r(r2);
        }
        ArrayList arrayList5 = hz4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (gg0) hz4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(hz4Var.n);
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
        qqa qqaVar = this.c;
        qqaVar.getClass();
        HashMap hashMap = (HashMap) qqaVar.c;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            sz4 sz4Var = (sz4) it.next();
            if (sz4Var != null) {
                cy4 cy4Var = sz4Var.c;
                String str = cy4Var.e;
                Bundle bundle3 = new Bundle();
                cy4 cy4Var2 = sz4Var.c;
                if (cy4Var2.a == -1 && (bundle = cy4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new rz4(cy4Var2));
                if (cy4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    cy4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    sz4Var.a.T(cy4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    cy4Var2.k0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = cy4Var2.P.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = cy4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = cy4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = cy4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                qqaVar.d0(str, bundle3);
                arrayList2.add(cy4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + cy4Var + ": " + cy4Var.b);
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
            qqa qqaVar2 = this.c;
            synchronized (((ArrayList) qqaVar2.b)) {
                if (((ArrayList) qqaVar2.b).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) qqaVar2.b).size());
                    ArrayList arrayList3 = (ArrayList) qqaVar2.b;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        cy4 cy4Var3 = (cy4) obj;
                        arrayList.add(cy4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + cy4Var3.e + "): " + cy4Var3);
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
                        StringBuilder l = bxb.l(i, "saveAllState: adding back stack #", ": ");
                        l.append(this.d.get(i));
                        Log.v("FragmentManager", l.toString());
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
            cy4 cy4Var4 = this.z;
            if (cy4Var4 != null) {
                obj2.e = cy4Var4.e;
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

    public final sz4 a(cy4 cy4Var) {
        String str = cy4Var.f0;
        if (str != null) {
            uz4.c(cy4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + cy4Var);
        }
        sz4 g = g(cy4Var);
        cy4Var.N = this;
        qqa qqaVar = this.c;
        qqaVar.N(g);
        if (!cy4Var.V) {
            qqaVar.c(cy4Var);
            cy4Var.x = false;
            cy4Var.d0 = false;
            if (L(cy4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(cy4 cy4Var, boolean z) {
        ViewGroup G = G(cy4Var);
        if (G != null && (G instanceof gy4)) {
            ((gy4) G).setDrawDisappearingViewsLast(!z);
        }
    }

    public final void b(ey4 ey4Var, paf pafVar, cy4 cy4Var) {
        iz4 iz4Var;
        String str;
        ey4 ey4Var2;
        if (this.w == null) {
            this.w = ey4Var;
            this.x = pafVar;
            this.y = cy4Var;
            CopyOnWriteArrayList copyOnWriteArrayList = this.p;
            if (cy4Var != 0) {
                copyOnWriteArrayList.add(new az4(cy4Var));
            } else if (ey4Var != null) {
                copyOnWriteArrayList.add(ey4Var);
            }
            if (this.y != null) {
                h0();
            }
            if (ey4Var != null) {
                i78 p = ey4Var.e.p();
                this.g = p;
                if (cy4Var != 0) {
                    ey4Var2 = cy4Var;
                } else {
                    ey4Var2 = ey4Var;
                }
                p.getClass();
                xy4 xy4Var = this.j;
                xy4Var.getClass();
                mg6 m = ey4Var2.m();
                if (m.b != bg6.a) {
                    xy4Var.b.add(new g78(p, m, xy4Var));
                    p.c();
                    xy4Var.c = new f53(0, p, i78.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
                }
            }
            if (cy4Var != 0) {
                iz4 iz4Var2 = cy4Var.N.O;
                HashMap hashMap = iz4Var2.c;
                iz4Var = (iz4) hashMap.get(cy4Var.e);
                if (iz4Var == null) {
                    iz4Var = new iz4(iz4Var2.e);
                    hashMap.put(cy4Var.e, iz4Var);
                }
                this.O = iz4Var;
            } else if (ey4Var != null) {
                iz4Var = (iz4) new r29(ey4Var.e.f(), iz4.h).x(iz4.class);
                this.O = iz4Var;
            } else {
                iz4Var = new iz4(false);
                this.O = iz4Var;
            }
            iz4Var.g = P();
            this.c.e = this.O;
            ey4 ey4Var3 = this.w;
            if (ey4Var3 != null && cy4Var == 0) {
                pq g = ey4Var3.g();
                g.f("android:support:fragments", new yu2(this, (byte) 2));
                Bundle c = g.c("android:support:fragments");
                if (c != null) {
                    X(c);
                }
            }
            ey4 ey4Var4 = this.w;
            if (ey4Var4 != null) {
                av2 av2Var = ey4Var4.e.x;
                if (cy4Var != 0) {
                    str = y50.k(new StringBuilder(), cy4Var.e, ":");
                } else {
                    str = "";
                }
                String concat = "FragmentManager:".concat(str);
                this.C = av2Var.c(concat.concat("StartActivityForResult"), new w9((byte) 1), new jo4(this, (byte) 4));
                this.D = av2Var.c(concat.concat("StartIntentSenderForResult"), new w9((byte) 3), new mo4(this, (byte) 4));
                this.E = av2Var.c(concat.concat("RequestPermissions"), new w9((byte) 0), new sp4(this, (byte) 3));
            }
            ey4 ey4Var5 = this.w;
            if (ey4Var5 != null) {
                ey4Var5.e.o(this.q);
            }
            ey4 ey4Var6 = this.w;
            if (ey4Var6 != null) {
                ey4Var6.e.H.add(this.r);
            }
            ey4 ey4Var7 = this.w;
            if (ey4Var7 != null) {
                ey4Var7.e.J.add(this.s);
            }
            ey4 ey4Var8 = this.w;
            if (ey4Var8 != null) {
                ey4Var8.e.K.add(this.t);
            }
            ey4 ey4Var9 = this.w;
            if (ey4Var9 != null && cy4Var == 0) {
                z63 z63Var = ey4Var9.e.c;
                ((CopyOnWriteArrayList) z63Var.c).add(this.u);
                ((Runnable) z63Var.b).run();
                return;
            }
            return;
        }
        qac.g("Already attached");
    }

    public final void b0(cy4 cy4Var, bg6 bg6Var) {
        if (cy4Var == this.c.r(cy4Var.e) && (cy4Var.O == null || cy4Var.N == this)) {
            cy4Var.g0 = bg6Var;
        } else {
            zz1.e("Fragment ", cy4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(cy4 cy4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + cy4Var);
        }
        if (cy4Var.V) {
            cy4Var.V = false;
            if (!cy4Var.w) {
                this.c.c(cy4Var);
                if (K(2)) {
                    Log.v("FragmentManager", "add from attach: " + cy4Var);
                }
                if (L(cy4Var)) {
                    this.G = true;
                }
            }
        }
    }

    public final void c0(cy4 cy4Var) {
        if (cy4Var != null) {
            if (cy4Var != this.c.r(cy4Var.e) || (cy4Var.O != null && cy4Var.N != this)) {
                zz1.e("Fragment ", cy4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        cy4 cy4Var2 = this.z;
        this.z = cy4Var;
        r(cy4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(cy4 cy4Var) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup G = G(cy4Var);
        if (G != null) {
            by4 by4Var = cy4Var.c0;
            boolean z = false;
            if (by4Var == null) {
                i = 0;
            } else {
                i = by4Var.b;
            }
            if (by4Var == null) {
                i2 = 0;
            } else {
                i2 = by4Var.c;
            }
            int i5 = i2 + i;
            if (by4Var == null) {
                i3 = 0;
            } else {
                i3 = by4Var.d;
            }
            int i6 = i3 + i5;
            if (by4Var == null) {
                i4 = 0;
            } else {
                i4 = by4Var.e;
            }
            if (i4 + i6 > 0) {
                if (G.getTag(2131296735) == null) {
                    G.setTag(2131296735, cy4Var);
                }
                cy4 cy4Var2 = (cy4) G.getTag(2131296735);
                by4 by4Var2 = cy4Var.c0;
                if (by4Var2 != null) {
                    z = by4Var2.a;
                }
                if (cy4Var2.c0 != null) {
                    cy4Var2.j().a = z;
                }
            }
        }
    }

    public final HashSet e() {
        pi3 pi3Var;
        HashSet hashSet = new HashSet();
        ArrayList w = this.c.w();
        int size = w.size();
        int i = 0;
        while (i < size) {
            Object obj = w.get(i);
            i++;
            ViewGroup viewGroup = ((sz4) obj).c.Z;
            if (viewGroup != null) {
                I().getClass();
                Object tag = viewGroup.getTag(2131296663);
                if (tag instanceof pi3) {
                    pi3Var = (pi3) tag;
                } else {
                    pi3Var = new pi3(viewGroup);
                    viewGroup.setTag(2131296663, pi3Var);
                }
                hashSet.add(pi3Var);
            }
        }
        return hashSet;
    }

    public final HashSet f(int i, int i2, ArrayList arrayList) {
        ViewGroup viewGroup;
        pi3 pi3Var;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((eg0) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                cy4 cy4Var = ((vz4) obj).b;
                if (cy4Var != null && (viewGroup = cy4Var.Z) != null) {
                    I().getClass();
                    Object tag = viewGroup.getTag(2131296663);
                    if (tag instanceof pi3) {
                        pi3Var = (pi3) tag;
                    } else {
                        pi3Var = new pi3(viewGroup);
                        viewGroup.setTag(2131296663, pi3Var);
                    }
                    hashSet.add(pi3Var);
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
            sz4 sz4Var = (sz4) obj;
            cy4 cy4Var = sz4Var.c;
            if (cy4Var.a0) {
                if (this.b) {
                    this.K = true;
                } else {
                    cy4Var.a0 = false;
                    sz4Var.j();
                }
            }
        }
    }

    public final sz4 g(cy4 cy4Var) {
        String str = cy4Var.e;
        qqa qqaVar = this.c;
        sz4 sz4Var = (sz4) ((HashMap) qqaVar.c).get(str);
        if (sz4Var != null) {
            return sz4Var;
        }
        sz4 sz4Var2 = new sz4(this.o, qqaVar, cy4Var);
        sz4Var2.l(this.w.b.getClassLoader());
        sz4Var2.e = this.v;
        return sz4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new nr6());
        ey4 ey4Var = this.w;
        if (ey4Var != null) {
            try {
                ey4Var.e.dump("  ", null, printWriter, new String[0]);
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

    public final void h(cy4 cy4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + cy4Var);
        }
        if (!cy4Var.V) {
            cy4Var.V = true;
            if (cy4Var.w) {
                if (K(2)) {
                    Log.v("FragmentManager", "remove from detach: " + cy4Var);
                }
                qqa qqaVar = this.c;
                synchronized (((ArrayList) qqaVar.b)) {
                    ((ArrayList) qqaVar.b).remove(cy4Var);
                }
                cy4Var.w = false;
                if (L(cy4Var)) {
                    this.G = true;
                }
                d0(cy4Var);
            }
        }
    }

    public final void h0() {
        int i;
        synchronized (this.a) {
            boolean z = true;
            if (!this.a.isEmpty()) {
                xy4 xy4Var = this.j;
                xy4Var.a = true;
                y05 y05Var = xy4Var.c;
                if (y05Var != null) {
                    y05Var.invoke();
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
            xy4 xy4Var2 = this.j;
            xy4Var2.a = z;
            y05 y05Var2 = xy4Var2.c;
            if (y05Var2 != null) {
                y05Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (cy4 cy4Var : this.c.A()) {
            if (cy4Var != null) {
                cy4Var.onConfigurationChanged(configuration);
                if (z) {
                    cy4Var.P.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        boolean z;
        if (this.v >= 1) {
            for (cy4 cy4Var : this.c.A()) {
                if (cy4Var != null) {
                    if (!cy4Var.U) {
                        z = cy4Var.P.j();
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
        for (cy4 cy4Var : this.c.A()) {
            if (cy4Var != null && N(cy4Var)) {
                if (!cy4Var.U) {
                    z = cy4Var.P.k();
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(cy4Var);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                cy4 cy4Var2 = (cy4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(cy4Var2)) {
                    cy4Var2.getClass();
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
        ey4 ey4Var = this.w;
        qqa qqaVar = this.c;
        if (ey4Var != null) {
            z = ((iz4) qqaVar.e).f;
        } else {
            Context context = ey4Var.b;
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
                    ((iz4) qqaVar.e).d((String) obj, false);
                }
            }
        }
        u(-1);
        ey4 ey4Var2 = this.w;
        if (ey4Var2 != null) {
            ey4Var2.e.H.remove(this.r);
        }
        ey4 ey4Var3 = this.w;
        if (ey4Var3 != null) {
            ey4Var3.e.y.remove(this.q);
        }
        ey4 ey4Var4 = this.w;
        if (ey4Var4 != null) {
            ey4Var4.e.J.remove(this.s);
        }
        ey4 ey4Var5 = this.w;
        if (ey4Var5 != null) {
            ey4Var5.e.K.remove(this.t);
        }
        ey4 ey4Var6 = this.w;
        if (ey4Var6 != null && this.y == null) {
            z63 z63Var = ey4Var6.e.c;
            yy4 yy4Var = this.u;
            ((CopyOnWriteArrayList) z63Var.c).remove(yy4Var);
            if (((HashMap) z63Var.d).remove(yy4Var) == null) {
                ((Runnable) z63Var.b).run();
            } else {
                qac.n();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it = this.j.b.iterator();
            while (it.hasNext()) {
                ((ud1) it.next()).cancel();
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
        for (cy4 cy4Var : this.c.A()) {
            if (cy4Var != null) {
                cy4Var.Y = true;
                if (z) {
                    cy4Var.P.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (cy4 cy4Var : this.c.A()) {
            if (cy4Var != null && z) {
                cy4Var.P.n(true);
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
            cy4 cy4Var = (cy4) obj;
            if (cy4Var != null) {
                cy4Var.u();
                cy4Var.P.o();
            }
        }
    }

    public final boolean p() {
        boolean z;
        if (this.v >= 1) {
            for (cy4 cy4Var : this.c.A()) {
                if (cy4Var != null) {
                    if (!cy4Var.U) {
                        z = cy4Var.P.p();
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
            for (cy4 cy4Var : this.c.A()) {
                if (cy4Var != null && !cy4Var.U) {
                    cy4Var.P.q();
                }
            }
        }
    }

    public final void r(cy4 cy4Var) {
        if (cy4Var != null) {
            if (cy4Var == this.c.r(cy4Var.e)) {
                cy4Var.N.getClass();
                boolean O = O(cy4Var);
                Boolean bool = cy4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    cy4Var.s = Boolean.valueOf(O);
                    gz4 gz4Var = cy4Var.P;
                    gz4Var.h0();
                    gz4Var.r(gz4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (cy4 cy4Var : this.c.A()) {
            if (cy4Var != null && z) {
                cy4Var.P.s(true);
            }
        }
    }

    public final boolean t() {
        boolean z;
        if (this.v < 1) {
            return false;
        }
        boolean z2 = false;
        for (cy4 cy4Var : this.c.A()) {
            if (cy4Var != null && N(cy4Var)) {
                if (!cy4Var.U) {
                    z = cy4Var.P.t();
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
        cy4 cy4Var = this.y;
        if (cy4Var != null) {
            sb.append(cy4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            ey4 ey4Var = this.w;
            if (ey4Var != null) {
                sb.append(ey4Var.getClass().getSimpleName());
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
            for (sz4 sz4Var : ((HashMap) this.c.c).values()) {
                if (sz4Var != null) {
                    sz4Var.e = i;
                }
            }
            Q(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((pi3) it.next()).c();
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
        String q = pl4.q(str, "    ");
        qqa qqaVar = this.c;
        ArrayList arrayList = (ArrayList) qqaVar.b;
        String q2 = pl4.q(str, "    ");
        HashMap hashMap = (HashMap) qqaVar.c;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (sz4 sz4Var : hashMap.values()) {
                printWriter.print(str);
                if (sz4Var != null) {
                    cy4 cy4Var = sz4Var.c;
                    printWriter.println(cy4Var);
                    cy4Var.i(q2, fileDescriptor, printWriter, strArr);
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
                printWriter.println(((cy4) arrayList.get(i)).toString());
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
                printWriter.println(((cy4) this.e.get(i2)).toString());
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
                    printWriter.println((cz4) this.a.get(i4));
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
            ((pi3) it.next()).c();
        }
    }

    public final void y(cz4 cz4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    qac.g("FragmentManager has been destroyed");
                    return;
                } else {
                    qac.g("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (P()) {
                qac.g("Can not perform this action after onSaveInstanceState");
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
            this.a.add(cz4Var);
            Z();
        }
    }

    public final void z(boolean z) {
        if (!this.b) {
            if (this.w == null) {
                if (this.J) {
                    qac.g("FragmentManager has been destroyed");
                    return;
                } else {
                    qac.g("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (Looper.myLooper() == this.w.c.getLooper()) {
                if (!z && P()) {
                    qac.g("Can not perform this action after onSaveInstanceState");
                    return;
                } else if (this.L == null) {
                    this.L = new ArrayList();
                    this.M = new ArrayList();
                    return;
                } else {
                    return;
                }
            } else {
                qac.g("Must be called from main thread of fragment host");
                return;
            }
        }
        qac.g("FragmentManager is already executing transactions");
    }
}
