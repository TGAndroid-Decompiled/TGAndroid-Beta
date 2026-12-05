package defpackage;

import java.util.Collections;
import java.util.HashSet;
public final class vr2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public ks2 f;
    public final HashSet g;

    public vr2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(c79.a(cls));
        for (Class cls2 : clsArr) {
            r4f.a(cls2, "Null interface");
            this.b.add(c79.a(cls2));
        }
    }

    public final void a(pg3 pg3Var) {
        if (!this.b.contains(pg3Var.a)) {
            this.c.add(pg3Var);
        } else {
            zf6.i("Components are not allowed to depend on interfaces they themselves provide.");
        }
    }

    public final wr2 b() {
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
            return new wr2(str, hashSet, hashSet2, b, z2 ? 1 : 0, this.f, this.g);
        }
        xob.c("Missing required property: factory.");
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
            xob.c("Instantiation type has already been set.");
        }
    }

    public vr2(c79 c79Var, c79... c79VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(c79Var);
        for (c79 c79Var2 : c79VarArr) {
            r4f.a(c79Var2, "Null interface");
        }
        Collections.addAll(this.b, c79VarArr);
    }
}
