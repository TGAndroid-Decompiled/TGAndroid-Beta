package defpackage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
public final class jda implements ida, j81 {
    public final ida a;
    public final String b;
    public final Set c;

    public jda(ida idaVar) {
        Set set;
        idaVar.getClass();
        this.a = idaVar;
        this.b = idaVar.a() + '?';
        if (idaVar instanceof j81) {
            set = ((j81) idaVar).b();
        } else {
            HashSet hashSet = new HashSet(idaVar.f());
            int f = idaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(idaVar.g(i));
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
    public final g4f e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jda)) {
            return false;
        }
        if (uu5.a(this.a, ((jda) obj).a)) {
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
    public final ida i(int i) {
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
