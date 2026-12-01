package defpackage;

import java.io.IOException;
public final class nre extends lce {
    private static final nre zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private nte zzh;
    private int zzi;

    static {
        nre nreVar = new nre();
        zzb = nreVar;
        lce.k(nre.class, nreVar);
    }

    public static nre n(byte[] bArr, w7e w7eVar) {
        nre nreVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (lce) nreVar.d(4);
            try {
                jle a = rke.c.a(obj.getClass());
                ?? obj2 = new Object();
                w7eVar.getClass();
                a.a(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                nreVar = obj;
            } catch (cee e) {
                throw e;
            } catch (doe e2) {
                s5d.n(e2.getMessage());
                return null;
            } catch (IOException e3) {
                if (e3.getCause() instanceof cee) {
                    throw ((cee) e3.getCause());
                }
                throw new IOException(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                s5d.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (nreVar != null && !lce.c(nreVar, true)) {
            s5d.n(new doe().getMessage());
            return null;
        }
        return nreVar;
    }

    public static void p(nre nreVar, mue mueVar) {
        nreVar.zzi = mueVar.a;
        nreVar.zzd |= 4;
    }

    public static void q(nre nreVar, nte nteVar) {
        nreVar.zzh = nteVar;
        nreVar.zzd |= 2;
    }

    public static void r(nre nreVar, oye oyeVar) {
        nreVar.zzf = oyeVar;
        nreVar.zze = 7;
    }

    public static void s(nre nreVar, m1f m1fVar) {
        nreVar.zzf = m1fVar;
        nreVar.zze = 6;
    }

    public static void t(nre nreVar, int i) {
        nreVar.zzg = i - 1;
        nreVar.zzd |= 1;
    }

    public static bre u() {
        return (bre) zzb.f();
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
                    return new nae(zzb);
                }
                return new nre();
            }
            return new dle(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", g1e.c, "zzh", uwe.class, "zzi", g1e.e, m1f.class, oye.class});
        }
        return (byte) 1;
    }

    public final oye o() {
        if (this.zze == 7) {
            return (oye) this.zzf;
        }
        return oye.o();
    }
}
