package defpackage;

import java.util.Locale;
public enum e1f extends s3f {
    public e1f() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        String str;
        if (fl1Var.m('/')) {
            c1fVar.e();
            c1fVar.a(s3f.w);
            return;
        }
        if (fl1Var.o() && c1fVar.o != null) {
            String str2 = "</" + c1fVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (fl1Var.p(lowerCase) <= -1 && fl1Var.p(upperCase) <= -1) {
                x0f d = c1fVar.d(false);
                String str3 = c1fVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                c1fVar.i = d;
                c1fVar.k();
                fl1Var.q();
                c1fVar.c = s3f.a;
                return;
            }
        }
        c1fVar.h("<");
        c1fVar.c = s3f.c;
    }
}
