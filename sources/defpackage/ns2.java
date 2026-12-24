package defpackage;

import java.util.Collections;
import java.util.HashSet;
public final class ns2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public ct2 f;
    public final HashSet g;

    public ns2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(kb9.a(cls));
        for (Class cls2 : clsArr) {
            waf.a(cls2, "Null interface");
            this.b.add(kb9.a(cls2));
        }
    }

    public final void a(ih3 ih3Var) {
        if (!this.b.contains(ih3Var.a)) {
            this.c.add(ih3Var);
        } else {
            vi6.i("Components are not allowed to depend on interfaces they themselves provide.");
        }
    }

    public final os2 b() {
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
            return new os2(str, hashSet, hashSet2, b, z2 ? 1 : 0, this.f, this.g);
        }
        cub.b("Missing required property: factory.");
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
            cub.b("Instantiation type has already been set.");
        }
    }

    public ns2(kb9 kb9Var, kb9... kb9VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(kb9Var);
        for (kb9 kb9Var2 : kb9VarArr) {
            waf.a(kb9Var2, "Null interface");
        }
        Collections.addAll(this.b, kb9VarArr);
    }
}
