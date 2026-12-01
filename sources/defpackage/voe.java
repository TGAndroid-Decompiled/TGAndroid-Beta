package defpackage;
public abstract class voe {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof w23) {
            return new w23(i1Var, str);
        }
        if (exc instanceof sx4) {
            return new sx4(i1Var, str);
        }
        throw new Exception();
    }
}
