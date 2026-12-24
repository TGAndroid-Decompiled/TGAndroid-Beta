package defpackage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
public final class oja implements nja, h91 {
    public final nja a;
    public final String b;
    public final Set c;

    public oja(nja njaVar) {
        Set set;
        njaVar.getClass();
        this.a = njaVar;
        this.b = njaVar.a() + '?';
        if (njaVar instanceof h91) {
            set = ((h91) njaVar).b();
        } else {
            HashSet hashSet = new HashSet(njaVar.f());
            int f = njaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(njaVar.g(i));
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
    public final gdf e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oja)) {
            return false;
        }
        if (ry5.a(this.a, ((oja) obj).a)) {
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
    public final nja i(int i) {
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
