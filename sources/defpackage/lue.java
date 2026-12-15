package defpackage;
public abstract class lue {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof l43) {
            return new l43(i1Var, str);
        }
        if (exc instanceof xz4) {
            return new xz4(i1Var, str);
        }
        throw new Exception();
    }
}
