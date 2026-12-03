package defpackage;

import java.util.concurrent.CancellationException;
public final class mr2 {
    public final Object a;
    public final rb1 b;
    public final bv4 c;
    public final Object d;
    public final Throwable e;

    public mr2(java.lang.Object r3, defpackage.rb1 r4, defpackage.bv4 r5, java.util.concurrent.CancellationException r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr2.<init>(java.lang.Object, rb1, bv4, java.util.concurrent.CancellationException, int):void");
    }

    public static mr2 a(mr2 mr2Var, rb1 rb1Var, CancellationException cancellationException, int i) {
        Object obj = mr2Var.a;
        if ((i & 2) != 0) {
            rb1Var = mr2Var.b;
        }
        rb1 rb1Var2 = rb1Var;
        bv4 bv4Var = mr2Var.c;
        Object obj2 = mr2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = mr2Var.e;
        }
        return new mr2(obj, rb1Var2, bv4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mr2)) {
            return false;
        }
        mr2 mr2Var = (mr2) obj;
        if (ov5.a(this.a, mr2Var.a) && ov5.a(this.b, mr2Var.b) && ov5.a(this.c, mr2Var.c) && ov5.a(this.d, mr2Var.d) && ov5.a(this.e, mr2Var.e)) {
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
        rb1 rb1Var = this.b;
        if (rb1Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = rb1Var.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        bv4 bv4Var = this.c;
        if (bv4Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bv4Var.hashCode();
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

    public mr2(Object obj, rb1 rb1Var, bv4 bv4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = rb1Var;
        this.c = bv4Var;
        this.d = obj2;
        this.e = th;
    }
}
