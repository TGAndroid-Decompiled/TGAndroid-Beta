package defpackage;

import java.util.Collections;
import java.util.HashSet;
public final class ur2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public js2 f;
    public final HashSet g;

    public ur2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(t59.a(cls));
        for (Class cls2 : clsArr) {
            x2f.a(cls2, "Null interface");
            this.b.add(t59.a(cls2));
        }
    }

    public final void a(pg3 pg3Var) {
        if (!this.b.contains(pg3Var.a)) {
            this.c.add(pg3Var);
        } else {
            of6.i("Components are not allowed to depend on interfaces they themselves provide.");
        }
    }

    public final vr2 b() {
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
            return new vr2(str, hashSet, hashSet2, b, z2 ? 1 : 0, this.f, this.g);
        }
        knb.g("Missing required property: factory.");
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
            knb.g("Instantiation type has already been set.");
        }
    }

    public ur2(t59 t59Var, t59... t59VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(t59Var);
        for (t59 t59Var2 : t59VarArr) {
            x2f.a(t59Var2, "Null interface");
        }
        Collections.addAll(this.b, t59VarArr);
    }
}
