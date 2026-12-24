package defpackage;

import java.io.PrintStream;
public abstract class jje {
    public static final clf a;

    static {
        clf djeVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            if (num != null && num.intValue() >= 19) {
                djeVar = new dje((byte) 1);
            } else if (!Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic")) {
                djeVar = new zje();
            } else {
                djeVar = new dje((byte) 0);
            }
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = dje.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 133);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            djeVar = new dje((byte) 0);
        }
        a = djeVar;
    }
}
