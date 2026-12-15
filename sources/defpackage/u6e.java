package defpackage;
public abstract class u6e {
    public static final Object a(d03 d03Var, Object obj, Object obj2, gw4 gw4Var, qz2 qz2Var) {
        Object c = etd.c(d03Var, obj2);
        try {
            yza yzaVar = new yza(qz2Var, d03Var);
            vhc.a(2, gw4Var);
            Object invoke = gw4Var.invoke(obj, yzaVar);
            etd.a(d03Var, c);
            if (invoke == m03.a) {
                qz2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            etd.a(d03Var, c);
            throw th;
        }
    }
}
