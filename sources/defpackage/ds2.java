package defpackage;

import java.util.Collections;
import java.util.HashSet;
public final class ds2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public ss2 f;
    public final HashSet g;

    public ds2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(i89.a(cls));
        for (Class cls2 : clsArr) {
            h5f.a(cls2, "Null interface");
            this.b.add(i89.a(cls2));
        }
    }

    public final void a(zg3 zg3Var) {
        if (!this.b.contains(zg3Var.a)) {
            this.c.add(zg3Var);
        } else {
            ih6.i("Components are not allowed to depend on interfaces they themselves provide.");
        }
    }

    public final es2 b() {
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
            return new es2(str, hashSet, hashSet2, b, z2 ? 1 : 0, this.f, this.g);
        }
        xpb.d("Missing required property: factory.");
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
            xpb.d("Instantiation type has already been set.");
        }
    }

    public ds2(i89 i89Var, i89... i89VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(i89Var);
        for (i89 i89Var2 : i89VarArr) {
            h5f.a(i89Var2, "Null interface");
        }
        Collections.addAll(this.b, i89VarArr);
    }
}
