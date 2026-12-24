package defpackage;

import java.util.Locale;
public enum dfc extends rhc {
    public dfc() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        String str;
        if (on1Var.m('/')) {
            bfcVar.e();
            bfcVar.a(rhc.w);
            return;
        }
        if (on1Var.o() && bfcVar.o != null) {
            String str2 = "</" + bfcVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (on1Var.p(lowerCase) <= -1 && on1Var.p(upperCase) <= -1) {
                wec d = bfcVar.d(false);
                String str3 = bfcVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                bfcVar.i = d;
                bfcVar.k();
                on1Var.q();
                bfcVar.c = rhc.a;
                return;
            }
        }
        bfcVar.h("<");
        bfcVar.c = rhc.c;
    }
}
