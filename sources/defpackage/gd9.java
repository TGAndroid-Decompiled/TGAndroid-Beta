package defpackage;
public final class gd9 {
    public static String a(fv4 fv4Var) {
        String obj = fv4Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
