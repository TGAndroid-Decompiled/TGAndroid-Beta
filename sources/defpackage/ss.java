package defpackage;
public final class ss extends ma {
    public final String c;
    public final byte d;

    public ss(int i, int i2, String str) {
        super(i, false);
        this.d = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ss.class == obj.getClass()) {
                ss ssVar = (ss) obj;
                if (this.d == ssVar.d && this.c.equals(ssVar.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
