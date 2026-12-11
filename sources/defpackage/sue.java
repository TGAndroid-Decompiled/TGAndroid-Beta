package defpackage;

import java.io.IOException;
public final class sue extends rfe {
    private static final sue zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private swe zzh;
    private int zzi;

    static {
        sue sueVar = new sue();
        zzb = sueVar;
        rfe.k(sue.class, sueVar);
    }

    public static sue n(byte[] bArr, cbe cbeVar) {
        sue sueVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (rfe) sueVar.d(4);
            try {
                ooe a = wne.c.a(obj.getClass());
                ?? obj2 = new Object();
                cbeVar.getClass();
                a.b(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                sueVar = obj;
            } catch (ihe e) {
                throw e;
            } catch (ire e2) {
                t8d.l(e2.getMessage());
                return null;
            } catch (IOException e3) {
                if (e3.getCause() instanceof ihe) {
                    throw ((ihe) e3.getCause());
                }
                throw new IOException(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                t8d.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (sueVar != null && !rfe.c(sueVar, true)) {
            t8d.l(new ire().getMessage());
            return null;
        }
        return sueVar;
    }

    public static void p(sue sueVar, qxe qxeVar) {
        sueVar.zzi = qxeVar.a;
        sueVar.zzd |= 4;
    }

    public static void q(sue sueVar, swe sweVar) {
        sueVar.zzh = sweVar;
        sueVar.zzd |= 2;
    }

    public static void r(sue sueVar, s1f s1fVar) {
        sueVar.zzf = s1fVar;
        sueVar.zze = 7;
    }

    public static void s(sue sueVar, q4f q4fVar) {
        sueVar.zzf = q4fVar;
        sueVar.zze = 6;
    }

    public static void t(sue sueVar, int i) {
        sueVar.zzg = i - 1;
        sueVar.zzd |= 1;
    }

    public static gue u() {
        return (gue) zzb.f();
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
                    return new tde(zzb);
                }
                return new sue();
            }
            return new ioe(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", n4e.c, "zzh", yze.class, "zzi", n4e.e, q4f.class, s1f.class});
        }
        return (byte) 1;
    }

    public final s1f o() {
        if (this.zze == 7) {
            return (s1f) this.zzf;
        }
        return s1f.o();
    }
}
