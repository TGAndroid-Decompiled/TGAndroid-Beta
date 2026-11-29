package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
public final class h73 implements lh4 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final f23 i;
    public final wu6 j;
    public final iy8 k;
    public final List l;
    public final kq5 m;

    public h73(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, iy8 iy8Var, f23 f23Var, wu6 wu6Var, ArrayList arrayList, List list) {
        kq5 q;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.k = iy8Var;
        this.i = f23Var;
        this.j = wu6Var;
        this.l = arrayList;
        if (list == null) {
            iq5 iq5Var = kq5.b;
            q = bc9.e;
        } else {
            q = kq5.q(list);
        }
        this.m = q;
        if (list != null && !list.isEmpty()) {
            Uri uri = ((vd6) nte.b(list)).a;
        }
    }

    @Override
    public final Object a(List list) {
        long j;
        int i;
        long j2;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new sfb(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        int i2 = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i2 >= this.l.size()) {
                break;
            }
            sfb sfbVar = (sfb) linkedList.peek();
            sfbVar.getClass();
            if (sfbVar.a != i2) {
                long c = c(i2);
                if (c != -9223372036854775807L) {
                    j3 += c;
                }
            } else {
                e98 b = b(i2);
                List list2 = b.c;
                sfb sfbVar2 = (sfb) linkedList.poll();
                sfbVar2.getClass();
                int i3 = sfbVar2.a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i4 = sfbVar2.b;
                    fa faVar = (fa) list2.get(i4);
                    List list3 = faVar.c;
                    ArrayList arrayList3 = new ArrayList();
                    while (true) {
                        arrayList3.add((oe9) list3.get(sfbVar2.c));
                        sfbVar2 = (sfb) linkedList.poll();
                        sfbVar2.getClass();
                        i = sfbVar2.a;
                        j2 = j3;
                        if (i != i3 || sfbVar2.b != i4) {
                            break;
                        }
                        j3 = j2;
                    }
                    arrayList2.add(new fa(faVar.a, faVar.b, arrayList3, faVar.d, faVar.e, faVar.f));
                    if (i != i3) {
                        break;
                    }
                    j3 = j2;
                }
                linkedList.addFirst(sfbVar2);
                arrayList.add(new e98(b.a, b.b - j2, arrayList2, b.d));
                j3 = j2;
            }
            i2++;
        }
        long j4 = j3;
        long j5 = this.b;
        if (j5 != -9223372036854775807L) {
            j = j5 - j4;
        }
        return new h73(this.a, j, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.j, arrayList, this.m);
    }

    public final e98 b(int i) {
        return (e98) this.l.get(i);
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
            j2 = ((e98) list.get(i)).b;
        } else {
            j = ((e98) list.get(i + 1)).b;
            j2 = ((e98) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return ifc.T(c(i));
    }
}
