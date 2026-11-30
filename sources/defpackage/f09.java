package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class f09 implements du7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final ub4 f = new ub4("key", b00.n(b00.m(c09.class, new vx(1))));
    public static final ub4 g = new ub4("value", b00.n(b00.m(c09.class, new vx(2))));
    public static final wy5 h = new wy5((byte) 1);
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final h09 d = new h09(this, (byte) 0);

    public f09(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int k(ub4 ub4Var) {
        c09 c09Var = (c09) ub4Var.b(c09.class);
        if (c09Var != null) {
            return c09Var.tag();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final du7 a(ub4 ub4Var, Object obj) {
        i(ub4Var, obj, true);
        return this;
    }

    public final void b(ub4 ub4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((k(ub4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(ub4 ub4Var, int i, boolean z) {
        if (!z || i != 0) {
            c09 c09Var = (c09) ub4Var.b(c09.class);
            if (c09Var != null) {
                int ordinal = c09Var.intEncoding().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((c09Var.tag() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(c09Var.tag() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(c09Var.tag() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    @Override
    public final du7 d(ub4 ub4Var, boolean z) {
        c(ub4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final du7 e(ub4 ub4Var, int i) {
        c(ub4Var, i, true);
        return this;
    }

    @Override
    public final du7 f(ub4 ub4Var, double d) {
        b(ub4Var, d, true);
        return this;
    }

    @Override
    public final du7 g(ub4 ub4Var, long j) {
        h(ub4Var, j, true);
        return this;
    }

    public final void h(ub4 ub4Var, long j, boolean z) {
        if (!z || j != 0) {
            c09 c09Var = (c09) ub4Var.b(c09.class);
            if (c09Var != null) {
                int ordinal = c09Var.intEncoding().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((c09Var.tag() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(c09Var.tag() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(c09Var.tag() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(ub4 ub4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((k(ub4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    i(ub4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    j(h, ub4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(ub4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((k(ub4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                h(ub4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                c(ub4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((k(ub4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                cu7 cu7Var = (cu7) this.b.get(obj.getClass());
                if (cu7Var != null) {
                    j(cu7Var, ub4Var, obj, z);
                    return;
                }
                wgc wgcVar = (wgc) this.c.get(obj.getClass());
                if (wgcVar != null) {
                    h09 h09Var = this.d;
                    h09Var.b = false;
                    h09Var.d = ub4Var;
                    h09Var.c = z;
                    wgcVar.a(obj, h09Var);
                } else if (obj instanceof a09) {
                    c(ub4Var, ((a09) obj).a(), true);
                } else if (obj instanceof Enum) {
                    c(ub4Var, ((Enum) obj).ordinal(), true);
                } else {
                    j(uld.a, ub4Var, obj, z);
                }
            }
        }
    }

    public final void j(cu7 cu7Var, ub4 ub4Var, Object obj, boolean z) {
        w46 w46Var = new w46((byte) 0);
        w46Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = w46Var;
            cu7Var.a(obj, this);
            this.a = outputStream;
            long j = w46Var.b;
            w46Var.close();
            if (z && j == 0) {
                return;
            }
            l((k(ub4Var) << 3) | 2);
            m(j);
            cu7Var.a(obj, this);
        } catch (Throwable th) {
            try {
                w46Var.close();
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
