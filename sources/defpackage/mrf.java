package defpackage;
public abstract class mrf {
    public static lcf a;

    public static synchronized uqf a(xpf xpfVar) {
        uqf uqfVar;
        synchronized (mrf.class) {
            lcf lcfVar = a;
            if (lcfVar == null) {
                lcfVar = new lcf((byte) 3);
                a = lcfVar;
            }
            uqfVar = (uqf) lcfVar.c(xpfVar);
        }
        return uqfVar;
    }
}
