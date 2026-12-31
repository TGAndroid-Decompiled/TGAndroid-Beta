package defpackage;
public final class tgb extends IllegalStateException {
    public final byte a;
    public final int b;

    public tgb(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tgb.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && tgb.class == obj.getClass()) {
                tgb tgbVar = (tgb) obj;
                if (this.a == tgbVar.a && this.b == tgbVar.b) {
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
