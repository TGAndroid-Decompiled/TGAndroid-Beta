package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
public final class bv3 {
    public static final LinkedHashSet p = new LinkedHashSet(Arrays.asList(jm0.class, sq5.class, bi4.class, it5.class, s5c.class, zi6.class, r06.class));
    public static final Map q;
    public String a;
    public boolean d;
    public boolean h;
    public final ArrayList i;
    public final b16 j;
    public final ArrayList k;
    public final yu3 l;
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
        hashMap.put(jm0.class, new km0((byte) 0));
        hashMap.put(sq5.class, new km0((byte) 2));
        hashMap.put(bi4.class, new km0((byte) 1));
        hashMap.put(it5.class, new km0((byte) 3));
        hashMap.put(s5c.class, new km0((byte) 8));
        hashMap.put(zi6.class, new km0((byte) 6));
        hashMap.put(r06.class, new km0((byte) 4));
        q = DesugarCollections.unmodifiableMap(hashMap);
    }

    public bv3(ArrayList arrayList, b16 b16Var, ArrayList arrayList2) {
        ArrayList arrayList3 = new ArrayList();
        this.n = arrayList3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.o = linkedHashSet;
        this.i = arrayList;
        this.j = b16Var;
        this.k = arrayList2;
        yu3 yu3Var = new yu3((byte) 0);
        this.l = yu3Var;
        arrayList3.add(yu3Var);
        linkedHashSet.add(yu3Var);
    }

    public final void a(x1 x1Var) {
        while (!h().b(x1Var.e())) {
            e(h());
        }
        h().e().b(x1Var.e());
        this.n.add(x1Var);
        this.o.add(x1Var);
    }

    public final void b(gd8 gd8Var) {
        gi6 gi6Var = gd8Var.b;
        gi6Var.a();
        ArrayList arrayList = gi6Var.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fi6 fi6Var = (fi6) obj;
            fd8 fd8Var = gd8Var.a;
            fi6Var.g();
            bv6 bv6Var = (bv6) fd8Var.e;
            fi6Var.e = bv6Var;
            if (bv6Var != null) {
                bv6Var.f = fi6Var;
            }
            fi6Var.f = fd8Var;
            fd8Var.e = fi6Var;
            bv6 bv6Var2 = (bv6) fd8Var.b;
            fi6Var.b = bv6Var2;
            if (((bv6) fi6Var.e) == null) {
                bv6Var2.c = fi6Var;
            }
            String str = fi6Var.g;
            LinkedHashMap linkedHashMap = this.m;
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, fi6Var);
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
            nk4.v(1, this.n);
        }
        if (x1Var instanceof gd8) {
            b((gd8) x1Var);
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
        return (x1) y40.g(1, this.n);
    }

    public final void i(java.lang.String r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bv3.i(java.lang.String):void");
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
