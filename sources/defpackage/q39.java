package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class q39 implements ox7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final yd4 f = new yd4("key", f10.n(f10.m(n39.class, new oy(1))));
    public static final yd4 g = new yd4("value", f10.n(f10.m(n39.class, new oy(2))));
    public static final d16 h = new d16((byte) 1);
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final s39 d = new s39(this, (byte) 0);

    public q39(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int k(yd4 yd4Var) {
        n39 n39Var = (n39) yd4Var.b(n39.class);
        if (n39Var != null) {
            return n39Var.tag();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final ox7 a(yd4 yd4Var, Object obj) {
        i(yd4Var, obj, true);
        return this;
    }

    public final void b(yd4 yd4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((k(yd4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(yd4 yd4Var, int i, boolean z) {
        if (!z || i != 0) {
            n39 n39Var = (n39) yd4Var.b(n39.class);
            if (n39Var != null) {
                int ordinal = n39Var.intEncoding().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((n39Var.tag() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(n39Var.tag() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(n39Var.tag() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    @Override
    public final ox7 d(yd4 yd4Var, boolean z) {
        c(yd4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final ox7 e(yd4 yd4Var, int i) {
        c(yd4Var, i, true);
        return this;
    }

    @Override
    public final ox7 f(yd4 yd4Var, double d) {
        b(yd4Var, d, true);
        return this;
    }

    @Override
    public final ox7 g(yd4 yd4Var, long j) {
        h(yd4Var, j, true);
        return this;
    }

    public final void h(yd4 yd4Var, long j, boolean z) {
        if (!z || j != 0) {
            n39 n39Var = (n39) yd4Var.b(n39.class);
            if (n39Var != null) {
                int ordinal = n39Var.intEncoding().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((n39Var.tag() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(n39Var.tag() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(n39Var.tag() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(yd4 yd4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((k(yd4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    i(yd4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    j(h, yd4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(yd4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((k(yd4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                h(yd4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                c(yd4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((k(yd4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                nx7 nx7Var = (nx7) this.b.get(obj.getClass());
                if (nx7Var != null) {
                    j(nx7Var, yd4Var, obj, z);
                    return;
                }
                vkc vkcVar = (vkc) this.c.get(obj.getClass());
                if (vkcVar != null) {
                    s39 s39Var = this.d;
                    s39Var.b = false;
                    s39Var.d = yd4Var;
                    s39Var.c = z;
                    vkcVar.a(obj, s39Var);
                } else if (obj instanceof l39) {
                    c(yd4Var, ((l39) obj).a(), true);
                } else if (obj instanceof Enum) {
                    c(yd4Var, ((Enum) obj).ordinal(), true);
                } else {
                    j(spd.a, yd4Var, obj, z);
                }
            }
        }
    }

    public final void j(nx7 nx7Var, yd4 yd4Var, Object obj, boolean z) {
        d76 d76Var = new d76((byte) 0);
        d76Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = d76Var;
            nx7Var.a(obj, this);
            this.a = outputStream;
            long j = d76Var.b;
            d76Var.close();
            if (z && j == 0) {
                return;
            }
            l((k(yd4Var) << 3) | 2);
            m(j);
            nx7Var.a(obj, this);
        } catch (Throwable th) {
            try {
                d76Var.close();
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
