package defpackage;

import java.io.IOException;
public final class nse extends lde {
    private static final nse zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private nue zzh;
    private int zzi;

    static {
        nse nseVar = new nse();
        zzb = nseVar;
        lde.k(nse.class, nseVar);
    }

    public static nse n(byte[] bArr, w8e w8eVar) {
        nse nseVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (lde) nseVar.d(4);
            try {
                jme a = rle.c.a(obj.getClass());
                ?? obj2 = new Object();
                w8eVar.getClass();
                a.a(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                nseVar = obj;
            } catch (cfe e) {
                throw e;
            } catch (dpe e2) {
                h7d.n(e2.getMessage());
                return null;
            } catch (IOException e3) {
                if (e3.getCause() instanceof cfe) {
                    throw ((cfe) e3.getCause());
                }
                throw new IOException(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                h7d.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (nseVar != null && !lde.c(nseVar, true)) {
            h7d.n(new dpe().getMessage());
            return null;
        }
        return nseVar;
    }

    public static void p(nse nseVar, lve lveVar) {
        nseVar.zzi = lveVar.a;
        nseVar.zzd |= 4;
    }

    public static void q(nse nseVar, nue nueVar) {
        nseVar.zzh = nueVar;
        nseVar.zzd |= 2;
    }

    public static void r(nse nseVar, nze nzeVar) {
        nseVar.zzf = nzeVar;
        nseVar.zze = 7;
    }

    public static void s(nse nseVar, l2f l2fVar) {
        nseVar.zzf = l2fVar;
        nseVar.zze = 6;
    }

    public static void t(nse nseVar, int i) {
        nseVar.zzg = i - 1;
        nseVar.zzd |= 1;
    }

    public static bse u() {
        return (bse) zzb.f();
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
                    return new nbe(zzb);
                }
                return new nse();
            }
            return new dme(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", h2e.c, "zzh", txe.class, "zzi", h2e.e, l2f.class, nze.class});
        }
        return (byte) 1;
    }

    public final nze o() {
        if (this.zze == 7) {
            return (nze) this.zzf;
        }
        return nze.o();
    }
}
