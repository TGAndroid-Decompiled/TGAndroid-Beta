package defpackage;

import java.io.File;
import java.nio.charset.Charset;
public final class r79 implements jf4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public q79 b;

    public r79(File file) {
        this.a = file;
    }

    @Override
    public final void a() {
        dp2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    @Override
    public final java.lang.String b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r79.b():java.lang.String");
    }
}
