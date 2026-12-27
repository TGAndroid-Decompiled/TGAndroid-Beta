package defpackage;
public final class rxb extends IllegalStateException {
    public final byte a;
    public final int b;

    public rxb(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rxb.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && rxb.class == obj.getClass()) {
                rxb rxbVar = (rxb) obj;
                if (this.a == rxbVar.a && this.b == rxbVar.b) {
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
