package defpackage;
public abstract class vsf {
    public static tcf a;

    public static synchronized nsf a(bsf bsfVar) {
        nsf nsfVar;
        synchronized (vsf.class) {
            tcf tcfVar = a;
            if (tcfVar == null) {
                tcfVar = new tcf((byte) 4);
                a = tcfVar;
            }
            nsfVar = (nsf) tcfVar.c(bsfVar);
        }
        return nsfVar;
    }

    public static synchronized nsf b() {
        nsf a2;
        synchronized (vsf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
