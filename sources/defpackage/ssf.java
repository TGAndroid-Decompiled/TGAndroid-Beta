package defpackage;

import sun.misc.Unsafe;
public final class ssf extends mvc {
    public final byte b;

    public ssf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (wsf.g) {
                    return wsf.n(j, obj);
                }
                return wsf.o(j, obj);
            default:
                if (wsf.g) {
                    return wsf.n(j, obj);
                }
                return wsf.o(j, obj);
        }
    }

    @Override
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (wsf.g) {
                    wsf.h(j, obj, b);
                    return;
                } else {
                    wsf.j(obj, j, b);
                    return;
                }
            default:
                if (wsf.g) {
                    wsf.h(j, obj, b);
                    return;
                } else {
                    wsf.j(obj, j, b);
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
                if (wsf.g) {
                    wsf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    return;
                } else {
                    wsf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    return;
                }
            default:
                if (wsf.g) {
                    wsf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    return;
                } else {
                    wsf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    return;
                }
        }
    }

    @Override
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (wsf.g) {
                    if (wsf.n(j, obj) == 0) {
                        return false;
                    }
                } else if (wsf.o(j, obj) == 0) {
                    return false;
                }
                return true;
            default:
                if (wsf.g) {
                    if (wsf.n(j, obj) == 0) {
                        return false;
                    }
                } else if (wsf.o(j, obj) == 0) {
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
