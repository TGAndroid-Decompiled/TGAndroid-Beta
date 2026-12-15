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
        hashSet.add(j99.a(cls));
        for (Class cls2 : clsArr) {
            b7f.a(cls2, "Null interface");
            this.b.add(j99.a(cls2));
        }
    }

    public final void a(lh3 lh3Var) {
        if (!this.b.contains(lh3Var.a)) {
            this.c.add(lh3Var);
        } else {
            ei6.j("Components are not allowed to depend on interfaces they themselves provide.");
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
        irb.b("Missing required property: factory.");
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
            irb.b("Instantiation type has already been set.");
        }
    }

    public ps2(j99 j99Var, j99... j99VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(j99Var);
        for (j99 j99Var2 : j99VarArr) {
            b7f.a(j99Var2, "Null interface");
        }
        Collections.addAll(this.b, j99VarArr);
    }
}
