package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class a29 implements yv7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final ld4 f = new ld4("key", z00.n(z00.m(x19.class, new iy(1))));
    public static final ld4 g = new ld4("value", z00.n(z00.m(x19.class, new iy(2))));
    public static final o06 h = new o06((byte) 1);
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final c29 d = new c29(this, (byte) 0);

    public a29(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int k(ld4 ld4Var) {
        x19 x19Var = (x19) ld4Var.b(x19.class);
        if (x19Var != null) {
            return x19Var.tag();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final yv7 a(ld4 ld4Var, Object obj) {
        i(ld4Var, obj, true);
        return this;
    }

    public final void b(ld4 ld4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((k(ld4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(ld4 ld4Var, int i, boolean z) {
        if (!z || i != 0) {
            x19 x19Var = (x19) ld4Var.b(x19.class);
            if (x19Var != null) {
                int ordinal = x19Var.intEncoding().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((x19Var.tag() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(x19Var.tag() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(x19Var.tag() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    @Override
    public final yv7 d(ld4 ld4Var, boolean z) {
        c(ld4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final yv7 e(ld4 ld4Var, int i) {
        c(ld4Var, i, true);
        return this;
    }

    @Override
    public final yv7 f(ld4 ld4Var, double d) {
        b(ld4Var, d, true);
        return this;
    }

    @Override
    public final yv7 g(ld4 ld4Var, long j) {
        h(ld4Var, j, true);
        return this;
    }

    public final void h(ld4 ld4Var, long j, boolean z) {
        if (!z || j != 0) {
            x19 x19Var = (x19) ld4Var.b(x19.class);
            if (x19Var != null) {
                int ordinal = x19Var.intEncoding().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((x19Var.tag() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(x19Var.tag() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(x19Var.tag() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(ld4 ld4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((k(ld4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    i(ld4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    j(h, ld4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(ld4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((k(ld4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                h(ld4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                c(ld4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((k(ld4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                xv7 xv7Var = (xv7) this.b.get(obj.getClass());
                if (xv7Var != null) {
                    j(xv7Var, ld4Var, obj, z);
                    return;
                }
                zic zicVar = (zic) this.c.get(obj.getClass());
                if (zicVar != null) {
                    c29 c29Var = this.d;
                    c29Var.b = false;
                    c29Var.d = ld4Var;
                    c29Var.c = z;
                    zicVar.a(obj, c29Var);
                } else if (obj instanceof v19) {
                    c(ld4Var, ((v19) obj).a(), true);
                } else if (obj instanceof Enum) {
                    c(ld4Var, ((Enum) obj).ordinal(), true);
                } else {
                    j(ynd.a, ld4Var, obj, z);
                }
            }
        }
    }

    public final void j(xv7 xv7Var, ld4 ld4Var, Object obj, boolean z) {
        o66 o66Var = new o66((byte) 0);
        o66Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = o66Var;
            xv7Var.a(obj, this);
            this.a = outputStream;
            long j = o66Var.b;
            o66Var.close();
            if (z && j == 0) {
                return;
            }
            l((k(ld4Var) << 3) | 2);
            m(j);
            xv7Var.a(obj, this);
        } catch (Throwable th) {
            try {
                o66Var.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void l(int i) {
        while (true) {
            int i2 = ((i & (-128)) > 0L ? 1 : ((i & (-128)) == 0L ? 0 : -1));
            OutputStream outputStream = this.a;
            if (i2 != 0) {
                outputStream.write((i & 127) | 128);
                i >>>= 7;
            } else {
                outputStream.write(i & 127);
                return;
            }
        }
    }

    public final void m(long j) {
        while (true) {
            int i = (((-128) & j) > 0L ? 1 : (((-128) & j) == 0L ? 0 : -1));
            OutputStream outputStream = this.a;
            if (i != 0) {
                outputStream.write((((int) j) & 127) | 128);
                j >>>= 7;
            } else {
                outputStream.write(((int) j) & 127);
                return;
            }
        }
    }
}
