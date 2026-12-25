package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class jd9 implements l68 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final hj4 f = new hj4("key", y50.o(y50.n(fd9.class, new yz(1))));
    public static final hj4 g = new hj4("value", y50.o(y50.n(fd9.class, new yz(2))));
    public static final q96 h = new q96((byte) 1);
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final ld9 d = new ld9(this, (byte) 0);

    public jd9(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int k(hj4 hj4Var) {
        fd9 fd9Var = (fd9) hj4Var.b(fd9.class);
        if (fd9Var != null) {
            return fd9Var.tag();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final l68 a(hj4 hj4Var, Object obj) {
        i(hj4Var, obj, true);
        return this;
    }

    public final void b(hj4 hj4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((k(hj4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(hj4 hj4Var, int i, boolean z) {
        if (!z || i != 0) {
            fd9 fd9Var = (fd9) hj4Var.b(fd9.class);
            if (fd9Var != null) {
                int ordinal = fd9Var.intEncoding().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((fd9Var.tag() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(fd9Var.tag() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(fd9Var.tag() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    @Override
    public final l68 d(hj4 hj4Var, boolean z) {
        c(hj4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final l68 e(hj4 hj4Var, int i) {
        c(hj4Var, i, true);
        return this;
    }

    @Override
    public final l68 f(hj4 hj4Var, double d) {
        b(hj4Var, d, true);
        return this;
    }

    @Override
    public final l68 g(hj4 hj4Var, long j) {
        h(hj4Var, j, true);
        return this;
    }

    public final void h(hj4 hj4Var, long j, boolean z) {
        if (!z || j != 0) {
            fd9 fd9Var = (fd9) hj4Var.b(fd9.class);
            if (fd9Var != null) {
                int ordinal = fd9Var.intEncoding().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((fd9Var.tag() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(fd9Var.tag() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(fd9Var.tag() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(hj4 hj4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((k(hj4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    i(hj4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    j(h, hj4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(hj4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((k(hj4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                h(hj4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                c(hj4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((k(hj4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                k68 k68Var = (k68) this.b.get(obj.getClass());
                if (k68Var != null) {
                    j(k68Var, hj4Var, obj, z);
                    return;
                }
                lxc lxcVar = (lxc) this.c.get(obj.getClass());
                if (lxcVar != null) {
                    ld9 ld9Var = this.d;
                    ld9Var.b = false;
                    ld9Var.d = hj4Var;
                    ld9Var.c = z;
                    lxcVar.a(obj, ld9Var);
                } else if (obj instanceof dd9) {
                    c(hj4Var, ((dd9) obj).a(), true);
                } else if (obj instanceof Enum) {
                    c(hj4Var, ((Enum) obj).ordinal(), true);
                } else {
                    j(c4e.a, hj4Var, obj, z);
                }
            }
        }
    }

    public final void j(k68 k68Var, hj4 hj4Var, Object obj, boolean z) {
        tf6 tf6Var = new tf6((byte) 0);
        tf6Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = tf6Var;
            k68Var.a(obj, this);
            this.a = outputStream;
            long j = tf6Var.b;
            tf6Var.close();
            if (z && j == 0) {
                return;
            }
            l((k(hj4Var) << 3) | 2);
            m(j);
            k68Var.a(obj, this);
        } catch (Throwable th) {
            try {
                tf6Var.close();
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
