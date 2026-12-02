package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
public final class nr3 {
    public static final LinkedHashSet p = new LinkedHashSet(Arrays.asList(gl0.class, ij5.class, hd4.class, zl5.class, gtb.class, ab6.class, et5.class));
    public static final Map q;
    public String a;
    public boolean d;
    public boolean h;
    public final ArrayList i;
    public final ot5 j;
    public final ArrayList k;
    public final kr3 l;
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
        hashMap.put(gl0.class, new hl0((byte) 0));
        hashMap.put(ij5.class, new hl0((byte) 2));
        hashMap.put(hd4.class, new hl0((byte) 1));
        hashMap.put(zl5.class, new hl0((byte) 3));
        hashMap.put(gtb.class, new hl0((byte) 8));
        hashMap.put(ab6.class, new hl0((byte) 6));
        hashMap.put(et5.class, new hl0((byte) 4));
        q = DesugarCollections.unmodifiableMap(hashMap);
    }

    public nr3(ArrayList arrayList, ot5 ot5Var, ArrayList arrayList2) {
        ArrayList arrayList3 = new ArrayList();
        this.n = arrayList3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.o = linkedHashSet;
        this.i = arrayList;
        this.j = ot5Var;
        this.k = arrayList2;
        kr3 kr3Var = new kr3((byte) 0);
        this.l = kr3Var;
        arrayList3.add(kr3Var);
        linkedHashSet.add(kr3Var);
    }

    public final void a(y1 y1Var) {
        while (!h().b(y1Var.e())) {
            e(h());
        }
        h().e().b(y1Var.e());
        this.n.add(y1Var);
        this.o.add(y1Var);
    }

    public final void b(a38 a38Var) {
        ha6 ha6Var = a38Var.b;
        ha6Var.a();
        ArrayList arrayList = ha6Var.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ga6 ga6Var = (ga6) obj;
            z28 z28Var = a38Var.a;
            ga6Var.g();
            ym6 ym6Var = (ym6) z28Var.e;
            ga6Var.e = ym6Var;
            if (ym6Var != null) {
                ym6Var.f = ga6Var;
            }
            ga6Var.f = z28Var;
            z28Var.e = ga6Var;
            ym6 ym6Var2 = (ym6) z28Var.b;
            ga6Var.b = ym6Var2;
            if (((ym6) ga6Var.e) == null) {
                ym6Var2.c = ga6Var;
            }
            String str = ga6Var.g;
            LinkedHashMap linkedHashMap = this.m;
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, ga6Var);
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
            jg4.v(1, this.n);
        }
        if (y1Var instanceof a38) {
            b((a38) y1Var);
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
        return (y1) z00.g(1, this.n);
    }

    public final void i(java.lang.String r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nr3.i(java.lang.String):void");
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
