package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class fwd implements gy7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final be4 f = new be4("key", j10.n(gwb.p(wvd.class, new rtd(1))));
    public static final be4 g = new be4("value", j10.n(gwb.p(wvd.class, new rtd(2))));
    public static final jld h = jld.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final s49 d = new s49(this, (byte) 3);

    public fwd(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(be4 be4Var) {
        wvd wvdVar = (wvd) be4Var.b(wvd.class);
        if (wvdVar != null) {
            return wvdVar.zza();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final gy7 a(be4 be4Var, Object obj) {
        c(be4Var, obj, true);
        return this;
    }

    public final void b(be4 be4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(be4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(be4 be4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((j(be4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    c(be4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    k(h, be4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(be4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((j(be4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                i(be4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                h(be4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(be4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                fy7 fy7Var = (fy7) this.b.get(obj.getClass());
                if (fy7Var != null) {
                    k(fy7Var, be4Var, obj, z);
                    return;
                }
                glc glcVar = (glc) this.c.get(obj.getClass());
                if (glcVar != null) {
                    s49 s49Var = this.d;
                    s49Var.b = false;
                    s49Var.d = be4Var;
                    s49Var.c = z;
                    glcVar.a(obj, s49Var);
                } else if (obj instanceof jvd) {
                    h(be4Var, ((jvd) obj).zza(), true);
                } else if (obj instanceof Enum) {
                    h(be4Var, ((Enum) obj).ordinal(), true);
                } else {
                    k(jld.g, be4Var, obj, z);
                }
            }
        }
    }

    @Override
    public final gy7 d(be4 be4Var, boolean z) {
        h(be4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final gy7 e(be4 be4Var, int i) {
        h(be4Var, i, true);
        return this;
    }

    @Override
    public final gy7 f(be4 be4Var, double d) {
        b(be4Var, d, true);
        return this;
    }

    @Override
    public final gy7 g(be4 be4Var, long j) {
        i(be4Var, j, true);
        return this;
    }

    public final void h(be4 be4Var, int i, boolean z) {
        if (!z || i != 0) {
            wvd wvdVar = (wvd) be4Var.b(wvd.class);
            if (wvdVar != null) {
                int ordinal = wvdVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((wvdVar.zza() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(wvdVar.zza() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(wvdVar.zza() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(be4 be4Var, long j, boolean z) {
        if (!z || j != 0) {
            wvd wvdVar = (wvd) be4Var.b(wvd.class);
            if (wvdVar != null) {
                int ordinal = wvdVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((wvdVar.zza() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(wvdVar.zza() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(wvdVar.zza() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void k(fy7 fy7Var, be4 be4Var, Object obj, boolean z) {
        i86 i86Var = new i86((byte) 3);
        i86Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = i86Var;
            fy7Var.a(obj, this);
            this.a = outputStream;
            long j = i86Var.b;
            i86Var.close();
            if (z && j == 0) {
                return;
            }
            l((j(be4Var) << 3) | 2);
            m(j);
            fy7Var.a(obj, this);
        } catch (Throwable th) {
            try {
                i86Var.close();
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
