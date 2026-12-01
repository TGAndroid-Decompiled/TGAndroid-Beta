package defpackage;

import sun.misc.Unsafe;
public final class naf extends ffc {
    public final byte b;

    public naf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (raf.g) {
                    return raf.n(j, obj);
                }
                return raf.o(j, obj);
            default:
                if (raf.g) {
                    return raf.n(j, obj);
                }
                return raf.o(j, obj);
        }
    }

    @Override
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (raf.g) {
                    raf.h(j, obj, b);
                    return;
                } else {
                    raf.j(obj, j, b);
                    return;
                }
            default:
                if (raf.g) {
                    raf.h(j, obj, b);
                    return;
                } else {
                    raf.j(obj, j, b);
                    return;
                }
        }
    }

    @Override
    public final void m(Object obj, long j, double d) {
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
    public final void n(Object obj, long j, float f) {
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
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (raf.g) {
                    raf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    return;
                } else {
                    raf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    return;
                }
            default:
                if (raf.g) {
                    raf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    return;
                } else {
                    raf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    return;
                }
        }
    }

    @Override
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (raf.g) {
                    if (raf.n(j, obj) == 0) {
                        return false;
                    }
                } else if (raf.o(j, obj) == 0) {
                    return false;
                }
                return true;
            default:
                if (raf.g) {
                    if (raf.n(j, obj) == 0) {
                        return false;
                    }
                } else if (raf.o(j, obj) == 0) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final float r(long j, Object obj) {
        switch (this.b) {
            case 0:
                return Float.intBitsToFloat(this.a.getInt(obj, j));
            default:
                return Float.intBitsToFloat(this.a.getInt(obj, j));
        }
    }

    @Override
    public final double t(long j, Object obj) {
        switch (this.b) {
            case 0:
                return Double.longBitsToDouble(this.a.getLong(obj, j));
            default:
                return Double.longBitsToDouble(this.a.getLong(obj, j));
        }
    }
}
