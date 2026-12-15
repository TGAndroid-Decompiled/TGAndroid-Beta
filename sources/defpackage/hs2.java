package defpackage;

import java.util.concurrent.CancellationException;
public final class hs2 {
    public final Object a;
    public final fc1 b;
    public final jw4 c;
    public final Object d;
    public final Throwable e;

    public hs2(java.lang.Object r3, defpackage.fc1 r4, defpackage.jw4 r5, java.util.concurrent.CancellationException r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hs2.<init>(java.lang.Object, fc1, jw4, java.util.concurrent.CancellationException, int):void");
    }

    public static hs2 a(hs2 hs2Var, fc1 fc1Var, CancellationException cancellationException, int i) {
        Object obj = hs2Var.a;
        if ((i & 2) != 0) {
            fc1Var = hs2Var.b;
        }
        fc1 fc1Var2 = fc1Var;
        jw4 jw4Var = hs2Var.c;
        Object obj2 = hs2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = hs2Var.e;
        }
        return new hs2(obj, fc1Var2, jw4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hs2)) {
            return false;
        }
        hs2 hs2Var = (hs2) obj;
        if (ey5.a(this.a, hs2Var.a) && ey5.a(this.b, hs2Var.b) && ey5.a(this.c, hs2Var.c) && ey5.a(this.d, hs2Var.d) && ey5.a(this.e, hs2Var.e)) {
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
        fc1 fc1Var = this.b;
        if (fc1Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = fc1Var.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        jw4 jw4Var = this.c;
        if (jw4Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = jw4Var.hashCode();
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

    public hs2(Object obj, fc1 fc1Var, jw4 jw4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = fc1Var;
        this.c = jw4Var;
        this.d = obj2;
        this.e = th;
    }
}
