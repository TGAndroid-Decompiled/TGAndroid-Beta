package defpackage;

import java.util.concurrent.CancellationException;
public final class nu2 {
    public final Object a;
    public final td1 b;
    public final q15 c;
    public final Object d;
    public final Throwable e;

    public nu2(java.lang.Object r3, defpackage.td1 r4, defpackage.q15 r5, java.util.concurrent.CancellationException r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu2.<init>(java.lang.Object, td1, q15, java.util.concurrent.CancellationException, int):void");
    }

    public static nu2 a(nu2 nu2Var, td1 td1Var, CancellationException cancellationException, int i) {
        Object obj = nu2Var.a;
        if ((i & 2) != 0) {
            td1Var = nu2Var.b;
        }
        td1 td1Var2 = td1Var;
        q15 q15Var = nu2Var.c;
        Object obj2 = nu2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = nu2Var.e;
        }
        return new nu2(obj, td1Var2, q15Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nu2)) {
            return false;
        }
        nu2 nu2Var = (nu2) obj;
        if (n46.a(this.a, nu2Var.a) && n46.a(this.b, nu2Var.b) && n46.a(this.c, nu2Var.c) && n46.a(this.d, nu2Var.d) && n46.a(this.e, nu2Var.e)) {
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
        td1 td1Var = this.b;
        if (td1Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = td1Var.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        q15 q15Var = this.c;
        if (q15Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = q15Var.hashCode();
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

    public nu2(Object obj, td1 td1Var, q15 q15Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = td1Var;
        this.c = q15Var;
        this.d = obj2;
        this.e = th;
    }
}
