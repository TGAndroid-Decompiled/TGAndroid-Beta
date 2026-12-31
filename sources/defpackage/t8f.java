package defpackage;
public final class t8f {
    public static final t8f b;
    public static final String c;
    public final vr5 a;

    static {
        mp4 mp4Var = vr5.b;
        b = new t8f(wd9.e);
        String str = pjf.a;
        c = "0";
    }

    public t8f(wd9 wd9Var) {
        this.a = vr5.q(wd9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            vr5 vr5Var = this.a;
            if (i2 >= vr5Var.size()) {
                return false;
            }
            s8f s8fVar = (s8f) vr5Var.get(i2);
            boolean[] zArr = s8fVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (zArr[i3]) {
                    if (s8fVar.b.c == i) {
                        return true;
                    }
                } else {
                    i3++;
                }
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t8f.class == obj.getClass()) {
            return this.a.equals(((t8f) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
