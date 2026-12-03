package defpackage;

import java.io.IOException;
public final class mse extends kde {
    private static final mse zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private mue zzh;
    private int zzi;

    static {
        mse mseVar = new mse();
        zzb = mseVar;
        kde.k(mse.class, mseVar);
    }

    public static mse n(byte[] bArr, v8e v8eVar) {
        mse mseVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (kde) mseVar.d(4);
            try {
                ime a = qle.c.a(obj.getClass());
                ?? obj2 = new Object();
                v8eVar.getClass();
                a.a(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                mseVar = obj;
            } catch (bfe e) {
                throw e;
            } catch (cpe e2) {
                h7d.n(e2.getMessage());
                return null;
            } catch (IOException e3) {
                if (e3.getCause() instanceof bfe) {
                    throw ((bfe) e3.getCause());
                }
                throw new IOException(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                h7d.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (mseVar != null && !kde.c(mseVar, true)) {
            h7d.n(new cpe().getMessage());
            return null;
        }
        return mseVar;
    }

    public static void p(mse mseVar, kve kveVar) {
        mseVar.zzi = kveVar.a;
        mseVar.zzd |= 4;
    }

    public static void q(mse mseVar, mue mueVar) {
        mseVar.zzh = mueVar;
        mseVar.zzd |= 2;
    }

    public static void r(mse mseVar, mze mzeVar) {
        mseVar.zzf = mzeVar;
        mseVar.zze = 7;
    }

    public static void s(mse mseVar, k2f k2fVar) {
        mseVar.zzf = k2fVar;
        mseVar.zze = 6;
    }

    public static void t(mse mseVar, int i) {
        mseVar.zzg = i - 1;
        mseVar.zzd |= 1;
    }

    public static ase u() {
        return (ase) zzb.f();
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
                    return new mbe(zzb);
                }
                return new mse();
            }
            return new cme(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", g2e.c, "zzh", sxe.class, "zzi", g2e.e, k2f.class, mze.class});
        }
        return (byte) 1;
    }

    public final mze o() {
        if (this.zze == 7) {
            return (mze) this.zzf;
        }
        return mze.o();
    }
}
