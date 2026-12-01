package defpackage;

import java.util.Collections;
import java.util.HashSet;
public final class hr2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public wr2 f;
    public final HashSet g;

    public hr2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(a59.a(cls));
        for (Class cls2 : clsArr) {
            y1f.a(cls2, "Null interface");
            this.b.add(a59.a(cls2));
        }
    }

    public final void a(wf3 wf3Var) {
        if (!this.b.contains(wf3Var.a)) {
            this.c.add(wf3Var);
        } else {
            ue6.j("Components are not allowed to depend on interfaces they themselves provide.");
        }
    }

    public final ir2 b() {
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
            return new ir2(str, hashSet, hashSet2, b, z2 ? 1 : 0, this.f, this.g);
        }
        qmb.g("Missing required property: factory.");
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
            qmb.g("Instantiation type has already been set.");
        }
    }

    public hr2(a59 a59Var, a59... a59VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(a59Var);
        for (a59 a59Var2 : a59VarArr) {
            y1f.a(a59Var2, "Null interface");
        }
        Collections.addAll(this.b, a59VarArr);
    }
}
