package defpackage;

import java.util.Locale;
public enum ise extends wue {
    public ise() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        String str;
        if (yl1Var.m('/')) {
            gseVar.e();
            gseVar.a(wue.w);
            return;
        }
        if (yl1Var.o() && gseVar.o != null) {
            String str2 = "</" + gseVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (yl1Var.p(lowerCase) <= -1 && yl1Var.p(upperCase) <= -1) {
                bse d = gseVar.d(false);
                String str3 = gseVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                gseVar.i = d;
                gseVar.k();
                yl1Var.q();
                gseVar.c = wue.a;
                return;
            }
        }
        gseVar.h("<");
        gseVar.c = wue.c;
    }
}
