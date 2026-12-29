package defpackage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
public final class pia implements oia, r91 {
    public final oia a;
    public final String b;
    public final Set c;

    public pia(oia oiaVar) {
        Set set;
        oiaVar.getClass();
        this.a = oiaVar;
        this.b = oiaVar.a() + '?';
        if (oiaVar instanceof r91) {
            set = ((r91) oiaVar).b();
        } else {
            HashSet hashSet = new HashSet(oiaVar.f());
            int f = oiaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(oiaVar.g(i));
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
    public final y0i e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pia)) {
            return false;
        }
        if (vy5.a(this.a, ((pia) obj).a)) {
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
    public final oia i(int i) {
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
