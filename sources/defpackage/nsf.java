package defpackage;
public abstract class nsf {
    public static lcf a;

    public static synchronized fsf a(trf trfVar) {
        fsf fsfVar;
        synchronized (nsf.class) {
            lcf lcfVar = a;
            if (lcfVar == null) {
                lcfVar = new lcf((byte) 4);
                a = lcfVar;
            }
            fsfVar = (fsf) lcfVar.c(trfVar);
        }
        return fsfVar;
    }

    public static synchronized fsf b() {
        fsf a2;
        synchronized (nsf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
