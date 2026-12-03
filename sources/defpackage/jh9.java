package defpackage;
public final class jh9 {
    public static final Throwable a;
    public static final jh9 b;

    static {
        try {
            b = new Object();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static jh9 a() {
        String stringBuffer;
        jh9 jh9Var = b;
        if (jh9Var == null) {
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
        return jh9Var;
    }

    public static void b(c5d c5dVar) {
        Object obj = c5dVar.c;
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
