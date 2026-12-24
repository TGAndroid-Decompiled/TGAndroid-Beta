package defpackage;

import java.util.Locale;
public enum f7c extends t9c {
    public f7c() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        String str;
        if (rl1Var.m('/')) {
            d7cVar.e();
            d7cVar.a(t9c.w);
            return;
        }
        if (rl1Var.o() && d7cVar.o != null) {
            String str2 = "</" + d7cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (rl1Var.p(lowerCase) <= -1 && rl1Var.p(upperCase) <= -1) {
                y6c d = d7cVar.d(false);
                String str3 = d7cVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                d7cVar.i = d;
                d7cVar.k();
                rl1Var.q();
                d7cVar.c = t9c.a;
                return;
            }
        }
        d7cVar.h("<");
        d7cVar.c = t9c.c;
    }
}
