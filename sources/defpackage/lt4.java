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
public abstract class lt4 {
    public final ft4 A;
    public final il7 B;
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
    public ot4 O;
    public final hw3 P;
    public boolean b;
    public ArrayList e;
    public cy7 g;
    public final ArrayList n;
    public final cq4 o;
    public final CopyOnWriteArrayList p;
    public final ct4 q;
    public final ct4 r;
    public final ct4 s;
    public final ct4 t;
    public final et4 u;
    public int v;
    public ks4 w;
    public qve x;
    public is4 y;
    public is4 z;
    public final ArrayList a = new ArrayList();
    public final ofa c = new ofa((byte) 6);
    public ArrayList d = new ArrayList();
    public final bt4 f = new bt4(this);
    public ie0 h = null;
    public boolean i = false;
    public final dt4 j = new dt4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    public lt4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new cq4(this);
        this.p = new CopyOnWriteArrayList();
        this.q = new lv2(this) {
            public final lt4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                lt4 lt4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (lt4Var.M()) {
                            lt4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (lt4Var.M() && num.intValue() == 80) {
                            lt4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        on7 on7Var = (on7) obj;
                        if (lt4Var.M()) {
                            boolean z = on7Var.a;
                            lt4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        dk8 dk8Var = (dk8) obj;
                        if (lt4Var.M()) {
                            boolean z2 = dk8Var.a;
                            lt4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.r = new lv2(this) {
            public final lt4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                lt4 lt4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (lt4Var.M()) {
                            lt4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (lt4Var.M() && num.intValue() == 80) {
                            lt4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        on7 on7Var = (on7) obj;
                        if (lt4Var.M()) {
                            boolean z = on7Var.a;
                            lt4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        dk8 dk8Var = (dk8) obj;
                        if (lt4Var.M()) {
                            boolean z2 = dk8Var.a;
                            lt4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.s = new lv2(this) {
            public final lt4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                lt4 lt4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (lt4Var.M()) {
                            lt4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (lt4Var.M() && num.intValue() == 80) {
                            lt4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        on7 on7Var = (on7) obj;
                        if (lt4Var.M()) {
                            boolean z = on7Var.a;
                            lt4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        dk8 dk8Var = (dk8) obj;
                        if (lt4Var.M()) {
                            boolean z2 = dk8Var.a;
                            lt4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.t = new lv2(this) {
            public final lt4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                lt4 lt4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (lt4Var.M()) {
                            lt4Var.i(false, configuration);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        if (lt4Var.M() && num.intValue() == 80) {
                            lt4Var.m(false);
                            return;
                        }
                        return;
                    case 2:
                        on7 on7Var = (on7) obj;
                        if (lt4Var.M()) {
                            boolean z = on7Var.a;
                            lt4Var.n(false);
                            return;
                        }
                        return;
                    default:
                        dk8 dk8Var = (dk8) obj;
                        if (lt4Var.M()) {
                            boolean z2 = dk8Var.a;
                            lt4Var.s(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.u = new et4(this);
        this.v = -1;
        this.A = new ft4(this);
        this.B = new il7((byte) 20);
        this.F = new ArrayDeque();
        this.P = new hw3(this, (byte) 10);
    }

    public static HashSet F(ie0 ie0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < ie0Var.a.size(); i++) {
            is4 is4Var = ((bu4) ie0Var.a.get(i)).b;
            if (is4Var != null && ie0Var.g) {
                hashSet.add(is4Var);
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

    public static boolean L(is4 is4Var) {
        ArrayList t = is4Var.M.c.t();
        int size = t.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = t.get(i);
            i++;
            is4 is4Var2 = (is4) obj;
            if (is4Var2 != null) {
                z = L(is4Var2);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(is4 is4Var) {
        if (is4Var != null) {
            if (is4Var.U) {
                if (is4Var.K == null || N(is4Var.N)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean O(is4 is4Var) {
        if (is4Var != null) {
            lt4 lt4Var = is4Var.K;
            if (is4Var == lt4Var.z && O(lt4Var.y)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void e0(is4 is4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + is4Var);
        }
        if (is4Var.R) {
            is4Var.R = false;
            is4Var.a0 = !is4Var.a0;
        }
    }

    public final boolean A(boolean z) {
        boolean z2;
        ie0 ie0Var;
        z(z);
        if (!this.i && (ie0Var = this.h) != null) {
            ie0Var.r = false;
            ie0Var.d();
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
                is4 is4Var = ((bu4) obj).b;
                if (is4Var != null) {
                    is4Var.y = false;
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
                        z2 |= ((it4) this.a.get(i2)).a(arrayList2, arrayList3);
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
        ofa ofaVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((ie0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(ofaVar.u());
        is4 is4Var = this.z;
        int i6 = i;
        boolean z5 = false;
        while (i6 < i2) {
            ie0 ie0Var = (ie0) arrayList.get(i6);
            boolean booleanValue = ((Boolean) arrayList2.get(i6)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (!booleanValue) {
                ArrayList arrayList6 = ie0Var.a;
                int i7 = 0;
                while (i7 < arrayList6.size()) {
                    bu4 bu4Var = (bu4) arrayList6.get(i7);
                    boolean z6 = z4;
                    int i8 = bu4Var.a;
                    int i9 = i6;
                    int i10 = 1;
                    if (i8 != 1) {
                        z3 = z5;
                        if (i8 != 2) {
                            if (i8 != 3 && i8 != 6) {
                                if (i8 != 7) {
                                    if (i8 == 8) {
                                        arrayList6.add(i7, new bu4(9, is4Var, 0));
                                        bu4Var.c = true;
                                        i7++;
                                        is4Var = bu4Var.b;
                                    }
                                } else {
                                    i10 = 1;
                                }
                            } else {
                                arrayList5.remove(bu4Var.b);
                                is4 is4Var2 = bu4Var.b;
                                if (is4Var2 == is4Var) {
                                    arrayList6.add(i7, new bu4(9, is4Var2));
                                    i7++;
                                    is4Var = null;
                                }
                            }
                            i10 = 1;
                        } else {
                            is4 is4Var3 = bu4Var.b;
                            int i11 = is4Var3.P;
                            int size = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size >= 0) {
                                int i12 = size;
                                is4 is4Var4 = (is4) arrayList5.get(size);
                                if (is4Var4.P == i11) {
                                    if (is4Var4 == is4Var3) {
                                        i4 = i11;
                                        z7 = true;
                                    } else {
                                        if (is4Var4 == is4Var) {
                                            i4 = i11;
                                            arrayList6.add(i7, new bu4(9, is4Var4, 0));
                                            i7++;
                                            i5 = 0;
                                            is4Var = null;
                                        } else {
                                            i4 = i11;
                                            i5 = 0;
                                        }
                                        bu4 bu4Var2 = new bu4(3, is4Var4, i5);
                                        bu4Var2.d = bu4Var.d;
                                        bu4Var2.f = bu4Var.f;
                                        bu4Var2.e = bu4Var.e;
                                        bu4Var2.g = bu4Var.g;
                                        arrayList6.add(i7, bu4Var2);
                                        arrayList5.remove(is4Var4);
                                        i7++;
                                        is4Var = is4Var;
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
                                bu4Var.a = 1;
                                bu4Var.c = true;
                                arrayList5.add(is4Var3);
                            }
                        }
                        i7 += i10;
                        z4 = z6;
                        i6 = i9;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(bu4Var.b);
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
                ArrayList arrayList7 = ie0Var.a;
                int size2 = arrayList7.size() - 1;
                while (size2 >= 0) {
                    bu4 bu4Var3 = (bu4) arrayList7.get(size2);
                    int i14 = bu4Var3.a;
                    if (i14 != i13) {
                        if (i14 != 3) {
                            switch (i14) {
                                case 8:
                                    is4Var = null;
                                    break;
                                case 9:
                                    is4Var = bu4Var3.b;
                                    break;
                                case 10:
                                    bu4Var3.i = bu4Var3.h;
                                    break;
                            }
                            size2--;
                            i13 = 1;
                        }
                        arrayList5.add(bu4Var3.b);
                        size2--;
                        i13 = 1;
                    }
                    arrayList5.remove(bu4Var3.b);
                    size2--;
                    i13 = 1;
                }
            }
            if (!z2 && !ie0Var.g) {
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
                ArrayList arrayList8 = ((ie0) arrayList.get(i15)).a;
                int size3 = arrayList8.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj = arrayList8.get(i16);
                    i16++;
                    is4 is4Var5 = ((bu4) obj).b;
                    if (is4Var5 != null && is4Var5.K != null) {
                        ofaVar.y(g(is4Var5));
                    }
                }
            }
        }
        String str2 = "Unknown cmd: ";
        int i17 = i;
        while (i17 < i2) {
            ie0 ie0Var2 = (ie0) arrayList.get(i17);
            if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                ie0Var2.c(-1);
                lt4 lt4Var = ie0Var2.q;
                ArrayList arrayList9 = ie0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    bu4 bu4Var4 = (bu4) arrayList9.get(size4);
                    is4 is4Var6 = bu4Var4.b;
                    if (is4Var6 != null) {
                        if (is4Var6.Z != null) {
                            is4Var6.j().a = z10;
                        }
                        int i18 = ie0Var2.f;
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
                        if (is4Var6.Z != null || c != 0) {
                            is4Var6.j();
                            is4Var6.Z.getClass();
                        }
                        is4Var6.j();
                        is4Var6.Z.getClass();
                    }
                    switch (bu4Var4.a) {
                        case 1:
                            is4Var6.M(bu4Var4.d, bu4Var4.e, bu4Var4.f, bu4Var4.g);
                            z10 = true;
                            lt4Var.a0(is4Var6, true);
                            lt4Var.V(is4Var6);
                            break;
                        case 2:
                        default:
                            ol4.e(bu4Var4.a, str2);
                            return;
                        case 3:
                            is4Var6.M(bu4Var4.d, bu4Var4.e, bu4Var4.f, bu4Var4.g);
                            lt4Var.a(is4Var6);
                            z10 = true;
                            break;
                        case 4:
                            is4Var6.M(bu4Var4.d, bu4Var4.e, bu4Var4.f, bu4Var4.g);
                            lt4Var.getClass();
                            e0(is4Var6);
                            z10 = true;
                            break;
                        case 5:
                            is4Var6.M(bu4Var4.d, bu4Var4.e, bu4Var4.f, bu4Var4.g);
                            lt4Var.a0(is4Var6, true);
                            lt4Var.J(is4Var6);
                            z10 = true;
                            break;
                        case 6:
                            is4Var6.M(bu4Var4.d, bu4Var4.e, bu4Var4.f, bu4Var4.g);
                            lt4Var.c(is4Var6);
                            z10 = true;
                            break;
                        case 7:
                            is4Var6.M(bu4Var4.d, bu4Var4.e, bu4Var4.f, bu4Var4.g);
                            lt4Var.a0(is4Var6, true);
                            lt4Var.h(is4Var6);
                            z10 = true;
                            break;
                        case 8:
                            lt4Var.c0(null);
                            z10 = true;
                            break;
                        case 9:
                            lt4Var.c0(is4Var6);
                            z10 = true;
                            break;
                        case 10:
                            bu4Var4.i = is4Var6.d0;
                            lt4Var.b0(is4Var6, bu4Var4.h);
                            z10 = true;
                            break;
                    }
                }
                continue;
            } else {
                ie0Var2.c(1);
                lt4 lt4Var2 = ie0Var2.q;
                ArrayList arrayList10 = ie0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    bu4 bu4Var5 = (bu4) arrayList10.get(i19);
                    is4 is4Var7 = bu4Var5.b;
                    if (is4Var7 != null) {
                        if (is4Var7.Z != null) {
                            is4Var7.j().a = false;
                        }
                        int i20 = ie0Var2.f;
                        if (is4Var7.Z != null || i20 != 0) {
                            is4Var7.j();
                            is4Var7.Z.getClass();
                        }
                        is4Var7.j();
                        is4Var7.Z.getClass();
                    }
                    switch (bu4Var5.a) {
                        case 1:
                            str = str2;
                            is4Var7.M(bu4Var5.d, bu4Var5.e, bu4Var5.f, bu4Var5.g);
                            lt4Var2.a0(is4Var7, false);
                            lt4Var2.a(is4Var7);
                            break;
                        case 2:
                        default:
                            ol4.e(bu4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            is4Var7.M(bu4Var5.d, bu4Var5.e, bu4Var5.f, bu4Var5.g);
                            lt4Var2.V(is4Var7);
                            break;
                        case 4:
                            str = str2;
                            is4Var7.M(bu4Var5.d, bu4Var5.e, bu4Var5.f, bu4Var5.g);
                            lt4Var2.J(is4Var7);
                            break;
                        case 5:
                            str = str2;
                            is4Var7.M(bu4Var5.d, bu4Var5.e, bu4Var5.f, bu4Var5.g);
                            lt4Var2.a0(is4Var7, false);
                            e0(is4Var7);
                            break;
                        case 6:
                            str = str2;
                            is4Var7.M(bu4Var5.d, bu4Var5.e, bu4Var5.f, bu4Var5.g);
                            lt4Var2.h(is4Var7);
                            break;
                        case 7:
                            str = str2;
                            is4Var7.M(bu4Var5.d, bu4Var5.e, bu4Var5.f, bu4Var5.g);
                            lt4Var2.a0(is4Var7, false);
                            lt4Var2.c(is4Var7);
                            break;
                        case 8:
                            lt4Var2.c0(is4Var7);
                            str = str2;
                            break;
                        case 9:
                            lt4Var2.c0(null);
                            str = str2;
                            break;
                        case 10:
                            bu4Var5.h = is4Var7.d0;
                            lt4Var2.b0(is4Var7, bu4Var5.i);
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
                linkedHashSet.addAll(F((ie0) obj2));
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
                            is4 is4Var8 = (is4) it.next();
                            throw null;
                        }
                    } else {
                        ucc.d();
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
                            is4 is4Var9 = (is4) it2.next();
                            throw null;
                        }
                    } else {
                        ucc.d();
                        return;
                    }
                }
            }
        }
        for (int i24 = i; i24 < i2; i24++) {
            ie0 ie0Var3 = (ie0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = ie0Var3.a.size() - 1; size9 >= 0; size9--) {
                    is4 is4Var10 = ((bu4) ie0Var3.a.get(size9)).b;
                    if (is4Var10 != null) {
                        g(is4Var10).j();
                    }
                }
            } else {
                ArrayList arrayList11 = ie0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    is4 is4Var11 = ((bu4) obj5).b;
                    if (is4Var11 != null) {
                        g(is4Var11).j();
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
                    vva vvaVar = (vva) listIterator.previous();
                    throw null;
                }
            }
            se3Var.b();
        }
        while (i26 < i2) {
            ie0 ie0Var4 = (ie0) arrayList.get(i26);
            if (((Boolean) arrayList2.get(i26)).booleanValue() && ie0Var4.s >= 0) {
                ie0Var4.s = -1;
            }
            if (ie0Var4.p != null) {
                for (int i27 = 0; i27 < ie0Var4.p.size(); i27++) {
                    ((Runnable) ie0Var4.p.get(i27)).run();
                }
                ie0Var4.p = null;
            }
            i26++;
        }
        if (z9 && arrayList3.size() > 0) {
            arrayList3.get(0).getClass();
            ucc.d();
        }
    }

    public final is4 C(int i) {
        ofa ofaVar = this.c;
        ArrayList arrayList = (ArrayList) ofaVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            is4 is4Var = (is4) arrayList.get(size);
            if (is4Var != null && is4Var.O == i) {
                return is4Var;
            }
        }
        for (yt4 yt4Var : ((HashMap) ofaVar.b).values()) {
            if (yt4Var != null) {
                is4 is4Var2 = yt4Var.c;
                if (is4Var2.O == i) {
                    return is4Var2;
                }
            }
        }
        return null;
    }

    public final is4 D(String str) {
        ofa ofaVar = this.c;
        ArrayList arrayList = (ArrayList) ofaVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            is4 is4Var = (is4) arrayList.get(size);
            if (is4Var != null && str.equals(is4Var.Q)) {
                return is4Var;
            }
        }
        for (yt4 yt4Var : ((HashMap) ofaVar.b).values()) {
            if (yt4Var != null) {
                is4 is4Var2 = yt4Var.c;
                if (str.equals(is4Var2.Q)) {
                    return is4Var2;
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

    public final ViewGroup G(is4 is4Var) {
        ViewGroup viewGroup = is4Var.W;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (is4Var.P > 0 && this.x.c()) {
            View b = this.x.b(is4Var.P);
            if (b instanceof ViewGroup) {
                return (ViewGroup) b;
            }
            return null;
        }
        return null;
    }

    public final ft4 H() {
        is4 is4Var = this.y;
        if (is4Var != null) {
            return is4Var.K.H();
        }
        return this.A;
    }

    public final il7 I() {
        is4 is4Var = this.y;
        if (is4Var != null) {
            return is4Var.K.I();
        }
        return this.B;
    }

    public final void J(is4 is4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + is4Var);
        }
        if (!is4Var.R) {
            is4Var.R = true;
            is4Var.a0 = !is4Var.a0;
            d0(is4Var);
        }
    }

    public final boolean M() {
        is4 is4Var = this.y;
        if (is4Var == null) {
            return true;
        }
        if (is4Var.t() && this.y.p().M()) {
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
        ks4 ks4Var;
        if (this.w == null && i != -1) {
            xob.c("No activity");
        } else if (z || i != this.v) {
            this.v = i;
            ofa ofaVar = this.c;
            HashMap hashMap = (HashMap) ofaVar.b;
            ArrayList arrayList = (ArrayList) ofaVar.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                yt4 yt4Var = (yt4) hashMap.get(((is4) obj).e);
                if (yt4Var != null) {
                    yt4Var.j();
                }
            }
            for (yt4 yt4Var2 : hashMap.values()) {
                if (yt4Var2 != null) {
                    yt4Var2.j();
                    is4 is4Var = yt4Var2.c;
                    if (is4Var.x && !is4Var.v()) {
                        ofaVar.z(yt4Var2);
                    }
                }
            }
            f0();
            if (this.G && (ks4Var = this.w) != null && this.v == 7) {
                ks4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (is4 is4Var : this.c.u()) {
                if (is4Var != null) {
                    is4Var.M.R();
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
        is4 is4Var = this.z;
        if (is4Var != null && i < 0 && is4Var.l().S()) {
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
                        ie0 ie0Var = (ie0) this.d.get(size);
                        if (i < 0 || i != ie0Var.s) {
                            size--;
                        } else if (z) {
                            i3 = size;
                            while (i3 > 0) {
                                ie0 ie0Var2 = (ie0) this.d.get(i3 - 1);
                                if (i < 0 || i != ie0Var2.s) {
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
            arrayList.add((ie0) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void V(is4 is4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + is4Var + " nesting=" + is4Var.J);
        }
        boolean v = is4Var.v();
        if (is4Var.S && v) {
            return;
        }
        ofa ofaVar = this.c;
        synchronized (((ArrayList) ofaVar.a)) {
            ((ArrayList) ofaVar.a).remove(is4Var);
        }
        is4Var.w = false;
        if (L(is4Var)) {
            this.G = true;
        }
        is4Var.x = true;
        d0(is4Var);
    }

    public final void W(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    if (!((ie0) arrayList.get(i)).o) {
                        if (i2 != i) {
                            B(arrayList, arrayList2, i2, i);
                        }
                        i2 = i + 1;
                        if (((Boolean) arrayList2.get(i)).booleanValue()) {
                            while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((ie0) arrayList.get(i2)).o) {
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
            xob.c("Internal error with the back stack records");
        }
    }

    public final void X(Bundle bundle) {
        cq4 cq4Var;
        int i;
        boolean z;
        int i2;
        Bundle bundle2;
        yt4 yt4Var;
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
        ofa ofaVar = this.c;
        HashMap hashMap2 = (HashMap) ofaVar.c;
        HashMap hashMap3 = (HashMap) ofaVar.b;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        nt4 nt4Var = (nt4) bundle.getParcelable("state");
        if (nt4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = nt4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            cq4Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle I = ofaVar.I((String) obj, null);
            if (I != null) {
                is4 is4Var = (is4) this.O.b.get(((xt4) I.getParcelable("state")).b);
                if (is4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + is4Var);
                    } else {
                        i2 = 2;
                    }
                    yt4Var = new yt4(cq4Var, ofaVar, is4Var, I);
                    bundle2 = I;
                } else {
                    i2 = 2;
                    bundle2 = I;
                    yt4Var = new yt4(this.o, this.c, this.w.b.getClassLoader(), H(), I);
                }
                is4 is4Var2 = yt4Var.c;
                is4Var2.b = bundle2;
                is4Var2.K = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + is4Var2.e + "): " + is4Var2);
                }
                yt4Var.l(this.w.b.getClassLoader());
                ofaVar.y(yt4Var);
                yt4Var.e = this.v;
            }
        }
        ot4 ot4Var = this.O;
        ot4Var.getClass();
        ArrayList arrayList2 = new ArrayList(ot4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            is4 is4Var3 = (is4) obj2;
            if (hashMap3.get(is4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + is4Var3 + " that was not found in the set of active Fragments " + nt4Var.a);
                }
                this.O.f(is4Var3);
                is4Var3.K = this;
                yt4 yt4Var2 = new yt4(cq4Var, ofaVar, is4Var3);
                yt4Var2.e = 1;
                yt4Var2.j();
                is4Var3.x = true;
                yt4Var2.j();
            }
        }
        ArrayList arrayList3 = nt4Var.b;
        ((ArrayList) ofaVar.a).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                is4 o = ofaVar.o(str3);
                if (o != null) {
                    if (K(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + o);
                    }
                    ofaVar.c(o);
                } else {
                    xob.c(wx6.o("No instantiated fragment for (", str3, ")"));
                    return;
                }
            }
        }
        if (nt4Var.c != null) {
            this.d = new ArrayList(nt4Var.c.length);
            int i6 = 0;
            while (true) {
                je0[] je0VarArr = nt4Var.c;
                if (i6 >= je0VarArr.length) {
                    break;
                }
                je0 je0Var = je0VarArr[i6];
                ArrayList arrayList4 = je0Var.b;
                ie0 ie0Var = new ie0(this);
                int[] iArr = je0Var.a;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    ?? obj4 = new Object();
                    int i9 = i7 + 1;
                    obj4.a = iArr[i7];
                    if (K(2)) {
                        Log.v("FragmentManager", "Instantiate " + ie0Var + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    obj4.h = g76.values()[je0Var.c[i8]];
                    obj4.i = g76.values()[je0Var.d[i8]];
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
                    ie0Var.b = i11;
                    ie0Var.c = i12;
                    ie0Var.d = i14;
                    ie0Var.e = i15;
                    ie0Var.b(obj4);
                    i8++;
                    iArr = iArr2;
                }
                ie0Var.f = je0Var.e;
                ie0Var.h = je0Var.f;
                ie0Var.g = true;
                ie0Var.i = je0Var.n;
                ie0Var.j = je0Var.r;
                ie0Var.k = je0Var.s;
                ie0Var.l = je0Var.w;
                ie0Var.m = je0Var.x;
                ie0Var.n = je0Var.y;
                ie0Var.o = je0Var.E;
                ie0Var.s = je0Var.h;
                for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                    String str4 = (String) arrayList4.get(i16);
                    if (str4 != null) {
                        ((bu4) ie0Var.a.get(i16)).b = ofaVar.o(str4);
                    }
                }
                ie0Var.c(1);
                if (K(2)) {
                    StringBuilder l = io9.l(i6, "restoreAllState: back stack #", " (index ");
                    l.append(ie0Var.s);
                    l.append("): ");
                    l.append(ie0Var);
                    Log.v("FragmentManager", l.toString());
                    PrintWriter printWriter = new PrintWriter(new si6());
                    ie0Var.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(ie0Var);
                i6++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = new ArrayList();
        }
        this.k.set(nt4Var.d);
        String str5 = nt4Var.e;
        if (str5 != null) {
            is4 o2 = ofaVar.o(str5);
            this.z = o2;
            r(o2);
        }
        ArrayList arrayList5 = nt4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (ke0) nt4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(nt4Var.n);
    }

    public final Bundle Y() {
        int i;
        ArrayList arrayList;
        je0[] je0VarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        E();
        x();
        A(true);
        this.H = true;
        this.O.g = true;
        ofa ofaVar = this.c;
        ofaVar.getClass();
        HashMap hashMap = (HashMap) ofaVar.b;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            yt4 yt4Var = (yt4) it.next();
            if (yt4Var != null) {
                is4 is4Var = yt4Var.c;
                String str = is4Var.e;
                Bundle bundle3 = new Bundle();
                is4 is4Var2 = yt4Var.c;
                if (is4Var2.a == -1 && (bundle = is4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new xt4(is4Var2));
                if (is4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    is4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    yt4Var.a.O(is4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    is4Var2.h0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = is4Var2.M.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = is4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = is4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = is4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                ofaVar.I(str, bundle3);
                arrayList2.add(is4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + is4Var + ": " + is4Var.b);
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
            ofa ofaVar2 = this.c;
            synchronized (((ArrayList) ofaVar2.a)) {
                if (((ArrayList) ofaVar2.a).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) ofaVar2.a).size());
                    ArrayList arrayList3 = (ArrayList) ofaVar2.a;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        is4 is4Var3 = (is4) obj;
                        arrayList.add(is4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + is4Var3.e + "): " + is4Var3);
                        }
                    }
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                je0VarArr = new je0[size2];
                for (i = 0; i < size2; i++) {
                    je0VarArr[i] = new je0((ie0) this.d.get(i));
                    if (K(2)) {
                        StringBuilder l = io9.l(i, "saveAllState: adding back stack #", ": ");
                        l.append(this.d.get(i));
                        Log.v("FragmentManager", l.toString());
                    }
                }
            } else {
                je0VarArr = null;
            }
            ?? obj2 = new Object();
            obj2.e = null;
            ArrayList arrayList4 = new ArrayList();
            obj2.f = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            obj2.h = arrayList5;
            obj2.a = arrayList2;
            obj2.b = arrayList;
            obj2.c = je0VarArr;
            obj2.d = this.k.get();
            is4 is4Var4 = this.z;
            if (is4Var4 != null) {
                obj2.e = is4Var4.e;
            }
            arrayList4.addAll(this.l.keySet());
            arrayList5.addAll(this.l.values());
            obj2.n = new ArrayList(this.F);
            bundle2.putParcelable("state", obj2);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(a10.i("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(a10.i("fragment_", str3), (Bundle) hashMap2.get(str3));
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

    public final yt4 a(is4 is4Var) {
        String str = is4Var.c0;
        if (str != null) {
            au4.c(is4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + is4Var);
        }
        yt4 g = g(is4Var);
        is4Var.K = this;
        ofa ofaVar = this.c;
        ofaVar.y(g);
        if (!is4Var.S) {
            ofaVar.c(is4Var);
            is4Var.x = false;
            is4Var.a0 = false;
            if (L(is4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(is4 is4Var, boolean z) {
        ViewGroup G = G(is4Var);
        if (G != null && (G instanceof ms4)) {
            ((ms4) G).setDrawDisappearingViewsLast(!z);
        }
    }

    public final void b(ks4 ks4Var, qve qveVar, is4 is4Var) {
        ot4 ot4Var;
        String str;
        ks4 ks4Var2;
        if (this.w == null) {
            this.w = ks4Var;
            this.x = qveVar;
            this.y = is4Var;
            CopyOnWriteArrayList copyOnWriteArrayList = this.p;
            if (is4Var != 0) {
                copyOnWriteArrayList.add(new gt4(is4Var));
            } else if (ks4Var != null) {
                copyOnWriteArrayList.add(ks4Var);
            }
            if (this.y != null) {
                h0();
            }
            if (ks4Var != null) {
                cy7 p = ks4Var.e.p();
                this.g = p;
                if (is4Var != 0) {
                    ks4Var2 = is4Var;
                } else {
                    ks4Var2 = ks4Var;
                }
                p.getClass();
                dt4 dt4Var = this.j;
                dt4Var.getClass();
                r76 m = ks4Var2.m();
                if (m.b != g76.a) {
                    dt4Var.b.add(new ay7(p, m, dt4Var));
                    p.c();
                    dt4Var.c = new f23(0, p, cy7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
                }
            }
            if (is4Var != 0) {
                ot4 ot4Var2 = is4Var.K.O;
                HashMap hashMap = ot4Var2.c;
                ot4Var = (ot4) hashMap.get(is4Var.e);
                if (ot4Var == null) {
                    ot4Var = new ot4(ot4Var2.e);
                    hashMap.put(is4Var.e, ot4Var);
                }
                this.O = ot4Var;
            } else if (ks4Var != null) {
                ot4Var = (ot4) new mc9(ks4Var.e.f(), ot4.h).j(ot4.class);
                this.O = ot4Var;
            } else {
                ot4Var = new ot4(false);
                this.O = ot4Var;
            }
            ot4Var.g = P();
            this.c.d = this.O;
            ks4 ks4Var3 = this.w;
            if (ks4Var3 != null && is4Var == 0) {
                bp g = ks4Var3.g();
                g.f("android:support:fragments", new yr2(this, (byte) 2));
                Bundle c = g.c("android:support:fragments");
                if (c != null) {
                    X(c);
                }
            }
            ks4 ks4Var4 = this.w;
            if (ks4Var4 != null) {
                as2 as2Var = ks4Var4.e.x;
                if (is4Var != 0) {
                    str = a10.k(new StringBuilder(), is4Var.e, ":");
                } else {
                    str = "";
                }
                String concat = "FragmentManager:".concat(str);
                this.C = as2Var.c(concat.concat("StartActivityForResult"), new t9((byte) 1), new or3(this));
                this.D = as2Var.c(concat.concat("StartIntentSenderForResult"), new t9((byte) 3), new yi4(this, (byte) 4));
                this.E = as2Var.c(concat.concat("RequestPermissions"), new t9((byte) 0), new ap3(this));
            }
            ks4 ks4Var5 = this.w;
            if (ks4Var5 != null) {
                ks4Var5.e.o(this.q);
            }
            ks4 ks4Var6 = this.w;
            if (ks4Var6 != null) {
                ks4Var6.e.E.add(this.r);
            }
            ks4 ks4Var7 = this.w;
            if (ks4Var7 != null) {
                ks4Var7.e.G.add(this.s);
            }
            ks4 ks4Var8 = this.w;
            if (ks4Var8 != null) {
                ks4Var8.e.H.add(this.t);
            }
            ks4 ks4Var9 = this.w;
            if (ks4Var9 != null && is4Var == 0) {
                oo3 oo3Var = ks4Var9.e.c;
                ((CopyOnWriteArrayList) oo3Var.c).add(this.u);
                ((Runnable) oo3Var.b).run();
                return;
            }
            return;
        }
        xob.c("Already attached");
    }

    public final void b0(is4 is4Var, g76 g76Var) {
        if (is4Var == this.c.o(is4Var.e) && (is4Var.L == null || is4Var.K == this)) {
            is4Var.d0 = g76Var;
        } else {
            k32.h("Fragment ", is4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(is4 is4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + is4Var);
        }
        if (is4Var.S) {
            is4Var.S = false;
            if (!is4Var.w) {
                this.c.c(is4Var);
                if (K(2)) {
                    Log.v("FragmentManager", "add from attach: " + is4Var);
                }
                if (L(is4Var)) {
                    this.G = true;
                }
            }
        }
    }

    public final void c0(is4 is4Var) {
        if (is4Var != null) {
            if (is4Var != this.c.o(is4Var.e) || (is4Var.L != null && is4Var.K != this)) {
                k32.h("Fragment ", is4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        is4 is4Var2 = this.z;
        this.z = is4Var;
        r(is4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(is4 is4Var) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup G = G(is4Var);
        if (G != null) {
            hs4 hs4Var = is4Var.Z;
            boolean z = false;
            if (hs4Var == null) {
                i = 0;
            } else {
                i = hs4Var.b;
            }
            if (hs4Var == null) {
                i2 = 0;
            } else {
                i2 = hs4Var.c;
            }
            int i5 = i2 + i;
            if (hs4Var == null) {
                i3 = 0;
            } else {
                i3 = hs4Var.d;
            }
            int i6 = i3 + i5;
            if (hs4Var == null) {
                i4 = 0;
            } else {
                i4 = hs4Var.e;
            }
            if (i4 + i6 > 0) {
                if (G.getTag(2131296735) == null) {
                    G.setTag(2131296735, is4Var);
                }
                is4 is4Var2 = (is4) G.getTag(2131296735);
                hs4 hs4Var2 = is4Var.Z;
                if (hs4Var2 != null) {
                    z = hs4Var2.a;
                }
                if (is4Var2.Z != null) {
                    is4Var2.j().a = z;
                }
            }
        }
    }

    public final HashSet e() {
        se3 se3Var;
        HashSet hashSet = new HashSet();
        ArrayList s = this.c.s();
        int size = s.size();
        int i = 0;
        while (i < size) {
            Object obj = s.get(i);
            i++;
            ViewGroup viewGroup = ((yt4) obj).c.W;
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
            ArrayList arrayList2 = ((ie0) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                is4 is4Var = ((bu4) obj).b;
                if (is4Var != null && (viewGroup = is4Var.W) != null) {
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
        ArrayList s = this.c.s();
        int size = s.size();
        int i = 0;
        while (i < size) {
            Object obj = s.get(i);
            i++;
            yt4 yt4Var = (yt4) obj;
            is4 is4Var = yt4Var.c;
            if (is4Var.X) {
                if (this.b) {
                    this.K = true;
                } else {
                    is4Var.X = false;
                    yt4Var.j();
                }
            }
        }
    }

    public final yt4 g(is4 is4Var) {
        String str = is4Var.e;
        ofa ofaVar = this.c;
        yt4 yt4Var = (yt4) ((HashMap) ofaVar.b).get(str);
        if (yt4Var != null) {
            return yt4Var;
        }
        yt4 yt4Var2 = new yt4(this.o, ofaVar, is4Var);
        yt4Var2.l(this.w.b.getClassLoader());
        yt4Var2.e = this.v;
        return yt4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new si6());
        ks4 ks4Var = this.w;
        if (ks4Var != null) {
            try {
                ks4Var.e.dump("  ", null, printWriter, new String[0]);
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

    public final void h(is4 is4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + is4Var);
        }
        if (!is4Var.S) {
            is4Var.S = true;
            if (is4Var.w) {
                if (K(2)) {
                    Log.v("FragmentManager", "remove from detach: " + is4Var);
                }
                ofa ofaVar = this.c;
                synchronized (((ArrayList) ofaVar.a)) {
                    ((ArrayList) ofaVar.a).remove(is4Var);
                }
                is4Var.w = false;
                if (L(is4Var)) {
                    this.G = true;
                }
                d0(is4Var);
            }
        }
    }

    public final void h0() {
        int i;
        synchronized (this.a) {
            boolean z = true;
            if (!this.a.isEmpty()) {
                dt4 dt4Var = this.j;
                dt4Var.a = true;
                tu4 tu4Var = dt4Var.c;
                if (tu4Var != null) {
                    tu4Var.invoke();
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
            dt4 dt4Var2 = this.j;
            dt4Var2.a = z;
            tu4 tu4Var2 = dt4Var2.c;
            if (tu4Var2 != null) {
                tu4Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (is4 is4Var : this.c.u()) {
            if (is4Var != null) {
                is4Var.onConfigurationChanged(configuration);
                if (z) {
                    is4Var.M.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        boolean z;
        if (this.v >= 1) {
            for (is4 is4Var : this.c.u()) {
                if (is4Var != null) {
                    if (!is4Var.R) {
                        z = is4Var.M.j();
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
        for (is4 is4Var : this.c.u()) {
            if (is4Var != null && N(is4Var)) {
                if (!is4Var.R) {
                    z = is4Var.M.k();
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(is4Var);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                is4 is4Var2 = (is4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(is4Var2)) {
                    is4Var2.getClass();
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
        ks4 ks4Var = this.w;
        ofa ofaVar = this.c;
        if (ks4Var != null) {
            z = ((ot4) ofaVar.d).f;
        } else {
            Context context = ks4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z) {
            for (ke0 ke0Var : this.l.values()) {
                ArrayList arrayList = ke0Var.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ot4) ofaVar.d).d((String) obj, false);
                }
            }
        }
        u(-1);
        ks4 ks4Var2 = this.w;
        if (ks4Var2 != null) {
            ks4Var2.e.E.remove(this.r);
        }
        ks4 ks4Var3 = this.w;
        if (ks4Var3 != null) {
            ks4Var3.e.y.remove(this.q);
        }
        ks4 ks4Var4 = this.w;
        if (ks4Var4 != null) {
            ks4Var4.e.G.remove(this.s);
        }
        ks4 ks4Var5 = this.w;
        if (ks4Var5 != null) {
            ks4Var5.e.H.remove(this.t);
        }
        ks4 ks4Var6 = this.w;
        if (ks4Var6 != null && this.y == null) {
            oo3 oo3Var = ks4Var6.e.c;
            et4 et4Var = this.u;
            ((CopyOnWriteArrayList) oo3Var.c).remove(et4Var);
            if (((HashMap) oo3Var.d).remove(et4Var) == null) {
                ((Runnable) oo3Var.b).run();
            } else {
                ucc.d();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it = this.j.b.iterator();
            while (it.hasNext()) {
                ((tb1) it.next()).cancel();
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
        for (is4 is4Var : this.c.u()) {
            if (is4Var != null) {
                is4Var.V = true;
                if (z) {
                    is4Var.M.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (is4 is4Var : this.c.u()) {
            if (is4Var != null && z) {
                is4Var.M.n(true);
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
            is4 is4Var = (is4) obj;
            if (is4Var != null) {
                is4Var.u();
                is4Var.M.o();
            }
        }
    }

    public final boolean p() {
        boolean z;
        if (this.v >= 1) {
            for (is4 is4Var : this.c.u()) {
                if (is4Var != null) {
                    if (!is4Var.R) {
                        z = is4Var.M.p();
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
            for (is4 is4Var : this.c.u()) {
                if (is4Var != null && !is4Var.R) {
                    is4Var.M.q();
                }
            }
        }
    }

    public final void r(is4 is4Var) {
        if (is4Var != null) {
            if (is4Var == this.c.o(is4Var.e)) {
                is4Var.K.getClass();
                boolean O = O(is4Var);
                Boolean bool = is4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    is4Var.s = Boolean.valueOf(O);
                    mt4 mt4Var = is4Var.M;
                    mt4Var.h0();
                    mt4Var.r(mt4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (is4 is4Var : this.c.u()) {
            if (is4Var != null && z) {
                is4Var.M.s(true);
            }
        }
    }

    public final boolean t() {
        boolean z;
        if (this.v < 1) {
            return false;
        }
        boolean z2 = false;
        for (is4 is4Var : this.c.u()) {
            if (is4Var != null && N(is4Var)) {
                if (!is4Var.R) {
                    z = is4Var.M.t();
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
        is4 is4Var = this.y;
        if (is4Var != null) {
            sb.append(is4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            ks4 ks4Var = this.w;
            if (ks4Var != null) {
                sb.append(ks4Var.getClass().getSimpleName());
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
            for (yt4 yt4Var : ((HashMap) this.c.b).values()) {
                if (yt4Var != null) {
                    yt4Var.e = i;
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
        String p = tg4.p(str, "    ");
        ofa ofaVar = this.c;
        ArrayList arrayList = (ArrayList) ofaVar.a;
        String p2 = tg4.p(str, "    ");
        HashMap hashMap = (HashMap) ofaVar.b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (yt4 yt4Var : hashMap.values()) {
                printWriter.print(str);
                if (yt4Var != null) {
                    is4 is4Var = yt4Var.c;
                    printWriter.println(is4Var);
                    is4Var.i(p2, fileDescriptor, printWriter, strArr);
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
                printWriter.println(((is4) arrayList.get(i)).toString());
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
                printWriter.println(((is4) this.e.get(i2)).toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                ie0 ie0Var = (ie0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(ie0Var.toString());
                ie0Var.g(p, printWriter, true);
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
                    printWriter.println((it4) this.a.get(i4));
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

    public final void y(it4 it4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    xob.c("FragmentManager has been destroyed");
                    return;
                } else {
                    xob.c("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (P()) {
                xob.c("Can not perform this action after onSaveInstanceState");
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
            this.a.add(it4Var);
            Z();
        }
    }

    public final void z(boolean z) {
        if (!this.b) {
            if (this.w == null) {
                if (this.J) {
                    xob.c("FragmentManager has been destroyed");
                    return;
                } else {
                    xob.c("FragmentManager has not been attached to a host.");
                    return;
                }
            } else if (Looper.myLooper() == this.w.c.getLooper()) {
                if (!z && P()) {
                    xob.c("Can not perform this action after onSaveInstanceState");
                    return;
                } else if (this.L == null) {
                    this.L = new ArrayList();
                    this.M = new ArrayList();
                    return;
                } else {
                    return;
                }
            } else {
                xob.c("Must be called from main thread of fragment host");
                return;
            }
        }
        xob.c("FragmentManager is already executing transactions");
    }
}
