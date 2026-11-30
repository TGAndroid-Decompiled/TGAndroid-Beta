package defpackage;

import java.util.concurrent.CancellationException;
public final class fq2 {
    public final Object a;
    public final ta1 b;
    public final ht4 c;
    public final Object d;
    public final Throwable e;

    public fq2(java.lang.Object r3, defpackage.ta1 r4, defpackage.ht4 r5, java.util.concurrent.CancellationException r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fq2.<init>(java.lang.Object, ta1, ht4, java.util.concurrent.CancellationException, int):void");
    }

    public static fq2 a(fq2 fq2Var, ta1 ta1Var, CancellationException cancellationException, int i) {
        Object obj = fq2Var.a;
        if ((i & 2) != 0) {
            ta1Var = fq2Var.b;
        }
        ta1 ta1Var2 = ta1Var;
        ht4 ht4Var = fq2Var.c;
        Object obj2 = fq2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = fq2Var.e;
        }
        return new fq2(obj, ta1Var2, ht4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fq2)) {
            return false;
        }
        fq2 fq2Var = (fq2) obj;
        if (us5.a(this.a, fq2Var.a) && us5.a(this.b, fq2Var.b) && us5.a(this.c, fq2Var.c) && us5.a(this.d, fq2Var.d) && us5.a(this.e, fq2Var.e)) {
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
        ta1 ta1Var = this.b;
        if (ta1Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = ta1Var.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        ht4 ht4Var = this.c;
        if (ht4Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = ht4Var.hashCode();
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

    public fq2(Object obj, ta1 ta1Var, ht4 ht4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = ta1Var;
        this.c = ht4Var;
        this.d = obj2;
        this.e = th;
    }
}
