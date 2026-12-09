package defpackage;
public final class mmb extends IllegalStateException {
    public final byte a;
    public final int b;

    public mmb(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mmb.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && mmb.class == obj.getClass()) {
                mmb mmbVar = (mmb) obj;
                if (this.a == mmbVar.a && this.b == mmbVar.b) {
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
