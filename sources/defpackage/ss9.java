package defpackage;
public final class ss9 {
    public static final Throwable a;
    public static final ss9 b;

    static {
        try {
            b = new Object();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static ss9 a() {
        String stringBuffer;
        ss9 ss9Var = b;
        if (ss9Var == null) {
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
        return ss9Var;
    }

    public static void b(qqa qqaVar) {
        Object obj = qqaVar.c;
        if (obj instanceof y1) {
            if (!((y1) obj).isParsed()) {
                ((y1) obj).parseDetails();
                return;
            }
            return;
        }
        String name = y1.class.getName();
        throw new RuntimeException("Only methods in subclasses of " + name + " can  be annotated with ParseDetail");
    }
}
