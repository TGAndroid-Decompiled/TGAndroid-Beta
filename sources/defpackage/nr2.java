package defpackage;

import java.util.concurrent.CancellationException;
public final class nr2 {
    public final Object a;
    public final sb1 b;
    public final dv4 c;
    public final Object d;
    public final Throwable e;

    public nr2(java.lang.Object r3, defpackage.sb1 r4, defpackage.dv4 r5, java.util.concurrent.CancellationException r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nr2.<init>(java.lang.Object, sb1, dv4, java.util.concurrent.CancellationException, int):void");
    }

    public static nr2 a(nr2 nr2Var, sb1 sb1Var, CancellationException cancellationException, int i) {
        Object obj = nr2Var.a;
        if ((i & 2) != 0) {
            sb1Var = nr2Var.b;
        }
        sb1 sb1Var2 = sb1Var;
        dv4 dv4Var = nr2Var.c;
        Object obj2 = nr2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = nr2Var.e;
        }
        return new nr2(obj, sb1Var2, dv4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nr2)) {
            return false;
        }
        nr2 nr2Var = (nr2) obj;
        if (qv5.a(this.a, nr2Var.a) && qv5.a(this.b, nr2Var.b) && qv5.a(this.c, nr2Var.c) && qv5.a(this.d, nr2Var.d) && qv5.a(this.e, nr2Var.e)) {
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
        sb1 sb1Var = this.b;
        if (sb1Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = sb1Var.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        dv4 dv4Var = this.c;
        if (dv4Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = dv4Var.hashCode();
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

    public nr2(Object obj, sb1 sb1Var, dv4 dv4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = sb1Var;
        this.c = dv4Var;
        this.d = obj2;
        this.e = th;
    }
}
