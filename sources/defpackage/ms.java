package defpackage;
public final class ms extends ka {
    public final String c;
    public final byte d;

    public ms(int i, int i2, String str) {
        super(i, false);
        this.d = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ms.class == obj.getClass()) {
                ms msVar = (ms) obj;
                if (this.d == msVar.d && this.c.equals(msVar.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
