package defpackage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
public final class ppa implements opa, ba1 {
    public final opa a;
    public final String b;
    public final Set c;

    public ppa(opa opaVar) {
        Set set;
        opaVar.getClass();
        this.a = opaVar;
        this.b = opaVar.a() + '?';
        if (opaVar instanceof ba1) {
            set = ((ba1) opaVar).b();
        } else {
            HashSet hashSet = new HashSet(opaVar.f());
            int f = opaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(opaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override
    public final String a() {
        return this.b;
    }

    @Override
    public final Set b() {
        return this.c;
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override
    public final skf e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ppa)) {
            return false;
        }
        if (j36.a(this.a, ((ppa) obj).a)) {
            return true;
        }
        return false;
    }

    @Override
    public final int f() {
        return this.a.f();
    }

    @Override
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override
    public final opa i(int i) {
        return this.a.i(i);
    }

    @Override
    public final boolean isInline() {
        return this.a.isInline();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
