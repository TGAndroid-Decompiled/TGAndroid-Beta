package defpackage;
public final class cjb extends IllegalStateException {
    public final byte a;
    public final int b;

    public cjb(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cjb.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && cjb.class == obj.getClass()) {
                cjb cjbVar = (cjb) obj;
                if (this.a == cjbVar.a && this.b == cjbVar.b) {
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
