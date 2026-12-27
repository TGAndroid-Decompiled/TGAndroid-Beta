package defpackage;

import java.util.Locale;
public enum gyd extends u0e {
    public gyd() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        String str;
        if (in1Var.m('/')) {
            eydVar.e();
            eydVar.a(u0e.w);
            return;
        }
        if (in1Var.o() && eydVar.o != null) {
            String str2 = "</" + eydVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (in1Var.p(lowerCase) <= -1 && in1Var.p(upperCase) <= -1) {
                zxd d = eydVar.d(false);
                String str3 = eydVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                eydVar.i = d;
                eydVar.k();
                in1Var.q();
                eydVar.c = u0e.a;
                return;
            }
        }
        eydVar.h("<");
        eydVar.c = u0e.c;
    }
}
