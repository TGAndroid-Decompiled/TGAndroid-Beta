package defpackage;

import java.util.concurrent.CancellationException;
public final class hu2 {
    public final Object a;
    public final pd1 b;
    public final m15 c;
    public final Object d;
    public final Throwable e;

    public hu2(java.lang.Object r3, defpackage.pd1 r4, defpackage.m15 r5, java.util.concurrent.CancellationException r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hu2.<init>(java.lang.Object, pd1, m15, java.util.concurrent.CancellationException, int):void");
    }

    public static hu2 a(hu2 hu2Var, pd1 pd1Var, CancellationException cancellationException, int i) {
        Object obj = hu2Var.a;
        if ((i & 2) != 0) {
            pd1Var = hu2Var.b;
        }
        pd1 pd1Var2 = pd1Var;
        m15 m15Var = hu2Var.c;
        Object obj2 = hu2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = hu2Var.e;
        }
        return new hu2(obj, pd1Var2, m15Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hu2)) {
            return false;
        }
        hu2 hu2Var = (hu2) obj;
        if (i46.a(this.a, hu2Var.a) && i46.a(this.b, hu2Var.b) && i46.a(this.c, hu2Var.c) && i46.a(this.d, hu2Var.d) && i46.a(this.e, hu2Var.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int i = 0;
        Object obj = this.a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        int i2 = hashCode * 31;
        pd1 pd1Var = this.b;
        if (pd1Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = pd1Var.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        m15 m15Var = this.c;
        if (m15Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = m15Var.hashCode();
        }
        int i4 = (i3 + hashCode3) * 31;
        Object obj2 = this.d;
        if (obj2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = obj2.hashCode();
        }
        int i5 = (i4 + hashCode4) * 31;
        Throwable th = this.e;
        if (th != null) {
            i = th.hashCode();
        }
        return i5 + i;
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public hu2(Object obj, pd1 pd1Var, m15 m15Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = pd1Var;
        this.c = m15Var;
        this.d = obj2;
        this.e = th;
    }
}
