package defpackage;
public abstract class s6f {
    public static l6f a;

    public static synchronized g5f a(v3f v3fVar) {
        g5f g5fVar;
        synchronized (s6f.class) {
            l6f l6fVar = a;
            if (l6fVar == null) {
                l6fVar = new l6f((byte) 0);
                a = l6fVar;
            }
            g5fVar = (g5f) l6fVar.c(v3fVar);
        }
        return g5fVar;
    }

    public static String b(int i) {
        if (i != 100) {
            if (i != 102) {
                if (i != 104) {
                    if (i == 105) {
                        return "PASSIVE";
                    }
                    q09.c();
                    return null;
                }
                return "LOW_POWER";
            }
            return "BALANCED_POWER_ACCURACY";
        }
        return "HIGH_ACCURACY";
    }
}
