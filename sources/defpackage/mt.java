package defpackage;
public final class mt extends la {
    public final String c;
    public final byte d;

    public mt(int i, int i2, String str) {
        super(i, false);
        this.d = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && mt.class == obj.getClass()) {
                mt mtVar = (mt) obj;
                if (this.d == mtVar.d && this.c.equals(mtVar.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
