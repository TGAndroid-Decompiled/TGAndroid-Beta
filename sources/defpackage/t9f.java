package defpackage;

import java.io.IOException;
public final class t9f extends sue {
    private static final t9f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private tbf zzh;
    private int zzi;

    static {
        t9f t9fVar = new t9f();
        zzb = t9fVar;
        sue.k(t9f.class, t9fVar);
    }

    public static t9f n(byte[] bArr, dqe dqeVar) {
        t9f t9fVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (sue) t9fVar.d(4);
            try {
                p3f a = x2f.c.a(obj.getClass());
                ?? obj2 = new Object();
                dqeVar.getClass();
                a.b(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                t9fVar = obj;
            } catch (j6f e) {
                uod.n(e.getMessage());
                return null;
            } catch (IndexOutOfBoundsException unused) {
                uod.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (jwe e2) {
                throw e2;
            } catch (IOException e3) {
                if (e3.getCause() instanceof jwe) {
                    throw ((jwe) e3.getCause());
                }
                throw new IOException(e3.getMessage(), e3);
            }
        }
        if (t9fVar != null && !sue.c(t9fVar, true)) {
            uod.n(new j6f().getMessage());
            return null;
        }
        return t9fVar;
    }

    public static void p(t9f t9fVar, rcf rcfVar) {
        t9fVar.zzi = rcfVar.a;
        t9fVar.zzd |= 4;
    }

    public static void q(t9f t9fVar, tbf tbfVar) {
        t9fVar.zzh = tbfVar;
        t9fVar.zzd |= 2;
    }

    public static void r(t9f t9fVar, tgf tgfVar) {
        t9fVar.zzf = tgfVar;
        t9fVar.zze = 7;
    }

    public static void s(t9f t9fVar, rjf rjfVar) {
        t9fVar.zzf = rjfVar;
        t9fVar.zze = 6;
    }

    public static void t(t9f t9fVar, int i) {
        t9fVar.zzg = i - 1;
        t9fVar.zzd |= 1;
    }

    public static h9f u() {
        return (h9f) zzb.f();
    }

    @Override
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            return zzb;
                        }
                        throw null;
                    }
                    return new use(zzb);
                }
                return new t9f();
            }
            return new j3f(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", oje.c, "zzh", zef.class, "zzi", oje.e, rjf.class, tgf.class});
        }
        return (byte) 1;
    }

    public final tgf o() {
        if (this.zze == 7) {
            return (tgf) this.zzf;
        }
        return tgf.o();
    }
}
