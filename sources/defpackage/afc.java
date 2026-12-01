package defpackage;

import sun.misc.Unsafe;
public final class afc extends cfc {
    public final byte b;

    public afc(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (dfc.g) {
                    return dfc.e(j, obj);
                }
                if (((byte) ((dfc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0) {
                    return true;
                }
                return false;
            default:
                if (dfc.g) {
                    return dfc.e(j, obj);
                }
                if (((byte) ((dfc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final double b(long j, Object obj) {
        switch (this.b) {
            case 0:
                return Double.longBitsToDouble(this.a.getLong(obj, j));
            default:
                return Double.longBitsToDouble(this.a.getLong(obj, j));
        }
    }

    @Override
    public final float c(long j, Object obj) {
        switch (this.b) {
            case 0:
                return Float.intBitsToFloat(this.a.getInt(obj, j));
            default:
                return Float.intBitsToFloat(this.a.getInt(obj, j));
        }
    }

    @Override
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (dfc.g) {
                    dfc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    return;
                } else {
                    dfc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    return;
                }
            default:
                if (dfc.g) {
                    dfc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    return;
                } else {
                    dfc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    return;
                }
        }
    }

    @Override
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (dfc.g) {
                    dfc.k(j, obj, b);
                    return;
                } else {
                    dfc.l(j, obj, b);
                    return;
                }
            default:
                if (dfc.g) {
                    dfc.k(j, obj, b);
                    return;
                } else {
                    dfc.l(j, obj, b);
                    return;
                }
        }
    }

    @Override
    public final void f(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                return;
            default:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                return;
        }
    }

    @Override
    public final void g(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                return;
            default:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                return;
        }
    }

    @Override
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
