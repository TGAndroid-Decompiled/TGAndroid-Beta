package defpackage;

import java.util.Locale;
public enum q4c extends e7c {
    public q4c() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        String str;
        if (ul1Var.m('/')) {
            o4cVar.e();
            o4cVar.a(e7c.w);
            return;
        }
        if (ul1Var.o() && o4cVar.o != null) {
            String str2 = "</" + o4cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (ul1Var.p(lowerCase) <= -1 && ul1Var.p(upperCase) <= -1) {
                i4c d = o4cVar.d(false);
                String str3 = o4cVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                o4cVar.i = d;
                o4cVar.k();
                ul1Var.q();
                o4cVar.c = e7c.a;
                return;
            }
        }
        o4cVar.h("<");
        o4cVar.c = e7c.c;
    }
}
