package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
public final class a83 implements dl4 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final i5 i;
    public final n07 j;
    public final c69 k;
    public final List l;
    public final fv5 m;

    public a83(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, c69 c69Var, i5 i5Var, n07 n07Var, ArrayList arrayList, List list) {
        fv5 q;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.k = c69Var;
        this.i = i5Var;
        this.j = n07Var;
        this.l = arrayList;
        if (list == null) {
            yr4 yr4Var = fv5.b;
            q = gj9.e;
        } else {
            q = fv5.q(list);
        }
        this.m = q;
        if (list != null && !list.isEmpty()) {
            Uri uri = ((nj6) gth.c(list)).a;
        }
    }

    @Override
    public final Object a(List list) {
        long j;
        int i;
        long j2;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new smb(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        int i2 = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i2 >= this.l.size()) {
                break;
            }
            smb smbVar = (smb) linkedList.peek();
            smbVar.getClass();
            if (smbVar.a != i2) {
                long c = c(i2);
                if (c != -9223372036854775807L) {
                    j3 += c;
                }
            } else {
                ah8 b = b(i2);
                List list2 = b.c;
                smb smbVar2 = (smb) linkedList.poll();
                smbVar2.getClass();
                int i3 = smbVar2.a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i4 = smbVar2.b;
                    ga gaVar = (ga) list2.get(i4);
                    List list3 = gaVar.c;
                    ArrayList arrayList3 = new ArrayList();
                    while (true) {
                        arrayList3.add((tl9) list3.get(smbVar2.c));
                        smbVar2 = (smb) linkedList.poll();
                        smbVar2.getClass();
                        i = smbVar2.a;
                        j2 = j3;
                        if (i != i3 || smbVar2.b != i4) {
                            break;
                        }
                        j3 = j2;
                    }
                    arrayList2.add(new ga(gaVar.a, gaVar.b, arrayList3, gaVar.d, gaVar.e, gaVar.f));
                    if (i != i3) {
                        break;
                    }
                    j3 = j2;
                }
                linkedList.addFirst(smbVar2);
                arrayList.add(new ah8(b.a, b.b - j2, arrayList2, b.d));
                j3 = j2;
            }
            i2++;
        }
        long j4 = j3;
        long j5 = this.b;
        if (j5 != -9223372036854775807L) {
            j = j5 - j4;
        }
        return new a83(this.a, j, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.j, arrayList, this.m);
    }

    public final ah8 b(int i) {
        return (ah8) this.l.get(i);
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
            j2 = ((ah8) list.get(i)).b;
        } else {
            j = ((ah8) list.get(i + 1)).b;
            j2 = ((ah8) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return lbf.X(c(i));
    }
}
