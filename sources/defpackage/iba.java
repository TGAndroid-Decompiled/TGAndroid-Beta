package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class iba {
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
    public final gba n = new gba(this, (byte) 4);
    public final fv6 p = new fv6();

    public iba(int i) {
        this.a = i;
        this.b = kq7.w1(i).d4.getBoolean("savedMessagesUnsupported", true);
    }

    public static ArrayList d(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            hba hbaVar = (hba) arrayList.get(i);
            if (hbaVar.b) {
                arrayList2.add(Long.valueOf(hbaVar.a));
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
            hba hbaVar = (hba) arrayList.get(i);
            if (hbaVar.b) {
                hbaVar.b = false;
                arrayList3.add(hbaVar);
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        arrayList.addAll(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int i2 = 0;
        while (i2 < arrayList.size()) {
            hba hbaVar2 = (hba) arrayList.get(i2);
            int indexOf = arrayList2.indexOf(Long.valueOf(hbaVar2.a));
            if (indexOf >= 0) {
                hbaVar2.k = indexOf;
                hbaVar2.b = true;
                arrayList4.add(hbaVar2);
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        Collections.sort(arrayList, new sv7((byte) 25));
        Collections.sort(arrayList4, new sv7((byte) 26));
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
            at7 b0 = at7.b0(i);
            b0.a.b(new wy9(this, b0, (byte) 20));
        }
        this.b = true;
        kq7.w1(i).d4.edit().remove("savedMessagesUnsupported").apply();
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
        long e = mfe.h(this.a).e();
        ArrayList arrayList = this.j;
        if (arrayList.size() == 1 && ((hba) arrayList.get(0)).a == e) {
            return false;
        }
        return true;
    }

    public final void f(long j, qhe qheVar) {
        hba hbaVar;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j;
            if (i < arrayList.size()) {
                hbaVar = (hba) arrayList.get(i);
                if (hbaVar.a == j) {
                    break;
                }
                i++;
            } else {
                hbaVar = null;
                break;
            }
        }
        if (hbaVar != null && hbaVar.e > 0 && hbaVar.i) {
            if (qheVar != null) {
                qheVar.a(Boolean.TRUE);
                return;
            }
            return;
        }
        fv6 fv6Var = this.p;
        ArrayList arrayList2 = (ArrayList) fv6Var.f(j);
        if (arrayList2 != null) {
            if (qheVar != null) {
                arrayList2.add(qheVar);
                return;
            }
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        if (qheVar != null) {
            arrayList3.add(qheVar);
        }
        fv6Var.k(j, arrayList3);
        ?? tLMethod = new TLMethod();
        int i2 = this.a;
        tLMethod.peer = kq7.w1(i2).n1(j);
        tLMethod.limit = 1;
        tLMethod.hash = 0L;
        tLMethod.offset_id = Integer.MAX_VALUE;
        tLMethod.offset_date = Integer.MAX_VALUE;
        tLMethod.add_offset = -1;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new pz2(this, j, (byte) 3));
    }

    public final void g(boolean z) {
        boolean z2;
        hba hbaVar;
        long j;
        this.m = z;
        if (!this.d && !this.f && !(z2 = this.k)) {
            boolean z3 = this.l;
            int i = this.a;
            if (!z3) {
                gba gbaVar = new gba(this, (byte) 3);
                if (!z2) {
                    this.k = true;
                    long e = mfe.h(i).e();
                    at7 b0 = at7.b0(i);
                    b0.a.b(new ni9(this, b0, e, gbaVar, (byte) 2));
                }
            } else if (!z) {
                this.d = true;
                ?? tLMethod = new TLMethod();
                ArrayList arrayList = this.i;
                if (arrayList.isEmpty()) {
                    hbaVar = null;
                } else {
                    hbaVar = (hba) w50.g(1, arrayList);
                }
                if (hbaVar != null) {
                    tLMethod.offset_id = hbaVar.c;
                    tLMethod.offset_date = hbaVar.c();
                    tLMethod.offset_peer = kq7.w1(i).n1(hbaVar.a);
                } else {
                    tLMethod.offset_id = Integer.MAX_VALUE;
                    tLMethod.offset_date = 0;
                    tLMethod.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
                tLMethod.limit = 20;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                ArrayList arrayList3 = this.j;
                arrayList2.addAll(arrayList3.subList(Math.min(size, arrayList3.size()), Math.min(arrayList.size() + tLMethod.limit, arrayList3.size())));
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    hba hbaVar2 = (hba) arrayList2.get(i2);
                    long j2 = tLMethod.hash;
                    if (hbaVar2.b) {
                        j = 1;
                    } else {
                        j = 0;
                    }
                    long s = q57.s(j2, j);
                    tLMethod.hash = s;
                    long s2 = q57.s(s, Math.abs(hbaVar2.a));
                    tLMethod.hash = s2;
                    long s3 = q57.s(s2, hbaVar2.c);
                    tLMethod.hash = s3;
                    tLMethod.hash = q57.s(s3, hbaVar2.c());
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new pk7(this, arrayList2, (byte) 22));
            }
        }
    }

    public final void h(x9c x9cVar) {
        boolean z = false;
        if (x9cVar instanceof sec) {
            sec secVar = (sec) x9cVar;
            TLRPC.DialogPeer dialogPeer = secVar.peer;
            if (dialogPeer instanceof TLRPC.TL_dialogPeer) {
                long n = dm3.n(((TLRPC.TL_dialogPeer) dialogPeer).peer);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(n));
                z = m(arrayList, secVar.pinned, false);
            }
        } else if (x9cVar instanceof ydc) {
            ydc ydcVar = (ydc) x9cVar;
            ArrayList arrayList2 = new ArrayList(ydcVar.order.size());
            for (int i = 0; i < ydcVar.order.size(); i++) {
                TLRPC.DialogPeer dialogPeer2 = ydcVar.order.get(i);
                if (dialogPeer2 instanceof TLRPC.TL_dialogPeer) {
                    arrayList2.add(Long.valueOf(dm3.n(((TLRPC.TL_dialogPeer) dialogPeer2).peer)));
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
            if (((hba) arrayList.get(i2)).a == j) {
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
            if (((hba) arrayList2.get(i4)).a == j) {
                arrayList2.remove(i4);
                i5++;
                i4--;
            }
            i4++;
        }
        while (true) {
            ArrayList arrayList3 = this.c;
            if (i < arrayList3.size()) {
                if (((hba) arrayList3.get(i)).a == j) {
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
        gba gbaVar = this.n;
        an.r(gbaVar);
        an.i3(gbaVar, 450L);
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
            hba hbaVar = (hba) arrayList.get(i);
            if (hbaVar.b && !hashSet.contains(Long.valueOf(hbaVar.a)) && !hbaVar.d()) {
                arrayList3.add(hbaVar);
                hashSet.add(Long.valueOf(hbaVar.a));
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList2 = this.i;
            if (i2 >= arrayList2.size()) {
                break;
            }
            hba hbaVar2 = (hba) arrayList2.get(i2);
            if (hbaVar2.b && !hashSet.contains(Long.valueOf(hbaVar2.a)) && !hbaVar2.d()) {
                arrayList3.add(hbaVar2);
                hashSet.add(Long.valueOf(hbaVar2.a));
            }
            i2++;
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            hba hbaVar3 = (hba) arrayList2.get(i3);
            if (!hashSet.contains(Long.valueOf(hbaVar3.a)) && !hbaVar3.d()) {
                arrayList4.add(hbaVar3);
                hashSet.add(Long.valueOf(hbaVar3.a));
            }
        }
        if (!this.f) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                hba hbaVar4 = (hba) arrayList.get(i4);
                if (!hashSet.contains(Long.valueOf(hbaVar4.a)) && !hbaVar4.d()) {
                    arrayList4.add(hbaVar4);
                    hashSet.add(Long.valueOf(hbaVar4.a));
                }
            }
        }
        Collections.sort(arrayList4, new sv7((byte) 27));
        arrayList3.addAll(arrayList4);
        int i5 = this.a;
        e38.f(i5).k(e38.m3, new Object[0]);
        if (!e() && kq7.w1(i5).V3) {
            kq7.w1(i5).i5(false);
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
        if (mfe.h(i).p()) {
            f = kq7.w1(i).r4.z2.f();
        } else {
            f = kq7.w1(i).r4.y2.f();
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
                tLObject.peer = kq7.w1(i2).n1(longValue);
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
        fv6 fv6Var;
        boolean z;
        ArrayList arrayList3;
        int i;
        boolean z2;
        int intValue;
        int i2 = 0;
        if (arrayList == null) {
            return false;
        }
        fv6 fv6Var2 = new fv6();
        fv6 fv6Var3 = new fv6();
        int i3 = this.a;
        long e = mfe.h(i3).e();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i4);
            long X1 = vh7.X1(e, message);
            if (X1 == e || (message.id >= 0 && (message.send_state == 0 || message.fwd_from == null))) {
                TLRPC.Message message2 = (TLRPC.Message) fv6Var2.f(X1);
                if (message2 == null || message2.id < message.id) {
                    fv6Var2.k(X1, message);
                }
                Integer num = (Integer) fv6Var3.f(X1);
                if (num == null) {
                    intValue = 0;
                } else {
                    intValue = num.intValue();
                }
                fv6Var3.k(X1, Integer.valueOf(intValue + 1));
            }
        }
        int i5 = 0;
        boolean z3 = false;
        while (i5 < fv6Var2.m()) {
            long j = fv6Var2.j(i5);
            TLRPC.Message message3 = (TLRPC.Message) fv6Var2.n(i5);
            Integer num2 = (Integer) fv6Var3.f(j);
            int i6 = i2;
            while (true) {
                arrayList2 = this.c;
                if (i6 < arrayList2.size()) {
                    hba hbaVar = (hba) arrayList2.get(i6);
                    fv6Var = fv6Var2;
                    if (hbaVar.a == j) {
                        int i7 = hbaVar.c;
                        int i8 = message3.id;
                        if (i7 < i8 || (i8 < 0 && message3.date > hbaVar.c())) {
                            if (hbaVar.c < message3.id) {
                                int i9 = 0;
                                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                                    if (((TLRPC.Message) arrayList.get(i10)).id > hbaVar.c) {
                                        i9++;
                                    }
                                }
                                hbaVar.e += i9;
                            }
                            vh7 vh7Var = new vh7(i3, message3, false, false);
                            hbaVar.d = vh7Var;
                            hbaVar.c = vh7Var.i1();
                            z3 = true;
                        }
                        int i11 = hbaVar.e;
                        if (num2 != null) {
                            i11 = Math.max(num2.intValue(), i11);
                        }
                        num2 = Integer.valueOf(i11);
                        z = true;
                    } else {
                        i6++;
                        fv6Var2 = fv6Var;
                    }
                } else {
                    fv6Var = fv6Var2;
                    z = false;
                    break;
                }
            }
            if (!z) {
                hba a = hba.a(i3, message3);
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
                    hba hbaVar2 = (hba) arrayList3.get(i12);
                    if (hbaVar2.a == j) {
                        int i13 = hbaVar2.c;
                        int i14 = message3.id;
                        if (i13 >= i14 && (i14 >= 0 || message3.date <= hbaVar2.c())) {
                            i = 0;
                        } else {
                            if (hbaVar2.c < message3.id) {
                                int i15 = 0;
                                for (int i16 = 0; i16 < arrayList.size(); i16++) {
                                    if (((TLRPC.Message) arrayList.get(i16)).id > hbaVar2.c) {
                                        i15++;
                                    }
                                }
                                hbaVar2.e += i15;
                            }
                            i = 0;
                            vh7 vh7Var2 = new vh7(i3, message3, false, false);
                            hbaVar2.d = vh7Var2;
                            hbaVar2.c = vh7Var2.i1();
                            z3 = true;
                        }
                        int i17 = hbaVar2.e;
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
                hba a2 = hba.a(i3, message3);
                if (num2 != null) {
                    a2.e = num2.intValue();
                }
                arrayList3.add(a2);
                z3 = true;
            }
            i5++;
            i2 = i;
            fv6Var2 = fv6Var;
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
            hba hbaVar = (hba) arrayList.get(i2);
            if (hbaVar.a == j) {
                if (hbaVar.e != i || (!hbaVar.i && z)) {
                    hbaVar.e = i;
                    hbaVar.i = true;
                    return true;
                }
            } else {
                i2++;
            }
        }
        return false;
    }
}
