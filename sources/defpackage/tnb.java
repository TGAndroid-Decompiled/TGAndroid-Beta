package defpackage;
public final class tnb extends IllegalStateException {
    public final byte a;
    public final int b;

    public tnb(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tnb.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && tnb.class == obj.getClass()) {
                tnb tnbVar = (tnb) obj;
                if (this.a == tnbVar.a && this.b == tnbVar.b) {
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
