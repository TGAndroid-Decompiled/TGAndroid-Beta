package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class dqd implements vs7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final ob4 f = new ob4("key", b00.n(mqb.p(upd.class, new pnd(1))));
    public static final ob4 g = new ob4("value", b00.n(mqb.p(upd.class, new pnd(2))));
    public static final ifd h = ifd.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final yy8 d = new yy8(this, (byte) 3);

    public dqd(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(ob4 ob4Var) {
        upd updVar = (upd) ob4Var.b(upd.class);
        if (updVar != null) {
            return updVar.zza();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final vs7 a(ob4 ob4Var, Object obj) {
        c(ob4Var, obj, true);
        return this;
    }

    public final void b(ob4 ob4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(ob4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(ob4 ob4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((j(ob4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    c(ob4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    k(h, ob4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(ob4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((j(ob4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                i(ob4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                h(ob4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(ob4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                us7 us7Var = (us7) this.b.get(obj.getClass());
                if (us7Var != null) {
                    k(us7Var, ob4Var, obj, z);
                    return;
                }
                pfc pfcVar = (pfc) this.c.get(obj.getClass());
                if (pfcVar != null) {
                    yy8 yy8Var = this.d;
                    yy8Var.b = false;
                    yy8Var.d = ob4Var;
                    yy8Var.c = z;
                    pfcVar.a(obj, yy8Var);
                } else if (obj instanceof hpd) {
                    h(ob4Var, ((hpd) obj).zza(), true);
                } else if (obj instanceof Enum) {
                    h(ob4Var, ((Enum) obj).ordinal(), true);
                } else {
                    k(ifd.g, ob4Var, obj, z);
                }
            }
        }
    }

    @Override
    public final vs7 d(ob4 ob4Var, boolean z) {
        h(ob4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final vs7 e(ob4 ob4Var, int i) {
        h(ob4Var, i, true);
        return this;
    }

    @Override
    public final vs7 f(ob4 ob4Var, double d) {
        b(ob4Var, d, true);
        return this;
    }

    @Override
    public final vs7 g(ob4 ob4Var, long j) {
        i(ob4Var, j, true);
        return this;
    }

    public final void h(ob4 ob4Var, int i, boolean z) {
        if (!z || i != 0) {
            upd updVar = (upd) ob4Var.b(upd.class);
            if (updVar != null) {
                int ordinal = updVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((updVar.zza() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(updVar.zza() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(updVar.zza() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(ob4 ob4Var, long j, boolean z) {
        if (!z || j != 0) {
            upd updVar = (upd) ob4Var.b(upd.class);
            if (updVar != null) {
                int ordinal = updVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((updVar.zza() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(updVar.zza() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(updVar.zza() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void k(us7 us7Var, ob4 ob4Var, Object obj, boolean z) {
        t36 t36Var = new t36((byte) 3);
        t36Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = t36Var;
            us7Var.a(obj, this);
            this.a = outputStream;
            long j = t36Var.b;
            t36Var.close();
            if (z && j == 0) {
                return;
            }
            l((j(ob4Var) << 3) | 2);
            m(j);
            us7Var.a(obj, this);
        } catch (Throwable th) {
            try {
                t36Var.close();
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
