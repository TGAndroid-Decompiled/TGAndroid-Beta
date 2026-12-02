package defpackage;
public final class de9 {
    public static String a(kv4 kv4Var) {
        String obj = kv4Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
