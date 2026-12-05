package defpackage;
public final class ilb extends IllegalStateException {
    public final byte a;
    public final int b;

    public ilb(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ilb.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ilb.class == obj.getClass()) {
                ilb ilbVar = (ilb) obj;
                if (this.a == ilbVar.a && this.b == ilbVar.b) {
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
