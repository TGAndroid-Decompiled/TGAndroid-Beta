package defpackage;
public final class qo9 {
    public static String a(v05 v05Var) {
        String obj = v05Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
