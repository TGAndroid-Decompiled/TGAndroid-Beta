package defpackage;

import java.util.Locale;
public enum s2c extends g5c {
    public s2c() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        String str;
        if (ul1Var.m('/')) {
            q2cVar.e();
            q2cVar.a(g5c.w);
            return;
        }
        if (ul1Var.o() && q2cVar.o != null) {
            String str2 = "</" + q2cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (ul1Var.p(lowerCase) <= -1 && ul1Var.p(upperCase) <= -1) {
                l2c d = q2cVar.d(false);
                String str3 = q2cVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                q2cVar.i = d;
                q2cVar.k();
                ul1Var.q();
                q2cVar.c = g5c.a;
                return;
            }
        }
        q2cVar.h("<");
        q2cVar.c = g5c.c;
    }
}
