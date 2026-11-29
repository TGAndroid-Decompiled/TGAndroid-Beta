package defpackage;
public abstract class kme {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof y23) {
            return new y23(i1Var, str);
        }
        if (exc instanceof ww4) {
            return new ww4(i1Var, str);
        }
        throw new Exception();
    }
}
