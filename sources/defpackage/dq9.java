package defpackage;
public final class dq9 {
    public static String a(u15 u15Var) {
        String obj = u15Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
