package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class vkg implements nz7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final kf4 f = new kf4("key", h50.o(fhg.h(mkg.class, new hig(1))));
    public static final kf4 g = new kf4("value", h50.o(fhg.h(mkg.class, new hig(2))));
    public static final bag h = bag.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final k59 d = new k59(this, (byte) 3);

    public vkg(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(kf4 kf4Var) {
        mkg mkgVar = (mkg) kf4Var.b(mkg.class);
        if (mkgVar != null) {
            return mkgVar.zza();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final nz7 a(kf4 kf4Var, Object obj) {
        c(kf4Var, obj, true);
        return this;
    }

    public final void b(kf4 kf4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(kf4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(kf4 kf4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((j(kf4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    c(kf4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    k(h, kf4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(kf4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((j(kf4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                i(kf4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                h(kf4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(kf4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                mz7 mz7Var = (mz7) this.b.get(obj.getClass());
                if (mz7Var != null) {
                    k(mz7Var, kf4Var, obj, z);
                    return;
                }
                m8f m8fVar = (m8f) this.c.get(obj.getClass());
                if (m8fVar != null) {
                    k59 k59Var = this.d;
                    k59Var.b = false;
                    k59Var.d = kf4Var;
                    k59Var.c = z;
                    m8fVar.a(obj, k59Var);
                } else if (obj instanceof zjg) {
                    h(kf4Var, ((zjg) obj).zza(), true);
                } else if (obj instanceof Enum) {
                    h(kf4Var, ((Enum) obj).ordinal(), true);
                } else {
                    k(bag.g, kf4Var, obj, z);
                }
            }
        }
    }

    @Override
    public final nz7 d(kf4 kf4Var, boolean z) {
        h(kf4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final nz7 e(kf4 kf4Var, int i) {
        h(kf4Var, i, true);
        return this;
    }

    @Override
    public final nz7 f(kf4 kf4Var, double d) {
        b(kf4Var, d, true);
        return this;
    }

    @Override
    public final nz7 g(kf4 kf4Var, long j) {
        i(kf4Var, j, true);
        return this;
    }

    public final void h(kf4 kf4Var, int i, boolean z) {
        if (!z || i != 0) {
            mkg mkgVar = (mkg) kf4Var.b(mkg.class);
            if (mkgVar != null) {
                int ordinal = mkgVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((mkgVar.zza() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(mkgVar.zza() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(mkgVar.zza() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(kf4 kf4Var, long j, boolean z) {
        if (!z || j != 0) {
            mkg mkgVar = (mkg) kf4Var.b(mkg.class);
            if (mkgVar != null) {
                int ordinal = mkgVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((mkgVar.zza() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(mkgVar.zza() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(mkgVar.zza() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void k(mz7 mz7Var, kf4 kf4Var, Object obj, boolean z) {
        m96 m96Var = new m96((byte) 3);
        m96Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = m96Var;
            mz7Var.a(obj, this);
            this.a = outputStream;
            long j = m96Var.b;
            m96Var.close();
            if (z && j == 0) {
                return;
            }
            l((j(kf4Var) << 3) | 2);
            m(j);
            mz7Var.a(obj, this);
        } catch (Throwable th) {
            try {
                m96Var.close();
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
