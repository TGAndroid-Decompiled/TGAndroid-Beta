package defpackage;

import java.util.concurrent.CancellationException;
public final class pu2 {
    public final Object a;
    public final vd1 b;
    public final s15 c;
    public final Object d;
    public final Throwable e;

    public pu2(java.lang.Object r3, defpackage.vd1 r4, defpackage.s15 r5, java.util.concurrent.CancellationException r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu2.<init>(java.lang.Object, vd1, s15, java.util.concurrent.CancellationException, int):void");
    }

    public static pu2 a(pu2 pu2Var, vd1 vd1Var, CancellationException cancellationException, int i) {
        Object obj = pu2Var.a;
        if ((i & 2) != 0) {
            vd1Var = pu2Var.b;
        }
        vd1 vd1Var2 = vd1Var;
        s15 s15Var = pu2Var.c;
        Object obj2 = pu2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = pu2Var.e;
        }
        return new pu2(obj, vd1Var2, s15Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pu2)) {
            return false;
        }
        pu2 pu2Var = (pu2) obj;
        if (q46.a(this.a, pu2Var.a) && q46.a(this.b, pu2Var.b) && q46.a(this.c, pu2Var.c) && q46.a(this.d, pu2Var.d) && q46.a(this.e, pu2Var.e)) {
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
        vd1 vd1Var = this.b;
        if (vd1Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = vd1Var.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        s15 s15Var = this.c;
        if (s15Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = s15Var.hashCode();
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

    public pu2(Object obj, vd1 vd1Var, s15 s15Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = vd1Var;
        this.c = s15Var;
        this.d = obj2;
        this.e = th;
    }
}
