package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class s79 implements n08 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final pe4 f = new pe4("key", o40.o(o40.n(p79.class, new ty(1))));
    public static final pe4 g = new pe4("value", o40.o(o40.n(p79.class, new ty(2))));
    public static final s36 h = new s36((byte) 1);
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final u79 d = new u79(this, (byte) 0);

    public s79(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int k(pe4 pe4Var) {
        p79 p79Var = (p79) pe4Var.b(p79.class);
        if (p79Var != null) {
            return p79Var.tag();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final n08 a(pe4 pe4Var, Object obj) {
        i(pe4Var, obj, true);
        return this;
    }

    public final void b(pe4 pe4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((k(pe4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(pe4 pe4Var, int i, boolean z) {
        if (!z || i != 0) {
            p79 p79Var = (p79) pe4Var.b(p79.class);
            if (p79Var != null) {
                int ordinal = p79Var.intEncoding().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((p79Var.tag() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(p79Var.tag() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(p79Var.tag() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    @Override
    public final n08 d(pe4 pe4Var, boolean z) {
        c(pe4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final n08 e(pe4 pe4Var, int i) {
        c(pe4Var, i, true);
        return this;
    }

    @Override
    public final n08 f(pe4 pe4Var, double d) {
        b(pe4Var, d, true);
        return this;
    }

    @Override
    public final n08 g(pe4 pe4Var, long j) {
        h(pe4Var, j, true);
        return this;
    }

    public final void h(pe4 pe4Var, long j, boolean z) {
        if (!z || j != 0) {
            p79 p79Var = (p79) pe4Var.b(p79.class);
            if (p79Var != null) {
                int ordinal = p79Var.intEncoding().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((p79Var.tag() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(p79Var.tag() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(p79Var.tag() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(pe4 pe4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((k(pe4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    i(pe4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    j(h, pe4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(pe4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((k(pe4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                h(pe4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                c(pe4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((k(pe4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                m08 m08Var = (m08) this.b.get(obj.getClass());
                if (m08Var != null) {
                    j(m08Var, pe4Var, obj, z);
                    return;
                }
                lqc lqcVar = (lqc) this.c.get(obj.getClass());
                if (lqcVar != null) {
                    u79 u79Var = this.d;
                    u79Var.b = false;
                    u79Var.d = pe4Var;
                    u79Var.c = z;
                    lqcVar.a(obj, u79Var);
                } else if (obj instanceof n79) {
                    c(pe4Var, ((n79) obj).a(), true);
                } else if (obj instanceof Enum) {
                    c(pe4Var, ((Enum) obj).ordinal(), true);
                } else {
                    j(rvd.a, pe4Var, obj, z);
                }
            }
        }
    }

    public final void j(m08 m08Var, pe4 pe4Var, Object obj, boolean z) {
        v96 v96Var = new v96((byte) 0);
        v96Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = v96Var;
            m08Var.a(obj, this);
            this.a = outputStream;
            long j = v96Var.b;
            v96Var.close();
            if (z && j == 0) {
                return;
            }
            l((k(pe4Var) << 3) | 2);
            m(j);
            m08Var.a(obj, this);
        } catch (Throwable th) {
            try {
                v96Var.close();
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
