package defpackage;
public abstract class e7f {
    public static x6f a;

    public static synchronized s5f a(h4f h4fVar) {
        s5f s5fVar;
        synchronized (e7f.class) {
            x6f x6fVar = a;
            if (x6fVar == null) {
                x6fVar = new x6f((byte) 0);
                a = x6fVar;
            }
            s5fVar = (s5f) x6fVar.c(h4fVar);
        }
        return s5fVar;
    }

    public static String b(int i) {
        if (i != 100) {
            if (i != 102) {
                if (i != 104) {
                    if (i == 105) {
                        return "PASSIVE";
                    }
                    vr8.c();
                    return null;
                }
                return "LOW_POWER";
            }
            return "BALANCED_POWER_ACCURACY";
        }
        return "HIGH_ACCURACY";
    }
}
