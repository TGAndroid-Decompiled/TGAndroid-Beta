package defpackage;

import java.io.IOException;
public final class toe extends p9e {
    private static final toe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private tqe zzh;
    private int zzi;

    static {
        toe toeVar = new toe();
        zzb = toeVar;
        p9e.k(toe.class, toeVar);
    }

    public static toe n(byte[] bArr, a5e a5eVar) {
        toe toeVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (p9e) toeVar.d(4);
            try {
                oie a = whe.c.a(obj.getClass());
                ?? obj2 = new Object();
                a5eVar.getClass();
                a.a(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                toeVar = obj;
            } catch (gbe e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof gbe) {
                    throw ((gbe) e2.getCause());
                }
                throw new IOException(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                m6d.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (jle e3) {
                m6d.l(e3.getMessage());
                return null;
            }
        }
        if (toeVar != null && !p9e.c(toeVar, true)) {
            m6d.l(new jle().getMessage());
            return null;
        }
        return toeVar;
    }

    public static void p(toe toeVar, rre rreVar) {
        toeVar.zzi = rreVar.a;
        toeVar.zzd |= 4;
    }

    public static void q(toe toeVar, tqe tqeVar) {
        toeVar.zzh = tqeVar;
        toeVar.zzd |= 2;
    }

    public static void r(toe toeVar, tve tveVar) {
        toeVar.zzf = tveVar;
        toeVar.zze = 7;
    }

    public static void s(toe toeVar, rye ryeVar) {
        toeVar.zzf = ryeVar;
        toeVar.zze = 6;
    }

    public static void t(toe toeVar, int i) {
        toeVar.zzg = i - 1;
        toeVar.zzd |= 1;
    }

    public static hoe u() {
        return (hoe) zzb.f();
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
                    return new r7e(zzb);
                }
                return new toe();
            }
            return new iie(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", lyd.c, "zzh", zte.class, "zzi", lyd.e, rye.class, tve.class});
        }
        return (byte) 1;
    }

    public final tve o() {
        if (this.zze == 7) {
            return (tve) this.zzf;
        }
        return tve.o();
    }
}
