package defpackage;
public final class keh extends w0i {
    private static final keh zzf;
    private static volatile m9i zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        keh kehVar = new keh();
        zzf = kehVar;
        w0i.g(keh.class, kehVar);
    }

    public static jeh k() {
        return (jeh) ((s0i) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new keh();
            case 2:
                return new s0i(zzf);
            case 3:
                return new bai(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                m9i m9iVar2 = zzg;
                if (m9iVar2 == null) {
                    synchronized (keh.class) {
                        m9i m9iVar3 = zzg;
                        m9iVar = m9iVar3;
                        if (m9iVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            m9iVar = obj;
                        }
                    }
                    return m9iVar;
                }
                return m9iVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                scg.a();
                break;
        }
        return null;
    }

    public final void j(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void m(String str) {
        this.zzc |= 2;
        this.zze = str;
    }
}
