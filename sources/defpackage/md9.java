package defpackage;
public final class md9 {
    public static String a(ru4 ru4Var) {
        String obj = ru4Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
