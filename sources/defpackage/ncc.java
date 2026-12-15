package defpackage;
public final class ncc {
    public static final ncc b;
    public static final String c;
    public final zu5 a;

    static {
        xu5 xu5Var = zu5.b;
        b = new ncc(ji9.e);
        String str = pmc.a;
        c = "0";
    }

    public ncc(ji9 ji9Var) {
        this.a = zu5.q(ji9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            zu5 zu5Var = this.a;
            if (i2 >= zu5Var.size()) {
                return false;
            }
            mcc mccVar = (mcc) zu5Var.get(i2);
            boolean[] zArr = mccVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (zArr[i3]) {
                    if (mccVar.b.c == i) {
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
        if (obj != null && ncc.class == obj.getClass()) {
            return this.a.equals(((ncc) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
