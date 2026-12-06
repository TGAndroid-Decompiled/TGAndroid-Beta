package defpackage;
public final class sf9 {
    public static String a(yv4 yv4Var) {
        String obj = yv4Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
