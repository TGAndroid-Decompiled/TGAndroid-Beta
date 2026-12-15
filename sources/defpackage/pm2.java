package defpackage;
public final class pm2 {
    public final String a;
    public final String b;

    public pm2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pm2) {
            pm2 pm2Var = (pm2) obj;
            if (this.a.equals(pm2Var.a) && this.b.equals(pm2Var.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
