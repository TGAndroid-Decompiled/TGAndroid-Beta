package defpackage;

import java.util.Collections;
import java.util.HashSet;
public final class oq2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public dr2 f;
    public final HashSet g;

    public oq2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(y39.a(cls));
        for (Class cls2 : clsArr) {
            v0f.a(cls2, "Null interface");
            this.b.add(y39.a(cls2));
        }
    }

    public final void a(cf3 cf3Var) {
        if (!this.b.contains(cf3Var.a)) {
            this.c.add(cf3Var);
        } else {
            wd6.i("Components are not allowed to depend on interfaces they themselves provide.");
        }
    }

    public final pq2 b() {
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
            return new pq2(str, hashSet, hashSet2, b, z2 ? 1 : 0, this.f, this.g);
        }
        llb.g("Missing required property: factory.");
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
            llb.g("Instantiation type has already been set.");
        }
    }

    public oq2(y39 y39Var, y39... y39VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(y39Var);
        for (y39 y39Var2 : y39VarArr) {
            v0f.a(y39Var2, "Null interface");
        }
        Collections.addAll(this.b, y39VarArr);
    }
}
