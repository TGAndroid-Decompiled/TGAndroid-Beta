package defpackage;
public final class aob extends IllegalStateException {
    public final byte a;
    public final int b;

    public aob(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aob.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && aob.class == obj.getClass()) {
                aob aobVar = (aob) obj;
                if (this.a == aobVar.a && this.b == aobVar.b) {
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
