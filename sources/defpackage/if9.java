package defpackage;
public final class if9 {
    public static String a(tv4 tv4Var) {
        String obj = tv4Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
