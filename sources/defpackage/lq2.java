package defpackage;

import java.util.Collections;
import java.util.HashSet;
public final class lq2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public ar2 f;
    public final HashSet g;

    public lq2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(k59.a(cls));
        for (Class cls2 : clsArr) {
            d7i.a(cls2, "Null interface");
            this.b.add(k59.a(cls2));
        }
    }

    public final void a(kg3 kg3Var) {
        if (!this.b.contains(kg3Var.a)) {
            this.c.add(kg3Var);
        } else {
            qf6.j("Components are not allowed to depend on interfaces they themselves provide.");
        }
    }

    public final mq2 b() {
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
            return new mq2(str, hashSet, hashSet2, b, z2 ? 1 : 0, this.f, this.g);
        }
        une.b("Missing required property: factory.");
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
            une.b("Instantiation type has already been set.");
        }
    }

    public lq2(k59 k59Var, k59... k59VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(k59Var);
        for (k59 k59Var2 : k59VarArr) {
            d7i.a(k59Var2, "Null interface");
        }
        Collections.addAll(this.b, k59VarArr);
    }
}
