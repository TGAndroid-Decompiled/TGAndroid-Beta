package defpackage;
public abstract class nxe {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof h43) {
            return new h43(i1Var, str);
        }
        if (exc instanceof b05) {
            return new b05(i1Var, str);
        }
        throw new Exception();
    }
}
