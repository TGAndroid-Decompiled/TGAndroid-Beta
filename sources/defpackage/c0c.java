package defpackage;

import java.util.Locale;
public enum c0c extends q2c {
    public c0c() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        String str;
        if (kl1Var.m('/')) {
            a0cVar.e();
            a0cVar.a(q2c.w);
            return;
        }
        if (kl1Var.o() && a0cVar.o != null) {
            String str2 = "</" + a0cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (kl1Var.p(lowerCase) <= -1 && kl1Var.p(upperCase) <= -1) {
                uzb d = a0cVar.d(false);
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
                kl1Var.q();
                a0cVar.c = q2c.a;
                return;
            }
        }
        a0cVar.h("<");
        a0cVar.c = q2c.c;
    }
}
