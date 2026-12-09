package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
public final class i83 implements sj4 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final j5 i;
    public final ry6 j;
    public final e49 k;
    public final List l;
    public final cu5 m;

    public i83(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, e49 e49Var, j5 j5Var, ry6 ry6Var, ArrayList arrayList, List list) {
        cu5 q;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.k = e49Var;
        this.i = j5Var;
        this.j = ry6Var;
        this.l = arrayList;
        if (list == null) {
            au5 au5Var = cu5.b;
            q = mh9.e;
        } else {
            q = cu5.q(list);
        }
        this.m = q;
        if (list != null && !list.isEmpty()) {
            Uri uri = ((sh6) nze.b(list)).a;
        }
    }

    @Override
    public final Object a(List list) {
        long j;
        int i;
        long j2;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new glb(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        int i2 = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i2 >= this.l.size()) {
                break;
            }
            glb glbVar = (glb) linkedList.peek();
            glbVar.getClass();
            if (glbVar.a != i2) {
                long c = c(i2);
                if (c != -9223372036854775807L) {
                    j3 += c;
                }
            } else {
                pe8 b = b(i2);
                List list2 = b.c;
                glb glbVar2 = (glb) linkedList.poll();
                glbVar2.getClass();
                int i3 = glbVar2.a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i4 = glbVar2.b;
                    ha haVar = (ha) list2.get(i4);
                    List list3 = haVar.c;
                    ArrayList arrayList3 = new ArrayList();
                    while (true) {
                        arrayList3.add((ak9) list3.get(glbVar2.c));
                        glbVar2 = (glb) linkedList.poll();
                        glbVar2.getClass();
                        i = glbVar2.a;
                        j2 = j3;
                        if (i != i3 || glbVar2.b != i4) {
                            break;
                        }
                        j3 = j2;
                    }
                    arrayList2.add(new ha(haVar.a, haVar.b, arrayList3, haVar.d, haVar.e, haVar.f));
                    if (i != i3) {
                        break;
                    }
                    j3 = j2;
                }
                linkedList.addFirst(glbVar2);
                arrayList.add(new pe8(b.a, b.b - j2, arrayList2, b.d));
                j3 = j2;
            }
            i2++;
        }
        long j4 = j3;
        long j5 = this.b;
        if (j5 != -9223372036854775807L) {
            j = j5 - j4;
        }
        return new i83(this.a, j, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.j, arrayList, this.m);
    }

    public final pe8 b(int i) {
        return (pe8) this.l.get(i);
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
            j2 = ((pe8) list.get(i)).b;
        } else {
            j = ((pe8) list.get(i + 1)).b;
            j2 = ((pe8) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return wkc.T(c(i));
    }
}
