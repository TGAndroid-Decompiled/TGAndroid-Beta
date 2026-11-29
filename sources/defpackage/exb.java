package defpackage;

import java.util.Locale;
public enum exb extends szb {
    public exb() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        String str;
        if (il1Var.m('/')) {
            cxbVar.e();
            cxbVar.a(szb.w);
            return;
        }
        if (il1Var.o() && cxbVar.o != null) {
            String str2 = "</" + cxbVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (il1Var.p(lowerCase) <= -1 && il1Var.p(upperCase) <= -1) {
                xwb d = cxbVar.d(false);
                String str3 = cxbVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                cxbVar.i = d;
                cxbVar.k();
                il1Var.q();
                cxbVar.c = szb.a;
                return;
            }
        }
        cxbVar.h("<");
        cxbVar.c = szb.c;
    }
}
