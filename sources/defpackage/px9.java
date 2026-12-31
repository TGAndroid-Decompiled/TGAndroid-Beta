package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class px9 {
    public final int a;
    public boolean b;
    public boolean d;
    public boolean e;
    public boolean f;
    public int g;
    public int h;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean o;
    public final ArrayList c = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final lx9 n = new lx9(this, (byte) 4);
    public final bm6 p = new bm6();

    public px9(int i) {
        this.a = i;
        this.b = gg7.w1(i).d4.getBoolean("savedMessagesUnsupported", true);
    }

    public static ArrayList d(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            ox9 ox9Var = (ox9) arrayList.get(i);
            if (ox9Var.b) {
                arrayList2.add(Long.valueOf(ox9Var.a));
            }
        }
        return arrayList2;
    }

    public static boolean j(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.size() == arrayList2.size()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (Objects.equals(arrayList.get(i), arrayList2.get(i))) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean n(ArrayList arrayList, ArrayList arrayList2) {
        if (j(arrayList2, d(arrayList))) {
            return false;
        }
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        while (i < arrayList.size()) {
            ox9 ox9Var = (ox9) arrayList.get(i);
            if (ox9Var.b) {
                ox9Var.b = false;
                arrayList3.add(ox9Var);
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        arrayList.addAll(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int i2 = 0;
        while (i2 < arrayList.size()) {
            ox9 ox9Var2 = (ox9) arrayList.get(i2);
            int indexOf = arrayList2.indexOf(Long.valueOf(ox9Var2.a));
            if (indexOf >= 0) {
                ox9Var2.k = indexOf;
                ox9Var2.b = true;
                arrayList4.add(ox9Var2);
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        Collections.sort(arrayList, new eh7((byte) 29));
        Collections.sort(arrayList4, new mx9((byte) 0));
        arrayList.addAll(0, arrayList4);
        return true;
    }

    public final void a() {
        this.c.clear();
        this.i.clear();
        this.e = false;
        this.g = 0;
        this.h = 0;
        this.f = false;
        this.l = true;
        boolean z = this.o;
        int i = this.a;
        if (!z) {
            this.o = true;
            wi7 c0 = wi7.c0(i);
            c0.a.b(new cj9(this, c0, (byte) 22));
        }
        this.b = true;
        gg7.w1(i).d4.edit().remove("savedMessagesUnsupported").apply();
    }

    public final void b() {
        this.g = 0;
        this.j.clear();
        this.i.clear();
        this.c.clear();
        k();
    }

    public final int c() {
        if (this.f) {
            return this.j.size();
        }
        if (this.e) {
            return this.g - this.h;
        }
        return this.c.size();
    }

    public final boolean e() {
        if (c() <= 0) {
            return false;
        }
        long e = zhf.h(this.a).e();
        ArrayList arrayList = this.j;
        if (arrayList.size() == 1 && ((ox9) arrayList.get(0)).a == e) {
            return false;
        }
        return true;
    }

    public final void f(long j, yjf yjfVar) {
        ox9 ox9Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j;
            if (i < arrayList.size()) {
                ox9Var = (ox9) arrayList.get(i);
                if (ox9Var.a == j) {
                    break;
                }
                i++;
            } else {
                ox9Var = null;
                break;
            }
        }
        if (ox9Var != null && ox9Var.e > 0 && ox9Var.i) {
            if (yjfVar != null) {
                yjfVar.a(Boolean.TRUE);
                return;
            }
            return;
        }
        bm6 bm6Var = this.p;
        ArrayList arrayList2 = (ArrayList) bm6Var.f(j);
        if (arrayList2 != null) {
            if (yjfVar != null) {
                arrayList2.add(yjfVar);
                return;
            }
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        if (yjfVar != null) {
            arrayList3.add(yjfVar);
        }
        bm6Var.k(j, arrayList3);
        ?? tLMethod = new TLMethod();
        int i2 = this.a;
        tLMethod.peer = gg7.w1(i2).n1(j);
        tLMethod.limit = 1;
        tLMethod.hash = 0L;
        tLMethod.offset_id = Integer.MAX_VALUE;
        tLMethod.offset_date = Integer.MAX_VALUE;
        tLMethod.add_offset = -1;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new hv2(this, j, (byte) 5));
    }

    public final void g(boolean z) {
        boolean z2;
        ox9 ox9Var;
        long j;
        this.m = z;
        if (!this.d && !this.f && !(z2 = this.k)) {
            boolean z3 = this.l;
            int i = this.a;
            if (!z3) {
                lx9 lx9Var = new lx9(this, (byte) 3);
                if (!z2) {
                    this.k = true;
                    long e = zhf.h(i).e();
                    wi7 c0 = wi7.c0(i);
                    c0.a.b(new a69(this, c0, e, lx9Var, (byte) 2));
                }
            } else if (!z) {
                this.d = true;
                ?? tLMethod = new TLMethod();
                ArrayList arrayList = this.i;
                if (arrayList.isEmpty()) {
                    ox9Var = null;
                } else {
                    ox9Var = (ox9) c50.g(1, arrayList);
                }
                if (ox9Var != null) {
                    tLMethod.offset_id = ox9Var.c;
                    tLMethod.offset_date = ox9Var.c();
                    tLMethod.offset_peer = gg7.w1(i).n1(ox9Var.a);
                } else {
                    tLMethod.offset_id = Integer.MAX_VALUE;
                    tLMethod.offset_date = 0;
                    tLMethod.offset_peer = new TLObject();
                }
                tLMethod.limit = 20;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                ArrayList arrayList3 = this.j;
                arrayList2.addAll(arrayList3.subList(Math.min(size, arrayList3.size()), Math.min(arrayList.size() + tLMethod.limit, arrayList3.size())));
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ox9 ox9Var2 = (ox9) arrayList2.get(i2);
                    long j2 = tLMethod.hash;
                    if (ox9Var2.b) {
                        j = 1;
                    } else {
                        j = 0;
                    }
                    long s = cw6.s(j2, j);
                    tLMethod.hash = s;
                    long s2 = cw6.s(s, Math.abs(ox9Var2.a));
                    tLMethod.hash = s2;
                    long s3 = cw6.s(s2, ox9Var2.c);
                    tLMethod.hash = s3;
                    tLMethod.hash = cw6.s(s3, ox9Var2.c());
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new pa7(this, arrayList2, (byte) 22));
            }
        }
    }

    public final void h(a2d a2dVar) {
        boolean z = false;
        if (a2dVar instanceof v6d) {
            v6d v6dVar = (v6d) a2dVar;
            avb avbVar = v6dVar.peer;
            if (avbVar instanceof bvb) {
                long n = nth.n(((bvb) avbVar).peer);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(n));
                z = m(arrayList, v6dVar.pinned, false);
            }
        } else if (a2dVar instanceof b6d) {
            b6d b6dVar = (b6d) a2dVar;
            ArrayList arrayList2 = new ArrayList(b6dVar.order.size());
            for (int i = 0; i < b6dVar.order.size(); i++) {
                avb avbVar2 = b6dVar.order.get(i);
                if (avbVar2 instanceof bvb) {
                    arrayList2.add(Long.valueOf(nth.n(((bvb) avbVar2).peer)));
                }
            }
            boolean n2 = n(this.i, arrayList2);
            boolean n3 = n(this.c, arrayList2);
            if (n2 || n3) {
                z = true;
            }
        }
        if (z) {
            k();
        }
    }

    public final int i(long j) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.j;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (((ox9) arrayList.get(i2)).a == j) {
                arrayList.remove(i2);
                i3++;
                i2--;
            }
            i2++;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            ArrayList arrayList2 = this.i;
            if (i4 >= arrayList2.size()) {
                break;
            }
            if (((ox9) arrayList2.get(i4)).a == j) {
                arrayList2.remove(i4);
                i5++;
                i4--;
            }
            i4++;
        }
        while (true) {
            ArrayList arrayList3 = this.c;
            if (i < arrayList3.size()) {
                if (((ox9) arrayList3.get(i)).a == j) {
                    arrayList3.remove(i);
                    i--;
                }
                i++;
            } else {
                return Math.max(i3, i5);
            }
        }
    }

    public final void k() {
        l();
        lx9 lx9Var = this.n;
        pm.r(lx9Var);
        pm.i3(lx9Var, 450L);
    }

    public final void l() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.j;
        arrayList3.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            ox9 ox9Var = (ox9) arrayList.get(i);
            if (ox9Var.b && !hashSet.contains(Long.valueOf(ox9Var.a)) && !ox9Var.d()) {
                arrayList3.add(ox9Var);
                hashSet.add(Long.valueOf(ox9Var.a));
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList2 = this.i;
            if (i2 >= arrayList2.size()) {
                break;
            }
            ox9 ox9Var2 = (ox9) arrayList2.get(i2);
            if (ox9Var2.b && !hashSet.contains(Long.valueOf(ox9Var2.a)) && !ox9Var2.d()) {
                arrayList3.add(ox9Var2);
                hashSet.add(Long.valueOf(ox9Var2.a));
            }
            i2++;
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            ox9 ox9Var3 = (ox9) arrayList2.get(i3);
            if (!hashSet.contains(Long.valueOf(ox9Var3.a)) && !ox9Var3.d()) {
                arrayList4.add(ox9Var3);
                hashSet.add(Long.valueOf(ox9Var3.a));
            }
        }
        if (!this.f) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ox9 ox9Var4 = (ox9) arrayList.get(i4);
                if (!hashSet.contains(Long.valueOf(ox9Var4.a)) && !ox9Var4.d()) {
                    arrayList4.add(ox9Var4);
                    hashSet.add(Long.valueOf(ox9Var4.a));
                }
            }
        }
        Collections.sort(arrayList4, new mx9((byte) 1));
        arrayList3.addAll(arrayList4);
        int i5 = this.a;
        ws7.f(i5).k(ws7.m3, new Object[0]);
        if (!e() && gg7.w1(i5).V3) {
            gg7.w1(i5).g5(false);
        }
    }

    public final boolean m(ArrayList arrayList, boolean z, boolean z2) {
        int f;
        ArrayList d = d(this.j);
        ArrayList arrayList2 = new ArrayList(d);
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Long l = (Long) arrayList.get(size);
            l.getClass();
            if (z) {
                if (!arrayList2.contains(l)) {
                    arrayList2.add(0, l);
                }
            } else {
                arrayList2.remove(l);
            }
        }
        int i = this.a;
        if (zhf.h(i).p()) {
            f = gg7.w1(i).r4.A2.f();
        } else {
            f = gg7.w1(i).r4.z2.f();
        }
        if (arrayList2.size() <= f && !j(d, arrayList2)) {
            if (z2) {
                o(arrayList2);
                return true;
            }
            boolean n = n(this.i, arrayList2);
            boolean n2 = n(this.c, arrayList2);
            if (n || n2) {
                return true;
            }
        }
        return false;
    }

    public final void o(ArrayList arrayList) {
        boolean n = n(this.i, arrayList);
        boolean n2 = n(this.c, arrayList);
        if (!n && !n2) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.order = new ArrayList<>();
        tLMethod.force = true;
        int i = 0;
        while (true) {
            int size = arrayList.size();
            int i2 = this.a;
            if (i < size) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                ?? tLObject = new TLObject();
                tLObject.peer = gg7.w1(i2).n1(longValue);
                tLMethod.order.add(tLObject);
                i++;
            } else {
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, null);
                k();
                return;
            }
        }
    }

    public final boolean p(ArrayList arrayList) {
        ArrayList arrayList2;
        bm6 bm6Var;
        boolean z;
        ArrayList arrayList3;
        int i;
        boolean z2;
        int intValue;
        int i2 = 0;
        if (arrayList == null) {
            return false;
        }
        bm6 bm6Var2 = new bm6();
        bm6 bm6Var3 = new bm6();
        int i3 = this.a;
        long e = zhf.h(i3).e();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            fac facVar = (fac) arrayList.get(i4);
            long Y1 = z77.Y1(e, facVar);
            if (Y1 == e || (facVar.id >= 0 && (facVar.send_state == 0 || facVar.fwd_from == null))) {
                fac facVar2 = (fac) bm6Var2.f(Y1);
                if (facVar2 == null || facVar2.id < facVar.id) {
                    bm6Var2.k(Y1, facVar);
                }
                Integer num = (Integer) bm6Var3.f(Y1);
                if (num == null) {
                    intValue = 0;
                } else {
                    intValue = num.intValue();
                }
                bm6Var3.k(Y1, Integer.valueOf(intValue + 1));
            }
        }
        int i5 = 0;
        boolean z3 = false;
        while (i5 < bm6Var2.m()) {
            long j = bm6Var2.j(i5);
            fac facVar3 = (fac) bm6Var2.n(i5);
            Integer num2 = (Integer) bm6Var3.f(j);
            int i6 = i2;
            while (true) {
                arrayList2 = this.c;
                if (i6 < arrayList2.size()) {
                    ox9 ox9Var = (ox9) arrayList2.get(i6);
                    bm6Var = bm6Var2;
                    if (ox9Var.a == j) {
                        int i7 = ox9Var.c;
                        int i8 = facVar3.id;
                        if (i7 < i8 || (i8 < 0 && facVar3.date > ox9Var.c())) {
                            if (ox9Var.c < facVar3.id) {
                                int i9 = 0;
                                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                                    if (((fac) arrayList.get(i10)).id > ox9Var.c) {
                                        i9++;
                                    }
                                }
                                ox9Var.e += i9;
                            }
                            z77 z77Var = new z77(i3, facVar3, false, false);
                            ox9Var.d = z77Var;
                            ox9Var.c = z77Var.j1();
                            z3 = true;
                        }
                        int i11 = ox9Var.e;
                        if (num2 != null) {
                            i11 = Math.max(num2.intValue(), i11);
                        }
                        num2 = Integer.valueOf(i11);
                        z = true;
                    } else {
                        i6++;
                        bm6Var2 = bm6Var;
                    }
                } else {
                    bm6Var = bm6Var2;
                    z = false;
                    break;
                }
            }
            if (!z) {
                ox9 a = ox9.a(i3, facVar3);
                if (num2 != null) {
                    a.e = num2.intValue();
                }
                arrayList2.add(a);
                z3 = true;
            }
            int i12 = 0;
            while (true) {
                arrayList3 = this.i;
                if (i12 < arrayList3.size()) {
                    ox9 ox9Var2 = (ox9) arrayList3.get(i12);
                    if (ox9Var2.a == j) {
                        int i13 = ox9Var2.c;
                        int i14 = facVar3.id;
                        if (i13 >= i14 && (i14 >= 0 || facVar3.date <= ox9Var2.c())) {
                            i = 0;
                        } else {
                            if (ox9Var2.c < facVar3.id) {
                                int i15 = 0;
                                for (int i16 = 0; i16 < arrayList.size(); i16++) {
                                    if (((fac) arrayList.get(i16)).id > ox9Var2.c) {
                                        i15++;
                                    }
                                }
                                ox9Var2.e += i15;
                            }
                            i = 0;
                            z77 z77Var2 = new z77(i3, facVar3, false, false);
                            ox9Var2.d = z77Var2;
                            ox9Var2.c = z77Var2.j1();
                            z3 = true;
                        }
                        int i17 = ox9Var2.e;
                        if (num2 != null) {
                            i17 = Math.max(num2.intValue(), i17);
                        }
                        num2 = Integer.valueOf(i17);
                        z2 = true;
                    } else {
                        i12++;
                    }
                } else {
                    i = 0;
                    z2 = false;
                    break;
                }
            }
            if (!z2) {
                ox9 a2 = ox9.a(i3, facVar3);
                if (num2 != null) {
                    a2.e = num2.intValue();
                }
                arrayList3.add(a2);
                z3 = true;
            }
            i5++;
            i2 = i;
            bm6Var2 = bm6Var;
        }
        return z3;
    }

    public final boolean q(int i, long j, boolean z) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.j;
            if (i2 >= arrayList.size()) {
                break;
            }
            ox9 ox9Var = (ox9) arrayList.get(i2);
            if (ox9Var.a == j) {
                if (ox9Var.e != i || (!ox9Var.i && z)) {
                    ox9Var.e = i;
                    ox9Var.i = true;
                    return true;
                }
            } else {
                i2++;
            }
        }
        return false;
    }
}
