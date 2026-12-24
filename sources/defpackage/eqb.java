package defpackage;
public final class eqb extends IllegalStateException {
    public final byte a;
    public final int b;

    public eqb(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eqb.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && eqb.class == obj.getClass()) {
                eqb eqbVar = (eqb) obj;
                if (this.a == eqbVar.a && this.b == eqbVar.b) {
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
