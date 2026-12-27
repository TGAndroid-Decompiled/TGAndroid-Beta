package defpackage;

import java.util.Collections;
import java.util.HashSet;
public final class pu2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public ev2 f;
    public final HashSet g;

    public pu2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(yh9.a(cls));
        for (Class cls2 : clsArr) {
            k4h.a(cls2, "Null interface");
            this.b.add(yh9.a(cls2));
        }
    }

    public final void a(xk3 xk3Var) {
        if (!this.b.contains(xk3Var.a)) {
            this.c.add(xk3Var);
        } else {
            po6.j("Components are not allowed to depend on interfaces they themselves provide.");
        }
    }

    public final qu2 b() {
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
            return new qu2(str, hashSet, hashSet2, b, z2 ? 1 : 0, this.f, this.g);
        }
        dld.b("Missing required property: factory.");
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
            dld.b("Instantiation type has already been set.");
        }
    }

    public pu2(yh9 yh9Var, yh9... yh9VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(yh9Var);
        for (yh9 yh9Var2 : yh9VarArr) {
            k4h.a(yh9Var2, "Null interface");
        }
        Collections.addAll(this.b, yh9VarArr);
    }
}
