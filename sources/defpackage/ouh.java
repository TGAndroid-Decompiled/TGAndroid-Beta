package defpackage;

import java.io.IOException;
public final class ouh extends ofh {
    private static final ouh zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private owh zzh;
    private int zzi;

    static {
        ouh ouhVar = new ouh();
        zzb = ouhVar;
        ofh.k(ouh.class, ouhVar);
    }

    public static ouh n(byte[] bArr, zah zahVar) {
        ouh ouhVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (ofh) ouhVar.d(4);
            try {
                koh a = tnh.c.a(obj.getClass());
                ?? obj2 = new Object();
                zahVar.getClass();
                a.a(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                ouhVar = obj;
            } catch (erh e) {
                scg.m(e.getMessage());
                return null;
            } catch (fhh e2) {
                throw e2;
            } catch (IOException e3) {
                if (e3.getCause() instanceof fhh) {
                    throw ((fhh) e3.getCause());
                }
                throw new IOException(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                scg.m("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (ouhVar != null && !ofh.c(ouhVar, true)) {
            scg.m(new erh().getMessage());
            return null;
        }
        return ouhVar;
    }

    public static void p(ouh ouhVar, mxh mxhVar) {
        ouhVar.zzi = mxhVar.a;
        ouhVar.zzd |= 4;
    }

    public static void q(ouh ouhVar, owh owhVar) {
        ouhVar.zzh = owhVar;
        ouhVar.zzd |= 2;
    }

    public static void r(ouh ouhVar, o1i o1iVar) {
        ouhVar.zzf = o1iVar;
        ouhVar.zze = 7;
    }

    public static void s(ouh ouhVar, m4i m4iVar) {
        ouhVar.zzf = m4iVar;
        ouhVar.zze = 6;
    }

    public static void t(ouh ouhVar, int i) {
        ouhVar.zzg = i - 1;
        ouhVar.zzd |= 1;
    }

    public static cuh u() {
        return (cuh) zzb.f();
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
                    return new qdh(zzb);
                }
                return new ouh();
            }
            return new eoh(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", k4h.c, "zzh", uzh.class, "zzi", k4h.e, m4i.class, o1i.class});
        }
        return (byte) 1;
    }

    public final o1i o() {
        if (this.zze == 7) {
            return (o1i) this.zzf;
        }
        return o1i.o();
    }
}
