package defpackage;

import java.io.IOException;
public final class gjh extends g4h {
    private static final gjh zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private glh zzh;
    private int zzi;

    static {
        gjh gjhVar = new gjh();
        zzb = gjhVar;
        g4h.k(gjh.class, gjhVar);
    }

    public static gjh n(byte[] bArr, rzg rzgVar) {
        gjh gjhVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (g4h) gjhVar.d(4);
            try {
                cdh a = kch.c.a(obj.getClass());
                ?? obj2 = new Object();
                rzgVar.getClass();
                a.b(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                gjhVar = obj;
            } catch (x5h e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof x5h) {
                    throw ((x5h) e2.getCause());
                }
                throw new IOException(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                i1g.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (wfh e3) {
                i1g.l(e3.getMessage());
                return null;
            }
        }
        if (gjhVar != null && !g4h.c(gjhVar, true)) {
            i1g.l(new wfh().getMessage());
            return null;
        }
        return gjhVar;
    }

    public static void p(gjh gjhVar, emh emhVar) {
        gjhVar.zzi = emhVar.a;
        gjhVar.zzd |= 4;
    }

    public static void q(gjh gjhVar, glh glhVar) {
        gjhVar.zzh = glhVar;
        gjhVar.zzd |= 2;
    }

    public static void r(gjh gjhVar, gqh gqhVar) {
        gjhVar.zzf = gqhVar;
        gjhVar.zze = 7;
    }

    public static void s(gjh gjhVar, eth ethVar) {
        gjhVar.zzf = ethVar;
        gjhVar.zze = 6;
    }

    public static void t(gjh gjhVar, int i) {
        gjhVar.zzg = i - 1;
        gjhVar.zzd |= 1;
    }

    public static uih u() {
        return (uih) zzb.f();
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
                    return new i2h(zzb);
                }
                return new gjh();
            }
            return new wch(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", btg.c, "zzh", moh.class, "zzi", btg.e, eth.class, gqh.class});
        }
        return (byte) 1;
    }

    public final gqh o() {
        if (this.zze == 7) {
            return (gqh) this.zzf;
        }
        return gqh.o();
    }
}
