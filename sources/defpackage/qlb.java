package defpackage;
public final class qlb extends IllegalStateException {
    public final byte a;
    public final int b;

    public qlb(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qlb.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && qlb.class == obj.getClass()) {
                qlb qlbVar = (qlb) obj;
                if (this.a == qlbVar.a && this.b == qlbVar.b) {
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
