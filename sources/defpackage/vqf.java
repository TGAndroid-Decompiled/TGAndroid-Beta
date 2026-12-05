package defpackage;
public abstract class vqf {
    public static ubf a;

    public static synchronized dqf a(gpf gpfVar) {
        dqf dqfVar;
        synchronized (vqf.class) {
            ubf ubfVar = a;
            if (ubfVar == null) {
                ubfVar = new ubf((byte) 3);
                a = ubfVar;
            }
            dqfVar = (dqf) ubfVar.c(gpfVar);
        }
        return dqfVar;
    }
}
