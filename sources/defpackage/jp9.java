package defpackage;
public final class jp9 {
    public static String a(y15 y15Var) {
        String obj = y15Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
