package defpackage;

import java.io.IOException;
public final class lwe extends jhe {
    private static final lwe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private lye zzh;
    private int zzi;

    static {
        lwe lweVar = new lwe();
        zzb = lweVar;
        jhe.k(lwe.class, lweVar);
    }

    public static lwe n(byte[] bArr, uce uceVar) {
        lwe lweVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (jhe) lweVar.d(4);
            try {
                hqe a = ppe.c.a(obj.getClass());
                ?? obj2 = new Object();
                uceVar.getClass();
                a.a(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                lweVar = obj;
            } catch (aje e) {
                throw e;
            } catch (bte e2) {
                oad.i(e2.getMessage());
                return null;
            } catch (IOException e3) {
                if (e3.getCause() instanceof aje) {
                    throw ((aje) e3.getCause());
                }
                throw new IOException(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                oad.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (lweVar != null && !jhe.c(lweVar, true)) {
            oad.i(new bte().getMessage());
            return null;
        }
        return lweVar;
    }

    public static void p(lwe lweVar, jze jzeVar) {
        lweVar.zzi = jzeVar.a;
        lweVar.zzd |= 4;
    }

    public static void q(lwe lweVar, lye lyeVar) {
        lweVar.zzh = lyeVar;
        lweVar.zzd |= 2;
    }

    public static void r(lwe lweVar, l3f l3fVar) {
        lweVar.zzf = l3fVar;
        lweVar.zze = 7;
    }

    public static void s(lwe lweVar, j6f j6fVar) {
        lweVar.zzf = j6fVar;
        lweVar.zze = 6;
    }

    public static void t(lwe lweVar, int i) {
        lweVar.zzg = i - 1;
        lweVar.zzd |= 1;
    }

    public static zve u() {
        return (zve) zzb.f();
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
                    return new lfe(zzb);
                }
                return new lwe();
            }
            return new bqe(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", f6e.c, "zzh", r1f.class, "zzi", f6e.e, j6f.class, l3f.class});
        }
        return (byte) 1;
    }

    public final l3f o() {
        if (this.zze == 7) {
            return (l3f) this.zzf;
        }
        return l3f.o();
    }
}
