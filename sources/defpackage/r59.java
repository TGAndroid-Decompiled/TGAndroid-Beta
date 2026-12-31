package defpackage;

import java.io.File;
import java.nio.charset.Charset;
public final class r59 implements re4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public q59 b;

    public r59(File file) {
        this.a = file;
    }

    @Override
    public final void b() {
        rn2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    @Override
    public final java.lang.String c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r59.c():java.lang.String");
    }
}
