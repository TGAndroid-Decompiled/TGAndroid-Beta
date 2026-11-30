package defpackage;

import java.util.Locale;
public enum uwb extends izb {
    public uwb() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        String str;
        if (kk1Var.m('/')) {
            swbVar.e();
            swbVar.a(izb.w);
            return;
        }
        if (kk1Var.o() && swbVar.o != null) {
            String str2 = "</" + swbVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (kk1Var.p(lowerCase) <= -1 && kk1Var.p(upperCase) <= -1) {
                nwb d = swbVar.d(false);
                String str3 = swbVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                swbVar.i = d;
                swbVar.k();
                kk1Var.q();
                swbVar.c = izb.a;
                return;
            }
        }
        swbVar.h("<");
        swbVar.c = izb.c;
    }
}
