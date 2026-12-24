package defpackage;
public final class qj9 {
    public static String a(yw4 yw4Var) {
        String obj = yw4Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
