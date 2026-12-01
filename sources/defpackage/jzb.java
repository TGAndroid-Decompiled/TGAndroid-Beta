package defpackage;

import java.util.Locale;
public enum jzb extends x1c {
    public jzb() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        String str;
        if (wk1Var.m('/')) {
            hzbVar.e();
            hzbVar.a(x1c.w);
            return;
        }
        if (wk1Var.o() && hzbVar.o != null) {
            String str2 = "</" + hzbVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (wk1Var.p(lowerCase) <= -1 && wk1Var.p(upperCase) <= -1) {
                czb d = hzbVar.d(false);
                String str3 = hzbVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                hzbVar.i = d;
                hzbVar.k();
                wk1Var.q();
                hzbVar.c = x1c.a;
                return;
            }
        }
        hzbVar.h("<");
        hzbVar.c = x1c.c;
    }
}
