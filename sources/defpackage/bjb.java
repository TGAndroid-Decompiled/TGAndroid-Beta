package defpackage;
public final class bjb extends IllegalStateException {
    public final byte a;
    public final int b;

    public bjb(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bjb.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && bjb.class == obj.getClass()) {
                bjb bjbVar = (bjb) obj;
                if (this.a == bjbVar.a && this.b == bjbVar.b) {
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
