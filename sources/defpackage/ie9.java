package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class ie9 implements z68 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final jj4 f = new jj4("key", y50.o(y50.n(fe9.class, new yz(1))));
    public static final jj4 g = new jj4("value", y50.o(y50.n(fe9.class, new yz(2))));
    public static final t96 h = new t96((byte) 1);
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final ke9 d = new ke9(this, (byte) 0);

    public ie9(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int k(jj4 jj4Var) {
        fe9 fe9Var = (fe9) jj4Var.b(fe9.class);
        if (fe9Var != null) {
            return fe9Var.tag();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final z68 a(jj4 jj4Var, Object obj) {
        i(jj4Var, obj, true);
        return this;
    }

    public final void b(jj4 jj4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((k(jj4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(jj4 jj4Var, int i, boolean z) {
        if (!z || i != 0) {
            fe9 fe9Var = (fe9) jj4Var.b(fe9.class);
            if (fe9Var != null) {
                int ordinal = fe9Var.intEncoding().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((fe9Var.tag() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(fe9Var.tag() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(fe9Var.tag() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    @Override
    public final z68 d(jj4 jj4Var, boolean z) {
        c(jj4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final z68 e(jj4 jj4Var, int i) {
        c(jj4Var, i, true);
        return this;
    }

    @Override
    public final z68 f(jj4 jj4Var, double d) {
        b(jj4Var, d, true);
        return this;
    }

    @Override
    public final z68 g(jj4 jj4Var, long j) {
        h(jj4Var, j, true);
        return this;
    }

    public final void h(jj4 jj4Var, long j, boolean z) {
        if (!z || j != 0) {
            fe9 fe9Var = (fe9) jj4Var.b(fe9.class);
            if (fe9Var != null) {
                int ordinal = fe9Var.intEncoding().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((fe9Var.tag() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(fe9Var.tag() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(fe9Var.tag() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(jj4 jj4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((k(jj4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    i(jj4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    j(h, jj4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(jj4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((k(jj4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                h(jj4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                c(jj4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((k(jj4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                y68 y68Var = (y68) this.b.get(obj.getClass());
                if (y68Var != null) {
                    j(y68Var, jj4Var, obj, z);
                    return;
                }
                tyc tycVar = (tyc) this.c.get(obj.getClass());
                if (tycVar != null) {
                    ke9 ke9Var = this.d;
                    ke9Var.b = false;
                    ke9Var.d = jj4Var;
                    ke9Var.c = z;
                    tycVar.a(obj, ke9Var);
                } else if (obj instanceof de9) {
                    c(jj4Var, ((de9) obj).a(), true);
                } else if (obj instanceof Enum) {
                    c(jj4Var, ((Enum) obj).ordinal(), true);
                } else {
                    j(k5e.a, jj4Var, obj, z);
                }
            }
        }
    }

    public final void j(y68 y68Var, jj4 jj4Var, Object obj, boolean z) {
        wf6 wf6Var = new wf6((byte) 0);
        wf6Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = wf6Var;
            y68Var.a(obj, this);
            this.a = outputStream;
            long j = wf6Var.b;
            wf6Var.close();
            if (z && j == 0) {
                return;
            }
            l((k(jj4Var) << 3) | 2);
            m(j);
            y68Var.a(obj, this);
        } catch (Throwable th) {
            try {
                wf6Var.close();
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
