package defpackage;

import java.util.Locale;
public enum f4c extends t6c {
    public f4c() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        String str;
        if (ul1Var.m('/')) {
            d4cVar.e();
            d4cVar.a(t6c.w);
            return;
        }
        if (ul1Var.o() && d4cVar.o != null) {
            String str2 = "</" + d4cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (ul1Var.p(lowerCase) <= -1 && ul1Var.p(upperCase) <= -1) {
                x3c d = d4cVar.d(false);
                String str3 = d4cVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                d4cVar.i = d;
                d4cVar.k();
                ul1Var.q();
                d4cVar.c = t6c.a;
                return;
            }
        }
        d4cVar.h("<");
        d4cVar.c = t6c.c;
    }
}
