package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
public final class ps3 {
    public static final LinkedHashSet p = new LinkedHashSet(Arrays.asList(sl0.class, lm5.class, le4.class, bp5.class, xzb.class, he6.class, gw5.class));
    public static final Map q;
    public String a;
    public boolean d;
    public boolean h;
    public final ArrayList i;
    public final qw5 j;
    public final ArrayList k;
    public final ms3 l;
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
        hashMap.put(sl0.class, new tl0((byte) 0));
        hashMap.put(lm5.class, new tl0((byte) 2));
        hashMap.put(le4.class, new tl0((byte) 1));
        hashMap.put(bp5.class, new tl0((byte) 3));
        hashMap.put(xzb.class, new tl0((byte) 8));
        hashMap.put(he6.class, new tl0((byte) 6));
        hashMap.put(gw5.class, new tl0((byte) 4));
        q = DesugarCollections.unmodifiableMap(hashMap);
    }

    public ps3(ArrayList arrayList, qw5 qw5Var, ArrayList arrayList2) {
        ArrayList arrayList3 = new ArrayList();
        this.n = arrayList3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.o = linkedHashSet;
        this.i = arrayList;
        this.j = qw5Var;
        this.k = arrayList2;
        ms3 ms3Var = new ms3((byte) 0);
        this.l = ms3Var;
        arrayList3.add(ms3Var);
        linkedHashSet.add(ms3Var);
    }

    public final void a(y1 y1Var) {
        while (!h().b(y1Var.e())) {
            e(h());
        }
        h().e().b(y1Var.e());
        this.n.add(y1Var);
        this.o.add(y1Var);
    }

    public final void b(j88 j88Var) {
        od6 od6Var = j88Var.b;
        od6Var.a();
        ArrayList arrayList = od6Var.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nd6 nd6Var = (nd6) obj;
            i88 i88Var = j88Var.a;
            nd6Var.g();
            jq6 jq6Var = (jq6) i88Var.e;
            nd6Var.e = jq6Var;
            if (jq6Var != null) {
                jq6Var.f = nd6Var;
            }
            nd6Var.f = i88Var;
            i88Var.e = nd6Var;
            jq6 jq6Var2 = (jq6) i88Var.b;
            nd6Var.b = jq6Var2;
            if (((jq6) nd6Var.e) == null) {
                jq6Var2.c = nd6Var;
            }
            String str = nd6Var.g;
            LinkedHashMap linkedHashMap = this.m;
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, nd6Var);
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
            ho4.v(1, this.n);
        }
        if (y1Var instanceof j88) {
            b((j88) y1Var);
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
        return (y1) o40.h(1, this.n);
    }

    public final void i(java.lang.String r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ps3.i(java.lang.String):void");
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
