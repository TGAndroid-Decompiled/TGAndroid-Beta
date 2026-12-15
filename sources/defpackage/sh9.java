package defpackage;
public final class sh9 {
    public static String a(qw4 qw4Var) {
        String obj = qw4Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
