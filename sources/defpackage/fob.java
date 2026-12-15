package defpackage;
public final class fob extends IllegalStateException {
    public final byte a;
    public final int b;

    public fob(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fob.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && fob.class == obj.getClass()) {
                fob fobVar = (fob) obj;
                if (this.a == fobVar.a && this.b == fobVar.b) {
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
