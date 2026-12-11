package defpackage;
public abstract class dse {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof y33) {
            return new y33(i1Var, str);
        }
        if (exc instanceof ez4) {
            return new ez4(i1Var, str);
        }
        throw new Exception();
    }
}
