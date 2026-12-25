package defpackage;
public abstract class p6f {
    public static Exception a(h1 h1Var, String str, Exception exc) {
        if (exc instanceof q63) {
            return new q63(h1Var, str);
        }
        if (exc instanceof a55) {
            return new a55(h1Var, str);
        }
        throw new Exception();
    }
}
