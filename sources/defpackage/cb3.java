package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
public final class cb3 implements bp4 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final x53 i;
    public final w57 j;
    public final lc9 k;
    public final List l;
    public final x06 m;

    public cb3(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, lc9 lc9Var, x53 x53Var, w57 w57Var, ArrayList arrayList, List list) {
        x06 q;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.k = lc9Var;
        this.i = x53Var;
        this.j = w57Var;
        this.l = arrayList;
        if (list == null) {
            zv4 zv4Var = x06.b;
            q = zp9.e;
        } else {
            q = x06.q(list);
        }
        this.m = q;
        if (list != null && !list.isEmpty()) {
            Uri uri = ((cp6) sdf.c(list)).a;
        }
    }

    @Override
    public final Object a(List list) {
        long j;
        int i;
        long j2;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new uvb(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        int i2 = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i2 >= this.l.size()) {
                break;
            }
            uvb uvbVar = (uvb) linkedList.peek();
            uvbVar.getClass();
            if (uvbVar.a != i2) {
                long c = c(i2);
                if (c != -9223372036854775807L) {
                    j3 += c;
                }
            } else {
                qm8 b = b(i2);
                List list2 = b.c;
                uvb uvbVar2 = (uvb) linkedList.poll();
                uvbVar2.getClass();
                int i3 = uvbVar2.a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i4 = uvbVar2.b;
                    ia iaVar = (ia) list2.get(i4);
                    List list3 = iaVar.c;
                    ArrayList arrayList3 = new ArrayList();
                    while (true) {
                        arrayList3.add((ns9) list3.get(uvbVar2.c));
                        uvbVar2 = (uvb) linkedList.poll();
                        uvbVar2.getClass();
                        i = uvbVar2.a;
                        j2 = j3;
                        if (i != i3 || uvbVar2.b != i4) {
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
                linkedList.addFirst(uvbVar2);
                arrayList.add(new qm8(b.a, b.b - j2, arrayList2, b.d));
                j3 = j2;
            }
            i2++;
        }
        long j4 = j3;
        long j5 = this.b;
        if (j5 != -9223372036854775807L) {
            j = j5 - j4;
        }
        return new cb3(this.a, j, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.j, arrayList, this.m);
    }

    public final qm8 b(int i) {
        return (qm8) this.l.get(i);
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
            j2 = ((qm8) list.get(i)).b;
        } else {
            j = ((qm8) list.get(i + 1)).b;
            j2 = ((qm8) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return swc.X(c(i));
    }
}
