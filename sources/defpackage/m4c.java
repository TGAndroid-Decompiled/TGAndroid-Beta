package defpackage;

import java.util.Locale;
public enum m4c extends a7c {
    public m4c() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        String str;
        if (ul1Var.m('/')) {
            k4cVar.e();
            k4cVar.a(a7c.w);
            return;
        }
        if (ul1Var.o() && k4cVar.o != null) {
            String str2 = "</" + k4cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (ul1Var.p(lowerCase) <= -1 && ul1Var.p(upperCase) <= -1) {
                e4c d = k4cVar.d(false);
                String str3 = k4cVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                k4cVar.i = d;
                k4cVar.k();
                ul1Var.q();
                k4cVar.c = a7c.a;
                return;
            }
        }
        k4cVar.h("<");
        k4cVar.c = a7c.c;
    }
}
