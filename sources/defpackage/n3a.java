package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n3a {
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
    public final j3a n = new j3a(this, (byte) 4);
    public final sp6 p = new sp6();

    public n3a(int i) {
        this.a = i;
        this.b = mk7.w1(i).d4.getBoolean("savedMessagesUnsupported", true);
    }

    public static ArrayList d(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            m3a m3aVar = (m3a) arrayList.get(i);
            if (m3aVar.b) {
                arrayList2.add(Long.valueOf(m3aVar.a));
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
            m3a m3aVar = (m3a) arrayList.get(i);
            if (m3aVar.b) {
                m3aVar.b = false;
                arrayList3.add(m3aVar);
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        arrayList.addAll(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int i2 = 0;
        while (i2 < arrayList.size()) {
            m3a m3aVar2 = (m3a) arrayList.get(i2);
            int indexOf = arrayList2.indexOf(Long.valueOf(m3aVar2.a));
            if (indexOf >= 0) {
                m3aVar2.k = indexOf;
                m3aVar2.b = true;
                arrayList4.add(m3aVar2);
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        Collections.sort(arrayList, new il7((byte) 29));
        Collections.sort(arrayList4, new k3a((byte) 0));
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
            cn7 c0 = cn7.c0(i);
            c0.a.b(new po9(this, c0, (byte) 22));
        }
        this.b = true;
        mk7.w1(i).d4.edit().remove("savedMessagesUnsupported").apply();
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
        long e = t9f.h(this.a).e();
        ArrayList arrayList = this.j;
        if (arrayList.size() == 1 && ((m3a) arrayList.get(0)).a == e) {
            return false;
        }
        return true;
    }

    public final void f(long j, ubf ubfVar) {
        m3a m3aVar;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j;
            if (i < arrayList.size()) {
                m3aVar = (m3a) arrayList.get(i);
                if (m3aVar.a == j) {
                    break;
                }
                i++;
            } else {
                m3aVar = null;
                break;
            }
        }
        if (m3aVar != null && m3aVar.e > 0 && m3aVar.i) {
            if (ubfVar != null) {
                ubfVar.a(Boolean.TRUE);
                return;
            }
            return;
        }
        sp6 sp6Var = this.p;
        ArrayList arrayList2 = (ArrayList) sp6Var.f(j);
        if (arrayList2 != null) {
            if (ubfVar != null) {
                arrayList2.add(ubfVar);
                return;
            }
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        if (ubfVar != null) {
            arrayList3.add(ubfVar);
        }
        sp6Var.k(j, arrayList3);
        ?? tLMethod = new TLMethod();
        int i2 = this.a;
        tLMethod.peer = mk7.w1(i2).n1(j);
        tLMethod.limit = 1;
        tLMethod.hash = 0L;
        tLMethod.offset_id = Integer.MAX_VALUE;
        tLMethod.offset_date = Integer.MAX_VALUE;
        tLMethod.add_offset = -1;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new ww2(this, j, (byte) 5));
    }

    public final void g(boolean z) {
        boolean z2;
        m3a m3aVar;
        long j;
        this.m = z;
        if (!this.d && !this.f && !(z2 = this.k)) {
            boolean z3 = this.l;
            int i = this.a;
            if (!z3) {
                j3a j3aVar = new j3a(this, (byte) 3);
                if (!z2) {
                    this.k = true;
                    long e = t9f.h(i).e();
                    cn7 c0 = cn7.c0(i);
                    c0.a.b(new hb9(this, c0, e, j3aVar, (byte) 2));
                }
            } else if (!z) {
                this.d = true;
                ?? tLMethod = new TLMethod();
                ArrayList arrayList = this.i;
                if (arrayList.isEmpty()) {
                    m3aVar = null;
                } else {
                    m3aVar = (m3a) h50.g(1, arrayList);
                }
                if (m3aVar != null) {
                    tLMethod.offset_id = m3aVar.c;
                    tLMethod.offset_date = m3aVar.c();
                    tLMethod.offset_peer = mk7.w1(i).n1(m3aVar.a);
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
                    m3a m3aVar2 = (m3a) arrayList2.get(i2);
                    long j2 = tLMethod.hash;
                    if (m3aVar2.b) {
                        j = 1;
                    } else {
                        j = 0;
                    }
                    long s = zz6.s(j2, j);
                    tLMethod.hash = s;
                    long s2 = zz6.s(s, Math.abs(m3aVar2.a));
                    tLMethod.hash = s2;
                    long s3 = zz6.s(s2, m3aVar2.c);
                    tLMethod.hash = s3;
                    tLMethod.hash = zz6.s(s3, m3aVar2.c());
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new se7(this, arrayList2, (byte) 22));
            }
        }
    }

    public final void h(rvc rvcVar) {
        boolean z = false;
        if (rvcVar instanceof n0d) {
            n0d n0dVar = (n0d) rvcVar;
            m0c m0cVar = n0dVar.peer;
            if (m0cVar instanceof n0c) {
                long n = gj3.n(((n0c) m0cVar).peer);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(n));
                z = m(arrayList, n0dVar.pinned, false);
            }
        } else if (rvcVar instanceof tzc) {
            tzc tzcVar = (tzc) rvcVar;
            ArrayList arrayList2 = new ArrayList(tzcVar.order.size());
            for (int i = 0; i < tzcVar.order.size(); i++) {
                m0c m0cVar2 = tzcVar.order.get(i);
                if (m0cVar2 instanceof n0c) {
                    arrayList2.add(Long.valueOf(gj3.n(((n0c) m0cVar2).peer)));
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
            if (((m3a) arrayList.get(i2)).a == j) {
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
            if (((m3a) arrayList2.get(i4)).a == j) {
                arrayList2.remove(i4);
                i5++;
                i4--;
            }
            i4++;
        }
        while (true) {
            ArrayList arrayList3 = this.c;
            if (i < arrayList3.size()) {
                if (((m3a) arrayList3.get(i)).a == j) {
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
        j3a j3aVar = this.n;
        nm.r(j3aVar);
        nm.i3(j3aVar, 450L);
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
            m3a m3aVar = (m3a) arrayList.get(i);
            if (m3aVar.b && !hashSet.contains(Long.valueOf(m3aVar.a)) && !m3aVar.d()) {
                arrayList3.add(m3aVar);
                hashSet.add(Long.valueOf(m3aVar.a));
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList2 = this.i;
            if (i2 >= arrayList2.size()) {
                break;
            }
            m3a m3aVar2 = (m3a) arrayList2.get(i2);
            if (m3aVar2.b && !hashSet.contains(Long.valueOf(m3aVar2.a)) && !m3aVar2.d()) {
                arrayList3.add(m3aVar2);
                hashSet.add(Long.valueOf(m3aVar2.a));
            }
            i2++;
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            m3a m3aVar3 = (m3a) arrayList2.get(i3);
            if (!hashSet.contains(Long.valueOf(m3aVar3.a)) && !m3aVar3.d()) {
                arrayList4.add(m3aVar3);
                hashSet.add(Long.valueOf(m3aVar3.a));
            }
        }
        if (!this.f) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                m3a m3aVar4 = (m3a) arrayList.get(i4);
                if (!hashSet.contains(Long.valueOf(m3aVar4.a)) && !m3aVar4.d()) {
                    arrayList4.add(m3aVar4);
                    hashSet.add(Long.valueOf(m3aVar4.a));
                }
            }
        }
        Collections.sort(arrayList4, new k3a((byte) 1));
        arrayList3.addAll(arrayList4);
        int i5 = this.a;
        ex7.f(i5).k(ex7.m3, new Object[0]);
        if (!e() && mk7.w1(i5).V3) {
            mk7.w1(i5).g5(false);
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
        if (t9f.h(i).p()) {
            f = mk7.w1(i).r4.A2.f();
        } else {
            f = mk7.w1(i).r4.z2.f();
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
                tLObject.peer = mk7.w1(i2).n1(longValue);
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
        sp6 sp6Var;
        boolean z;
        ArrayList arrayList3;
        int i;
        boolean z2;
        int intValue;
        int i2 = 0;
        if (arrayList == null) {
            return false;
        }
        sp6 sp6Var2 = new sp6();
        sp6 sp6Var3 = new sp6();
        int i3 = this.a;
        long e = t9f.h(i3).e();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i4);
            long Y1 = dc7.Y1(e, message);
            if (Y1 == e || (message.id >= 0 && (message.send_state == 0 || message.fwd_from == null))) {
                TLRPC.Message message2 = (TLRPC.Message) sp6Var2.f(Y1);
                if (message2 == null || message2.id < message.id) {
                    sp6Var2.k(Y1, message);
                }
                Integer num = (Integer) sp6Var3.f(Y1);
                if (num == null) {
                    intValue = 0;
                } else {
                    intValue = num.intValue();
                }
                sp6Var3.k(Y1, Integer.valueOf(intValue + 1));
            }
        }
        int i5 = 0;
        boolean z3 = false;
        while (i5 < sp6Var2.m()) {
            long j = sp6Var2.j(i5);
            TLRPC.Message message3 = (TLRPC.Message) sp6Var2.n(i5);
            Integer num2 = (Integer) sp6Var3.f(j);
            int i6 = i2;
            while (true) {
                arrayList2 = this.c;
                if (i6 < arrayList2.size()) {
                    m3a m3aVar = (m3a) arrayList2.get(i6);
                    sp6Var = sp6Var2;
                    if (m3aVar.a == j) {
                        int i7 = m3aVar.c;
                        int i8 = message3.id;
                        if (i7 < i8 || (i8 < 0 && message3.date > m3aVar.c())) {
                            if (m3aVar.c < message3.id) {
                                int i9 = 0;
                                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                                    if (((TLRPC.Message) arrayList.get(i10)).id > m3aVar.c) {
                                        i9++;
                                    }
                                }
                                m3aVar.e += i9;
                            }
                            dc7 dc7Var = new dc7(i3, message3, false, false);
                            m3aVar.d = dc7Var;
                            m3aVar.c = dc7Var.j1();
                            z3 = true;
                        }
                        int i11 = m3aVar.e;
                        if (num2 != null) {
                            i11 = Math.max(num2.intValue(), i11);
                        }
                        num2 = Integer.valueOf(i11);
                        z = true;
                    } else {
                        i6++;
                        sp6Var2 = sp6Var;
                    }
                } else {
                    sp6Var = sp6Var2;
                    z = false;
                    break;
                }
            }
            if (!z) {
                m3a a = m3a.a(i3, message3);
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
                    m3a m3aVar2 = (m3a) arrayList3.get(i12);
                    if (m3aVar2.a == j) {
                        int i13 = m3aVar2.c;
                        int i14 = message3.id;
                        if (i13 >= i14 && (i14 >= 0 || message3.date <= m3aVar2.c())) {
                            i = 0;
                        } else {
                            if (m3aVar2.c < message3.id) {
                                int i15 = 0;
                                for (int i16 = 0; i16 < arrayList.size(); i16++) {
                                    if (((TLRPC.Message) arrayList.get(i16)).id > m3aVar2.c) {
                                        i15++;
                                    }
                                }
                                m3aVar2.e += i15;
                            }
                            i = 0;
                            dc7 dc7Var2 = new dc7(i3, message3, false, false);
                            m3aVar2.d = dc7Var2;
                            m3aVar2.c = dc7Var2.j1();
                            z3 = true;
                        }
                        int i17 = m3aVar2.e;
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
                m3a a2 = m3a.a(i3, message3);
                if (num2 != null) {
                    a2.e = num2.intValue();
                }
                arrayList3.add(a2);
                z3 = true;
            }
            i5++;
            i2 = i;
            sp6Var2 = sp6Var;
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
            m3a m3aVar = (m3a) arrayList.get(i2);
            if (m3aVar.a == j) {
                if (m3aVar.e != i || (!m3aVar.i && z)) {
                    m3aVar.e = i;
                    m3aVar.i = true;
                    return true;
                }
            } else {
                i2++;
            }
        }
        return false;
    }
}
