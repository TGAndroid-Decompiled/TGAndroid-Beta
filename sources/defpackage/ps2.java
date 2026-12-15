package defpackage;

import java.util.Collections;
import java.util.HashSet;
public final class ps2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public et2 f;
    public final HashSet g;

    public ps2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(p99.a(cls));
        for (Class cls2 : clsArr) {
            p7f.a(cls2, "Null interface");
            this.b.add(p99.a(cls2));
        }
    }

    public final void a(lh3 lh3Var) {
        if (!this.b.contains(lh3Var.a)) {
            this.c.add(lh3Var);
        } else {
            ji6.j("Components are not allowed to depend on interfaces they themselves provide.");
        }
    }

    public final qs2 b() {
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
            return new qs2(str, hashSet, hashSet2, b, z2 ? 1 : 0, this.f, this.g);
        }
        vrb.b("Missing required property: factory.");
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
            vrb.b("Instantiation type has already been set.");
        }
    }

    public ps2(p99 p99Var, p99... p99VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(p99Var);
        for (p99 p99Var2 : p99VarArr) {
            p7f.a(p99Var2, "Null interface");
        }
        Collections.addAll(this.b, p99VarArr);
    }
}
