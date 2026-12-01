package defpackage;

import java.util.Locale;
public enum ezb extends s1c {
    public ezb() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        String str;
        if (wk1Var.m('/')) {
            czbVar.e();
            czbVar.a(s1c.w);
            return;
        }
        if (wk1Var.o() && czbVar.o != null) {
            String str2 = "</" + czbVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (wk1Var.p(lowerCase) <= -1 && wk1Var.p(upperCase) <= -1) {
                xyb d = czbVar.d(false);
                String str3 = czbVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                czbVar.i = d;
                czbVar.k();
                wk1Var.q();
                czbVar.c = s1c.a;
                return;
            }
        }
        czbVar.h("<");
        czbVar.c = s1c.c;
    }
}
