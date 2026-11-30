package defpackage;

import java.util.Collections;
import java.util.HashSet;
public final class nq2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public cr2 f;
    public final HashSet g;

    public nq2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(q29.a(cls));
        for (Class cls2 : clsArr) {
            bze.a(cls2, "Null interface");
            this.b.add(q29.a(cls2));
        }
    }

    public final void a(ze3 ze3Var) {
        if (!this.b.contains(ze3Var.a)) {
            this.c.add(ze3Var);
        } else {
            kr5.i("Components are not allowed to depend on interfaces they themselves provide.");
        }
    }

    public final oq2 b() {
        boolean z;
        if (this.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String str = this.a;
            HashSet hashSet = new HashSet(this.b);
            HashSet hashSet2 = new HashSet(this.c);
            byte b = this.d;
            boolean z2 = this.e;
            return new oq2(str, hashSet, hashSet2, b, z2 ? 1 : 0, this.f, this.g);
        }
        wtb.i("Missing required property: factory.");
        return null;
    }

    public final void c(int i) {
        boolean z;
        if (this.d == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.d = i;
        } else {
            wtb.i("Instantiation type has already been set.");
        }
    }

    public nq2(q29 q29Var, q29... q29VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(q29Var);
        for (q29 q29Var2 : q29VarArr) {
            bze.a(q29Var2, "Null interface");
        }
        Collections.addAll(this.b, q29VarArr);
    }
}
