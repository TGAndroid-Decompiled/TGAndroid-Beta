package defpackage;
public final class de9 {
    public static String a(lv4 lv4Var) {
        String obj = lv4Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
