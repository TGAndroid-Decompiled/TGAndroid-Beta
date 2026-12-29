package defpackage;

import java.util.Collections;
import java.util.HashSet;
public final class bs2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public qs2 f;
    public final HashSet g;

    public bs2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(sa9.a(cls));
        for (Class cls2 : clsArr) {
            xyh.a(cls2, "Null interface");
            this.b.add(sa9.a(cls2));
        }
    }

    public final void a(ci3 ci3Var) {
        if (!this.b.contains(ci3Var.a)) {
            this.c.add(ci3Var);
        } else {
            ej6.j("Components are not allowed to depend on interfaces they themselves provide.");
        }
    }

    public final cs2 b() {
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
            return new cs2(str, hashSet, hashSet2, b, z2 ? 1 : 0, this.f, this.g);
        }
        rfe.b("Missing required property: factory.");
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
            rfe.b("Instantiation type has already been set.");
        }
    }

    public bs2(sa9 sa9Var, sa9... sa9VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(sa9Var);
        for (sa9 sa9Var2 : sa9VarArr) {
            xyh.a(sa9Var2, "Null interface");
        }
        Collections.addAll(this.b, sa9VarArr);
    }
}
