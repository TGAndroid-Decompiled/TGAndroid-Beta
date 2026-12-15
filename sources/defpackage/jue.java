package defpackage;
public abstract class jue {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof l43) {
            return new l43(i1Var, str);
        }
        if (exc instanceof vz4) {
            return new vz4(i1Var, str);
        }
        throw new Exception();
    }
}
