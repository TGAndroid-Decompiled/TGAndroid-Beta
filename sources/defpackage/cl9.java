package defpackage;
public final class cl9 {
    public static final Throwable a;
    public static final cl9 b;

    static {
        try {
            b = new Object();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static cl9 a() {
        String stringBuffer;
        cl9 cl9Var = b;
        if (cl9Var == null) {
            Throwable th = a;
            if (th == null) {
                stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
            } else {
                StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
                stringBuffer2.append(th);
                stringBuffer = stringBuffer2.toString();
            }
            ?? runtimeException = new RuntimeException(stringBuffer);
            runtimeException.a = th;
            throw runtimeException;
        }
        return cl9Var;
    }

    public static void b(aia aiaVar) {
        Object obj = aiaVar.c;
        if (obj instanceof z1) {
            if (!((z1) obj).isParsed()) {
                ((z1) obj).parseDetails();
                return;
            }
            return;
        }
        String name = z1.class.getName();
        throw new RuntimeException("Only methods in subclasses of " + name + " can  be annotated with ParseDetail");
    }
}
