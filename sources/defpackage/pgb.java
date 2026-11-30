package defpackage;
public final class pgb extends IllegalStateException {
    public final byte a;
    public final int b;

    public pgb(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pgb.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && pgb.class == obj.getClass()) {
                pgb pgbVar = (pgb) obj;
                if (this.a == pgbVar.a && this.b == pgbVar.b) {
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
