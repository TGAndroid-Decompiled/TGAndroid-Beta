package defpackage;

import java.util.concurrent.CancellationException;
public final class fs2 {
    public final Object a;
    public final cc1 b;
    public final qw4 c;
    public final Object d;
    public final Throwable e;

    public fs2(java.lang.Object r3, defpackage.cc1 r4, defpackage.qw4 r5, java.util.concurrent.CancellationException r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fs2.<init>(java.lang.Object, cc1, qw4, java.util.concurrent.CancellationException, int):void");
    }

    public static fs2 a(fs2 fs2Var, cc1 cc1Var, CancellationException cancellationException, int i) {
        Object obj = fs2Var.a;
        if ((i & 2) != 0) {
            cc1Var = fs2Var.b;
        }
        cc1 cc1Var2 = cc1Var;
        qw4 qw4Var = fs2Var.c;
        Object obj2 = fs2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = fs2Var.e;
        }
        return new fs2(obj, cc1Var2, qw4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fs2)) {
            return false;
        }
        fs2 fs2Var = (fs2) obj;
        if (ry5.a(this.a, fs2Var.a) && ry5.a(this.b, fs2Var.b) && ry5.a(this.c, fs2Var.c) && ry5.a(this.d, fs2Var.d) && ry5.a(this.e, fs2Var.e)) {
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
        cc1 cc1Var = this.b;
        if (cc1Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = cc1Var.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        qw4 qw4Var = this.c;
        if (qw4Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = qw4Var.hashCode();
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

    public fs2(Object obj, cc1 cc1Var, qw4 qw4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = cc1Var;
        this.c = qw4Var;
        this.d = obj2;
        this.e = th;
    }
}
