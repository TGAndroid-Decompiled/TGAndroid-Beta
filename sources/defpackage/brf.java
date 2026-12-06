package defpackage;
public abstract class brf {
    public static acf a;

    public static synchronized jqf a(mpf mpfVar) {
        jqf jqfVar;
        synchronized (brf.class) {
            acf acfVar = a;
            if (acfVar == null) {
                acfVar = new acf((byte) 3);
                a = acfVar;
            }
            jqfVar = (jqf) acfVar.c(mpfVar);
        }
        return jqfVar;
    }
}
