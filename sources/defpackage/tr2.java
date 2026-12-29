package defpackage;

import java.util.concurrent.CancellationException;
public final class tr2 {
    public final Object a;
    public final ic1 b;
    public final nx4 c;
    public final Object d;
    public final Throwable e;

    public tr2(java.lang.Object r3, defpackage.ic1 r4, defpackage.nx4 r5, java.util.concurrent.CancellationException r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tr2.<init>(java.lang.Object, ic1, nx4, java.util.concurrent.CancellationException, int):void");
    }

    public static tr2 a(tr2 tr2Var, ic1 ic1Var, CancellationException cancellationException, int i) {
        Object obj = tr2Var.a;
        if ((i & 2) != 0) {
            ic1Var = tr2Var.b;
        }
        ic1 ic1Var2 = ic1Var;
        nx4 nx4Var = tr2Var.c;
        Object obj2 = tr2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = tr2Var.e;
        }
        return new tr2(obj, ic1Var2, nx4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tr2)) {
            return false;
        }
        tr2 tr2Var = (tr2) obj;
        if (vy5.a(this.a, tr2Var.a) && vy5.a(this.b, tr2Var.b) && vy5.a(this.c, tr2Var.c) && vy5.a(this.d, tr2Var.d) && vy5.a(this.e, tr2Var.e)) {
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
        ic1 ic1Var = this.b;
        if (ic1Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = ic1Var.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        nx4 nx4Var = this.c;
        if (nx4Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = nx4Var.hashCode();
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

    public tr2(Object obj, ic1 ic1Var, nx4 nx4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = ic1Var;
        this.c = nx4Var;
        this.d = obj2;
        this.e = th;
    }
}
