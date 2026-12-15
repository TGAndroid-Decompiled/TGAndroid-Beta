package defpackage;

import java.util.Locale;
public enum o4c extends c7c {
    public o4c() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        String str;
        if (ul1Var.m('/')) {
            m4cVar.e();
            m4cVar.a(c7c.w);
            return;
        }
        if (ul1Var.o() && m4cVar.o != null) {
            String str2 = "</" + m4cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (ul1Var.p(lowerCase) <= -1 && ul1Var.p(upperCase) <= -1) {
                g4c d = m4cVar.d(false);
                String str3 = m4cVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                m4cVar.i = d;
                m4cVar.k();
                ul1Var.q();
                m4cVar.c = c7c.a;
                return;
            }
        }
        m4cVar.h("<");
        m4cVar.c = c7c.c;
    }
}
