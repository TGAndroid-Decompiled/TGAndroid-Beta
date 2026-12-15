package defpackage;
public final class vh9 {
    public static String a(tw4 tw4Var) {
        String obj = tw4Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
