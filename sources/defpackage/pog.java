package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class pog implements t08 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final lf4 f = new lf4("key", h50.o(zkg.h(gog.class, new bmg(1))));
    public static final lf4 g = new lf4("value", h50.o(zkg.h(gog.class, new bmg(2))));
    public static final vdg h = vdg.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final c79 d = new c79(this, (byte) 3);

    public pog(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(lf4 lf4Var) {
        gog gogVar = (gog) lf4Var.b(gog.class);
        if (gogVar != null) {
            return gogVar.zza();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final t08 a(lf4 lf4Var, Object obj) {
        c(lf4Var, obj, true);
        return this;
    }

    public final void b(lf4 lf4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(lf4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(lf4 lf4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((j(lf4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    c(lf4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    k(h, lf4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(lf4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((j(lf4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                i(lf4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                h(lf4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(lf4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                s08 s08Var = (s08) this.b.get(obj.getClass());
                if (s08Var != null) {
                    k(s08Var, lf4Var, obj, z);
                    return;
                }
                dcf dcfVar = (dcf) this.c.get(obj.getClass());
                if (dcfVar != null) {
                    c79 c79Var = this.d;
                    c79Var.b = false;
                    c79Var.d = lf4Var;
                    c79Var.c = z;
                    dcfVar.a(obj, c79Var);
                } else if (obj instanceof tng) {
                    h(lf4Var, ((tng) obj).zza(), true);
                } else if (obj instanceof Enum) {
                    h(lf4Var, ((Enum) obj).ordinal(), true);
                } else {
                    k(vdg.g, lf4Var, obj, z);
                }
            }
        }
    }

    @Override
    public final t08 d(lf4 lf4Var, boolean z) {
        h(lf4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final t08 e(lf4 lf4Var, int i) {
        h(lf4Var, i, true);
        return this;
    }

    @Override
    public final t08 f(lf4 lf4Var, double d) {
        b(lf4Var, d, true);
        return this;
    }

    @Override
    public final t08 g(lf4 lf4Var, long j) {
        i(lf4Var, j, true);
        return this;
    }

    public final void h(lf4 lf4Var, int i, boolean z) {
        if (!z || i != 0) {
            gog gogVar = (gog) lf4Var.b(gog.class);
            if (gogVar != null) {
                int ordinal = gogVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((gogVar.zza() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(gogVar.zza() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(gogVar.zza() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(lf4 lf4Var, long j, boolean z) {
        if (!z || j != 0) {
            gog gogVar = (gog) lf4Var.b(gog.class);
            if (gogVar != null) {
                int ordinal = gogVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((gogVar.zza() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(gogVar.zza() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(gogVar.zza() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void k(s08 s08Var, lf4 lf4Var, Object obj, boolean z) {
        q96 q96Var = new q96((byte) 3);
        q96Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = q96Var;
            s08Var.a(obj, this);
            this.a = outputStream;
            long j = q96Var.b;
            q96Var.close();
            if (z && j == 0) {
                return;
            }
            l((j(lf4Var) << 3) | 2);
            m(j);
            s08Var.a(obj, this);
        } catch (Throwable th) {
            try {
                q96Var.close();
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
