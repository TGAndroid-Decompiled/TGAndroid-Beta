package defpackage;
public abstract class bxf {
    public static aif a;

    public static synchronized jwf a(mvf mvfVar) {
        jwf jwfVar;
        synchronized (bxf.class) {
            aif aifVar = a;
            if (aifVar == null) {
                aifVar = new aif((byte) 3);
                a = aifVar;
            }
            jwfVar = (jwf) aifVar.c(mvfVar);
        }
        return jwfVar;
    }
}
