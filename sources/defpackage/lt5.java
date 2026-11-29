package defpackage;
public final class lt5 extends qn5 {
    public final String b;
    public final String c;
    public final String d;

    public lt5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && lt5.class == obj.getClass()) {
                lt5 lt5Var = (lt5) obj;
                if (this.c.equals(lt5Var.c) && this.b.equals(lt5Var.b) && this.d.equals(lt5Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.d.hashCode() + ht2.j(ht2.j(527, 31, this.b), 31, this.c);
    }

    @Override
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
