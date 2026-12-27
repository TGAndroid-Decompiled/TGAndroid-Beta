package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public final class ouf implements u68 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final cj4 f = new cj4("key", w50.o(kuf.h(euf.class, new zrf(1))));
    public static final cj4 g = new cj4("value", w50.o(kuf.h(euf.class, new zrf(2))));
    public static final ujf h = ujf.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final he9 d = new he9(this, (byte) 3);

    public ouf(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(cj4 cj4Var) {
        euf eufVar = (euf) cj4Var.b(euf.class);
        if (eufVar != null) {
            return eufVar.zza();
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override
    public final u68 a(cj4 cj4Var, Object obj) {
        c(cj4Var, obj, true);
        return this;
    }

    public final void b(cj4 cj4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(cj4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(cj4 cj4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    l((j(cj4Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(e);
                    l(bytes.length);
                    this.a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    c(cj4Var, obj2, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    k(h, cj4Var, entry, false);
                }
            } else if (obj instanceof Double) {
                b(cj4Var, ((Double) obj).doubleValue(), z);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z || floatValue != 0.0f) {
                    l((j(cj4Var) << 3) | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                i(cj4Var, ((Number) obj).longValue(), z);
            } else if (obj instanceof Boolean) {
                h(cj4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(cj4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
            } else {
                t68 t68Var = (t68) this.b.get(obj.getClass());
                if (t68Var != null) {
                    k(t68Var, cj4Var, obj, z);
                    return;
                }
                zhe zheVar = (zhe) this.c.get(obj.getClass());
                if (zheVar != null) {
                    he9 he9Var = this.d;
                    he9Var.b = false;
                    he9Var.d = cj4Var;
                    he9Var.c = z;
                    zheVar.a(obj, he9Var);
                } else if (obj instanceof rtf) {
                    h(cj4Var, ((rtf) obj).zza(), true);
                } else if (obj instanceof Enum) {
                    h(cj4Var, ((Enum) obj).ordinal(), true);
                } else {
                    k(ujf.g, cj4Var, obj, z);
                }
            }
        }
    }

    @Override
    public final u68 d(cj4 cj4Var, boolean z) {
        h(cj4Var, z ? 1 : 0, true);
        return this;
    }

    @Override
    public final u68 e(cj4 cj4Var, int i) {
        h(cj4Var, i, true);
        return this;
    }

    @Override
    public final u68 f(cj4 cj4Var, double d) {
        b(cj4Var, d, true);
        return this;
    }

    @Override
    public final u68 g(cj4 cj4Var, long j) {
        i(cj4Var, j, true);
        return this;
    }

    public final void h(cj4 cj4Var, int i, boolean z) {
        if (!z || i != 0) {
            euf eufVar = (euf) cj4Var.b(euf.class);
            if (eufVar != null) {
                int ordinal = eufVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((eufVar.zza() << 3) | 5);
                        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
                        return;
                    }
                    l(eufVar.zza() << 3);
                    l((i << 1) ^ (i >> 31));
                    return;
                }
                l(eufVar.zza() << 3);
                l(i);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void i(cj4 cj4Var, long j, boolean z) {
        if (!z || j != 0) {
            euf eufVar = (euf) cj4Var.b(euf.class);
            if (eufVar != null) {
                int ordinal = eufVar.zzb().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            return;
                        }
                        l((eufVar.zza() << 3) | 1);
                        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
                        return;
                    }
                    l(eufVar.zza() << 3);
                    m((j << 1) ^ (j >> 63));
                    return;
                }
                l(eufVar.zza() << 3);
                m(j);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final void k(t68 t68Var, cj4 cj4Var, Object obj, boolean z) {
        of6 of6Var = new of6((byte) 3);
        of6Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = of6Var;
            t68Var.a(obj, this);
            this.a = outputStream;
            long j = of6Var.b;
            of6Var.close();
            if (z && j == 0) {
                return;
            }
            l((j(cj4Var) << 3) | 2);
            m(j);
            t68Var.a(obj, this);
        } catch (Throwable th) {
            try {
                of6Var.close();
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
