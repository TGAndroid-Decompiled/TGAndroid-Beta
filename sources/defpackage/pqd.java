package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class pqd implements ft7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final vb4 f = new vb4("key", b10.n(yqb.p(gqd.class, new bod(1))));
    public static final vb4 g = new vb4("value", b10.n(yqb.p(gqd.class, new bod(2))));
    public static final ufd h = ufd.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final hz8 d = new hz8(this, (byte) 3);

    public pqd(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(vb4 vb4Var) {
        gqd gqdVar = (gqd) vb4Var.b(gqd.class);
        if (gqdVar != null) {
            return gqdVar.zza();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final ft7 a(vb4 vb4Var, Object obj) {
        c(vb4Var, obj, true);
        return this;
    }

    public final void b(vb4 vb4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(vb4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(vb4 vb4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((j(vb4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    c(vb4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    k(h, vb4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(vb4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((j(vb4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                i(vb4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                h(vb4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(vb4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                et7 et7Var = (et7) this.b.get(obj.getClass());
                if (et7Var != null) {
                    k(et7Var, vb4Var, obj, z);
                    return;
                }
                agc agcVar = (agc) this.c.get(obj.getClass());
                if (agcVar != null) {
                    hz8 hz8Var = this.d;
                    hz8Var.b = false;
                    hz8Var.d = vb4Var;
                    hz8Var.c = z;
                    agcVar.a(obj, hz8Var);
                } else if (obj instanceof tpd) {
                    h(vb4Var, ((tpd) obj).zza(), true);
                } else if (obj instanceof Enum) {
                    h(vb4Var, ((Enum) obj).ordinal(), true);
                } else {
                    k(ufd.g, vb4Var, obj, z);
                }
            }
        }
    }

    @Override
    public final ft7 d(vb4 vb4Var, boolean z) {
        h(vb4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final ft7 e(vb4 vb4Var, int i) {
        h(vb4Var, i, true);
        return this;
    }

    @Override
    public final ft7 f(vb4 vb4Var, double d) {
        b(vb4Var, d, true);
        return this;
    }

    @Override
    public final ft7 g(vb4 vb4Var, long j) {
        i(vb4Var, j, true);
        return this;
    }

    public final void h(vb4 vb4Var, int i, boolean z) {
        if (!z || i != 0) {
            gqd gqdVar = (gqd) vb4Var.b(gqd.class);
            if (gqdVar != null) {
                int ordinal = gqdVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((gqdVar.zza() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(gqdVar.zza() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(gqdVar.zza() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(vb4 vb4Var, long j, boolean z) {
        if (!z || j != 0) {
            gqd gqdVar = (gqd) vb4Var.b(gqd.class);
            if (gqdVar != null) {
                int ordinal = gqdVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((gqdVar.zza() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(gqdVar.zza() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(gqdVar.zza() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void k(et7 et7Var, vb4 vb4Var, Object obj, boolean z) {
        o46 o46Var = new o46((byte) 3);
        o46Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = o46Var;
            et7Var.a(obj, this);
            this.a = outputStream;
            long j = o46Var.b;
            o46Var.close();
            if (z && j == 0) {
                return;
            }
            l((j(vb4Var) << 3) | 2);
            m(j);
            et7Var.a(obj, this);
        } catch (Throwable th) {
            try {
                o46Var.close();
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
