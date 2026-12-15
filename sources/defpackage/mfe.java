package defpackage;

import java.io.PrintStream;
public abstract class mfe {
    public static final ihf a;

    static {
        ihf gfeVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            if (num != null && num.intValue() >= 19) {
                gfeVar = new gfe((byte) 1);
            } else if (!Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic")) {
                gfeVar = new cge();
            } else {
                gfeVar = new gfe((byte) 0);
            }
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = gfe.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 133);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            gfeVar = new gfe((byte) 0);
        }
        a = gfeVar;
    }
}
