package defpackage;

import java.util.concurrent.CancellationException;
public final class mt2 {
    public final Object a;
    public final wc1 b;
    public final n05 c;
    public final Object d;
    public final Throwable e;

    public mt2(java.lang.Object r3, defpackage.wc1 r4, defpackage.n05 r5, java.util.concurrent.CancellationException r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mt2.<init>(java.lang.Object, wc1, n05, java.util.concurrent.CancellationException, int):void");
    }

    public static mt2 a(mt2 mt2Var, wc1 wc1Var, CancellationException cancellationException, int i) {
        Object obj = mt2Var.a;
        if ((i & 2) != 0) {
            wc1Var = mt2Var.b;
        }
        wc1 wc1Var2 = wc1Var;
        n05 n05Var = mt2Var.c;
        Object obj2 = mt2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = mt2Var.e;
        }
        return new mt2(obj, wc1Var2, n05Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mt2)) {
            return false;
        }
        mt2 mt2Var = (mt2) obj;
        if (j36.a(this.a, mt2Var.a) && j36.a(this.b, mt2Var.b) && j36.a(this.c, mt2Var.c) && j36.a(this.d, mt2Var.d) && j36.a(this.e, mt2Var.e)) {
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
        wc1 wc1Var = this.b;
        if (wc1Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = wc1Var.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        n05 n05Var = this.c;
        if (n05Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = n05Var.hashCode();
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

    public mt2(Object obj, wc1 wc1Var, n05 n05Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = wc1Var;
        this.c = n05Var;
        this.d = obj2;
        this.e = th;
    }
}
