package defpackage;

import java.util.concurrent.CancellationException;
public final class sr2 {
    public final Object a;
    public final hc1 b;
    public final mx4 c;
    public final Object d;
    public final Throwable e;

    public sr2(java.lang.Object r3, defpackage.hc1 r4, defpackage.mx4 r5, java.util.concurrent.CancellationException r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sr2.<init>(java.lang.Object, hc1, mx4, java.util.concurrent.CancellationException, int):void");
    }

    public static sr2 a(sr2 sr2Var, hc1 hc1Var, CancellationException cancellationException, int i) {
        Object obj = sr2Var.a;
        if ((i & 2) != 0) {
            hc1Var = sr2Var.b;
        }
        hc1 hc1Var2 = hc1Var;
        mx4 mx4Var = sr2Var.c;
        Object obj2 = sr2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = sr2Var.e;
        }
        return new sr2(obj, hc1Var2, mx4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sr2)) {
            return false;
        }
        sr2 sr2Var = (sr2) obj;
        if (uy5.a(this.a, sr2Var.a) && uy5.a(this.b, sr2Var.b) && uy5.a(this.c, sr2Var.c) && uy5.a(this.d, sr2Var.d) && uy5.a(this.e, sr2Var.e)) {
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
        hc1 hc1Var = this.b;
        if (hc1Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = hc1Var.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        mx4 mx4Var = this.c;
        if (mx4Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = mx4Var.hashCode();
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

    public sr2(Object obj, hc1 hc1Var, mx4 mx4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = hc1Var;
        this.c = mx4Var;
        this.d = obj2;
        this.e = th;
    }
}
