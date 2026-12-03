package defpackage;
public abstract class v8f {
    public static final Object a(sz9 sz9Var, sz9 sz9Var2, zu4 zu4Var) {
        Object or2Var;
        Object C;
        try {
            qdc.a(2, zu4Var);
            or2Var = zu4Var.invoke(sz9Var2, sz9Var);
        } catch (Throwable th) {
            or2Var = new or2(th, false);
        }
        sz2 sz2Var = sz2.a;
        if (or2Var != sz2Var && (C = sz9Var.C(or2Var)) != vld.b) {
            if (!(C instanceof or2)) {
                return vld.a(C);
            }
            throw ((or2) C).a;
        }
        return sz2Var;
    }
}
