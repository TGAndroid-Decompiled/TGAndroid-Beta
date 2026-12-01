package defpackage;
public abstract class v7f {
    public static final Object a(cz9 cz9Var, cz9 cz9Var2, hu4 hu4Var) {
        Object br2Var;
        Object C;
        try {
            ucc.a(2, hu4Var);
            br2Var = hu4Var.invoke(cz9Var2, cz9Var);
        } catch (Throwable th) {
            br2Var = new br2(th, false);
        }
        zy2 zy2Var = zy2.a;
        if (br2Var != zy2Var && (C = cz9Var.C(br2Var)) != vkd.b) {
            if (!(C instanceof br2)) {
                return vkd.a(C);
            }
            throw ((br2) C).a;
        }
        return zy2Var;
    }
}
