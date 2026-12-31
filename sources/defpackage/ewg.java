package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class ewg implements mw7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final hd4 f = new hd4("key", c50.o(emg.i(vvg.class, new qtg(1))));
    public static final hd4 g = new hd4("value", c50.o(emg.i(vvg.class, new qtg(2))));
    public static final klg h = klg.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final u19 d = new u19(this, (byte) 3);

    public ewg(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(hd4 hd4Var) {
        vvg vvgVar = (vvg) hd4Var.b(vvg.class);
        if (vvgVar != null) {
            return vvgVar.zza();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final mw7 a(hd4 hd4Var, Object obj) {
        c(hd4Var, obj, true);
        return this;
    }

    public final void b(hd4 hd4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(hd4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(hd4 hd4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((j(hd4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    c(hd4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    k(h, hd4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(hd4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((j(hd4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                i(hd4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                h(hd4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(hd4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                lw7 lw7Var = (lw7) this.b.get(obj.getClass());
                if (lw7Var != null) {
                    k(lw7Var, hd4Var, obj, z);
                    return;
                }
                hkf hkfVar = (hkf) this.c.get(obj.getClass());
                if (hkfVar != null) {
                    u19 u19Var = this.d;
                    u19Var.b = false;
                    u19Var.d = hd4Var;
                    u19Var.c = z;
                    hkfVar.a(obj, u19Var);
                } else if (obj instanceof ivg) {
                    h(hd4Var, ((ivg) obj).zza(), true);
                } else if (obj instanceof Enum) {
                    h(hd4Var, ((Enum) obj).ordinal(), true);
                } else {
                    k(klg.g, hd4Var, obj, z);
                }
            }
        }
    }

    @Override
    public final mw7 d(hd4 hd4Var, boolean z) {
        h(hd4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final mw7 e(hd4 hd4Var, int i) {
        h(hd4Var, i, true);
        return this;
    }

    @Override
    public final mw7 f(hd4 hd4Var, double d) {
        b(hd4Var, d, true);
        return this;
    }

    @Override
    public final mw7 g(hd4 hd4Var, long j) {
        i(hd4Var, j, true);
        return this;
    }

    public final void h(hd4 hd4Var, int i, boolean z) {
        if (!z || i != 0) {
            vvg vvgVar = (vvg) hd4Var.b(vvg.class);
            if (vvgVar != null) {
                int ordinal = vvgVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((vvgVar.zza() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(vvgVar.zza() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(vvgVar.zza() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(hd4 hd4Var, long j, boolean z) {
        if (!z || j != 0) {
            vvg vvgVar = (vvg) hd4Var.b(vvg.class);
            if (vvgVar != null) {
                int ordinal = vvgVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((vvgVar.zza() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(vvgVar.zza() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(vvgVar.zza() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void k(lw7 lw7Var, hd4 hd4Var, Object obj, boolean z) {
        f66 f66Var = new f66((byte) 3);
        f66Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = f66Var;
            lw7Var.a(obj, this);
            this.a = outputStream;
            long j = f66Var.b;
            f66Var.close();
            if (z && j == 0) {
                return;
            }
            l((j(hd4Var) << 3) | 2);
            m(j);
            lw7Var.a(obj, this);
        } catch (Throwable th) {
            try {
                f66Var.close();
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
