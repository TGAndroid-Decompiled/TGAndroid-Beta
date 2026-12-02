package defpackage;
public final class vjb extends IllegalStateException {
    public final byte a;
    public final int b;

    public vjb(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vjb.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && vjb.class == obj.getClass()) {
                vjb vjbVar = (vjb) obj;
                if (this.a == vjbVar.a && this.b == vjbVar.b) {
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
