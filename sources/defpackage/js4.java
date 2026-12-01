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
public abstract class js4 {
    public final ds4 A;
    public final dk7 B;
    public u9 C;
    public u9 D;
    public u9 E;
    public ArrayDeque F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ArrayList L;
    public ArrayList M;
    public ArrayList N;
    public ms4 O;
    public final mv3 P;
    public boolean b;
    public ArrayList e;
    public cw7 g;
    public final ArrayList n;
    public final ap4 o;
    public final CopyOnWriteArrayList p;
    public final as4 q;
    public final as4 r;
    public final as4 s;
    public final as4 t;
    public final cs4 u;
    public int v;
    public ir4 w;
    public bte x;
    public gr4 y;
    public gr4 z;
    public final ArrayList a = new ArrayList();
    public final rda c = new rda((byte) 6);
    public ArrayList d = new ArrayList();
    public final zr4 f = new zr4(this);
    public ud0 h = null;
    public boolean i = false;
    public final bs4 j = new bs4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    public js4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new ap4(this);
        this.p = new CopyOnWriteArrayList();
        this.q = new su2(this) {
            public final js4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                js4 js4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (js4Var.M()) {
                            js4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (js4Var.M() && num.intValue() == 80) {
                            js4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        nm7 nm7Var = (nm7) obj;
                        if (js4Var.M()) {
                            boolean z = nm7Var.a;
                            js4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        ei8 ei8Var = (ei8) obj;
                        if (js4Var.M()) {
                            boolean z2 = ei8Var.a;
                            js4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.r = new su2(this) {
            public final js4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                js4 js4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (js4Var.M()) {
                            js4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (js4Var.M() && num.intValue() == 80) {
                            js4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        nm7 nm7Var = (nm7) obj;
                        if (js4Var.M()) {
                            boolean z = nm7Var.a;
                            js4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        ei8 ei8Var = (ei8) obj;
                        if (js4Var.M()) {
                            boolean z2 = ei8Var.a;
                            js4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.s = new su2(this) {
            public final js4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                js4 js4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (js4Var.M()) {
                            js4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (js4Var.M() && num.intValue() == 80) {
                            js4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        nm7 nm7Var = (nm7) obj;
                        if (js4Var.M()) {
                            boolean z = nm7Var.a;
                            js4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        ei8 ei8Var = (ei8) obj;
                        if (js4Var.M()) {
                            boolean z2 = ei8Var.a;
                            js4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.t = new su2(this) {
            public final js4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                js4 js4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (js4Var.M()) {
                            js4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (js4Var.M() && num.intValue() == 80) {
                            js4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        nm7 nm7Var = (nm7) obj;
                        if (js4Var.M()) {
                            boolean z = nm7Var.a;
                            js4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        ei8 ei8Var = (ei8) obj;
                        if (js4Var.M()) {
                            boolean z2 = ei8Var.a;
                            js4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.u = new cs4(this);
        this.v = -1;
        this.A = new ds4(this);
        this.B = new dk7((byte) 20);
        this.F = new ArrayDeque();
        this.P = new mv3(this, (byte) 10);
    }

    public static HashSet F(ud0 ud0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < ud0Var.a.size(); i++) {
            gr4 gr4Var = ((zs4) ud0Var.a.get(i)).b;
            if (gr4Var != null && ud0Var.g) {
                hashSet.add(gr4Var);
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

    public static boolean L(gr4 gr4Var) {
        ArrayList q = gr4Var.M.c.q();
        int size = q.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = q.get(i);
            i++;
            gr4 gr4Var2 = (gr4) obj;
            if (gr4Var2 != null) {
                z = L(gr4Var2);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(gr4 gr4Var) {
        if (gr4Var != null) {
            if (gr4Var.U) {
                if (gr4Var.K == null || N(gr4Var.N)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean O(gr4 gr4Var) {
        if (gr4Var != null) {
            js4 js4Var = gr4Var.K;
            if (gr4Var == js4Var.z && O(js4Var.y)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void e0(gr4 gr4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + gr4Var);
        }
        if (gr4Var.R) {
            gr4Var.R = false;
            gr4Var.a0 = !gr4Var.a0;
        }
    }

    public final boolean A(boolean z) {
        boolean z2;
        ud0 ud0Var;
        z(z);
        if (!this.i && (ud0Var = this.h) != null) {
            ud0Var.r = false;
            ud0Var.d();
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
                gr4 gr4Var = ((zs4) obj).b;
                if (gr4Var != null) {
                    gr4Var.y = false;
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
                        z2 |= ((gs4) this.a.get(i2)).a(arrayList2, arrayList3);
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
        rda rdaVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((ud0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(rdaVar.r());
        gr4 gr4Var = this.z;
        int i6 = i;
        boolean z5 = false;
        while (i6 < i2) {
            ud0 ud0Var = (ud0) arrayList.get(i6);
            boolean booleanValue = ((Boolean) arrayList2.get(i6)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (!booleanValue) {
                ArrayList arrayList6 = ud0Var.a;
                int i7 = 0;
                while (i7 < arrayList6.size()) {
                    zs4 zs4Var = (zs4) arrayList6.get(i7);
                    boolean z6 = z4;
                    int i8 = zs4Var.a;
                    int i9 = i6;
                    int i10 = 1;
                    if (i8 != 1) {
                        z3 = z5;
                        if (i8 != 2) {
                            if (i8 != 3 && i8 != 6) {
                                if (i8 != 7) {
                                    if (i8 == 8) {
                                        arrayList6.add(i7, new zs4(9, gr4Var, 0));
                                        zs4Var.c = true;
                                        i7++;
                                        gr4Var = zs4Var.b;
                                    }
                                } else {
                                    i10 = 1;
                                }
                            } else {
                                arrayList5.remove(zs4Var.b);
                                gr4 gr4Var2 = zs4Var.b;
                                if (gr4Var2 == gr4Var) {
                                    arrayList6.add(i7, new zs4(9, gr4Var2));
                                    i7++;
                                    gr4Var = null;
                                }
                            }
                            i10 = 1;
                        } else {
                            gr4 gr4Var3 = zs4Var.b;
                            int i11 = gr4Var3.P;
                            int size = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size >= 0) {
                                int i12 = size;
                                gr4 gr4Var4 = (gr4) arrayList5.get(size);
                                if (gr4Var4.P == i11) {
                                    if (gr4Var4 == gr4Var3) {
                                        i4 = i11;
                                        z7 = true;
                                    } else {
                                        if (gr4Var4 == gr4Var) {
                                            i4 = i11;
                                            arrayList6.add(i7, new zs4(9, gr4Var4, 0));
                                            i7++;
                                            i5 = 0;
                                            gr4Var = null;
                                        } else {
                                            i4 = i11;
                                            i5 = 0;
                                        }
                                        zs4 zs4Var2 = new zs4(3, gr4Var4, i5);
                                        zs4Var2.d = zs4Var.d;
                                        zs4Var2.f = zs4Var.f;
                                        zs4Var2.e = zs4Var.e;
                                        zs4Var2.g = zs4Var.g;
                                        arrayList6.add(i7, zs4Var2);
                                        arrayList5.remove(gr4Var4);
                                        i7++;
                                        gr4Var = gr4Var;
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
                                zs4Var.a = 1;
                                zs4Var.c = true;
                                arrayList5.add(gr4Var3);
                            }
                        }
                        i7 += i10;
                        z4 = z6;
                        i6 = i9;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(zs4Var.b);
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
                ArrayList arrayList7 = ud0Var.a;
                int size2 = arrayList7.size() - 1;
                while (size2 >= 0) {
                    zs4 zs4Var3 = (zs4) arrayList7.get(size2);
                    int i14 = zs4Var3.a;
                    if (i14 != i13) {
                        if (i14 != 3) {
                            switch (i14) {
                                case 8:
                                    gr4Var = null;
                                    break;
                                case 9:
                                    gr4Var = zs4Var3.b;
                                    break;
                                case 10:
                                    zs4Var3.i = zs4Var3.h;
                                    break;
                            }
                            size2--;
                            i13 = 1;
                        }
                        arrayList5.add(zs4Var3.b);
                        size2--;
                        i13 = 1;
                    }
                    arrayList5.remove(zs4Var3.b);
                    size2--;
                    i13 = 1;
                }
            }
            if (!z2 && !ud0Var.g) {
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
                ArrayList arrayList8 = ((ud0) arrayList.get(i15)).a;
                int size3 = arrayList8.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj = arrayList8.get(i16);
                    i16++;
                    gr4 gr4Var5 = ((zs4) obj).b;
                    if (gr4Var5 != null && gr4Var5.K != null) {
                        rdaVar.w(g(gr4Var5));
                    }
                }
            }
        }
        String str2 = "Unknown cmd: ";
        int i17 = i;
        while (i17 < i2) {
            ud0 ud0Var2 = (ud0) arrayList.get(i17);
            if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                ud0Var2.c(-1);
                js4 js4Var = ud0Var2.q;
                ArrayList arrayList9 = ud0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    zs4 zs4Var4 = (zs4) arrayList9.get(size4);
                    gr4 gr4Var6 = zs4Var4.b;
                    if (gr4Var6 != null) {
                        if (gr4Var6.Z != null) {
                            gr4Var6.j().a = z10;
                        }
                        int i18 = ud0Var2.f;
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
                        if (gr4Var6.Z != null || c != 0) {
                            gr4Var6.j();
                            gr4Var6.Z.getClass();
                        }
                        gr4Var6.j();
                        gr4Var6.Z.getClass();
                    }
                    switch (zs4Var4.a) {
                        case 1:
                            gr4Var6.M(zs4Var4.d, zs4Var4.e, zs4Var4.f, zs4Var4.g);
                            z10 = true;
                            js4Var.a0(gr4Var6, true);
                            js4Var.V(gr4Var6);
                            break;
                        case 2:
                        default:
                            kk4.e(zs4Var4.a, str2);
                            return;
                        case 3:
                            gr4Var6.M(zs4Var4.d, zs4Var4.e, zs4Var4.f, zs4Var4.g);
                            js4Var.a(gr4Var6);
                            z10 = true;
                            break;
                        case 4:
                            gr4Var6.M(zs4Var4.d, zs4Var4.e, zs4Var4.f, zs4Var4.g);
                            js4Var.getClass();
                            e0(gr4Var6);
                            z10 = true;
                            break;
                        case 5:
                            gr4Var6.M(zs4Var4.d, zs4Var4.e, zs4Var4.f, zs4Var4.g);
                            js4Var.a0(gr4Var6, true);
                            js4Var.J(gr4Var6);
                            z10 = true;
                            break;
                        case 6:
                            gr4Var6.M(zs4Var4.d, zs4Var4.e, zs4Var4.f, zs4Var4.g);
                            js4Var.c(gr4Var6);
                            z10 = true;
                            break;
                        case 7:
                            gr4Var6.M(zs4Var4.d, zs4Var4.e, zs4Var4.f, zs4Var4.g);
                            js4Var.a0(gr4Var6, true);
                            js4Var.h(gr4Var6);
                            z10 = true;
                            break;
                        case 8:
                            js4Var.c0(null);
                            z10 = true;
                            break;
                        case 9:
                            js4Var.c0(gr4Var6);
                            z10 = true;
                            break;
                        case 10:
                            zs4Var4.i = gr4Var6.d0;
                            js4Var.b0(gr4Var6, zs4Var4.h);
                            z10 = true;
                            break;
                    }
                }
                continue;
            } else {
                ud0Var2.c(1);
                js4 js4Var2 = ud0Var2.q;
                ArrayList arrayList10 = ud0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    zs4 zs4Var5 = (zs4) arrayList10.get(i19);
                    gr4 gr4Var7 = zs4Var5.b;
                    if (gr4Var7 != null) {
                        if (gr4Var7.Z != null) {
                            gr4Var7.j().a = false;
                        }
                        int i20 = ud0Var2.f;
                        if (gr4Var7.Z != null || i20 != 0) {
                            gr4Var7.j();
                            gr4Var7.Z.getClass();
                        }
                        gr4Var7.j();
                        gr4Var7.Z.getClass();
                    }
                    switch (zs4Var5.a) {
                        case 1:
                            str = str2;
                            gr4Var7.M(zs4Var5.d, zs4Var5.e, zs4Var5.f, zs4Var5.g);
                            js4Var2.a0(gr4Var7, false);
                            js4Var2.a(gr4Var7);
                            break;
                        case 2:
                        default:
                            kk4.e(zs4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            gr4Var7.M(zs4Var5.d, zs4Var5.e, zs4Var5.f, zs4Var5.g);
                            js4Var2.V(gr4Var7);
                            break;
                        case 4:
                            str = str2;
                            gr4Var7.M(zs4Var5.d, zs4Var5.e, zs4Var5.f, zs4Var5.g);
                            js4Var2.J(gr4Var7);
                            break;
                        case 5:
                            str = str2;
                            gr4Var7.M(zs4Var5.d, zs4Var5.e, zs4Var5.f, zs4Var5.g);
                            js4Var2.a0(gr4Var7, false);
                            e0(gr4Var7);
                            break;
                        case 6:
                            str = str2;
                            gr4Var7.M(zs4Var5.d, zs4Var5.e, zs4Var5.f, zs4Var5.g);
                            js4Var2.h(gr4Var7);
                            break;
                        case 7:
                            str = str2;
                            gr4Var7.M(zs4Var5.d, zs4Var5.e, zs4Var5.f, zs4Var5.g);
                            js4Var2.a0(gr4Var7, false);
                            js4Var2.c(gr4Var7);
                            break;
                        case 8:
                            js4Var2.c0(gr4Var7);
                            str = str2;
                            break;
                        case 9:
                            js4Var2.c0(null);
                            str = str2;
                            break;
                        case 10:
                            zs4Var5.h = gr4Var7.d0;
                            js4Var2.b0(gr4Var7, zs4Var5.i);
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
                linkedHashSet.addAll(F((ud0) obj2));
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
                            gr4 gr4Var8 = (gr4) it.next();
                            throw null;
                        }
                    } else {
                        kic.d();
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
                            gr4 gr4Var9 = (gr4) it2.next();
                            throw null;
                        }
                    } else {
                        kic.d();
                        return;
                    }
                }
            }
        }
        for (int i24 = i; i24 < i2; i24++) {
            ud0 ud0Var3 = (ud0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = ud0Var3.a.size() - 1; size9 >= 0; size9--) {
                    gr4 gr4Var10 = ((zs4) ud0Var3.a.get(size9)).b;
                    if (gr4Var10 != null) {
                        g(gr4Var10).j();
                    }
                }
            } else {
                ArrayList arrayList11 = ud0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    gr4 gr4Var11 = ((zs4) obj5).b;
                    if (gr4Var11 != null) {
                        g(gr4Var11).j();
                    }
                }
            }
        }
        Q(this.v, true);
        int i26 = i;
        Iterator it3 = f(i26, i2, arrayList).iterator();
        while (it3.hasNext()) {
            zd3 zd3Var = (zd3) it3.next();
            zd3Var.e = booleanValue2;
            synchronized (zd3Var.b) {
                zd3Var.e();
                ArrayList arrayList12 = zd3Var.b;
                ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                if (listIterator.hasPrevious()) {
                    ota otaVar = (ota) listIterator.previous();
                    throw null;
                }
            }
            zd3Var.b();
        }
        while (i26 < i2) {
            ud0 ud0Var4 = (ud0) arrayList.get(i26);
            if (((Boolean) arrayList2.get(i26)).booleanValue() && ud0Var4.s >= 0) {
                ud0Var4.s = -1;
            }
            if (ud0Var4.p != null) {
                for (int i27 = 0; i27 < ud0Var4.p.size(); i27++) {
                    ((Runnable) ud0Var4.p.get(i27)).run();
                }
                ud0Var4.p = null;
            }
            i26++;
        }
        if (z9 && arrayList3.size() > 0) {
            arrayList3.get(0).getClass();
            kic.d();
        }
    }

    public final gr4 C(int i) {
        rda rdaVar = this.c;
        ArrayList arrayList = (ArrayList) rdaVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            gr4 gr4Var = (gr4) arrayList.get(size);
            if (gr4Var != null && gr4Var.O == i) {
                return gr4Var;
            }
        }
        for (ws4 ws4Var : ((HashMap) rdaVar.b).values()) {
            if (ws4Var != null) {
                gr4 gr4Var2 = ws4Var.c;
                if (gr4Var2.O == i) {
                    return gr4Var2;
                }
            }
        }
        return null;
    }

    public final gr4 D(String str) {
        rda rdaVar = this.c;
        ArrayList arrayList = (ArrayList) rdaVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            gr4 gr4Var = (gr4) arrayList.get(size);
            if (gr4Var != null && str.equals(gr4Var.Q)) {
                return gr4Var;
            }
        }
        for (ws4 ws4Var : ((HashMap) rdaVar.b).values()) {
            if (ws4Var != null) {
                gr4 gr4Var2 = ws4Var.c;
                if (str.equals(gr4Var2.Q)) {
                    return gr4Var2;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((zd3) it.next()).getClass();
        }
    }

    public final ViewGroup G(gr4 gr4Var) {
        ViewGroup viewGroup = gr4Var.W;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (gr4Var.P > 0 && this.x.c()) {
            View b = this.x.b(gr4Var.P);
            if (b instanceof ViewGroup) {
                return (ViewGroup) b;
            }
            return null;
        }
        return null;
    }

    public final ds4 H() {
        gr4 gr4Var = this.y;
        if (gr4Var != null) {
            return gr4Var.K.H();
        }
        return this.A;
    }

    public final dk7 I() {
        gr4 gr4Var = this.y;
        if (gr4Var != null) {
            return gr4Var.K.I();
        }
        return this.B;
    }

    public final void J(gr4 gr4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + gr4Var);
        }
        if (!gr4Var.R) {
            gr4Var.R = true;
            gr4Var.a0 = !gr4Var.a0;
            d0(gr4Var);
        }
    }

    public final boolean M() {
        gr4 gr4Var = this.y;
        if (gr4Var == null) {
            return true;
        }
        if (gr4Var.t() && this.y.p().M()) {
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
        ir4 ir4Var;
        if (this.w == null && i != -1) {
            qmb.g("No activity");
        } else if (z || i != this.v) {
            this.v = i;
            rda rdaVar = this.c;
            HashMap hashMap = (HashMap) rdaVar.b;
            ArrayList arrayList = (ArrayList) rdaVar.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ws4 ws4Var = (ws4) hashMap.get(((gr4) obj).e);
                if (ws4Var != null) {
                    ws4Var.j();
                }
            }
            for (ws4 ws4Var2 : hashMap.values()) {
                if (ws4Var2 != null) {
                    ws4Var2.j();
                    gr4 gr4Var = ws4Var2.c;
                    if (gr4Var.x && !gr4Var.v()) {
                        rdaVar.x(ws4Var2);
                    }
                }
            }
            f0();
            if (this.G && (ir4Var = this.w) != null && this.v == 7) {
                ir4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (gr4 gr4Var : this.c.r()) {
                if (gr4Var != null) {
                    gr4Var.M.R();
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
        gr4 gr4Var = this.z;
        if (gr4Var != null && i < 0 && gr4Var.l().S()) {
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
                        ud0 ud0Var = (ud0) this.d.get(size);
                        if (i < 0 || i != ud0Var.s) {
                            size--;
                        } else if (z) {
                            i3 = size;
                            while (i3 > 0) {
                                ud0 ud0Var2 = (ud0) this.d.get(i3 - 1);
                                if (i < 0 || i != ud0Var2.s) {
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
            arrayList.add((ud0) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void V(gr4 gr4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + gr4Var + " nesting=" + gr4Var.J);
        }
        boolean v = gr4Var.v();
        if (gr4Var.S && v) {
            return;
        }
        rda rdaVar = this.c;
        synchronized (((ArrayList) rdaVar.a)) {
            ((ArrayList) rdaVar.a).remove(gr4Var);
        }
        gr4Var.w = false;
        if (L(gr4Var)) {
            this.G = true;
        }
        gr4Var.x = true;
        d0(gr4Var);
    }

    public final void W(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    if (!((ud0) arrayList.get(i)).o) {
                        if (i2 != i) {
                            B(arrayList, arrayList2, i2, i);
                        }
                        i2 = i + 1;
                        if (((Boolean) arrayList2.get(i)).booleanValue()) {
                            while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((ud0) arrayList.get(i2)).o) {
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
            qmb.g("Internal error with the back stack records");
        }
    }

    public final void X(Bundle bundle) {
        ap4 ap4Var;
        int i;
        boolean z;
        int i2;
        Bundle bundle2;
        ws4 ws4Var;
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
        rda rdaVar = this.c;
        HashMap hashMap2 = (HashMap) rdaVar.c;
        HashMap hashMap3 = (HashMap) rdaVar.b;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ls4 ls4Var = (ls4) bundle.getParcelable("state");
        if (ls4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = ls4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            ap4Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle H = rdaVar.H((String) obj, null);
            if (H != null) {
                gr4 gr4Var = (gr4) this.O.b.get(((vs4) H.getParcelable("state")).b);
                if (gr4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + gr4Var);
                    } else {
                        i2 = 2;
                    }
                    ws4Var = new ws4(ap4Var, rdaVar, gr4Var, H);
                    bundle2 = H;
                } else {
                    i2 = 2;
                    bundle2 = H;
                    ws4Var = new ws4(this.o, this.c, this.w.b.getClassLoader(), H(), H);
                }
                gr4 gr4Var2 = ws4Var.c;
                gr4Var2.b = bundle2;
                gr4Var2.K = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + gr4Var2.e + "): " + gr4Var2);
                }
                ws4Var.l(this.w.b.getClassLoader());
                rdaVar.w(ws4Var);
                ws4Var.e = this.v;
            }
        }
        ms4 ms4Var = this.O;
        ms4Var.getClass();
        ArrayList arrayList2 = new ArrayList(ms4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            gr4 gr4Var3 = (gr4) obj2;
            if (hashMap3.get(gr4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + gr4Var3 + " that was not found in the set of active Fragments " + ls4Var.a);
                }
                this.O.f(gr4Var3);
                gr4Var3.K = this;
                ws4 ws4Var2 = new ws4(ap4Var, rdaVar, gr4Var3);
                ws4Var2.e = 1;
                ws4Var2.j();
                gr4Var3.x = true;
                ws4Var2.j();
            }
        }
        ArrayList arrayList3 = ls4Var.b;
        ((ArrayList) rdaVar.a).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                gr4 l = rdaVar.l(str3);
                if (l != null) {
                    if (K(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + l);
                    }
                    rdaVar.c(l);
                } else {
                    qmb.g(sw6.o("No instantiated fragment for (", str3, ")"));
                    return;
                }
            }
        }
        if (ls4Var.c != null) {
            this.d = new ArrayList(ls4Var.c.length);
            int i6 = 0;
            while (true) {
                vd0[] vd0VarArr = ls4Var.c;
                if (i6 >= vd0VarArr.length) {
                    break;
                }
                vd0 vd0Var = vd0VarArr[i6];
                ArrayList arrayList4 = vd0Var.b;
                ud0 ud0Var = new ud0(this);
                int[] iArr = vd0Var.a;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    ?? obj4 = new Object();
                    int i9 = i7 + 1;
                    obj4.a = iArr[i7];
                    if (K(2)) {
                        Log.v("FragmentManager", "Instantiate " + ud0Var + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    obj4.h = c66.values()[vd0Var.c[i8]];
                    obj4.i = c66.values()[vd0Var.d[i8]];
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
                    ud0Var.b = i11;
                    ud0Var.c = i12;
                    ud0Var.d = i14;
                    ud0Var.e = i15;
                    ud0Var.b(obj4);
                    i8++;
                    iArr = iArr2;
                }
                ud0Var.f = vd0Var.e;
                ud0Var.h = vd0Var.f;
                ud0Var.g = true;
                ud0Var.i = vd0Var.n;
                ud0Var.j = vd0Var.r;
                ud0Var.k = vd0Var.s;
                ud0Var.l = vd0Var.w;
                ud0Var.m = vd0Var.x;
                ud0Var.n = vd0Var.y;
                ud0Var.o = vd0Var.E;
                ud0Var.s = vd0Var.h;
                for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                    String str4 = (String) arrayList4.get(i16);
                    if (str4 != null) {
                        ((zs4) ud0Var.a.get(i16)).b = rdaVar.l(str4);
                    }
                }
                ud0Var.c(1);
                if (K(2)) {
                    StringBuilder l2 = mm9.l(i6, "restoreAllState: back stack #", " (index ");
                    l2.append(ud0Var.s);
                    l2.append("): ");
                    l2.append(ud0Var);
                    Log.v("FragmentManager", l2.toString());
                    PrintWriter printWriter = new PrintWriter(new nh6());
                    ud0Var.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(ud0Var);
                i6++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = new ArrayList();
        }
        this.k.set(ls4Var.d);
        String str5 = ls4Var.e;
        if (str5 != null) {
            gr4 l3 = rdaVar.l(str5);
            this.z = l3;
            r(l3);
        }
        ArrayList arrayList5 = ls4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (wd0) ls4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(ls4Var.n);
    }

    public final Bundle Y() {
        int i;
        ArrayList arrayList;
        vd0[] vd0VarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        E();
        x();
        A(true);
        this.H = true;
        this.O.g = true;
        rda rdaVar = this.c;
        rdaVar.getClass();
        HashMap hashMap = (HashMap) rdaVar.b;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ws4 ws4Var = (ws4) it.next();
            if (ws4Var != null) {
                gr4 gr4Var = ws4Var.c;
                String str = gr4Var.e;
                Bundle bundle3 = new Bundle();
                gr4 gr4Var2 = ws4Var.c;
                if (gr4Var2.a == -1 && (bundle = gr4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new vs4(gr4Var2));
                if (gr4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    gr4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    ws4Var.a.N(gr4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    gr4Var2.h0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = gr4Var2.M.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = gr4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = gr4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = gr4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                rdaVar.H(str, bundle3);
                arrayList2.add(gr4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + gr4Var + ": " + gr4Var.b);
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
            rda rdaVar2 = this.c;
            synchronized (((ArrayList) rdaVar2.a)) {
                if (((ArrayList) rdaVar2.a).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) rdaVar2.a).size());
                    ArrayList arrayList3 = (ArrayList) rdaVar2.a;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        gr4 gr4Var3 = (gr4) obj;
                        arrayList.add(gr4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + gr4Var3.e + "): " + gr4Var3);
                        }
                    }
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                vd0VarArr = new vd0[size2];
                for (i = 0; i < size2; i++) {
                    vd0VarArr[i] = new vd0((ud0) this.d.get(i));
                    if (K(2)) {
                        StringBuilder l = mm9.l(i, "saveAllState: adding back stack #", ": ");
                        l.append(this.d.get(i));
                        Log.v("FragmentManager", l.toString());
                    }
                }
            } else {
                vd0VarArr = null;
            }
            ?? obj2 = new Object();
            obj2.e = null;
            ArrayList arrayList4 = new ArrayList();
            obj2.f = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            obj2.h = arrayList5;
            obj2.a = arrayList2;
            obj2.b = arrayList;
            obj2.c = vd0VarArr;
            obj2.d = this.k.get();
            gr4 gr4Var4 = this.z;
            if (gr4Var4 != null) {
                obj2.e = gr4Var4.e;
            }
            arrayList4.addAll(this.l.keySet());
            arrayList5.addAll(this.l.values());
            obj2.n = new ArrayList(this.F);
            bundle2.putParcelable("state", obj2);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(m00.i("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(m00.i("fragment_", str3), (Bundle) hashMap2.get(str3));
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

    public final ws4 a(gr4 gr4Var) {
        String str = gr4Var.c0;
        if (str != null) {
            ys4.c(gr4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + gr4Var);
        }
        ws4 g = g(gr4Var);
        gr4Var.K = this;
        rda rdaVar = this.c;
        rdaVar.w(g);
        if (!gr4Var.S) {
            rdaVar.c(gr4Var);
            gr4Var.x = false;
            gr4Var.a0 = false;
            if (L(gr4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(gr4 gr4Var, boolean z) {
        ViewGroup G = G(gr4Var);
        if (G != null && (G instanceof kr4)) {
            ((kr4) G).setDrawDisappearingViewsLast(!z);
        }
    }

    public final void b(ir4 ir4Var, bte bteVar, gr4 gr4Var) {
        ms4 ms4Var;
        String str;
        ir4 ir4Var2;
        if (this.w == null) {
            this.w = ir4Var;
            this.x = bteVar;
            this.y = gr4Var;
            CopyOnWriteArrayList copyOnWriteArrayList = this.p;
            if (gr4Var != 0) {
                copyOnWriteArrayList.add(new es4(gr4Var));
            } else if (ir4Var != null) {
                copyOnWriteArrayList.add(ir4Var);
            }
            if (this.y != null) {
                h0();
            }
            if (ir4Var != null) {
                cw7 p = ir4Var.e.p();
                this.g = p;
                if (gr4Var != 0) {
                    ir4Var2 = gr4Var;
                } else {
                    ir4Var2 = ir4Var;
                }
                p.getClass();
                bs4 bs4Var = this.j;
                bs4Var.getClass();
                n66 m = ir4Var2.m();
                if (m.b != c66.a) {
                    bs4Var.b.add(new aw7(p, m, bs4Var));
                    p.c();
                    bs4Var.c = new m13(0, p, cw7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
                }
            }
            if (gr4Var != 0) {
                ms4 ms4Var2 = gr4Var.K.O;
                HashMap hashMap = ms4Var2.c;
                ms4Var = (ms4) hashMap.get(gr4Var.e);
                if (ms4Var == null) {
                    ms4Var = new ms4(ms4Var2.e);
                    hashMap.put(gr4Var.e, ms4Var);
                }
                this.O = ms4Var;
            } else if (ir4Var != null) {
                ms4Var = (ms4) new wm8(ir4Var.e.f(), ms4.h).r(ms4.class);
                this.O = ms4Var;
            } else {
                ms4Var = new ms4(false);
                this.O = ms4Var;
            }
            ms4Var.g = P();
            this.c.d = this.O;
            ir4 ir4Var3 = this.w;
            if (ir4Var3 != null && gr4Var == 0) {
                no g = ir4Var3.g();
                g.f("android:support:fragments", new kr2(this, (byte) 2));
                Bundle c = g.c("android:support:fragments");
                if (c != null) {
                    X(c);
                }
            }
            ir4 ir4Var4 = this.w;
            if (ir4Var4 != null) {
                mr2 mr2Var = ir4Var4.e.x;
                if (gr4Var != 0) {
                    str = m00.k(new StringBuilder(), gr4Var.e, ":");
                } else {
                    str = "";
                }
                String concat = "FragmentManager:".concat(str);
                this.C = mr2Var.c(concat.concat("StartActivityForResult"), new s9((byte) 1), new tq3(this));
                this.D = mr2Var.c(concat.concat("StartIntentSenderForResult"), new s9((byte) 3), new uh4(this, (byte) 4));
                this.E = mr2Var.c(concat.concat("RequestPermissions"), new s9((byte) 0), new fo3(this, (byte) 5));
            }
            ir4 ir4Var5 = this.w;
            if (ir4Var5 != null) {
                ir4Var5.e.o(this.q);
            }
            ir4 ir4Var6 = this.w;
            if (ir4Var6 != null) {
                ir4Var6.e.E.add(this.r);
            }
            ir4 ir4Var7 = this.w;
            if (ir4Var7 != null) {
                ir4Var7.e.G.add(this.s);
            }
            ir4 ir4Var8 = this.w;
            if (ir4Var8 != null) {
                ir4Var8.e.H.add(this.t);
            }
            ir4 ir4Var9 = this.w;
            if (ir4Var9 != null && gr4Var == 0) {
                vn3 vn3Var = ir4Var9.e.c;
                ((CopyOnWriteArrayList) vn3Var.c).add(this.u);
                ((Runnable) vn3Var.b).run();
                return;
            }
            return;
        }
        qmb.g("Already attached");
    }

    public final void b0(gr4 gr4Var, c66 c66Var) {
        if (gr4Var == this.c.l(gr4Var.e) && (gr4Var.L == null || gr4Var.K == this)) {
            gr4Var.d0 = c66Var;
        } else {
            x22.h("Fragment ", gr4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(gr4 gr4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + gr4Var);
        }
        if (gr4Var.S) {
            gr4Var.S = false;
            if (!gr4Var.w) {
                this.c.c(gr4Var);
                if (K(2)) {
                    Log.v("FragmentManager", "add from attach: " + gr4Var);
                }
                if (L(gr4Var)) {
                    this.G = true;
                }
            }
        }
    }

    public final void c0(gr4 gr4Var) {
        if (gr4Var != null) {
            if (gr4Var != this.c.l(gr4Var.e) || (gr4Var.L != null && gr4Var.K != this)) {
                x22.h("Fragment ", gr4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        gr4 gr4Var2 = this.z;
        this.z = gr4Var;
        r(gr4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(gr4 gr4Var) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup G = G(gr4Var);
        if (G != null) {
            fr4 fr4Var = gr4Var.Z;
            boolean z = false;
            if (fr4Var == null) {
                i = 0;
            } else {
                i = fr4Var.b;
            }
            if (fr4Var == null) {
                i2 = 0;
            } else {
                i2 = fr4Var.c;
            }
            int i5 = i2 + i;
            if (fr4Var == null) {
                i3 = 0;
            } else {
                i3 = fr4Var.d;
            }
            int i6 = i3 + i5;
            if (fr4Var == null) {
                i4 = 0;
            } else {
                i4 = fr4Var.e;
            }
            if (i4 + i6 > 0) {
                if (G.getTag(2131296735) == null) {
                    G.setTag(2131296735, gr4Var);
                }
                gr4 gr4Var2 = (gr4) G.getTag(2131296735);
                fr4 fr4Var2 = gr4Var.Z;
                if (fr4Var2 != null) {
                    z = fr4Var2.a;
                }
                if (gr4Var2.Z != null) {
                    gr4Var2.j().a = z;
                }
            }
        }
    }

    public final HashSet e() {
        zd3 zd3Var;
        HashSet hashSet = new HashSet();
        ArrayList p = this.c.p();
        int size = p.size();
        int i = 0;
        while (i < size) {
            Object obj = p.get(i);
            i++;
            ViewGroup viewGroup = ((ws4) obj).c.W;
            if (viewGroup != null) {
                I().getClass();
                Object tag = viewGroup.getTag(2131296663);
                if (tag instanceof zd3) {
                    zd3Var = (zd3) tag;
                } else {
                    zd3Var = new zd3(viewGroup);
                    viewGroup.setTag(2131296663, zd3Var);
                }
                hashSet.add(zd3Var);
            }
        }
        return hashSet;
    }

    public final HashSet f(int i, int i2, ArrayList arrayList) {
        ViewGroup viewGroup;
        zd3 zd3Var;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((ud0) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                gr4 gr4Var = ((zs4) obj).b;
                if (gr4Var != null && (viewGroup = gr4Var.W) != null) {
                    I().getClass();
                    Object tag = viewGroup.getTag(2131296663);
                    if (tag instanceof zd3) {
                        zd3Var = (zd3) tag;
                    } else {
                        zd3Var = new zd3(viewGroup);
                        viewGroup.setTag(2131296663, zd3Var);
                    }
                    hashSet.add(zd3Var);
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
            ws4 ws4Var = (ws4) obj;
            gr4 gr4Var = ws4Var.c;
            if (gr4Var.X) {
                if (this.b) {
                    this.K = true;
                } else {
                    gr4Var.X = false;
                    ws4Var.j();
                }
            }
        }
    }

    public final ws4 g(gr4 gr4Var) {
        String str = gr4Var.e;
        rda rdaVar = this.c;
        ws4 ws4Var = (ws4) ((HashMap) rdaVar.b).get(str);
        if (ws4Var != null) {
            return ws4Var;
        }
        ws4 ws4Var2 = new ws4(this.o, rdaVar, gr4Var);
        ws4Var2.l(this.w.b.getClassLoader());
        ws4Var2.e = this.v;
        return ws4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new nh6());
        ir4 ir4Var = this.w;
        if (ir4Var != null) {
            try {
                ir4Var.e.dump("  ", null, printWriter, new String[0]);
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

    public final void h(gr4 gr4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + gr4Var);
        }
        if (!gr4Var.S) {
            gr4Var.S = true;
            if (gr4Var.w) {
                if (K(2)) {
                    Log.v("FragmentManager", "remove from detach: " + gr4Var);
                }
                rda rdaVar = this.c;
                synchronized (((ArrayList) rdaVar.a)) {
                    ((ArrayList) rdaVar.a).remove(gr4Var);
                }
                gr4Var.w = false;
                if (L(gr4Var)) {
                    this.G = true;
                }
                d0(gr4Var);
            }
        }
    }

    public final void h0() {
        int i;
        synchronized (this.a) {
            boolean z = true;
            if (!this.a.isEmpty()) {
                bs4 bs4Var = this.j;
                bs4Var.a = true;
                rt4 rt4Var = bs4Var.c;
                if (rt4Var != null) {
                    rt4Var.invoke();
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
            bs4 bs4Var2 = this.j;
            bs4Var2.a = z;
            rt4 rt4Var2 = bs4Var2.c;
            if (rt4Var2 != null) {
                rt4Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (gr4 gr4Var : this.c.r()) {
            if (gr4Var != null) {
                gr4Var.onConfigurationChanged(configuration);
                if (z) {
                    gr4Var.M.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        boolean z;
        if (this.v >= 1) {
            for (gr4 gr4Var : this.c.r()) {
                if (gr4Var != null) {
                    if (!gr4Var.R) {
                        z = gr4Var.M.j();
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
        for (gr4 gr4Var : this.c.r()) {
            if (gr4Var != null && N(gr4Var)) {
                if (!gr4Var.R) {
                    z = gr4Var.M.k();
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(gr4Var);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                gr4 gr4Var2 = (gr4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(gr4Var2)) {
                    gr4Var2.getClass();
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
        ir4 ir4Var = this.w;
        rda rdaVar = this.c;
        if (ir4Var != null) {
            z = ((ms4) rdaVar.d).f;
        } else {
            Context context = ir4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z) {
            for (wd0 wd0Var : this.l.values()) {
                ArrayList arrayList = wd0Var.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ms4) rdaVar.d).d((String) obj, false);
                }
            }
        }
        u(-1);
        ir4 ir4Var2 = this.w;
        if (ir4Var2 != null) {
            ir4Var2.e.E.remove(this.r);
        }
        ir4 ir4Var3 = this.w;
        if (ir4Var3 != null) {
            ir4Var3.e.y.remove(this.q);
        }
        ir4 ir4Var4 = this.w;
        if (ir4Var4 != null) {
            ir4Var4.e.G.remove(this.s);
        }
        ir4 ir4Var5 = this.w;
        if (ir4Var5 != null) {
            ir4Var5.e.H.remove(this.t);
        }
        ir4 ir4Var6 = this.w;
        if (ir4Var6 != null && this.y == null) {
            vn3 vn3Var = ir4Var6.e.c;
            cs4 cs4Var = this.u;
            ((CopyOnWriteArrayList) vn3Var.c).remove(cs4Var);
            if (((HashMap) vn3Var.d).remove(cs4Var) == null) {
                ((Runnable) vn3Var.b).run();
            } else {
                kic.d();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it = this.j.b.iterator();
            while (it.hasNext()) {
                ((gb1) it.next()).cancel();
            }
            this.g = null;
        }
        u9 u9Var = this.C;
        if (u9Var != null) {
            u9Var.d.e(u9Var.b);
            u9 u9Var2 = this.D;
            u9Var2.d.e(u9Var2.b);
            u9 u9Var3 = this.E;
            u9Var3.d.e(u9Var3.b);
        }
    }

    public final void m(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (gr4 gr4Var : this.c.r()) {
            if (gr4Var != null) {
                gr4Var.V = true;
                if (z) {
                    gr4Var.M.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (gr4 gr4Var : this.c.r()) {
            if (gr4Var != null && z) {
                gr4Var.M.n(true);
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
            gr4 gr4Var = (gr4) obj;
            if (gr4Var != null) {
                gr4Var.u();
                gr4Var.M.o();
            }
        }
    }

    public final boolean p() {
        boolean z;
        if (this.v >= 1) {
            for (gr4 gr4Var : this.c.r()) {
                if (gr4Var != null) {
                    if (!gr4Var.R) {
                        z = gr4Var.M.p();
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
            for (gr4 gr4Var : this.c.r()) {
                if (gr4Var != null && !gr4Var.R) {
                    gr4Var.M.q();
                }
            }
        }
    }

    public final void r(gr4 gr4Var) {
        if (gr4Var != null) {
            if (gr4Var == this.c.l(gr4Var.e)) {
                gr4Var.K.getClass();
                boolean O = O(gr4Var);
                Boolean bool = gr4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    gr4Var.s = Boolean.valueOf(O);
                    ks4 ks4Var = gr4Var.M;
                    ks4Var.h0();
                    ks4Var.r(ks4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (gr4 gr4Var : this.c.r()) {
            if (gr4Var != null && z) {
                gr4Var.M.s(true);
            }
        }
    }

    public final boolean t() {
        boolean z;
        if (this.v < 1) {
            return false;
        }
        boolean z2 = false;
        for (gr4 gr4Var : this.c.r()) {
            if (gr4Var != null && N(gr4Var)) {
                if (!gr4Var.R) {
                    z = gr4Var.M.t();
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
        gr4 gr4Var = this.y;
        if (gr4Var != null) {
            sb.append(gr4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            ir4 ir4Var = this.w;
            if (ir4Var != null) {
                sb.append(ir4Var.getClass().getSimpleName());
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
            for (ws4 ws4Var : ((HashMap) this.c.b).values()) {
                if (ws4Var != null) {
                    ws4Var.e = i;
                }
            }
            Q(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((zd3) it.next()).c();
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
        String p = of4.p(str, "    ");
        rda rdaVar = this.c;
        ArrayList arrayList = (ArrayList) rdaVar.a;
        String p2 = of4.p(str, "    ");
        HashMap hashMap = (HashMap) rdaVar.b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (ws4 ws4Var : hashMap.values()) {
                printWriter.print(str);
                if (ws4Var != null) {
                    gr4 gr4Var = ws4Var.c;
                    printWriter.println(gr4Var);
                    gr4Var.i(p2, fileDescriptor, printWriter, strArr);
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
                printWriter.println(((gr4) arrayList.get(i)).toString());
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
                printWriter.println(((gr4) this.e.get(i2)).toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                ud0 ud0Var = (ud0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(ud0Var.toString());
                ud0Var.g(p, printWriter, true);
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
                    printWriter.println((gs4) this.a.get(i4));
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
            ((zd3) it.next()).c();
        }
    }

    public final void y(gs4 gs4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    qmb.g("FragmentManager has been destroyed");
                    return;
                } else {
                    qmb.g("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (P()) {
                qmb.g("Can not perform this action after onSaveInstanceState");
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
            this.a.add(gs4Var);
            Z();
        }
    }

    public final void z(boolean z) {
        if (!this.b) {
            if (this.w == null) {
                if (this.J) {
                    qmb.g("FragmentManager has been destroyed");
                    return;
                } else {
                    qmb.g("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (Looper.myLooper() == this.w.c.getLooper()) {
                if (!z && P()) {
                    qmb.g("Can not perform this action after onSaveInstanceState");
                    return;
                } else if (this.L == null) {
                    this.L = new ArrayList();
                    this.M = new ArrayList();
                    return;
                } else {
                    return;
                }
            } else {
                qmb.g("Must be called from main thread of fragment host");
                return;
            }
        }
        qmb.g("FragmentManager is already executing transactions");
    }
}
