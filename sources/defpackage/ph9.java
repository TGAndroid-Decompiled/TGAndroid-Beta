package defpackage;
public final class ph9 {
    public static String a(ow4 ow4Var) {
        String obj = ow4Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
