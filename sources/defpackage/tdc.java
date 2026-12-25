package defpackage;

import java.util.Locale;
public enum tdc extends hgc {
    public tdc() {
        super("RcdataLessthanSign", 10);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        String str;
        if (mn1Var.m('/')) {
            rdcVar.e();
            rdcVar.a(hgc.w);
            return;
        }
        if (mn1Var.o() && rdcVar.o != null) {
            String str2 = "</" + rdcVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str2.toLowerCase(locale);
            String upperCase = str2.toUpperCase(locale);
            if (mn1Var.p(lowerCase) <= -1 && mn1Var.p(upperCase) <= -1) {
                mdc d = rdcVar.d(false);
                String str3 = rdcVar.o;
                d.e = str3;
                if (str3 != null) {
                    str = str3.toLowerCase(locale);
                } else {
                    str = "";
                }
                d.f = str;
                rdcVar.i = d;
                rdcVar.k();
                mn1Var.q();
                rdcVar.c = hgc.a;
                return;
            }
        }
        rdcVar.h("<");
        rdcVar.c = hgc.c;
    }
}
