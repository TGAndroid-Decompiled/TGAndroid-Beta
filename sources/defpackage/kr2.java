package defpackage;

import java.util.Collections;
import java.util.HashSet;
public final class kr2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public zr2 f;
    public final HashSet g;

    public kr2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(z29.a(cls));
        for (Class cls2 : clsArr) {
            nze.a(cls2, "Null interface");
            this.b.add(z29.a(cls2));
        }
    }

    public final void a(zf3 zf3Var) {
        if (!this.b.contains(zf3Var.a)) {
            this.c.add(zf3Var);
        } else {
            no5.i("Components are not allowed to depend on interfaces they themselves provide.");
        }
    }

    public final lr2 b() {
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
            return new lr2(str, hashSet, hashSet2, b, z2 ? 1 : 0, this.f, this.g);
        }
        okb.g("Missing required property: factory.");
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
            okb.g("Instantiation type has already been set.");
        }
    }

    public kr2(z29 z29Var, z29... z29VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(z29Var);
        for (z29 z29Var2 : z29VarArr) {
            nze.a(z29Var2, "Null interface");
        }
        Collections.addAll(this.b, z29VarArr);
    }
}
