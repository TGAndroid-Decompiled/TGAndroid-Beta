package defpackage;
public final class va0 extends t13 {
    public final long a;
    public final String b;
    public final xa0 c;
    public final hb0 d;
    public final ib0 e;
    public final mb0 f;

    public va0(long j, String str, xa0 xa0Var, hb0 hb0Var, ib0 ib0Var, mb0 mb0Var) {
        this.a = j;
        this.b = str;
        this.c = xa0Var;
        this.d = hb0Var;
        this.e = ib0Var;
        this.f = mb0Var;
    }

    public final ua0 a() {
        ?? obj = new Object();
        obj.b = this.a;
        obj.c = this.b;
        obj.d = this.c;
        obj.e = this.d;
        obj.f = this.e;
        obj.g = this.f;
        obj.a = (byte) 1;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof t13) {
                va0 va0Var = (va0) ((t13) obj);
                if (this.a == va0Var.a && this.b.equals(va0Var.b) && this.c.equals(va0Var.c) && this.d.equals(va0Var.d)) {
                    ib0 ib0Var = va0Var.e;
                    ib0 ib0Var2 = this.e;
                    if (ib0Var2 == null) {
                        if (ib0Var != null) {
                            return false;
                        }
                    } else if (!ib0Var2.equals(ib0Var)) {
                        return false;
                    }
                    mb0 mb0Var = va0Var.f;
                    mb0 mb0Var2 = this.f;
                    if (mb0Var2 == null) {
                        if (mb0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (mb0Var2.equals(mb0Var)) {
                        return true;
                    } else {
                        return false;
                    }
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        long j = this.a;
        int hashCode2 = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        int i = 0;
        ib0 ib0Var = this.e;
        if (ib0Var == null) {
            hashCode = 0;
        } else {
            hashCode = ib0Var.hashCode();
        }
        int i2 = (hashCode2 ^ hashCode) * 1000003;
        mb0 mb0Var = this.f;
        if (mb0Var != null) {
            i = mb0Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
