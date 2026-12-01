package defpackage;

import java.util.Locale;
public enum hzb extends v1c {
    public hzb() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        String str;
        if (wk1Var.m('/')) {
            fzbVar.e();
            fzbVar.a(v1c.w);
            return;
        }
        if (wk1Var.o() && fzbVar.o != null) {
            String str2 = "</" + fzbVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (wk1Var.p(lowerCase) <= -1 && wk1Var.p(upperCase) <= -1) {
                azb d = fzbVar.d(false);
                String str3 = fzbVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                fzbVar.i = d;
                fzbVar.k();
                wk1Var.q();
                fzbVar.c = v1c.a;
                return;
            }
        }
        fzbVar.h("<");
        fzbVar.c = v1c.c;
    }
}
