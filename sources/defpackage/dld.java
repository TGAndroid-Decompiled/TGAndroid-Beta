package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class dld implements ox7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final yd4 f = new yd4("key", f10.n(pvb.n(lkd.class, new ijd(1))));
    public static final yd4 g = new yd4("value", f10.n(pvb.n(lkd.class, new ijd(2))));
    public static final xkd h = xkd.b;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final s39 d = new s39(this, (byte) 1);

    public dld(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(yd4 yd4Var) {
        lkd lkdVar = (lkd) yd4Var.b(lkd.class);
        if (lkdVar != null) {
            return lkdVar.zza();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final ox7 a(yd4 yd4Var, Object obj) {
        c(yd4Var, obj, true);
        return this;
    }

    public final void b(yd4 yd4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(yd4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(yd4 yd4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((j(yd4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    c(yd4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    k(h, yd4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(yd4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((j(yd4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                i(yd4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                h(yd4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(yd4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                nx7 nx7Var = (nx7) this.b.get(obj.getClass());
                if (nx7Var != null) {
                    k(nx7Var, yd4Var, obj, z);
                    return;
                }
                vkc vkcVar = (vkc) this.c.get(obj.getClass());
                if (vkcVar != null) {
                    s39 s39Var = this.d;
                    s39Var.b = false;
                    s39Var.d = yd4Var;
                    s39Var.c = z;
                    vkcVar.a(obj, s39Var);
                } else if (obj instanceof bkd) {
                    h(yd4Var, ((bkd) obj).zza(), true);
                } else if (obj instanceof Enum) {
                    h(yd4Var, ((Enum) obj).ordinal(), true);
                } else {
                    k(xkd.c, yd4Var, obj, z);
                }
            }
        }
    }

    @Override
    public final ox7 d(yd4 yd4Var, boolean z) {
        h(yd4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final ox7 e(yd4 yd4Var, int i) {
        h(yd4Var, i, true);
        return this;
    }

    @Override
    public final ox7 f(yd4 yd4Var, double d) {
        b(yd4Var, d, true);
        return this;
    }

    @Override
    public final ox7 g(yd4 yd4Var, long j) {
        i(yd4Var, j, true);
        return this;
    }

    public final void h(yd4 yd4Var, int i, boolean z) {
        if (!z || i != 0) {
            lkd lkdVar = (lkd) yd4Var.b(lkd.class);
            if (lkdVar != null) {
                int ordinal = lkdVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((lkdVar.zza() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(lkdVar.zza() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(lkdVar.zza() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(yd4 yd4Var, long j, boolean z) {
        if (!z || j != 0) {
            lkd lkdVar = (lkd) yd4Var.b(lkd.class);
            if (lkdVar != null) {
                int ordinal = lkdVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((lkdVar.zza() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(lkdVar.zza() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(lkdVar.zza() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void k(nx7 nx7Var, yd4 yd4Var, Object obj, boolean z) {
        d76 d76Var = new d76((byte) 1);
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
            l((j(yd4Var) << 3) | 2);
            m(j);
            nx7Var.a(obj, this);
        } catch (Throwable th) {
            try {
                d76Var.close();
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
