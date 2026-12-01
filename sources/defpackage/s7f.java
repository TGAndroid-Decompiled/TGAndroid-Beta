package defpackage;
public abstract class s7f {
    public static final Object a(zy9 zy9Var, zy9 zy9Var2, gu4 gu4Var) {
        Object br2Var;
        Object C;
        try {
            rcc.a(2, gu4Var);
            br2Var = gu4Var.invoke(zy9Var2, zy9Var);
        } catch (Throwable th) {
            br2Var = new br2(th, false);
        }
        zy2 zy2Var = zy2.a;
        if (br2Var != zy2Var && (C = zy9Var.C(br2Var)) != skd.b) {
            if (!(C instanceof br2)) {
                return skd.a(C);
            }
            throw ((br2) C).a;
        }
        return zy2Var;
    }
}
