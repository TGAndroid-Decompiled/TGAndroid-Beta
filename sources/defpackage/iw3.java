package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
public final class iw3 {
    public static final LinkedHashSet p = new LinkedHashSet(Arrays.asList(kn0.class, zr5.class, fj4.class, pu5.class, u7c.class, ik6.class, y16.class));
    public static final Map q;
    public String a;
    public boolean d;
    public boolean h;
    public final ArrayList i;
    public final i26 j;
    public final ArrayList k;
    public final fw3 l;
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
        hashMap.put(kn0.class, new ln0((byte) 0));
        hashMap.put(zr5.class, new ln0((byte) 2));
        hashMap.put(fj4.class, new ln0((byte) 1));
        hashMap.put(pu5.class, new ln0((byte) 3));
        hashMap.put(u7c.class, new ln0((byte) 8));
        hashMap.put(ik6.class, new ln0((byte) 6));
        hashMap.put(y16.class, new ln0((byte) 4));
        q = DesugarCollections.unmodifiableMap(hashMap);
    }

    public iw3(ArrayList arrayList, i26 i26Var, ArrayList arrayList2) {
        ArrayList arrayList3 = new ArrayList();
        this.n = arrayList3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.o = linkedHashSet;
        this.i = arrayList;
        this.j = i26Var;
        this.k = arrayList2;
        fw3 fw3Var = new fw3((byte) 0);
        this.l = fw3Var;
        arrayList3.add(fw3Var);
        linkedHashSet.add(fw3Var);
    }

    public final void a(x1 x1Var) {
        while (!h().b(x1Var.e())) {
            e(h());
        }
        h().e().b(x1Var.e());
        this.n.add(x1Var);
        this.o.add(x1Var);
    }

    public final void b(ve8 ve8Var) {
        pj6 pj6Var = ve8Var.b;
        pj6Var.a();
        ArrayList arrayList = pj6Var.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oj6 oj6Var = (oj6) obj;
            ue8 ue8Var = ve8Var.a;
            oj6Var.g();
            lw6 lw6Var = (lw6) ue8Var.e;
            oj6Var.e = lw6Var;
            if (lw6Var != null) {
                lw6Var.f = oj6Var;
            }
            oj6Var.f = ue8Var;
            ue8Var.e = oj6Var;
            lw6 lw6Var2 = (lw6) ue8Var.b;
            oj6Var.b = lw6Var2;
            if (((lw6) oj6Var.e) == null) {
                lw6Var2.c = oj6Var;
            }
            String str = oj6Var.g;
            LinkedHashMap linkedHashMap = this.m;
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, oj6Var);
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

    public final void e(x1 x1Var) {
        if (h() == x1Var) {
            rl4.v(1, this.n);
        }
        if (x1Var instanceof ve8) {
            b((ve8) x1Var);
        }
        x1Var.d();
    }

    public final void f(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            e((x1) arrayList.get(size));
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

    public final x1 h() {
        return (x1) y50.g(1, this.n);
    }

    public final void i(java.lang.String r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw3.i(java.lang.String):void");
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
