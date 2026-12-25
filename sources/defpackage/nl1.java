package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class nl1 extends zh0 {
    public u06 i;
    public u06 j;

    @Override
    public final d50 a(d50 d50Var) {
        boolean z;
        boolean z2;
        u06 u06Var = this.i;
        if (u06Var == null) {
            return d50.e;
        }
        int i = d50Var.c;
        int i2 = d50Var.b;
        if (swc.P(i)) {
            int i3 = u06Var.b;
            if (i2 != i3) {
                z = true;
            } else {
                z = false;
            }
            for (int i4 = 0; i4 < i3; i4++) {
                int b = u06Var.b(i4);
                if (b < i2) {
                    if (b != i4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z |= z2;
                } else {
                    throw new g50("Channel map (" + u06Var + ") trying to access non-existent input channel.", d50Var);
                }
            }
            if (z) {
                return new d50(d50Var.a, i3, d50Var.c);
            }
            return d50.e;
        }
        throw new g50(d50Var);
    }

    @Override
    public final void b() {
        this.j = this.i;
    }

    @Override
    public final void f(ByteBuffer byteBuffer) {
        int i;
        boolean z;
        int i2;
        int i3;
        u06 u06Var = this.j;
        u06Var.getClass();
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer l = l(((limit - position) / this.b.d) * this.c.d);
        while (position < limit) {
            for (int i4 = 0; i4 < u06Var.b; i4++) {
                int w = (swc.w(this.b.c) * u06Var.b(i4)) + position;
                int i5 = this.b.c;
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 != 4) {
                            if (i5 != 21) {
                                if (i5 != 22) {
                                    if (i5 != 268435456) {
                                        if (i5 != 1342177280) {
                                            if (i5 != 1610612736) {
                                                if (i5 != 1879048192) {
                                                    if (i5 != 1895825408) {
                                                        if (i5 != 1912602624) {
                                                            pod.g(this.b.c, "Unexpected encoding: ");
                                                            return;
                                                        }
                                                    }
                                                }
                                                l.putDouble(byteBuffer.getDouble(w));
                                            }
                                        }
                                    }
                                }
                                l.putInt(byteBuffer.getInt(w));
                            }
                            ByteOrder order = byteBuffer.order();
                            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                            if (order == byteOrder) {
                                i = w;
                            } else {
                                i = w + 2;
                            }
                            byte b = byteBuffer.get(i);
                            byte b2 = byteBuffer.get(w + 1);
                            if (byteBuffer.order() == byteOrder) {
                                w += 2;
                            }
                            int i6 = ((((b << 24) & (-16777216)) | ((b2 << 16) & 16711680)) | ((byteBuffer.get(w) << 8) & 65280)) >> 8;
                            boolean z2 = true;
                            if (((-16777216) & i6) != 0 && (i6 & (-8388608)) != -8388608) {
                                z = false;
                            } else {
                                z = true;
                            }
                            tjf.h(z, "Value out of range of 24-bit integer: %s", Integer.toHexString(i6));
                            if (l.remaining() < 3) {
                                z2 = false;
                            }
                            tjf.f(z2);
                            if (l.order() == byteOrder) {
                                i2 = (i6 & 16711680) >> 16;
                            } else {
                                i2 = i6 & 255;
                            }
                            byte b3 = (byte) i2;
                            byte b4 = (byte) ((65280 & i6) >> 8);
                            if (l.order() == byteOrder) {
                                i3 = i6 & 255;
                            } else {
                                i3 = (i6 & 16711680) >> 16;
                            }
                            l.put(b3).put(b4).put((byte) i3);
                        }
                        l.putFloat(byteBuffer.getFloat(w));
                    } else {
                        l.put(byteBuffer.get(w));
                    }
                }
                l.putShort(byteBuffer.getShort(w));
            }
            position += this.b.d;
        }
        byteBuffer.position(limit);
        l.flip();
    }

    @Override
    public final void k() {
        this.j = null;
        this.i = null;
    }
}
