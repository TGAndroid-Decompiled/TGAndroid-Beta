package defpackage;
public final class dmb extends IllegalStateException {
    public final byte a;
    public final int b;

    public dmb(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dmb.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && dmb.class == obj.getClass()) {
                dmb dmbVar = (dmb) obj;
                if (this.a == dmbVar.a && this.b == dmbVar.b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
