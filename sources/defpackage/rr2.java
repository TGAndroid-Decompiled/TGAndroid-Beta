package defpackage;

import java.util.concurrent.CancellationException;
public final class rr2 {
    public final Object a;
    public final xb1 b;
    public final qv4 c;
    public final Object d;
    public final Throwable e;

    public rr2(java.lang.Object r3, defpackage.xb1 r4, defpackage.qv4 r5, java.util.concurrent.CancellationException r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr2.<init>(java.lang.Object, xb1, qv4, java.util.concurrent.CancellationException, int):void");
    }

    public static rr2 a(rr2 rr2Var, xb1 xb1Var, CancellationException cancellationException, int i) {
        Object obj = rr2Var.a;
        if ((i & 2) != 0) {
            xb1Var = rr2Var.b;
        }
        xb1 xb1Var2 = xb1Var;
        qv4 qv4Var = rr2Var.c;
        Object obj2 = rr2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = rr2Var.e;
        }
        return new rr2(obj, xb1Var2, qv4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rr2)) {
            return false;
        }
        rr2 rr2Var = (rr2) obj;
        if (dw5.a(this.a, rr2Var.a) && dw5.a(this.b, rr2Var.b) && dw5.a(this.c, rr2Var.c) && dw5.a(this.d, rr2Var.d) && dw5.a(this.e, rr2Var.e)) {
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
        xb1 xb1Var = this.b;
        if (xb1Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = xb1Var.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        qv4 qv4Var = this.c;
        if (qv4Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = qv4Var.hashCode();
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

    public rr2(Object obj, xb1 xb1Var, qv4 qv4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = xb1Var;
        this.c = qv4Var;
        this.d = obj2;
        this.e = th;
    }
}
