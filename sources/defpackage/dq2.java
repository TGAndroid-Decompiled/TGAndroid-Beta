package defpackage;

import java.util.concurrent.CancellationException;
public final class dq2 {
    public final Object a;
    public final tb1 b;
    public final xu4 c;
    public final Object d;
    public final Throwable e;

    public dq2(java.lang.Object r3, defpackage.tb1 r4, defpackage.xu4 r5, java.util.concurrent.CancellationException r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dq2.<init>(java.lang.Object, tb1, xu4, java.util.concurrent.CancellationException, int):void");
    }

    public static dq2 a(dq2 dq2Var, tb1 tb1Var, CancellationException cancellationException, int i) {
        Object obj = dq2Var.a;
        if ((i & 2) != 0) {
            tb1Var = dq2Var.b;
        }
        tb1 tb1Var2 = tb1Var;
        xu4 xu4Var = dq2Var.c;
        Object obj2 = dq2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = dq2Var.e;
        }
        return new dq2(obj, tb1Var2, xu4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dq2)) {
            return false;
        }
        dq2 dq2Var = (dq2) obj;
        if (lv5.a(this.a, dq2Var.a) && lv5.a(this.b, dq2Var.b) && lv5.a(this.c, dq2Var.c) && lv5.a(this.d, dq2Var.d) && lv5.a(this.e, dq2Var.e)) {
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
        tb1 tb1Var = this.b;
        if (tb1Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = tb1Var.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        xu4 xu4Var = this.c;
        if (xu4Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = xu4Var.hashCode();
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

    public dq2(Object obj, tb1 tb1Var, xu4 xu4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = tb1Var;
        this.c = xu4Var;
        this.d = obj2;
        this.e = th;
    }
}
