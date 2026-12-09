package defpackage;
public abstract class urf {
    public static tcf a;

    public static synchronized crf a(fqf fqfVar) {
        crf crfVar;
        synchronized (urf.class) {
            tcf tcfVar = a;
            if (tcfVar == null) {
                tcfVar = new tcf((byte) 3);
                a = tcfVar;
            }
            crfVar = (crf) tcfVar.c(fqfVar);
        }
        return crfVar;
    }
}
