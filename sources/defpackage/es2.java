package defpackage;

import java.util.Collections;
import java.util.HashSet;
public final class es2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public ts2 f;
    public final HashSet g;

    public es2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(r89.a(cls));
        for (Class cls2 : clsArr) {
            q5f.a(cls2, "Null interface");
            this.b.add(r89.a(cls2));
        }
    }

    public final void a(ah3 ah3Var) {
        if (!this.b.contains(ah3Var.a)) {
            this.c.add(ah3Var);
        } else {
            jh6.j("Components are not allowed to depend on interfaces they themselves provide.");
        }
    }

    public final fs2 b() {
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
            return new fs2(str, hashSet, hashSet2, b, z2 ? 1 : 0, this.f, this.g);
        }
        bqb.d("Missing required property: factory.");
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
            bqb.d("Instantiation type has already been set.");
        }
    }

    public es2(r89 r89Var, r89... r89VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(r89Var);
        for (r89 r89Var2 : r89VarArr) {
            q5f.a(r89Var2, "Null interface");
        }
        Collections.addAll(this.b, r89VarArr);
    }
}
