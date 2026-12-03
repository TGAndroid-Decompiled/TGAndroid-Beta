package defpackage;
public final class ujb extends IllegalStateException {
    public final byte a;
    public final int b;

    public ujb(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ujb.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ujb.class == obj.getClass()) {
                ujb ujbVar = (ujb) obj;
                if (this.a == ujbVar.a && this.b == ujbVar.b) {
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
