package defpackage;

import java.util.Locale;
public enum m2c extends a5c {
    public m2c() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        String str;
        if (rl1Var.m('/')) {
            k2cVar.e();
            k2cVar.a(a5c.w);
            return;
        }
        if (rl1Var.o() && k2cVar.o != null) {
            String str2 = "</" + k2cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (rl1Var.p(lowerCase) <= -1 && rl1Var.p(upperCase) <= -1) {
                f2c d = k2cVar.d(false);
                String str3 = k2cVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                k2cVar.i = d;
                k2cVar.k();
                rl1Var.q();
                k2cVar.c = a5c.a;
                return;
            }
        }
        k2cVar.h("<");
        k2cVar.c = a5c.c;
    }
}
