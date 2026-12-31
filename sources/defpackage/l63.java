package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
public final class l63 implements ri4 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final i13 i;
    public final qw6 j;
    public final v09 k;
    public final List l;
    public final vr5 m;

    public l63(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, v09 v09Var, i13 i13Var, qw6 qw6Var, ArrayList arrayList, List list) {
        vr5 q;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.k = v09Var;
        this.i = i13Var;
        this.j = qw6Var;
        this.l = arrayList;
        if (list == null) {
            mp4 mp4Var = vr5.b;
            q = wd9.e;
        } else {
            q = vr5.q(list);
        }
        this.m = q;
        if (list != null && !list.isEmpty()) {
            Uri uri = ((zf6) m1i.c(list)).a;
        }
    }

    @Override
    public final Object a(List list) {
        long j;
        int i;
        long j2;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new jfb(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        int i2 = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i2 >= this.l.size()) {
                break;
            }
            jfb jfbVar = (jfb) linkedList.peek();
            jfbVar.getClass();
            if (jfbVar.a != i2) {
                long c = c(i2);
                if (c != -9223372036854775807L) {
                    j3 += c;
                }
            } else {
                ec8 b = b(i2);
                List list2 = b.c;
                jfb jfbVar2 = (jfb) linkedList.poll();
                jfbVar2.getClass();
                int i3 = jfbVar2.a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i4 = jfbVar2.b;
                    ia iaVar = (ia) list2.get(i4);
                    List list3 = iaVar.c;
                    ArrayList arrayList3 = new ArrayList();
                    while (true) {
                        arrayList3.add((ig9) list3.get(jfbVar2.c));
                        jfbVar2 = (jfb) linkedList.poll();
                        jfbVar2.getClass();
                        i = jfbVar2.a;
                        j2 = j3;
                        if (i != i3 || jfbVar2.b != i4) {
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
                linkedList.addFirst(jfbVar2);
                arrayList.add(new ec8(b.a, b.b - j2, arrayList2, b.d));
                j3 = j2;
            }
            i2++;
        }
        long j4 = j3;
        long j5 = this.b;
        if (j5 != -9223372036854775807L) {
            j = j5 - j4;
        }
        return new l63(this.a, j, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.j, arrayList, this.m);
    }

    public final ec8 b(int i) {
        return (ec8) this.l.get(i);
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
            j2 = ((ec8) list.get(i)).b;
        } else {
            j = ((ec8) list.get(i + 1)).b;
            j2 = ((ec8) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return pjf.X(c(i));
    }
}
