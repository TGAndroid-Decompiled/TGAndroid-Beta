package defpackage;

import java.util.Locale;
public enum c0c extends q2c {
    public c0c() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        String str;
        if (jl1Var.m('/')) {
            a0cVar.e();
            a0cVar.a(q2c.w);
            return;
        }
        if (jl1Var.o() && a0cVar.o != null) {
            String str2 = "</" + a0cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (jl1Var.p(lowerCase) <= -1 && jl1Var.p(upperCase) <= -1) {
                vzb d = a0cVar.d(false);
                String str3 = a0cVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                a0cVar.i = d;
                a0cVar.k();
                jl1Var.q();
                a0cVar.c = q2c.a;
                return;
            }
        }
        a0cVar.h("<");
        a0cVar.c = q2c.c;
    }
}
