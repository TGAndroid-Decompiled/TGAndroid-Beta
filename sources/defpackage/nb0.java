package defpackage;
public final class nb0 extends w43 {
    public final long a;
    public final String b;
    public final pb0 c;
    public final zb0 d;
    public final ac0 e;
    public final ec0 f;

    public nb0(long j, String str, pb0 pb0Var, zb0 zb0Var, ac0 ac0Var, ec0 ec0Var) {
        this.a = j;
        this.b = str;
        this.c = pb0Var;
        this.d = zb0Var;
        this.e = ac0Var;
        this.f = ec0Var;
    }

    public final mb0 a() {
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
            if (obj instanceof w43) {
                nb0 nb0Var = (nb0) ((w43) obj);
                if (this.a == nb0Var.a && this.b.equals(nb0Var.b) && this.c.equals(nb0Var.c) && this.d.equals(nb0Var.d)) {
                    ac0 ac0Var = nb0Var.e;
                    ac0 ac0Var2 = this.e;
                    if (ac0Var2 == null) {
                        if (ac0Var != null) {
                            return false;
                        }
                    } else if (!ac0Var2.equals(ac0Var)) {
                        return false;
                    }
                    ec0 ec0Var = nb0Var.f;
                    ec0 ec0Var2 = this.f;
                    if (ec0Var2 == null) {
                        if (ec0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (ec0Var2.equals(ec0Var)) {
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
        ac0 ac0Var = this.e;
        if (ac0Var == null) {
            hashCode = 0;
        } else {
            hashCode = ac0Var.hashCode();
        }
        int i2 = (hashCode2 ^ hashCode) * 1000003;
        ec0 ec0Var = this.f;
        if (ec0Var != null) {
            i = ec0Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
