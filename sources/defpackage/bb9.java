package defpackage;
public final class bb9 {
    public static String a(pt4 pt4Var) {
        String obj = pt4Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
