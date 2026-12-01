package defpackage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
public final class mda implements lda, j81 {
    public final lda a;
    public final String b;
    public final Set c;

    public mda(lda ldaVar) {
        Set set;
        ldaVar.getClass();
        this.a = ldaVar;
        this.b = ldaVar.a() + '?';
        if (ldaVar instanceof j81) {
            set = ((j81) ldaVar).b();
        } else {
            HashSet hashSet = new HashSet(ldaVar.f());
            int f = ldaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(ldaVar.g(i));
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
    public final j4f e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mda)) {
            return false;
        }
        if (vu5.a(this.a, ((mda) obj).a)) {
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
    public final lda i(int i) {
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
