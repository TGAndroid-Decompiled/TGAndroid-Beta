package defpackage;
public final class bu extends na {
    public final String c;
    public final byte d;

    public bu(int i, int i2, String str) {
        super(i, false);
        this.d = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && bu.class == obj.getClass()) {
                bu buVar = (bu) obj;
                if (this.d == buVar.d && this.c.equals(buVar.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
