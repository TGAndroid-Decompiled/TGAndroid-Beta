package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class jyd implements hz7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final se4 f = new se4("key", o40.o(l4c.p(zxd.class, new uvd(1))));
    public static final se4 g = new se4("value", o40.o(l4c.p(zxd.class, new uvd(2))));
    public static final nnd h = nnd.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final y59 d = new y59(this, (byte) 3);

    public jyd(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(se4 se4Var) {
        zxd zxdVar = (zxd) se4Var.b(zxd.class);
        if (zxdVar != null) {
            return zxdVar.zza();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final hz7 a(se4 se4Var, Object obj) {
        c(se4Var, obj, true);
        return this;
    }

    public final void b(se4 se4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(se4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(se4 se4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((j(se4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    c(se4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    k(h, se4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(se4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((j(se4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                i(se4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                h(se4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(se4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                gz7 gz7Var = (gz7) this.b.get(obj.getClass());
                if (gz7Var != null) {
                    k(gz7Var, se4Var, obj, z);
                    return;
                }
                inc incVar = (inc) this.c.get(obj.getClass());
                if (incVar != null) {
                    y59 y59Var = this.d;
                    y59Var.b = false;
                    y59Var.d = se4Var;
                    y59Var.c = z;
                    incVar.a(obj, y59Var);
                } else if (obj instanceof mxd) {
                    h(se4Var, ((mxd) obj).zza(), true);
                } else if (obj instanceof Enum) {
                    h(se4Var, ((Enum) obj).ordinal(), true);
                } else {
                    k(nnd.g, se4Var, obj, z);
                }
            }
        }
    }

    @Override
    public final hz7 d(se4 se4Var, boolean z) {
        h(se4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final hz7 e(se4 se4Var, int i) {
        h(se4Var, i, true);
        return this;
    }

    @Override
    public final hz7 f(se4 se4Var, double d) {
        b(se4Var, d, true);
        return this;
    }

    @Override
    public final hz7 g(se4 se4Var, long j) {
        i(se4Var, j, true);
        return this;
    }

    public final void h(se4 se4Var, int i, boolean z) {
        if (!z || i != 0) {
            zxd zxdVar = (zxd) se4Var.b(zxd.class);
            if (zxdVar != null) {
                int ordinal = zxdVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((zxdVar.zza() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(zxdVar.zza() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(zxdVar.zza() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(se4 se4Var, long j, boolean z) {
        if (!z || j != 0) {
            zxd zxdVar = (zxd) se4Var.b(zxd.class);
            if (zxdVar != null) {
                int ordinal = zxdVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((zxdVar.zza() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(zxdVar.zza() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(zxdVar.zza() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void k(gz7 gz7Var, se4 se4Var, Object obj, boolean z) {
        h96 h96Var = new h96((byte) 3);
        h96Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = h96Var;
            gz7Var.a(obj, this);
            this.a = outputStream;
            long j = h96Var.b;
            h96Var.close();
            if (z && j == 0) {
                return;
            }
            l((j(se4Var) << 3) | 2);
            m(j);
            gz7Var.a(obj, this);
        } catch (Throwable th) {
            try {
                h96Var.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }

    public final void l(int i) {
        while (true) {
            int i2 = ((i & (-128)) > 0L ? 1 : ((i & (-128)) == 0L ? 0 : -1));
            int i3 = i & 127;
            OutputStream outputStream = this.a;
            if (i2 != 0) {
                outputStream.write(i3 | 128);
                i >>>= 7;
            } else {
                outputStream.write(i3);
                return;
            }
        }
    }

    public final void m(long j) {
        while (true) {
            int i = (((-128) & j) > 0L ? 1 : (((-128) & j) == 0L ? 0 : -1));
            int i2 = ((int) j) & 127;
            OutputStream outputStream = this.a;
            if (i != 0) {
                outputStream.write(i2 | 128);
                j >>>= 7;
            } else {
                outputStream.write(i2);
                return;
            }
        }
    }
}
