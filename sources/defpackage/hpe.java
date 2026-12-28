package defpackage;

import java.util.Locale;
public enum hpe extends vre {
    public hpe() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        String str;
        if (xl1Var.m('/')) {
            fpeVar.e();
            fpeVar.a(vre.w);
            return;
        }
        if (xl1Var.o() && fpeVar.o != null) {
            String str2 = "</" + fpeVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (xl1Var.p(lowerCase) <= -1 && xl1Var.p(upperCase) <= -1) {
                ape d = fpeVar.d(false);
                String str3 = fpeVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                fpeVar.i = d;
                fpeVar.k();
                xl1Var.q();
                fpeVar.c = vre.a;
                return;
            }
        }
        fpeVar.h("<");
        fpeVar.c = vre.c;
    }
}
