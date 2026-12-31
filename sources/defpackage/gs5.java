package defpackage;

import j$.util.Objects;
import java.util.Arrays;
import java.util.Collection;
public final class gs5 extends pr5 {
    public Object[] d;
    public int e;

    @Override
    public final qr5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        if (this.d != null) {
            int o = hs5.o(this.b);
            Object[] objArr = this.d;
            if (o <= objArr.length) {
                int length = objArr.length - 1;
                int hashCode = obj.hashCode();
                int a = vyh.a(hashCode);
                while (true) {
                    int i = a & length;
                    Object[] objArr2 = this.d;
                    Object obj2 = objArr2[i];
                    if (obj2 == null) {
                        objArr2[i] = obj;
                        this.e += hashCode;
                        c(obj);
                        return;
                    } else if (obj2.equals(obj)) {
                        return;
                    } else {
                        a = i + 1;
                    }
                }
            }
        }
        this.d = null;
        c(obj);
    }

    public final void g(Collection collection) {
        collection.getClass();
        if (this.d != null) {
            for (Object obj : collection) {
                f(obj);
            }
            return;
        }
        d(collection);
    }

    public final hs5 h() {
        hs5 p;
        Object[] objArr;
        int i = this.b;
        if (i != 0) {
            boolean z = false;
            if (i != 1) {
                if (this.d != null && hs5.o(i) == this.d.length) {
                    int i2 = this.b;
                    Object[] objArr2 = this.a;
                    int length = objArr2.length;
                    if (i2 < (length >> 1) + (length >> 2)) {
                        z = true;
                    }
                    if (z) {
                        objArr2 = Arrays.copyOf(objArr2, i2);
                    }
                    p = new de9(this.e, objArr.length - 1, this.b, objArr2, this.d);
                } else {
                    p = hs5.p(this.b, this.a);
                    this.b = p.size();
                }
                this.c = true;
                this.d = null;
                return p;
            }
            Object obj = this.a[0];
            Objects.requireNonNull(obj);
            int i3 = hs5.c;
            return new vpa(obj);
        }
        int i4 = hs5.c;
        return de9.s;
    }
}
