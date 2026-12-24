package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
public final class p83 implements dk4 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final oh3 i;
    public final i07 j;
    public final v69 k;
    public final List l;
    public final lv5 m;

    public p83(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, v69 v69Var, oh3 oh3Var, i07 i07Var, ArrayList arrayList, List list) {
        lv5 q;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.k = v69Var;
        this.i = oh3Var;
        this.j = i07Var;
        this.l = arrayList;
        if (list == null) {
            jv5 jv5Var = lv5.b;
            q = gk9.e;
        } else {
            q = lv5.q(list);
        }
        this.m = q;
        if (list != null && !list.isEmpty()) {
            Uri uri = ((ej6) s4f.b(list)).a;
        }
    }

    @Override
    public final Object a(List list) {
        long j;
        int i;
        long j2;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new xob(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        int i2 = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i2 >= this.l.size()) {
                break;
            }
            xob xobVar = (xob) linkedList.peek();
            xobVar.getClass();
            if (xobVar.a != i2) {
                long c = c(i2);
                if (c != -9223372036854775807L) {
                    j3 += c;
                }
            } else {
                ch8 b = b(i2);
                List list2 = b.c;
                xob xobVar2 = (xob) linkedList.poll();
                xobVar2.getClass();
                int i3 = xobVar2.a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i4 = xobVar2.b;
                    ia iaVar = (ia) list2.get(i4);
                    List list3 = iaVar.c;
                    ArrayList arrayList3 = new ArrayList();
                    while (true) {
                        arrayList3.add((tm9) list3.get(xobVar2.c));
                        xobVar2 = (xob) linkedList.poll();
                        xobVar2.getClass();
                        i = xobVar2.a;
                        j2 = j3;
                        if (i != i3 || xobVar2.b != i4) {
                            break;
                        }
                        j3 = j2;
                    }
                    arrayList2.add(new ia(iaVar.a, iaVar.b, arrayList3, iaVar.d, iaVar.e, iaVar.f));
                    if (i != i3) {
                        break;
                    }
                    j3 = j2;
                }
                linkedList.addFirst(xobVar2);
                arrayList.add(new ch8(b.a, b.b - j2, arrayList2, b.d));
                j3 = j2;
            }
            i2++;
        }
        long j4 = j3;
        long j5 = this.b;
        if (j5 != -9223372036854775807L) {
            j = j5 - j4;
        }
        return new p83(this.a, j, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.j, arrayList, this.m);
    }

    public final ch8 b(int i) {
        return (ch8) this.l.get(i);
    }

    public final long c(int i) {
        long j;
        long j2;
        List list = this.l;
        if (i == list.size() - 1) {
            j = this.b;
            if (j == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j2 = ((ch8) list.get(i)).b;
        } else {
            j = ((ch8) list.get(i + 1)).b;
            j2 = ((ch8) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return spc.T(c(i));
    }
}
