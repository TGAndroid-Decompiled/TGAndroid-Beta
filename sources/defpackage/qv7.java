package defpackage;
public final class qv7 implements kt7 {
    public final int a;

    public qv7(int i) {
        boolean z;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        } else {
            z = true;
        }
        i4h.e("Unsupported orientation", z);
        this.a = i;
    }

    @Override
    public final cx4 a() {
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
        if ((obj instanceof qv7) && this.a == ((qv7) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 527 + this.a;
    }

    public final String toString() {
        return "Orientation= " + this.a;
    }

    @Override
    public final void b(r67 r67Var) {
    }
}
