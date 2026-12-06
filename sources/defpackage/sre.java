package defpackage;
public abstract class sre {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof u33) {
            return new u33(i1Var, str);
        }
        if (exc instanceof cz4) {
            return new cz4(i1Var, str);
        }
        throw new Exception();
    }
}
