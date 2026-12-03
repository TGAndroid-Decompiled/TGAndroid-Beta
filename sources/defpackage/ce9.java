package defpackage;
public final class ce9 {
    public static String a(jv4 jv4Var) {
        String obj = jv4Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
