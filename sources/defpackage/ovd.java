package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class ovd implements hx7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final ud4 f = new ud4("key", a10.n(wub.q(fvd.class, new atd(1))));
    public static final ud4 g = new ud4("value", a10.n(wub.q(fvd.class, new atd(2))));
    public static final skd h = skd.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final j39 d = new j39(this, (byte) 3);

    public ovd(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(ud4 ud4Var) {
        fvd fvdVar = (fvd) ud4Var.b(fvd.class);
        if (fvdVar != null) {
            return fvdVar.zza();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final hx7 a(ud4 ud4Var, Object obj) {
        c(ud4Var, obj, true);
        return this;
    }

    public final void b(ud4 ud4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(ud4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(ud4 ud4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((j(ud4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    c(ud4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    k(h, ud4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(ud4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((j(ud4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                i(ud4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                h(ud4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(ud4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                gx7 gx7Var = (gx7) this.b.get(obj.getClass());
                if (gx7Var != null) {
                    k(gx7Var, ud4Var, obj, z);
                    return;
                }
                okc okcVar = (okc) this.c.get(obj.getClass());
                if (okcVar != null) {
                    j39 j39Var = this.d;
                    j39Var.b = false;
                    j39Var.d = ud4Var;
                    j39Var.c = z;
                    okcVar.a(obj, j39Var);
                } else if (obj instanceof sud) {
                    h(ud4Var, ((sud) obj).zza(), true);
                } else if (obj instanceof Enum) {
                    h(ud4Var, ((Enum) obj).ordinal(), true);
                } else {
                    k(skd.g, ud4Var, obj, z);
                }
            }
        }
    }

    @Override
    public final hx7 d(ud4 ud4Var, boolean z) {
        h(ud4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final hx7 e(ud4 ud4Var, int i) {
        h(ud4Var, i, true);
        return this;
    }

    @Override
    public final hx7 f(ud4 ud4Var, double d) {
        b(ud4Var, d, true);
        return this;
    }

    @Override
    public final hx7 g(ud4 ud4Var, long j) {
        i(ud4Var, j, true);
        return this;
    }

    public final void h(ud4 ud4Var, int i, boolean z) {
        if (!z || i != 0) {
            fvd fvdVar = (fvd) ud4Var.b(fvd.class);
            if (fvdVar != null) {
                int ordinal = fvdVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((fvdVar.zza() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(fvdVar.zza() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(fvdVar.zza() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(ud4 ud4Var, long j, boolean z) {
        if (!z || j != 0) {
            fvd fvdVar = (fvd) ud4Var.b(fvd.class);
            if (fvdVar != null) {
                int ordinal = fvdVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((fvdVar.zza() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(fvdVar.zza() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(fvdVar.zza() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void k(gx7 gx7Var, ud4 ud4Var, Object obj, boolean z) {
        y66 y66Var = new y66((byte) 3);
        y66Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = y66Var;
            gx7Var.a(obj, this);
            this.a = outputStream;
            long j = y66Var.b;
            y66Var.close();
            if (z && j == 0) {
                return;
            }
            l((j(ud4Var) << 3) | 2);
            m(j);
            gx7Var.a(obj, this);
        } catch (Throwable th) {
            try {
                y66Var.close();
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
