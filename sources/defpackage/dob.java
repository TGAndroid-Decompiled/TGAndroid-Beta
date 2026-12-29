package defpackage;
public final class dob extends IllegalStateException {
    public final byte a;
    public final int b;

    public dob(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dob.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && dob.class == obj.getClass()) {
                dob dobVar = (dob) obj;
                if (this.a == dobVar.a && this.b == dobVar.b) {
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
