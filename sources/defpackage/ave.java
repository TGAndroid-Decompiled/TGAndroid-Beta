package defpackage;

import java.io.IOException;
public final class ave extends yfe {
    private static final ave zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private axe zzh;
    private int zzi;

    static {
        ave aveVar = new ave();
        zzb = aveVar;
        yfe.k(ave.class, aveVar);
    }

    public static ave n(byte[] bArr, jbe jbeVar) {
        ave aveVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (yfe) aveVar.d(4);
            try {
                woe a = eoe.c.a(obj.getClass());
                ?? obj2 = new Object();
                jbeVar.getClass();
                a.a(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                aveVar = obj;
            } catch (phe e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof phe) {
                    throw ((phe) e2.getCause());
                }
                throw new IOException(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                c9d.m("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (qre e3) {
                c9d.m(e3.getMessage());
                return null;
            }
        }
        if (aveVar != null && !yfe.c(aveVar, true)) {
            c9d.m(new qre().getMessage());
            return null;
        }
        return aveVar;
    }

    public static void p(ave aveVar, yxe yxeVar) {
        aveVar.zzi = yxeVar.a;
        aveVar.zzd |= 4;
    }

    public static void q(ave aveVar, axe axeVar) {
        aveVar.zzh = axeVar;
        aveVar.zzd |= 2;
    }

    public static void r(ave aveVar, b2f b2fVar) {
        aveVar.zzf = b2fVar;
        aveVar.zze = 7;
    }

    public static void s(ave aveVar, z4f z4fVar) {
        aveVar.zzf = z4fVar;
        aveVar.zze = 6;
    }

    public static void t(ave aveVar, int i) {
        aveVar.zzg = i - 1;
        aveVar.zzd |= 1;
    }

    public static oue u() {
        return (oue) zzb.f();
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
                    return new aee(zzb);
                }
                return new ave();
            }
            return new qoe(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", u4e.c, "zzh", h0f.class, "zzi", u4e.e, z4f.class, b2f.class});
        }
        return (byte) 1;
    }

    public final b2f o() {
        if (this.zze == 7) {
            return (b2f) this.zzf;
        }
        return b2f.o();
    }
}
