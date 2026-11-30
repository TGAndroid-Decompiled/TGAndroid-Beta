package defpackage;

import java.util.Locale;
public enum byb extends p0c {
    public byb() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        String str;
        if (kk1Var.m('/')) {
            zxbVar.e();
            zxbVar.a(p0c.w);
            return;
        }
        if (kk1Var.o() && zxbVar.o != null) {
            String str2 = "</" + zxbVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (kk1Var.p(lowerCase) <= -1 && kk1Var.p(upperCase) <= -1) {
                uxb d = zxbVar.d(false);
                String str3 = zxbVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                zxbVar.i = d;
                zxbVar.k();
                kk1Var.q();
                zxbVar.c = p0c.a;
                return;
            }
        }
        zxbVar.h("<");
        zxbVar.c = p0c.c;
    }
}
