package defpackage;
public final class hmb extends IllegalStateException {
    public final byte a;
    public final int b;

    public hmb(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hmb.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && hmb.class == obj.getClass()) {
                hmb hmbVar = (hmb) obj;
                if (this.a == hmbVar.a && this.b == hmbVar.b) {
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
