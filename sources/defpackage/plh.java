package defpackage;
public abstract class plh {
    public static Exception a(h1 h1Var, String str, Exception exc) {
        if (exc instanceof o33) {
            return new o33(h1Var, str);
        }
        if (exc instanceof x05) {
            return new x05(h1Var, str);
        }
        throw new Exception();
    }
}
