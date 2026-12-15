package defpackage;
public final class mo7 implements im7 {
    public final float a;
    public final float b;

    public mo7(float f, float f2) {
        boolean z;
        if (f >= -90.0f && f <= 90.0f && f2 >= -180.0f && f2 <= 180.0f) {
            z = true;
        } else {
            z = false;
        }
        k7f.e("Invalid latitude or longitude", z);
        this.a = f;
        this.b = f2;
    }

    @Override
    public final hs4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mo7.class == obj.getClass()) {
            mo7 mo7Var = (mo7) obj;
            if (this.a == mo7Var.a && this.b == mo7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.valueOf(this.b).hashCode() + ((Float.valueOf(this.a).hashCode() + 527) * 31);
    }

    public final String toString() {
        return "xyz: latitude=" + this.a + ", longitude=" + this.b;
    }

    @Override
    public final void b(qz6 qz6Var) {
    }
}
