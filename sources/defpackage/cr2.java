package defpackage;

import java.util.concurrent.CancellationException;
public final class cr2 {
    public final Object a;
    public final tb1 b;
    public final mt4 c;
    public final Object d;
    public final Throwable e;

    public cr2(java.lang.Object r3, defpackage.tb1 r4, defpackage.mt4 r5, java.util.concurrent.CancellationException r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr2.<init>(java.lang.Object, tb1, mt4, java.util.concurrent.CancellationException, int):void");
    }

    public static cr2 a(cr2 cr2Var, tb1 tb1Var, CancellationException cancellationException, int i) {
        Object obj = cr2Var.a;
        if ((i & 2) != 0) {
            tb1Var = cr2Var.b;
        }
        tb1 tb1Var2 = tb1Var;
        mt4 mt4Var = cr2Var.c;
        Object obj2 = cr2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = cr2Var.e;
        }
        return new cr2(obj, tb1Var2, mt4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cr2)) {
            return false;
        }
        cr2 cr2Var = (cr2) obj;
        if (pt5.a(this.a, cr2Var.a) && pt5.a(this.b, cr2Var.b) && pt5.a(this.c, cr2Var.c) && pt5.a(this.d, cr2Var.d) && pt5.a(this.e, cr2Var.e)) {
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
        mt4 mt4Var = this.c;
        if (mt4Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = mt4Var.hashCode();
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

    public cr2(Object obj, tb1 tb1Var, mt4 mt4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = tb1Var;
        this.c = mt4Var;
        this.d = obj2;
        this.e = th;
    }
}
