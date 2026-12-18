package defpackage;

import java.util.Collections;
import java.util.HashSet;
public final class ut2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public ju2 f;
    public final HashSet g;

    public ut2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(kg9.a(cls));
        for (Class cls2 : clsArr) {
            pif.a(cls2, "Null interface");
            this.b.add(kg9.a(cls2));
        }
    }

    public final void a(ak3 ak3Var) {
        if (!this.b.contains(ak3Var.a)) {
            this.c.add(ak3Var);
        } else {
            nn6.k("Components are not allowed to depend on interfaces they themselves provide.");
        }
    }

    public final vt2 b() {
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
            return new vt2(str, hashSet, hashSet2, b, z2 ? 1 : 0, this.f, this.g);
        }
        wzb.b("Missing required property: factory.");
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
            wzb.b("Instantiation type has already been set.");
        }
    }

    public ut2(kg9 kg9Var, kg9... kg9VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(kg9Var);
        for (kg9 kg9Var2 : kg9VarArr) {
            pif.a(kg9Var2, "Null interface");
        }
        Collections.addAll(this.b, kg9VarArr);
    }
}
