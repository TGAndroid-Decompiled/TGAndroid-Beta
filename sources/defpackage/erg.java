package defpackage;
public abstract class erg {
    public static Exception a(h1 h1Var, String str, Exception exc) {
        if (exc instanceof k63) {
            return new k63(h1Var, str);
        }
        if (exc instanceof x45) {
            return new x45(h1Var, str);
        }
        throw new Exception();
    }
}
