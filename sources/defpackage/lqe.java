package defpackage;

import java.io.IOException;
public final class lqe extends jbe {
    private static final lqe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private lse zzh;
    private int zzi;

    static {
        lqe lqeVar = new lqe();
        zzb = lqeVar;
        jbe.k(lqe.class, lqeVar);
    }

    public static lqe n(byte[] bArr, t6e t6eVar) {
        lqe lqeVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (jbe) lqeVar.d(4);
            try {
                hke a = pje.c.a(obj.getClass());
                ?? obj2 = new Object();
                t6eVar.getClass();
                a.a(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                lqeVar = obj;
            } catch (ade e) {
                throw e;
            } catch (bne e2) {
                p4d.n(e2.getMessage());
                return null;
            } catch (IOException e3) {
                if (e3.getCause() instanceof ade) {
                    throw ((ade) e3.getCause());
                }
                throw new IOException(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                p4d.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (lqeVar != null && !jbe.c(lqeVar, true)) {
            p4d.n(new bne().getMessage());
            return null;
        }
        return lqeVar;
    }

    public static void p(lqe lqeVar, kte kteVar) {
        lqeVar.zzi = kteVar.a;
        lqeVar.zzd |= 4;
    }

    public static void q(lqe lqeVar, lse lseVar) {
        lqeVar.zzh = lseVar;
        lqeVar.zzd |= 2;
    }

    public static void r(lqe lqeVar, mxe mxeVar) {
        lqeVar.zzf = mxeVar;
        lqeVar.zze = 7;
    }

    public static void s(lqe lqeVar, k0f k0fVar) {
        lqeVar.zzf = k0fVar;
        lqeVar.zze = 6;
    }

    public static void t(lqe lqeVar, int i) {
        lqeVar.zzg = i - 1;
        lqeVar.zzd |= 1;
    }

    public static zpe u() {
        return (zpe) zzb.f();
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
                    return new l9e(zzb);
                }
                return new lqe();
            }
            return new bke(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", e0e.c, "zzh", sve.class, "zzi", e0e.e, k0f.class, mxe.class});
        }
        return (byte) 1;
    }

    public final mxe o() {
        if (this.zze == 7) {
            return (mxe) this.zzf;
        }
        return mxe.o();
    }
}
