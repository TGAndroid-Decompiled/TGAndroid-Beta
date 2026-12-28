package defpackage;

import java.util.Collections;
import java.util.HashSet;
public final class as2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public ps2 f;
    public final HashSet g;

    public as2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(z89.a(cls));
        for (Class cls2 : clsArr) {
            hvh.a(cls2, "Null interface");
            this.b.add(z89.a(cls2));
        }
    }

    public final void a(bi3 bi3Var) {
        if (!this.b.contains(bi3Var.a)) {
            this.c.add(bi3Var);
        } else {
            ji6.l("Components are not allowed to depend on interfaces they themselves provide.");
        }
    }

    public final bs2 b() {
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
            return new bs2(str, hashSet, hashSet2, b, z2 ? 1 : 0, this.f, this.g);
        }
        vce.b("Missing required property: factory.");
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
            vce.b("Instantiation type has already been set.");
        }
    }

    public as2(z89 z89Var, z89... z89VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(z89Var);
        for (z89 z89Var2 : z89VarArr) {
            hvh.a(z89Var2, "Null interface");
        }
        Collections.addAll(this.b, z89VarArr);
    }
}
