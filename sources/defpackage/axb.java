package defpackage;
public final class axb extends IllegalStateException {
    public final byte a;
    public final int b;

    public axb(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.axb.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && axb.class == obj.getClass()) {
                axb axbVar = (axb) obj;
                if (this.a == axbVar.a && this.b == axbVar.b) {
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
