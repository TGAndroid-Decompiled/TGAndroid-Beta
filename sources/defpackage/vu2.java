package defpackage;

import java.util.Collections;
import java.util.HashSet;
public final class vu2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public kv2 f;
    public final HashSet g;

    public vu2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(eh9.a(cls));
        for (Class cls2 : clsArr) {
            vjf.a(cls2, "Null interface");
            this.b.add(eh9.a(cls2));
        }
    }

    public final void a(dl3 dl3Var) {
        if (!this.b.contains(dl3Var.a)) {
            this.c.add(dl3Var);
        } else {
            to6.k("Components are not allowed to depend on interfaces they themselves provide.");
        }
    }

    public final wu2 b() {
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
            return new wu2(str, hashSet, hashSet2, b, z2 ? 1 : 0, this.f, this.g);
        }
        qac.g("Missing required property: factory.");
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
            qac.g("Instantiation type has already been set.");
        }
    }

    public vu2(eh9 eh9Var, eh9... eh9VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(eh9Var);
        for (eh9 eh9Var2 : eh9VarArr) {
            vjf.a(eh9Var2, "Null interface");
        }
        Collections.addAll(this.b, eh9VarArr);
    }
}
