package defpackage;
public final class qa0 extends f03 {
    public final long a;
    public final String b;
    public final sa0 c;
    public final cb0 d;
    public final db0 e;
    public final hb0 f;

    public qa0(long j, String str, sa0 sa0Var, cb0 cb0Var, db0 db0Var, hb0 hb0Var) {
        this.a = j;
        this.b = str;
        this.c = sa0Var;
        this.d = cb0Var;
        this.e = db0Var;
        this.f = hb0Var;
    }

    public final pa0 a() {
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
            if (obj instanceof f03) {
                qa0 qa0Var = (qa0) ((f03) obj);
                if (this.a == qa0Var.a && this.b.equals(qa0Var.b) && this.c.equals(qa0Var.c) && this.d.equals(qa0Var.d)) {
                    db0 db0Var = qa0Var.e;
                    db0 db0Var2 = this.e;
                    if (db0Var2 == null) {
                        if (db0Var != null) {
                            return false;
                        }
                    } else if (!db0Var2.equals(db0Var)) {
                        return false;
                    }
                    hb0 hb0Var = qa0Var.f;
                    hb0 hb0Var2 = this.f;
                    if (hb0Var2 == null) {
                        if (hb0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (hb0Var2.equals(hb0Var)) {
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
        db0 db0Var = this.e;
        if (db0Var == null) {
            hashCode = 0;
        } else {
            hashCode = db0Var.hashCode();
        }
        int i2 = (hashCode2 ^ hashCode) * 1000003;
        hb0 hb0Var = this.f;
        if (hb0Var != null) {
            i = hb0Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
