package defpackage;
public final class jq9 {
    public static String a(a25 a25Var) {
        String obj = a25Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
