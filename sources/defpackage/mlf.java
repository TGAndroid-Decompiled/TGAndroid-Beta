package defpackage;
public abstract class mlf {
    public static l6f a;

    public static synchronized ukf a(xjf xjfVar) {
        ukf ukfVar;
        synchronized (mlf.class) {
            l6f l6fVar = a;
            if (l6fVar == null) {
                l6fVar = new l6f((byte) 3);
                a = l6fVar;
            }
            ukfVar = (ukf) l6fVar.c(xjfVar);
        }
        return ukfVar;
    }
}
