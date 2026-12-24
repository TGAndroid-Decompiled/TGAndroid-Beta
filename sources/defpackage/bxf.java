package defpackage;
public abstract class bxf {
    public static zhf a;

    public static synchronized jwf a(mvf mvfVar) {
        jwf jwfVar;
        synchronized (bxf.class) {
            zhf zhfVar = a;
            if (zhfVar == null) {
                zhfVar = new zhf((byte) 3);
                a = zhfVar;
            }
            jwfVar = (jwf) zhfVar.c(mvfVar);
        }
        return jwfVar;
    }
}
