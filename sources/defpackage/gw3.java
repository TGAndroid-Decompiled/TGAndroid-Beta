package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
public final class gw3 {
    public static final LinkedHashSet p = new LinkedHashSet(Arrays.asList(jn0.class, vr5.class, dj4.class, lu5.class, n6c.class, gk6.class, u16.class));
    public static final Map q;
    public String a;
    public boolean d;
    public boolean h;
    public final ArrayList i;
    public final e26 j;
    public final ArrayList k;
    public final dw3 l;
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
        hashMap.put(jn0.class, new kn0((byte) 0));
        hashMap.put(vr5.class, new kn0((byte) 2));
        hashMap.put(dj4.class, new kn0((byte) 1));
        hashMap.put(lu5.class, new kn0((byte) 3));
        hashMap.put(n6c.class, new kn0((byte) 8));
        hashMap.put(gk6.class, new kn0((byte) 6));
        hashMap.put(u16.class, new kn0((byte) 4));
        q = DesugarCollections.unmodifiableMap(hashMap);
    }

    public gw3(ArrayList arrayList, e26 e26Var, ArrayList arrayList2) {
        ArrayList arrayList3 = new ArrayList();
        this.n = arrayList3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.o = linkedHashSet;
        this.i = arrayList;
        this.j = e26Var;
        this.k = arrayList2;
        dw3 dw3Var = new dw3((byte) 0);
        this.l = dw3Var;
        arrayList3.add(dw3Var);
        linkedHashSet.add(dw3Var);
    }

    public final void a(x1 x1Var) {
        while (!h().b(x1Var.e())) {
            e(h());
        }
        h().e().b(x1Var.e());
        this.n.add(x1Var);
        this.o.add(x1Var);
    }

    public final void b(vd8 vd8Var) {
        nj6 nj6Var = vd8Var.b;
        nj6Var.a();
        ArrayList arrayList = nj6Var.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mj6 mj6Var = (mj6) obj;
            ud8 ud8Var = vd8Var.a;
            mj6Var.g();
            iw6 iw6Var = (iw6) ud8Var.e;
            mj6Var.e = iw6Var;
            if (iw6Var != null) {
                iw6Var.f = mj6Var;
            }
            mj6Var.f = ud8Var;
            ud8Var.e = mj6Var;
            iw6 iw6Var2 = (iw6) ud8Var.b;
            mj6Var.b = iw6Var2;
            if (((iw6) mj6Var.e) == null) {
                iw6Var2.c = mj6Var;
            }
            String str = mj6Var.g;
            LinkedHashMap linkedHashMap = this.m;
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, mj6Var);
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
            pl4.v(1, this.n);
        }
        if (x1Var instanceof vd8) {
            b((vd8) x1Var);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw3.i(java.lang.String):void");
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
