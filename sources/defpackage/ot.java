package defpackage;
public final class ot extends na {
    public final String c;
    public final byte d;

    public ot(int i, int i2, String str) {
        super(i, false);
        this.d = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ot.class == obj.getClass()) {
                ot otVar = (ot) obj;
                if (this.d == otVar.d && this.c.equals(otVar.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
