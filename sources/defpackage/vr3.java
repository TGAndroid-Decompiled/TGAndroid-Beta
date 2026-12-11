package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
public final class vr3 {
    public static final LinkedHashSet p = new LinkedHashSet(Arrays.asList(tl0.class, al5.class, xd4.class, qn5.class, svb.class, uc6.class, wu5.class));
    public static final Map q;
    public String a;
    public boolean d;
    public boolean h;
    public final ArrayList i;
    public final gv5 j;
    public final ArrayList k;
    public final sr3 l;
    public final ArrayList n;
    public final LinkedHashSet o;
    public int b = 0;
    public int c = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public final LinkedHashMap m = new LinkedHashMap();

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(tl0.class, new ul0((byte) 0));
        hashMap.put(al5.class, new ul0((byte) 2));
        hashMap.put(xd4.class, new ul0((byte) 1));
        hashMap.put(qn5.class, new ul0((byte) 3));
        hashMap.put(svb.class, new ul0((byte) 8));
        hashMap.put(uc6.class, new ul0((byte) 6));
        hashMap.put(wu5.class, new ul0((byte) 4));
        q = DesugarCollections.unmodifiableMap(hashMap);
    }

    public vr3(ArrayList arrayList, gv5 gv5Var, ArrayList arrayList2) {
        ArrayList arrayList3 = new ArrayList();
        this.n = arrayList3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.o = linkedHashSet;
        this.i = arrayList;
        this.j = gv5Var;
        this.k = arrayList2;
        sr3 sr3Var = new sr3((byte) 0);
        this.l = sr3Var;
        arrayList3.add(sr3Var);
        linkedHashSet.add(sr3Var);
    }

    public final void a(y1 y1Var) {
        while (!h().b(y1Var.e())) {
            e(h());
        }
        h().e().b(y1Var.e());
        this.n.add(y1Var);
        this.o.add(y1Var);
    }

    public final void b(l58 l58Var) {
        bc6 bc6Var = l58Var.b;
        bc6Var.a();
        ArrayList arrayList = bc6Var.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ac6 ac6Var = (ac6) obj;
            k58 k58Var = l58Var.a;
            ac6Var.g();
            uo6 uo6Var = (uo6) k58Var.e;
            ac6Var.e = uo6Var;
            if (uo6Var != null) {
                uo6Var.f = ac6Var;
            }
            ac6Var.f = k58Var;
            k58Var.e = ac6Var;
            uo6 uo6Var2 = (uo6) k58Var.b;
            ac6Var.b = uo6Var2;
            if (((uo6) ac6Var.e) == null) {
                uo6Var2.c = ac6Var;
            }
            String str = ac6Var.g;
            LinkedHashMap linkedHashMap = this.m;
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, ac6Var);
            }
        }
    }

    public final void c() {
        CharSequence subSequence;
        if (this.d) {
            String str = this.a;
            CharSequence subSequence2 = str.subSequence(this.b + 1, str.length());
            int i = 4 - (this.c % 4);
            StringBuilder sb = new StringBuilder(subSequence2.length() + i);
            for (int i2 = 0; i2 < i; i2++) {
                sb.append(' ');
            }
            sb.append(subSequence2);
            subSequence = sb.toString();
        } else {
            String str2 = this.a;
            subSequence = str2.subSequence(this.b, str2.length());
        }
        h().a(subSequence);
    }

    public final void d() {
        char charAt = this.a.charAt(this.b);
        int i = this.b + 1;
        if (charAt == '\t') {
            this.b = i;
            int i2 = this.c;
            this.c = (4 - (i2 % 4)) + i2;
            return;
        }
        this.b = i;
        this.c++;
    }

    public final void e(y1 y1Var) {
        if (h() == y1Var) {
            ah4.v(1, this.n);
        }
        if (y1Var instanceof l58) {
            b((l58) y1Var);
        }
        y1Var.d();
    }

    public final void f(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            e((y1) arrayList.get(size));
        }
    }

    public final void g() {
        int i = this.b;
        int i2 = this.c;
        this.h = true;
        int length = this.a.length();
        while (true) {
            if (i >= length) {
                break;
            }
            char charAt = this.a.charAt(i);
            if (charAt != '\t') {
                if (charAt != ' ') {
                    this.h = false;
                    break;
                } else {
                    i++;
                    i2++;
                }
            } else {
                i++;
                i2 += 4 - (i2 % 4);
            }
        }
        this.e = i;
        this.f = i2;
        this.g = i2 - this.c;
    }

    public final y1 h() {
        return (y1) j10.g(1, this.n);
    }

    public final void i(java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vr3.i(java.lang.String):void");
    }

    public final void j(int i) {
        int i2;
        int i3 = this.f;
        if (i >= i3) {
            this.b = this.e;
            this.c = i3;
        }
        int length = this.a.length();
        while (true) {
            i2 = this.c;
            if (i2 >= i || this.b == length) {
                break;
            }
            d();
        }
        if (i2 > i) {
            this.b--;
            this.c = i;
            this.d = true;
            return;
        }
        this.d = false;
    }

    public final void k(int i) {
        int i2 = this.e;
        if (i >= i2) {
            this.b = i2;
            this.c = this.f;
        }
        int length = this.a.length();
        while (true) {
            int i3 = this.b;
            if (i3 >= i || i3 == length) {
                break;
            }
            d();
        }
        this.d = false;
    }
}
