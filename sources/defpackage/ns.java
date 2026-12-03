package defpackage;
public final class ns extends ka {
    public final String c;
    public final byte d;

    public ns(int i, int i2, String str) {
        super(i, false);
        this.d = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ns.class == obj.getClass()) {
                ns nsVar = (ns) obj;
                if (this.d == nsVar.d && this.c.equals(nsVar.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
