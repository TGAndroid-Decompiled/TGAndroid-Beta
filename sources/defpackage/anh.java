package defpackage;

import java.io.IOException;
public final class anh extends a8h {
    private static final anh zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private aph zzh;
    private int zzi;

    static {
        anh anhVar = new anh();
        zzb = anhVar;
        a8h.k(anh.class, anhVar);
    }

    public static anh n(byte[] bArr, l3h l3hVar) {
        anh anhVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (a8h) anhVar.d(4);
            try {
                wgh a = egh.c.a(obj.getClass());
                ?? obj2 = new Object();
                l3hVar.getClass();
                a.b(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                anhVar = obj;
            } catch (IndexOutOfBoundsException unused) {
                i3g.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (r9h e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof r9h) {
                    throw ((r9h) e2.getCause());
                }
                throw new IOException(e2.getMessage(), e2);
            } catch (qjh e3) {
                i3g.n(e3.getMessage());
                return null;
            }
        }
        if (anhVar != null && !a8h.c(anhVar, true)) {
            i3g.n(new qjh().getMessage());
            return null;
        }
        return anhVar;
    }

    public static void p(anh anhVar, yph yphVar) {
        anhVar.zzi = yphVar.a;
        anhVar.zzd |= 4;
    }

    public static void q(anh anhVar, aph aphVar) {
        anhVar.zzh = aphVar;
        anhVar.zzd |= 2;
    }

    public static void r(anh anhVar, auh auhVar) {
        anhVar.zzf = auhVar;
        anhVar.zze = 7;
    }

    public static void s(anh anhVar, ywh ywhVar) {
        anhVar.zzf = ywhVar;
        anhVar.zze = 6;
    }

    public static void t(anh anhVar, int i) {
        anhVar.zzg = i - 1;
        anhVar.zzd |= 1;
    }

    public static omh u() {
        return (omh) zzb.f();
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
                    return new c6h(zzb);
                }
                return new anh();
            }
            return new qgh(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", wwg.c, "zzh", gsh.class, "zzi", wwg.e, ywh.class, auh.class});
        }
        return (byte) 1;
    }

    public final auh o() {
        if (this.zze == 7) {
            return (auh) this.zzf;
        }
        return auh.o();
    }
}
