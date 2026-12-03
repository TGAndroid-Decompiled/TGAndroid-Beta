package defpackage;

import java.util.Locale;
public enum b0c extends p2c {
    public b0c() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        String str;
        if (jl1Var.m('/')) {
            zzbVar.e();
            zzbVar.a(p2c.w);
            return;
        }
        if (jl1Var.o() && zzbVar.o != null) {
            String str2 = "</" + zzbVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (jl1Var.p(lowerCase) <= -1 && jl1Var.p(upperCase) <= -1) {
                uzb d = zzbVar.d(false);
                String str3 = zzbVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                zzbVar.i = d;
                zzbVar.k();
                jl1Var.q();
                zzbVar.c = p2c.a;
                return;
            }
        }
        zzbVar.h("<");
        zzbVar.c = p2c.c;
    }
}
