package defpackage;

import java.util.Locale;
public enum r1c extends f4c {
    public r1c() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        String str;
        if (jl1Var.m('/')) {
            p1cVar.e();
            p1cVar.a(f4c.w);
            return;
        }
        if (jl1Var.o() && p1cVar.o != null) {
            String str2 = "</" + p1cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (jl1Var.p(lowerCase) <= -1 && jl1Var.p(upperCase) <= -1) {
                k1c d = p1cVar.d(false);
                String str3 = p1cVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                p1cVar.i = d;
                p1cVar.k();
                jl1Var.q();
                p1cVar.c = f4c.a;
                return;
            }
        }
        p1cVar.h("<");
        p1cVar.c = f4c.c;
    }
}
