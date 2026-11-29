package defpackage;
public final class lb9 {
    public static String a(ut4 ut4Var) {
        String obj = ut4Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
