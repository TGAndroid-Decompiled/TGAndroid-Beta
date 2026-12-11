package defpackage;
public final class ng9 {
    public static String a(bw4 bw4Var) {
        String obj = bw4Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
