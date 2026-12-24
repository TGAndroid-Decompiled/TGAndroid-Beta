package defpackage;
public abstract class s7f {
    public static Exception a(h1 h1Var, String str, Exception exc) {
        if (exc instanceof s63) {
            return new s63(h1Var, str);
        }
        if (exc instanceof c55) {
            return new c55(h1Var, str);
        }
        throw new Exception();
    }
}
